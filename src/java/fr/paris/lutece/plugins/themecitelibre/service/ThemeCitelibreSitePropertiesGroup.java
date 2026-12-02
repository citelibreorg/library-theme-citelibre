/*
 * Copyright (c) 2023, CiteLibre
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 *
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package fr.paris.lutece.plugins.themecitelibre.service;

import fr.paris.lutece.portal.service.site.properties.ILocalizedSitePropertiesGroup;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * Site properties group of the CiteLibre theme, shown in the back office site properties.
 * Discovered by the core through CDI (replaces the v7 Spring bean themecitelibre.sitePropertiesGroup).
 */
@ApplicationScoped
public class ThemeCitelibreSitePropertiesGroup implements ILocalizedSitePropertiesGroup
{
    private static final String KEY_NAME = "themecitelibre.site_properties.name";
    private static final String KEY_DESCRIPTION = "themecitelibre.site_properties.description";
    private static final String PREFIX = "themecitelibre.site_property.";

    /**
     * {@inheritDoc }
     */
    @Override
    public String getNameKey( )
    {
        return KEY_NAME;
    }

    /**
     * {@inheritDoc }
     */
    @Override
    public String getDescriptionKey( )
    {
        return KEY_DESCRIPTION;
    }

    /**
     * {@inheritDoc }
     */
    @Override
    public String getDatastoreKeysPrefix( )
    {
        return PREFIX;
    }
}
