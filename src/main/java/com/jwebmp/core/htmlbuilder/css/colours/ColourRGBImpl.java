package com.jwebmp.core.htmlbuilder.css.colours;

import jakarta.validation.constraints.Max;
import java.lang.annotation.Annotation;

public class ColourRGBImpl implements ColourRGB {
    @Max(value = 255, message = "Max 255 for red value in colour")
    private int red;

    @Max(value = 255, message = "Max 255 for green value in colour")
    private int green;

    @Max(value = 255, message = "Max 255 for blue value in colour")
    private int blue;

    @Override
    public int Red() {
        return red;
    }

    @Override
    public int Green() {
        return green;
    }

    @Override
    public int Blue() {
        return blue;
    }

    /**
     * Assigns the red component without normalizing it.
     *
     * @param red the color component, normally from 0 through 255
     * @return this RGB color
     */
    public ColourRGBImpl setRed(int red) {
        this.red = red;
        return this;
    }

    /**
     * Assigns the green component without normalizing it.
     *
     * @param green the color component, normally from 0 through 255
     * @return this RGB color
     */
    public ColourRGBImpl setGreen(int green) {
        this.green = green;
        return this;
    }

    /**
     * Assigns the blue component without normalizing it.
     *
     * @param blue the color component, normally from 0 through 255
     * @return this RGB color
     */
    public ColourRGBImpl setBlue(int blue) {
        this.blue = blue;
        return this;
    }

    @Override
    public String toString() {
        return "rgb(" + red + "," + green + "," + blue + ")";
    }

    @Override
    public Class<? extends Annotation> annotationType() {
        return ColourRGB.class;
    }
}
