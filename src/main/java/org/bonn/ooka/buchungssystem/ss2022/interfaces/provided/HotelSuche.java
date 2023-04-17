package org.bonn.ooka.buchungssystem.ss2022.interfaces.provided;

import org.bonn.ooka.buchungssystem.ss2022.entities.Hotel;

public interface HotelSuche extends BaseHotelSuche{
    Hotel[] getHotelByName(String name);
}
