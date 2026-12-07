/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.jwebmp.core;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jwebmp.core.base.client.InternetExplorerCompatibilityMode;
import com.jwebmp.core.base.html.Base;
import com.jwebmp.core.base.html.CSSLink;
import com.jwebmp.core.base.html.Meta;
import com.jwebmp.core.base.html.Title;
import com.jwebmp.core.base.html.attributes.CSSLinkAttributes;
import com.jwebmp.core.base.html.attributes.MetaAttributes;
import com.jwebmp.core.enumerations.AppleMobileStatusBarStyles;
import com.jwebmp.core.enumerations.CacheControl;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * A separated list of page fields Can be used as options
 *
 * @author GedMarc
 * @since Nov 21, 2016
 */
public class PageOptions<J extends PageOptions<J>> extends JavaScriptPart<J> {
    /**
     * The back reference to the page
     */
    @JsonIgnore
    private final Page<?> page;
    /**
     * Page Author
     */
    private Meta author;
    /**
     * Page Author
     */
    private Meta keywordsMeta;
    /**
     * Page Author
     */
    private Meta applicationNameMeta;
    /**
     * Page Author
     */
    private Meta descriptionMeta;
    /**
     * Page Author
     */
    private Meta generatorMeta;
    /**
     * Page HTTP Meta
     */
    private Meta httpEquivMeta;
    /**
     * Page Author
     */
    private Meta cacheControl;
    /**
     * The link for the Site icon
     */
    private CSSLink favIconLink;
    /**
     * The title of this page
     */
    private Title title;
    /**
     * The base of this page
     */
    private Base base;

    /**
     * Whether or not to dynamic render the requirements
     */
    private boolean dynamicRender = true;

    /**
     * If the scripts should be rendered in the head section (like for cordova rendering)
     */
    private boolean scriptsInHead;

    /**
     * Constructor for page fields
     *
     * @param page
     */
    protected PageOptions(Page<?> page) {
        this.page = page;
    }

    /**
     * @return the page's {@code description} metadata element, or {@code null} when unset
     */
    public final Meta getDescription() {
        return descriptionMeta;
    }

    /**
     * Creates the {@code description} metadata element or updates its content.
     *
     * @param description the description to render in the metadata content attribute
     * @return this page options object
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setDescription(String description) {
        if (descriptionMeta == null) {
            descriptionMeta = new Meta(Meta.MetadataFields.Description, description);
        } else {
            descriptionMeta.addAttribute(MetaAttributes.Content, description);
        }
        return (J) this;
    }

    /**
     * @return the page's {@code application-name} metadata element, or {@code null} when unset
     */
    public final Meta getApplicationName() {
        return applicationNameMeta;
    }

    /**
     * Creates the {@code application-name} metadata element or updates its content.
     *
     * @param applicationName the application name to render in the metadata content attribute
     * @return this page options object
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setApplicationNameMeta(String applicationName) {
        if (applicationNameMeta == null) {
            applicationNameMeta = new Meta(Meta.MetadataFields.Application_Name, applicationName);
        } else {
            applicationNameMeta.addAttribute(MetaAttributes.Content, applicationName);
        }
        return (J) this;
    }

    /**
     * @return the page's {@code generator} metadata element, or {@code null} when unset
     */
    public final Meta getGenerator() {
        return generatorMeta;
    }

    /**
     * Creates the {@code generator} metadata element or updates its content.
     *
     * @param Generator the generator identification to render in the metadata content attribute
     * @return this page options object
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setGenerator(String Generator) {
        if (generatorMeta == null) {
            generatorMeta = new Meta(Meta.MetadataFields.Generator, Generator);
        } else {
            generatorMeta.addAttribute(MetaAttributes.Content, Generator);
        }
        return (J) this;
    }

    /**
     * @return the page's {@code keywords} metadata element, or {@code null} when unset
     */
    public final Meta getKeywords() {
        return keywordsMeta;
    }

    /**
     * Creates the {@code keywords} metadata element or updates its content.
     *
     * @param Keywords the comma-separated keywords to render in the metadata content attribute
     * @return this page options object
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setKeywords(String Keywords) {
        if (keywordsMeta == null) {
            keywordsMeta = new Meta(Meta.MetadataFields.Keywords, Keywords);
        } else {
            keywordsMeta.addAttribute(MetaAttributes.Content, Keywords);
        }
        return (J) this;
    }

    /**
     * Removes Title from the Header
     *
     * @return Remove
     */
    public final boolean removeTitle() {
        return page.getHead().getChildren().remove(getTitle());
    }

