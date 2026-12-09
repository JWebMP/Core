/*
 * Copyright (C) 2017 GedMarc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.jwebmp.core.base.html;

import com.jwebmp.core.base.html.attributes.HeaderTypes;

/**
 * Renders an HTML {@code h5} heading. Use it for a heading of rank 5 in the document hierarchy.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/sections.html#the-h1,-h2,-h3,-h4,-h5,-and-h6-elements">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @since 24 Apr 2016
 */
public class H5<J extends H5<J>> extends HeaderText<J> {

    /**
     * HTML Headings<p>
     * <p>
     * Headings are defined with the h1 to h6 tags.<p>
     * <p>
     * h1 defines the most important heading. h6 defines the least important heading.<p>
     * <p>
     * Note: Browsers automatically add some empty space (a margin) before and after each heading. Headings Are Important<p>
     * <p>
     * Use HTML headings for headings only. Don't use headings to make text BIG or bold.<p>
     * <p>
     * Search engines use your headings to index the structure and content of your web pages.<p>
     * <p>
     * Since users may skim your pages by its headings, it is important to use headings to show the document structure.<p>
     * <p>
     * H1 headings should be used as main headings, followed by H2 headings, then the less important H3 headings, and so on.<p>
     * <p>
     * Browser Support
     * <p>
     * <p>
     * Internet Explorer Firefox Opera Google Chrome Safari<p>
     * <p>
     * The &lt;h1&gt; to &lt;h6&gt; tags are supported in all major browsers. Definition and Usage<p>
     * <p>
     * The &lt;h1&gt; to &lt;h6&gt; tags are used to define HTML headings.<p>
     * <p>
     * &lt;h1&gt; defines the most important heading. &lt;h6&gt; defines the least important heading. Differences Between HTML 4.01 and
     * HTML5<p>
     * <p>
     * The "align" attribute is deprecated in HTML 4.01, and is not supported in HTML5. Use CSS to align elements.<p>
     * <p>
     *
     * @author GedMarc
     * @since forever
     */
    public H5() {
        this(null);
    }

    /**
     * HTML Headings<p>
     * <p>
     * Headings are defined with the h1 to h6 tags.<p>
     * <p>
     * h1 defines the most important heading. h6 defines the least important heading.<p>
     * <p>
     * Note: Browsers automatically add some empty space (a margin) before and after each heading. Headings Are Important<p>
     * <p>
     * Use HTML headings for headings only. Don't use headings to make text BIG or bold.<p>
     * <p>
     * Search engines use your headings to index the structure and content of your web pages.<p>
     * <p>
     * Since users may skim your pages by its headings, it is important to use headings to show the document structure.<p>
     * <p>
     * H1 headings should be used as main headings, followed by H2 headings, then the less important H3 headings, and so on.<p>
     * <p>
     * Browser Support
     * <p>
     * <p>
     * Internet Explorer Firefox Opera Google Chrome Safari<p>
     * <p>
     * The &lt;h1&gt; to &lt;h6&gt; tags are supported in all major browsers. Definition and Usage<p>
     * <p>
     * The &lt;h1&gt; to &lt;h6&gt; tags are used to define HTML headings.<p>
     * <p>
     * &lt;h1&gt; defines the most important heading. &lt;h6&gt; defines the least important heading. Differences Between HTML 4.01 and
     * HTML5<p>
     * <p>
     * The "align" attribute is deprecated in HTML 4.01, and is not supported in HTML5. Use CSS to align elements.<p>
     * <p>
     *
     * @param text
     *
     * @author GedMarc
     * @since forever
     */
    public H5(String text) {
        super(HeaderTypes.H5, text);
    }
}
