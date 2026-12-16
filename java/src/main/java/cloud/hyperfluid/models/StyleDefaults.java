// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What the Yggdrasil UI ships, parsed from its <code>tokens.css</code> ([<code>
 * values::StyleDefaults::shipped</code>]).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StyleDefaults {
    @JsonProperty("colors")
    private Map<String, String> colors;

    @JsonProperty("density_pct")
    private Integer densityPct;

    @JsonProperty("font_stack")
    private String fontStack;

    @JsonProperty("radius_px")
    private Integer radiusPx;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StyleDefaults() {}

    private StyleDefaults(Builder builder) {
        this.colors = Utils.copyMap(builder.colors);
        this.densityPct = builder.densityPct;
        this.fontStack = builder.fontStack;
        this.radiusPx = builder.radiusPx;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StyleDefaults}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.colors = Utils.mutableMap(colors);
        builder.densityPct = densityPct;
        builder.fontStack = fontStack;
        builder.radiusPx = radiusPx;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code colors} property.
     *
     * @return the value, never null
     */
    public Map<String, String> colors() {
        return Utils.required(colors, "colors");
    }

    /**
     * The {@code density_pct} property.
     *
     * @return the value, never null
     */
    public Integer densityPct() {
        return Utils.required(densityPct, "density_pct");
    }

    /**
     * The {@code font_stack} property.
     *
     * @return the value, never null
     */
    public String fontStack() {
        return Utils.required(fontStack, "font_stack");
    }

    /**
     * The {@code radius_px} property.
     *
     * @return the value, never null
     */
    public Integer radiusPx() {
        return Utils.required(radiusPx, "radius_px");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        StyleDefaults that = (StyleDefaults) o;
        return Objects.equals(colors, that.colors)
                && Objects.equals(densityPct, that.densityPct)
                && Objects.equals(fontStack, that.fontStack)
                && Objects.equals(radiusPx, that.radiusPx)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(colors, densityPct, fontStack, radiusPx, additionalProperties);
    }

    @Override
    public String toString() {
        return "StyleDefaults{"
                + "colors="
                + colors
                + ", densityPct="
                + densityPct
                + ", fontStack="
                + fontStack
                + ", radiusPx="
                + radiusPx
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StyleDefaults}. */
    public static final class Builder {
        private Map<String, String> colors;
        private Integer densityPct;
        private String fontStack;
        private Integer radiusPx;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code colors} property.
         *
         * @param colors the value
         * @return this builder
         */
        public Builder colors(Map<String, String> colors) {
            this.colors = Utils.mutableMap(colors);
            return this;
        }

        /**
         * Puts an entry in {@code colors}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putColorsItem(String key, String item) {
            if (this.colors == null) {
                this.colors = new LinkedHashMap<>();
            }
            this.colors.put(key, item);
            return this;
        }

        /**
         * The {@code density_pct} property.
         *
         * @param densityPct the value
         * @return this builder
         */
        public Builder densityPct(Integer densityPct) {
            this.densityPct = densityPct;
            return this;
        }

        /**
         * The {@code font_stack} property.
         *
         * @param fontStack the value
         * @return this builder
         */
        public Builder fontStack(String fontStack) {
            this.fontStack = fontStack;
            return this;
        }

        /**
         * The {@code radius_px} property.
         *
         * @param radiusPx the value
         * @return this builder
         */
        public Builder radiusPx(Integer radiusPx) {
            this.radiusPx = radiusPx;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code StyleDefaults}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StyleDefaults build() {
            Utils.checkRequired(colors, "colors");
            Utils.checkRequired(densityPct, "density_pct");
            Utils.checkRequired(fontStack, "font_stack");
            Utils.checkRequired(radiusPx, "radius_px");
            return new StyleDefaults(this);
        }
    }

    /**
     * Parse {@code json} as {@code StyleDefaults}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StyleDefaults fromJson(String json) {
        return Utils.parse(json, StyleDefaults.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
