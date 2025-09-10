package com.ngochungsoftware.treading.controller;

import com.ngochungsoftware.treading.config.JwtProvider;
import com.ngochungsoftware.treading.modal.TwoFactorOTP;
import com.ngochungsoftware.treading.modal.User;
import com.ngochungsoftware.treading.repository.UserRepository;
import com.ngochungsoftware.treading.response.AuthResponse;
import com.ngochungsoftware.treading.service.CustomerUserDetailService;
import com.ngochungsoftware.treading.service.EmailService;
import com.ngochungsoftware.treading.service.TwoFactorOtpService;
import com.ngochungsoftware.treading.service.WatchlistService;
import com.ngochungsoftware.treading.utils.OtpUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
@Slf4j
public class AuthController {

    @Autowired
    private final UserRepository userRepository;

    @Autowired
    private CustomerUserDetailService customerUserDetailService;

    @Autowired
    private TwoFactorOtpService otpService;

    @Autowired
    private WatchlistService watchlistService;

    @Autowired
    private final EmailService emailService;
    @Autowired
    private TwoFactorOtpService twoFactorOtpService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> registerUser(@RequestBody User user) throws Exception {
        User isEmailExists = userRepository.findByEmail(user.getEmail());
        if (isEmailExists != null) {
            throw new Exception("Email already exists");
        }
        User newUser = new User();
        newUser.setFullName(user.getFullName());
        newUser.setPassword(user.getPassword());
        newUser.setEmail(user.getEmail());

        User savedUser = userRepository.save(newUser);

        watchlistService.createWatchlist(savedUser);

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                user.getEmail(),
                user.getPassword());

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = JwtProvider.generateToken(authentication);

        AuthResponse authResponse = AuthResponse.builder()
                .jwt(jwt)
                .status(true)
                .message("Register success")
                .build();

        return new ResponseEntity<>(authResponse, HttpStatus.CREATED);
    }

    @PostMapping("/signin")
    public ResponseEntity<AuthResponse> login(@RequestBody User user) throws Exception {

        String username = user.getEmail();
        String password = user.getPassword();
        Authentication auth = authenticate(username, password);
        SecurityContextHolder.getContext().setAuthentication(auth);
        String jwt = JwtProvider.generateToken(auth);

        User authUser = userRepository.findByEmail(user.getEmail());

        // This code is for two-factor authentication
        if (user.getTwoFactorAuth().isEnabled()) {
            AuthResponse res = AuthResponse.builder()
                    .message("Two factor auth is enabled")
                    .isTwoFactorAuthEnabled(true)
                    .build();
            String otp = OtpUtils.generateOtp();
            TwoFactorOTP oldTwoFactorService =
                    twoFactorOtpService.findByUser(authUser.getId());
            if (oldTwoFactorService != null) {
                twoFactorOtpService.deleteTwoFactorOTP(oldTwoFactorService);
            }

            TwoFactorOTP newTwofactorOtp = twoFactorOtpService.createTwoFactorOtp(authUser, otp, jwt);

            try {
                emailService.sendVerificationOtpEmail(username, otp);
            } catch (Exception e) {
                log.error("Failed to send verification email: {}", e.getMessage());
            }

            res.setSession(newTwofactorOtp.getId());
            return new ResponseEntity<>(res, HttpStatus.ACCEPTED);
        }

        AuthResponse authResponse =
                AuthResponse.builder()
                        .jwt(jwt)
                        .status(true)
                        .message("Login success")
                        .build();

        return new ResponseEntity<>(authResponse, HttpStatus.OK);
    }

    private Authentication authenticate(String userName, String password) {
        UserDetails userDetails = customerUserDetailService.loadUserByUsername(userName);
        if (userDetails == null) {
            throw new BadCredentialsException("Invalid username");
        }
        if (!password.equals(userDetails.getPassword())) {
            throw new BadCredentialsException("Invalid password");
        }
        return new UsernamePasswordAuthenticationToken(userDetails, password, userDetails.getAuthorities());
    }

    @PostMapping("/two-factor/otp/{otp}")
    public ResponseEntity<AuthResponse> verifySigIngOtp(
            @PathVariable String otp,
            @RequestParam String id) throws Exception {
        TwoFactorOTP twoFactorOTP = otpService.findById(id);

        if (twoFactorOtpService.verifyTwoFactorOTP(twoFactorOTP, otp)) {
            AuthResponse response = AuthResponse.builder()
                    .message("Two factor authentication verified")
                    .isTwoFactorAuthEnabled(true)
                    .jwt(twoFactorOTP.getJwt())
                    .build();

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new Exception("Invalid OTP");
    }


}
