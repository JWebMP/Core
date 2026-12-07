package com.jwebmp.core.base;

import com.google.common.base.Strings;
import com.guicedee.client.scopes.CallScope;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.interfaces.IContentSecurityPolicy;

import java.util.Set;
import java.util.TreeSet;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.STRING_SPACE;
import static com.jwebmp.core.base.html.attributes.MetaAttributes.Http_Equiv;
import static com.jwebmp.core.base.servlets.enumarations.ComponentTypes.Metadata;

/**
 * Renders supported Content Security Policy directives in an HTML meta element.
 * Populate its directive sets before the component is first configured.
 *
 * @see <a href="https://www.w3.org/TR/CSP3/#delivery-html-meta-element">CSP meta delivery</a>
 */
@CallScope
public class ContentSecurityPolicy extends DivSimple<ContentSecurityPolicy>
        implements IContentSecurityPolicy<ContentSecurityPolicy>,
                com.jwebmp.core.base.html.interfaces.children.HeadChildren {

    private static final String httpEquivName = "Content-Security-Policy";

    public static final String self = "'self'";
    public static final String dataRegister = "data:";

    public static final String unsafeEval = "unsafe-eval";
    public static final String unsafeInline = "'unsafe-inline'";

    private final Set<String> defaultSrc = new TreeSet<>();
    private final Set<String> scriptSrc = new TreeSet<>();
    private final Set<String> styleSrc = new TreeSet<>();
    private final Set<String> imgSrc = new TreeSet<>();
    private final Set<String> connectSrc = new TreeSet<>();
    private final Set<String> fontSrc = new TreeSet<>();
    private final Set<String> objectSrc = new TreeSet<>();
    private final Set<String> mediaSrc = new TreeSet<>();
    private final Set<String> frameSrc = new TreeSet<>();
    private final Set<String> sandbox = new TreeSet<>();
    private final Set<String> reportUi = new TreeSet<>();
    private final Set<String> childSrc = new TreeSet<>();
    private final Set<String> formAction = new TreeSet<>();
    private final Set<String> frameAncestors = new TreeSet<>();
    private final Set<String> pluginTypes = new TreeSet<>();

    public ContentSecurityPolicy() {
        setTag(Metadata);
        addAttribute(Http_Equiv.toString(), httpEquivName);
    }

    @Override
    protected void preConfigure() {
        if (!isConfigured()) {
            StringBuilder output = new StringBuilder();
            if (!defaultSrc.isEmpty()) {
                output.append("default-src ").append(setToList(defaultSrc)).append("; ");
            }
            if (!scriptSrc.isEmpty()) {
                output.append("script-src ").append(setToList(scriptSrc)).append(" ; ");
            }
            if (!styleSrc.isEmpty()) {
                output.append("style-src ").append(setToList(styleSrc)).append(" ; ");
            }
            if (!imgSrc.isEmpty()) {
                output.append("img-src ").append(setToList(imgSrc)).append(" ; ");
            }
            if (!connectSrc.isEmpty()) {
                output.append("connect-src ").append(setToList(connectSrc)).append(" ; ");
            }
            if (!fontSrc.isEmpty()) {
                output.append("font-src ").append(setToList(fontSrc)).append(" ; ");
            }
            if (!objectSrc.isEmpty()) {
                output.append("object-src ").append(setToList(objectSrc)).append(" ; ");
            }
            if (!mediaSrc.isEmpty()) {
                output.append("media-src ").append(setToList(mediaSrc)).append(" ; ");
            }
            if (!frameSrc.isEmpty()) {
                output.append("frame-src ").append(setToList(frameSrc)).append(" ; ");
            }
            if (!childSrc.isEmpty()) {
                output.append("child-src ").append(setToList(childSrc)).append(" ; ");
            }
            if (!Strings.isNullOrEmpty(output.toString())) {
                addAttribute("content", output.toString());
            }
            super.preConfigure();
        }
    }

    /**
     * Serializes a nonempty set of content security policy tokens in iteration order, separated by spaces.
     *
     * @param set the policy tokens to concatenate
     * @return a new buffer containing the joined tokens
     * @throws StringIndexOutOfBoundsException if the set is empty
     * @throws NullPointerException if the set is null
     */
    public StringBuilder setToList(Set<String> set) {
        StringBuilder output = new StringBuilder();
        set.forEach(s -> output.append(s).append(STRING_SPACE));
        output.deleteCharAt(output.length() - 1);
        return output;
    }

    @Override
    public ContentSecurityPolicy registerSelf() {
        defaultSrc.add(self);
        scriptSrc.add(self);
        scriptSrc.add(unsafeInline);
        styleSrc.add(self);
        styleSrc.add(unsafeInline);
        imgSrc.add(self);
        imgSrc.add(dataRegister);
        connectSrc.add(self);
        fontSrc.add(self);
        objectSrc.add(self);
        mediaSrc.add(self);
        frameSrc.add(self);
        childSrc.add(self);
        return this;
    }

    public IContentSecurityPolicy<?> asMe() {
        return this;
    }

    /**
     * @return the live, initially empty set of {@code default-src} entries for fallback sources for fetch
     *     directives
     */
    @Override
    public Set<String> getDefaultSrc() {
        return defaultSrc;
    }

    /**
     * @return the live, initially empty set of {@code script-src} entries for permitted script sources
     */
    @Override
    public Set<String> getScriptSrc() {
        return scriptSrc;
    }

    /**
     * @return the live, initially empty set of {@code style-src} entries for permitted stylesheet sources
     */
    @Override
    public Set<String> getStyleSrc() {
        return styleSrc;
    }

    /**
     * @return the live, initially empty set of {@code img-src} entries for permitted image sources
     */
    @Override
    public Set<String> getImgSrc() {
        return imgSrc;
    }

    /**
     * @return the live, initially empty set of {@code connect-src} entries for permitted connection endpoints
     */
    @Override
    public Set<String> getConnectSrc() {
        return connectSrc;
    }

    /**
     * @return the live, initially empty set of {@code font-src} entries for permitted font sources
     */
    @Override
    public Set<String> getFontSrc() {
        return fontSrc;
    }

    /**
     * @return the live, initially empty set of {@code object-src} entries for permitted embedded object sources
     */
    @Override
    public Set<String> getObjectSrc() {
        return objectSrc;
    }

    /**
     * @return the live, initially empty set of {@code media-src} entries for permitted audio and video sources
     */
    @Override
    public Set<String> getMediaSrc() {
        return mediaSrc;
    }

    /**
     * @return the live, initially empty set of {@code frame-src} entries for permitted sources of nested browsing
     *     contexts
     */
    @Override
    public Set<String> getFrameSrc() {
        return frameSrc;
    }

    /**
     * Stores {@code sandbox} entries for sandbox exceptions. The Core meta element leaves these entries out of its
     *     output.
     *
     * @return the live, initially empty set of {@code sandbox} entries
     */
    @Override
    public Set<String> getSandbox() {
        return sandbox;
    }

    /**
     * Stores legacy violation-reporting destinations. The Core meta element leaves them out of its output.
     *
     * @return the live, initially empty set of reporting destinations
     */
    @Override
    public Set<String> getReportUi() {
        return reportUi;
    }

    /**
     * @return the live, initially empty set of {@code child-src} entries for permitted child browsing context and
     *     worker sources
     */
    @Override
    public Set<String> getChildSrc() {
        return childSrc;
    }

    /**
     * Stores {@code form-action} entries for permitted form submission destinations. The Core meta element leaves
     *     these entries out of its output.
     *
     * @return the live, initially empty set of {@code form-action} entries
     */
    @Override
    public Set<String> getFormAction() {
        return formAction;
    }

    /**
     * Stores {@code frame-ancestors} entries for permitted embedding ancestors. The Core meta element leaves these
     *     entries out of its output.
     *
     * @return the live, initially empty set of {@code frame-ancestors} entries
     */
    @Override
    public Set<String> getFrameAncestors() {
        return frameAncestors;
    }

    /**
     * Stores legacy plugin media types. The Core meta element leaves them out of its output.
     *
     * @return the live, initially empty set of plugin media types
     */
    public Set<String> getPluginTypes() {
        return pluginTypes;
    }
}