    /**
     * @return the configured document title element, or {@code null} when unset
     */
    public final Title getTitle() {
        return title;
    }

    /**
     * Replaces the configured title with a new title element attached to this page.
     *
     * @param Title the title text to render
     * @return this page options object
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setTitle(String Title) {
        title = new Title(Title);
        title.setPage(page);
        return (J) this;
    }

    /**
     * Assigns the supplied title element to this page.
     *
     * @param Title the title element, or {@code null} to clear the configured title
     * @return this page options object
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setTitle(Title Title) {
        title = Title;
        if (title != null) {
            title.setPage(page);
        }
        return (J) this;
    }

    /**
     * @return the legacy browser compatibility metadata element, or {@code null} when unset
     */
    public final Meta getCompatibilityMode() {
        return httpEquivMeta;
    }

    /**
     * Creates or updates the legacy Internet Explorer compatibility metadata.
     *
     * @param httpEquiv the compatibility mode, or {@code null} to clear the configured item
     * @return this page options object
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setCompatibilityMode(InternetExplorerCompatibilityMode httpEquiv) {
        if (httpEquivMeta != null && httpEquiv != null) {
            httpEquivMeta.addAttribute(MetaAttributes.Content, httpEquiv.getValue());
        } else if (httpEquiv != null) {
            httpEquivMeta = new Meta(Meta.MetadataFields.XUACompatible, httpEquiv.getValue());
        } else {
            httpEquivMeta = null;
        }
        return (J) this;
    }

    /**
     * @param dummyInt unused overload selector
     * @return the content of the configured legacy compatibility metadata
     * @throws NullPointerException if no compatibility metadata is configured
     */
    @SuppressWarnings("unused")
    public final String getCompatibilityMode(int dummyInt) {
        return httpEquivMeta.getAttribute(MetaAttributes.Content);
    }

    /**
     * Replaces the favicon link and attempts to determine its media type from the supplied path.
     *
     * @param favIconURL the path or URL to render as the favicon link destination
     * @return this page options object
     * @throws NullPointerException if the path is null
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setFavIcon(String favIconURL) {
        favIconLink = new CSSLink();
        favIconLink.addAttribute(CSSLinkAttributes.Rel, "icon");
        String mimeType = "image/png";
        try {
            mimeType = Files.probeContentType(new File(favIconURL).toPath());
        } catch (IOException | InvalidPathException ex) {
            Logger.getLogger(Page.class.getName()).log(Level.FINER, "Unable to determine fav icon type from {0}", ex);
        }
        favIconLink.addAttribute(CSSLinkAttributes.Type, mimeType);
        favIconLink.addAttribute(CSSLinkAttributes.HRef, favIconURL);
        return (J) this;
    }

    /**
     * @return the configured author metadata element, or {@code null} when unset
     */
    public Meta getAuthor() {
        return author;
    }

    /**
     * @param author the author text to render in a new author metadata element
     * @return this page options object
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setAuthor(String author) {
        this.author = new Meta(Meta.MetadataFields.Author, author);
        return (J) this;
    }

    /**
     * @return the link configured by {@link #setFavIcon(String)}, or {@code null} when unset
     */
    public CSSLink getFavIconLink() {
        return favIconLink;
    }

    /**
     * @return the legacy browser compatibility metadata element, or {@code null} when unset
     */
    public Meta getHttpEquivMeta() {
        return httpEquivMeta;
    }

    /**
     * Reports the stored cache-control reference. {@link #setCacheControl(CacheControl)} adds metadata directly to
     *     the head.
     *
     * @return the stored cache-control metadata reference, initially {@code null}
     */
    public Meta getCacheControl() {
        return cacheControl;
    }

