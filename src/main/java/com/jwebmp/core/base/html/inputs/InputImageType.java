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
package com.jwebmp.core.base.html.inputs;

import com.jwebmp.core.base.html.Input;
import com.jwebmp.core.base.html.attributes.InputImageTypeAttributes;
import com.jwebmp.core.base.html.attributes.InputTypes;

/**
 * Renders an HTML {@code input type=image}. Submits a form through an image. Use src for the image and alt
 * for the accessible label.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/input.html#image-button-state-(type=image)">HTML Living Standard</a>
 * @author GedMarc
 */
public class InputImageType<J extends InputImageType<J>> extends Input<InputImageTypeAttributes, J> {

    /**
     * Constructs a new button with the given text
     */
    public InputImageType() {
        super(InputTypes.Image);
    }
}
