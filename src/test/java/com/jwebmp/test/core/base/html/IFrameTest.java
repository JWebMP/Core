package com.jwebmp.test.core.base.html;

import com.jwebmp.core.base.html.IFrame;
import com.jwebmp.test.BaseTestClass;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author MMagon
 */
public class IFrameTest extends BaseTestClass {
    @Test
    void noArgFrameRendersAnIframe() {
        IFrame<?> frame = new IFrame<>();
        frame.setURL("/embedded");
        String html = frame.toString(true);
        Assertions.assertTrue(html.startsWith("<iframe "), html);
        Assertions.assertTrue(html.contains("src=\"/embedded\""), html);
        Assertions.assertTrue(html.endsWith("</iframe>"), html);
    }


    @Test
    public void testIFrame() {
        IFrame frame = new IFrame("url", "name", 200, 200);
        frame.setID("id");
        System.out.println(frame);
        System.out.println(frame.toString(true));
        Assertions.assertEquals(
                "<iframe height=\"200\" id=\"id\" name=\"name\" src=\"url\" width=\"200\"></iframe>",
                frame.toString(true));
    }
}
