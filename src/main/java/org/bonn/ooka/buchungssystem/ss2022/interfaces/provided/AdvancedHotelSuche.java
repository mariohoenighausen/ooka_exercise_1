package org.bonn.ooka.buchungssystem.ss2022.interfaces.provided;

import org.bonn.ooka.buchungssystem.ss2022.entities.Hotel;

public interface AdvancedHotelSuche extends BaseHotelSuche {
    Hotel[] getHotelByQueryType(int queryType, String query);
}
