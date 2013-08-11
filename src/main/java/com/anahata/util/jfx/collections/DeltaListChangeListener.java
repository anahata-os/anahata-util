package com.anahata.util.jfx.collections;

import java.util.ArrayList;
import java.util.List;
import javafx.collections.ListChangeListener;
import org.apache.commons.collections.CollectionUtils;

/**
 * A ListChangeListener that provides a total list of additions or removals, but will not provide anything if the
 * addition / removal is the same.
 *
 * @param <T> The type of list elements.
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public abstract class DeltaListChangeListener<T> implements ListChangeListener<T> {
    @Override
    public final void onChanged(Change<? extends T> change) {
        List<T> added = new ArrayList<>();
        List<T> removed = new ArrayList<>();

        while (change.next()) {
            added.addAll(change.getAddedSubList());
            removed.addAll(change.getRemoved());
        }

        if (!CollectionUtils.isEqualCollection(added, removed)) {
            onChanged(added, removed);
        }
    }

    /**
     * Invoked when changes to a list occur, and the added and removed collections are not equal.
     *
     * @param added   The added collection.
     * @param removed The removed collection.
     */
    protected abstract void onChanged(List<T> added, List<T> removed);
}
