package com.anahata.util.jsf.ice;

import com.anahata.util.collections.MapUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author Pablo Rodriguez Pina (pablo at anahata-it.com)
 */
@Slf4j
public class RowSelMap<T> implements Map<T, Boolean> {
    private Map<T, Boolean> delegate = new HashMap<T, Boolean>();

    boolean singleSelection = true;

    public RowSelMap(boolean singleSelection) {
        this.singleSelection = singleSelection;
    }

    public T getSingleSelection() {
        return MapUtils.getKeyForValue(delegate, true);
    }

    public void setSingleSelection(T t) {
        delegate.clear();
        delegate.put(t, true);
    }

    public List<T> getSelected() {
        return MapUtils.getKeysForValue(delegate, true);
    }

    //------------------------
    //Delegate methods
    //------------------------
    @Override
    public Boolean put(T key, Boolean value) {
        log.debug("RowSelMap: key={} value={}", key, value);
        return delegate.put(key, value);
    }

    @Override
    public Collection<Boolean> values() {
        return delegate.values();
    }

    @Override
    public int size() {
        return delegate.size();
    }

    @Override
    public Boolean remove(Object key) {
        return delegate.remove(key);
    }

    @Override
    public void putAll(Map<? extends T, ? extends Boolean> m) {
        delegate.putAll(m);
    }

    @Override
    public Set<T> keySet() {
        return delegate.keySet();
    }

    @Override
    public boolean isEmpty() {
        return delegate.isEmpty();
    }

    @Override
    public int hashCode() {
        return delegate.hashCode();
    }

    @Override
    public Boolean get(Object key) {
        return delegate.get(key);
    }

    @Override
    public boolean equals(Object o) {
        return delegate.equals(o);
    }

    @Override
    public Set<Entry<T, Boolean>> entrySet() {
        return delegate.entrySet();
    }

    @Override
    public boolean containsValue(Object value) {
        return delegate.containsValue(value);
    }

    @Override
    public boolean containsKey(Object key) {
        return delegate.containsKey(key);
    }

    @Override
    public void clear() {
        delegate.clear();
    }
}
