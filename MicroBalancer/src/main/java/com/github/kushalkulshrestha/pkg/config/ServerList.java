package com.github.kushalkulshrestha.pkg.config;


// import pkg.domain.Service;
// import pkg.domain.Server;
// import com.github.kushalkulshrestha.pkg.domain.Service;
// import pkg.strategy.Istrategy
import com.github.kushalkulshrestha.pkg.strategy.Istrategy;

import com.github.kushalkulshrestha.pkg.health.Checker;
import com.github.kushalkulshrestha.pkg.domain.Server;
import java.util.*;

public class ServerList{
    public List<Server> servers = new ArrayList<>();
   public String Names;
   public Istrategy  strategy;
   public  Checker healthChecker;

    public ServerList(List<Server> servers, String Names, Istrategy strategy, Checker healthChecker) {
        this.servers = servers;
        this.Names = Names;
        this.strategy = strategy;
        this.healthChecker = healthChecker;
    }

   
}
