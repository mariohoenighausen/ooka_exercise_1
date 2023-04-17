package org.bonn.ooka.buchungssystem.ss2022;

import org.bonn.ooka.buchungssystem.ss2022.entities.Hotel;
import org.bonn.ooka.buchungssystem.ss2022.interfaces.provided.AdvancedHotelSuche;
import org.bonn.ooka.buchungssystem.ss2022.interfaces.provided.HotelSuche;

// subject of the proxy pattern
public class HotelRetrieval implements HotelSuche, AdvancedHotelSuche {
    // better with singleton?!
    private final DBAccess dbAccess = new DBAccess();

    public HotelRetrieval(){
    }
    @Override
    public void openSession() {
        dbAccess.openConnection();
    }
    // maybe getHotelsByName instead of getHotelByName
    @Override
    public Hotel[] getHotelByName(String name) {
        return dbAccess.getObjects(1,name);
    }
    @Override
    public Hotel[] getHotelByQueryType(int queryType, String query) {
        return dbAccess.getObjects(queryType,query);
    }
    public void closeSession(){
        dbAccess.closeConnection();
    }
}
