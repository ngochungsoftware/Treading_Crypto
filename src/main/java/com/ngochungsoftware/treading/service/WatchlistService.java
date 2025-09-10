package com.ngochungsoftware.treading.service;

import com.ngochungsoftware.treading.modal.Coin;
import com.ngochungsoftware.treading.modal.User;
import com.ngochungsoftware.treading.modal.Watchlist;

public interface WatchlistService {

    Watchlist findUserWatchlist(Long userId) throws Exception;
    Watchlist createWatchlist(User user);
    Watchlist findById(Long id) throws Exception;

    Coin addItemToWatchlist(Coin coin, User user) throws Exception;
}
