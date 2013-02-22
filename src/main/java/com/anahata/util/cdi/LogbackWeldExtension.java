package com.anahata.util.cdi;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.Appender;
import com.anahata.util.logging.logback.ErrorEventAppender;
import java.util.Iterator;
import java.util.List;
import javax.enterprise.context.spi.CreationalContext;
import javax.enterprise.event.Observes;
import javax.enterprise.inject.spi.*;
import org.slf4j.impl.StaticLoggerBinder;

/**
 * This extension performs an injection onto the Logback ErrorEventAppender appender class, so CDI can be used with it.
 * This is required as Logback instantiates the class outside of CDI's control.
 * <br/>
 * This is enabled via the META-INF/services/javax.enterprise.inject.spi.Extension file containing this class.
 * 
 * @author Robert Nagajek
 */
public class LogbackWeldExtension implements Extension {
    @SuppressWarnings("unchecked")
    public void bind(@Observes AfterDeploymentValidation event, BeanManager manager) {
        LoggerContext loggerContext = (LoggerContext)StaticLoggerBinder.getSingleton().getLoggerFactory();
        List<Logger> loggers = loggerContext.getLoggerList();
        
        for (Logger logger : loggers) {
            Appender appender = findAppender(logger);
            
            if (appender != null) {
                AnnotatedType type = manager.createAnnotatedType(appender.getClass());
                InjectionTarget target = manager.createInjectionTarget(type);
                CreationalContext creationalContext = manager.createCreationalContext(null);
                target.inject(appender, creationalContext);
            }
        }
    }
    
    private Appender findAppender(Logger logger) {
        Iterator<Appender<ILoggingEvent>> i = logger.iteratorForAppenders();
        
        while (i.hasNext()) {
            Appender<ILoggingEvent> appender = i.next();
            
            if (appender instanceof ErrorEventAppender) {
                return appender;
            }
        }
        
        return null;
    }
}