    /**
     * Adds legacy cache-control metadata directly to the document head. The no-cache setting also adds pragma
     *     metadata. Configure HTTP caching through the response headers.
     *
     * @param enable the legacy cache directive
     * @return this page options object
     * @throws NullPointerException if the directive is null
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setCacheControl(CacheControl enable) {
        Meta appleMeta = new Meta();
        appleMeta.addAttribute("name", "CACHE-CONTROL");
        appleMeta.addAttribute("content", enable.toString());
        page.getHead().add(appleMeta);
        if (enable.equals(CacheControl.NO_CACHE)) {
            Meta pragme = new Meta();
            pragme.addAttribute("name", "PRAGMA");
            pragme.addAttribute("content", "NO-CACHE");
            page.getHead().add(pragme);

            Meta cacheControl = new Meta();
            cacheControl.addAttribute("name", "CACHE-CONTROL");
            cacheControl.addAttribute("content", "NO-CACHE");
            page.getHead().add(cacheControl);
        }
        return (J) this;
    }

    /**
     * Removes Base from the Header
     *
     * @return Remove
     */
    public final boolean removeBase() {
        return page.getHead().getChildren().remove(getBase());
    }

    /**
     * @return the configured base element, or {@code null} when unset
     */
    public final Base getBase() {
        return base;
    }

    /**
     * Assigns the base element to the page so its URL and target can be rendered in the head.
     *
     * @param base the base element, or {@code null} to clear the configured element
     * @return this page options object
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setBase(Base base) {
        this.base = base;
        if (base != null) {
            base.setPage(page);
        }
        return (J) this;
    }

    /**
     * @return whether required assets are collected during page rendering, true by default
     */
    public boolean isDynamicRender() {
        return dynamicRender;
    }

    /**
     * @param dynamicRender whether to collect required assets during rendering
     */
    public void setDynamicRender(boolean dynamicRender) {
        this.dynamicRender = dynamicRender;
    }

    /**
     * @return whether generated script links are placed in the head, false by default
     */
    public boolean isScriptsInHead() {
        return scriptsInHead;
    }

    /**
     * @param scriptsInHead whether to place generated script links in the head
     */
    public void setScriptsInHead(boolean scriptsInHead) {
        this.scriptsInHead = scriptsInHead;
    }

    /**
     * Adds a canonical link to the document head.
     *
     * @param url the canonical URL to render
     * @return this page options object
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setCanonicalLink(String url) {
        page.getHead().add(new CSSLink("canonical", null, url));
        return (J) this;
    }

    /**
     * Sets this icon (not-favicon) to the given url with the size
     *
     * @param iconUrl
     * 		The image url
     * @param sizes
     * 		The size (e.g. 192x192)
     *
     * @return This
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setIcon(String iconUrl, String sizes) {
        page.getHead().add(new CSSLink<>(null, "icon", iconUrl).addAttribute("sizes", sizes));
        return (J) this;
    }

    /**
     * Sets this icon (not-favicon) to the given url with the size
     *
     * @param iconUrl
     * 		The image url
     * @param sizes
     * 		The size (e.g. 192x192)
     *
     * @return This
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setAppleTouchIconPrecomposed(String iconUrl, String sizes) {
        page.getHead().add(new CSSLink<>(null, "apple-touch-icon-precomposed", iconUrl).addAttribute("sizes", sizes));
        return (J) this;
    }

    /**
     * Sets this icon (not-favicon) to the given url with the size
     *
     * @param iconUrl
     * 		The image url
     * @param sizes
     * 		The size (e.g. 192x192)
     *
     * @return This
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setMSApplicationTileImage(String iconUrl, String sizes) {
        page.getHead().add(new CSSLink<>(null, "msapplication-TileImage", iconUrl).addAttribute("sizes", sizes));
        return (J) this;
    }

    /**
     * Adds the Apple mobile web application metadata to the head.
     *
     * @param capable whether to emit the metadata value yes or no
     * @return this page options object
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setAppleMobileAppCapable(boolean capable) {
        Meta appleMeta = new Meta();
        appleMeta.addAttribute("name", "apple-mobile-web-app-capable");
        appleMeta.addAttribute("content", capable ? "yes" : "no");
        page.getHead().add(appleMeta);
        return (J) this;
    }

    /**
     * Adds Apple mobile status-bar metadata to the head.
     *
     * @param style the status bar style value
     * @return this page options object
     * @throws NullPointerException if the style is null
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setAppleMobileStatusBarStyle(AppleMobileStatusBarStyles style) {
        Meta appleMeta = new Meta();
        appleMeta.addAttribute("name", "apple-mobile-web-app-status-bar-style");
        appleMeta.addAttribute("content", style.toString());
        page.getHead().add(appleMeta);
        return (J) this;
    }
}
