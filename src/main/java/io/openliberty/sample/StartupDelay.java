/*******************************************************************************
 * Copyright (c) 2023 IBM Corporation and others.
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *     IBM Corporation - Initial implementation
 *******************************************************************************/

package io.openliberty.sample;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;

/**
 * Class that delays application startup by 180 seconds
 */
@ApplicationScoped
public class StartupDelay {
    
    /**
     * This method is called when the application context is initialized
     * It introduces a delay of 180 seconds
     */
    public void init(@Observes @Initialized(ApplicationScoped.class) Object init) {
        try {
            System.out.println("Delaying application startup by 180 seconds...");
            Thread.sleep(500000); // 180 seconds = 3 minutes
            System.out.println("Delay complete, continuing with startup...");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Startup delay was interrupted: " + e.getMessage());
        }
    }
}

