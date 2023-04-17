package org.bonn.ooka.buchungssystem.ss2022;

import org.bonn.ooka.buchungssystem.ss2022.ports.provided.AdvancedHotelSuchenImpl;
import org.bonn.ooka.buchungssystem.ss2022.ports.provided.HotelSuchenImpl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProvidedInterfaceFacade {
    private final Map<String, Object> providedInterfaces;

    public ProvidedInterfaceFacade(){
        providedInterfaces = new HashMap<>();
        providedInterfaces.put("searchByName", HotelSuchenImpl.getInstance());
        providedInterfaces.put("advancedSearch", AdvancedHotelSuchenImpl.getInstance());
    }

    public List<String> getProvidedInterfaces(){
        return new ArrayList<>(providedInterfaces.keySet());
    }

    public Object getProvidedInterfaceByName(String name){
        return providedInterfaces.get(name);
    }
}
