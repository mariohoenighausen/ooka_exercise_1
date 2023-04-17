package org.bonn.ooka.buchungssystem.ss2022.ports.provided;

import org.bonn.ooka.buchungssystem.ss2022.HotelRetrieval;
import org.bonn.ooka.buchungssystem.ss2022.annotations.Injectable;
import org.bonn.ooka.buchungssystem.ss2022.annotations.Startable;
import org.bonn.ooka.buchungssystem.ss2022.annotations.Stoppable;
import org.bonn.ooka.buchungssystem.ss2022.entities.Hotel;
import org.bonn.ooka.buchungssystem.ss2022.interfaces.provided.AdvancedHotelSuche;
import org.bonn.ooka.buchungssystem.ss2022.interfaces.required.Caching;
import org.bonn.ooka.buchungssystem.ss2022.interfaces.required.Logging;
import org.bonn.ooka.buchungssystem.ss2022.ports.required.Cache;
import org.bonn.ooka.buchungssystem.ss2022.ports.required.Logger;

// another proxy for the proxy pattern
public class AdvancedHotelSuchenImpl implements AdvancedHotelSuche{
    private static volatile AdvancedHotelSuchenImpl instance = null;
    // Compositional inheritance due to more flexible
    @Injectable
    private final Caching cache;
    @Injectable
    private final Logging logger;
    private final HotelRetrieval hotelRetrieval;
    public static AdvancedHotelSuchenImpl getInstance(){
        if(instance == null){
            synchronized (AdvancedHotelSuchenImpl.class){
                if (instance == null){
                    instance = new AdvancedHotelSuchenImpl();
                }
            }
        }
        return instance;
    }

    private AdvancedHotelSuchenImpl() {
        cache = Cache.getInstance(5);
        logger = Logger.getInstance();
        hotelRetrieval = new HotelRetrieval();
    }
    @Startable
    @Override
    public void openSession() {
        hotelRetrieval.openSession();
    }
    @Override
    public Hotel[] getHotelByQueryType(int queryType, String query) {
        logger.log("getHotelByQueryType",query);
        Hotel[] hotels = hotelRetrieval.getHotelByQueryType(queryType,query);
        cache.cacheResult("getHotelByQueryType",hotels);
        return hotels;
    }
    @Stoppable
    @Override
    public void closeSession() {
        hotelRetrieval.openSession();
    }
}
