/*
 *  Copyright © - 2014 Anahata Technologies.
 */
package com.anahata.util.redundant;

import com.anahata.util.progress.ProgressListener;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Slf4j
public class SequentialTask<T> extends RedundantTask<T> implements ProgressListener {

    public SequentialTask(ExecutorService executorService) {
        super(executorService);
    }

    public SequentialTask(ExecutorService executorService, ProgressListener pl) {
        super(executorService, pl);
    }

    @Override
    protected void execute() {
        log.debug("Sequential task. execute:");
        Runnable r = new Runnable() {
            @Override
            public void run() {
                for (final Callable<T> callable : getCallables()) {
                    try {
                        log.debug("Executing: {}" + callable);
                        T result = callable.call();
                        suceeded(result);
                        return;
                    } catch (Exception e) {
                        //register the error
                        registerError(e);
                    }
                }
                //tried all, nothing suceeded call fail
                fail();
            }
        };
        submit(r);
    }

}
