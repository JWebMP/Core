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

package com.jwebmp.core.htmlbuilder.javascript.jquery;

import com.jwebmp.core.Feature;
import com.jwebmp.core.base.ComponentFeatureBase;
import com.jwebmp.core.base.interfaces.IComponentFeatureBase;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

import java.util.ArrayList;
import java.util.List;

/**
 * This class implements an ordered hierarchy of JQueries. This is useful is
 * doing calls asynchronously. Especially for components with dependencies.
 *
 * @author MMagon
 */
public class JQueryExecuteSynchronouslyFeature
        extends Feature<JQueryExecuteSynchronouslyFeature, JavaScriptPart<?>, JQueryExecuteSynchronouslyFeature> {

    private final List<IComponentFeatureBase<?, ?>> orderedWhenList = new ArrayList<>();
    private final List<IComponentFeatureBase<?, ?>> orderedThenList = new ArrayList<>();

    public JQueryExecuteSynchronouslyFeature() {
        super("JQueryWhenThen");
    }

    public boolean addFeatureToWhen(IComponentFeatureBase<?, ?> newWhen) {
        orderedWhenList.add(newWhen);
        return true;
    }

    public boolean addFeatureToThen(IComponentFeatureBase<?, ?> newWhen) {
        orderedThenList.add(newWhen);
        return true;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public void assignFunctionsToComponent() {
        StringBuilder query = new StringBuilder("$.when(");
        for (IComponentFeatureBase<?, ?> feature : orderedWhenList) {
            query.append(feature.renderJavascript());
        }
        query.append(").then(");
        for (IComponentFeatureBase<?, ?> feature : orderedThenList) {
            query.append(feature.renderJavascript());
        }
        query.append(");");
        addQuery(query);
    }
}
