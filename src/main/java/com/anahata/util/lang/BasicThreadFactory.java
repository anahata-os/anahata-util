/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.lang;

import java.util.concurrent.ThreadFactory;
import lombok.Getter;

/**
 * Thread factory implementation that allows naming of threads by a given name plus a counter, optionally specifying
 * whether threads should be daemons or not.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public final class BasicThreadFactory implements ThreadFactory {
    /**
     * The name prefix of the threads.
     */
    @Getter
    private final String name;

    /**
     * Whether created threads are daemons.
     */
    @Getter
    private final boolean daemon;

    /**
     * Whether created threads are daemons.
     */
    @Getter
    private final int priority;

    /**
     * The number of Threads created.
     */
    @Getter
    private volatile int count = 0;

    /**
     *
     * @param name the threads name.
     */
    /**
     * Named threads and daemon / not daemon threads
     *
     * @param name
     * @param daemon
     */
    public BasicThreadFactory(String name, boolean daemon, int priority) {
        this.name = name;
        this.daemon = daemon;
        this.priority = priority;
    }

    /**
     * Named daemon threads.
     *
     * @param name the threads name.
     */
    public BasicThreadFactory(String name) {
        this(name, true, Thread.NORM_PRIORITY);
    }

    @Override
    public Thread newThread(Runnable r) {
        Thread t = new Thread(r);
        t.setName(name + "-" + count++);
        t.setDaemon(daemon);
        return t;
    }

}
