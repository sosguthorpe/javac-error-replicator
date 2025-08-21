package com.example;

import java.util.Optional;

import io.micronaut.context.BeanContext;
import io.micronaut.context.annotation.Replaces;
import io.micronaut.core.convert.ConversionService;
import io.micronaut.scheduling.TaskExceptionHandler;
import io.micronaut.scheduling.processor.ScheduledMethodProcessor;
import jakarta.inject.Singleton;

/**
 * This class existing is enough to break compilation with javac
 * 
 * It breaks because the ScheduledMethodProcessor has a method {@link ScheduledMethodProcessor#scheduleTasks}
 * that is annotated as an `@EventListener` and package private. During processing of this class the method is attemped to be processed but
 * cannot be accessed as this class is not in the same package as {@link ScheduledMethodProcessor}
 * 
 * The real problem is the error message we receive does not indicate this class or ScheduledMethodProcessor and does not give the method name.
 */
@Singleton
@Replaces(bean = ScheduledMethodProcessor.class)
public class ExtScheduledMethodProcessor extends ScheduledMethodProcessor {

	public ExtScheduledMethodProcessor(BeanContext beanContext, Optional<ConversionService> conversionService,
			TaskExceptionHandler<?, ?> taskExceptionHandler) {
		super(beanContext, conversionService, taskExceptionHandler);
		
	}
}