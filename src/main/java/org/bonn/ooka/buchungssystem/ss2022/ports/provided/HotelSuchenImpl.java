package org.bonn.ooka.buchungssystem.ss2022.ports.provided;

import org.bonn.ooka.buchungssystem.ss2022.HotelRetrieval;
import org.bonn.ooka.buchungssystem.ss2022.annotations.Injectable;
import org.bonn.ooka.buchungssystem.ss2022.annotations.Startable;
import org.bonn.ooka.buchungssystem.ss2022.annotations.Stoppable;
import org.bonn.ooka.buchungssystem.ss2022.entities.Hotel;
import org.bonn.ooka.buchungssystem.ss2022.interfaces.provided.HotelSuche;
import org.bonn.ooka.buchungssystem.ss2022.interfaces.required.Caching;
import org.bonn.ooka.buchungssystem.ss2022.interfaces.required.Logging;
import org.bonn.ooka.buchungssystem.ss2022.ports.required.Cache;
import org.bonn.ooka.buchungssystem.ss2022.ports.required.Logger;

// proxy of the proxy pattern
public class HotelSuchenImpl implements HotelSuche {
    private static volatile HotelSuchenImpl instance = null;
    // Compositional inheritance due to more flexible
    private final HotelRetrieval hotelRetrieval;
    @Injectable
    private final Caching cache;
    @Injectable
    private final Logging logger;
    public static HotelSuchenImpl getInstance(){
        if(instance == null){
            synchronized (HotelSuchenImpl.class){
                if (instance == null){
                    instance = new HotelSuchenImpl();
                }
            }
        }
        return instance;
    }
    private HotelSuchenImpl() {
        cache = Cache.getInstance(5);
        logger = Logger.getInstance();
        hotelRetrieval= new HotelRetrieval();
    }
    @Startable
    @Override
    public void openSession() {
        this.hotelRetrieval.openSession();
    }
    @Override
    public Hotel[] getHotelByName(String name) {
        // rather rudimentary implementation of a cache
        // it should be considered to delete the cache after a certain amount of requests
        // also limiting the receivable objects should be considered
        logger.log("getHotelByName",name);
        Hotel[] results = this.cache.getCachedValues(name);
        if(results == null){
               results = this.hotelRetrieval.getHotelByName(name);
        }
        if(this.cache.hasReachedCacheSizeLimit()){
            this.cache.clearCache();
        }
        this.cache.cacheResult(name,results);
        return results;
    }
    @Stoppable
    @Override
    public void closeSession(){
        this.hotelRetrieval.closeSession();
    }
}
