package org.bonn.ooka.buchungssystem.ss2022.interfaces.required;

import org.bonn.ooka.buchungssystem.ss2022.entities.Hotel;

public interface Caching {
    /**
     *
     * @param key
     * @param value
     */
    void cacheResult(String key, Hotel[] value);

    /**
     *
     * @param key
     * @return hotels
     */
    Hotel[] getCachedValues(String key);

    /**
     *
     * @return isCacheSizeLimitReached
     */
    boolean hasReachedCacheSizeLimit();

    /**
     *
     */
    void clearCache();
}
