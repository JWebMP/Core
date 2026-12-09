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
package com.jwebmp.core.htmlbuilder.css.borders;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;

/**
 * A default border
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class BorderImpl extends CSSImplementationAdapter<Border, BorderImpl>
        implements CSSImplementationClass<Border, BorderImpl> {

    @CSSDetail(cssName = "border-bottom-color", cssVersion = CSSVersions.CSS21)
    private BorderLeftCSSImpl border;

    @Override
    public String toString() {
        if (border != null) {
            return border.toString();
        } else {
            return "";
        }
    }

    /**
     * @return the configured side configuration used by the border shorthand, or {@code null} when unset
     */
    public BorderLeftCSSImpl getBorder() {
        return border;
    }

    /**
     * @param Border the side configuration used by the border shorthand to store, or {@code null} to clear it
     */
    public void setBorder(BorderLeftCSSImpl Border) {
        border = Border;
    }
}
