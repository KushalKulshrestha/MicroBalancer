package com.github.kushalkulshrestha.pkg.strategy;


import java.util.List;

// import pkg.domain.Server;
import com.github.kushalkulshrestha.pkg.domain.Server;

public interface Istrategy {
    Server next(List<Server> servers);
}

