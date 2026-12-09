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
package com.jwebmp.test.base.html;

import com.jwebmp.core.base.html.Comment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author MMagon
 */
public class CommentTest {
    public CommentTest() {}

    @Test
    public void testtoString() {
        Comment comment = new Comment("This is the comment");
        String expected = "<!-- This is the comment -->";
        comment.setTiny(false);
        String result = comment.toString(true);
        assertEquals(expected, result);
        System.out.println(comment.toString(true));
    }

    @Test
    public void testTinytoString() {
        Comment comment = new Comment("This is the comment");
        comment = new Comment("This is not supposed to render");
        String expected = "";
        comment.setTiny(true);
        String result = comment.toString(true);
        System.out.println(comment.toString(true));
        assertEquals(expected, result);
    }
}
