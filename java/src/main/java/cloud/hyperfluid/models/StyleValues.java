// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/**
 * What a designer sets. Every field is optional: absent means the Yggdrasil UI default.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StyleValues {
    @JsonProperty("colors")
    private Map<String, String> colors;

    @JsonProperty("density_pct")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> densityPct = JsonField.missing();

    @JsonProperty("font")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<StyleFont> font = JsonField.missing();

    @JsonProperty("radius_px")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> radiusPx = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StyleValues() {}

    private StyleValues(Builder builder) {
        this.colors = Utils.copyMap(builder.colors);
        this.densityPct = builder.densityPct;
        this.font = builder.font;
        this.radiusPx = builder.radiusPx;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StyleValues}.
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
        builder.font = font;
        builder.radiusPx = radiusPx;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code colors} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> colors() {
        return Optional.ofNullable(colors);
    }

    /**
     * 75 to 150, in steps of 5.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> densityPct() {
        return densityPct.asOptional();
    }

    /**
     * The {@code font} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<StyleFont> font() {
        return font.asOptional();
    }

    /**
     * 0 to 24 px.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> radiusPx() {
        return radiusPx.asOptional();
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
        StyleValues that = (StyleValues) o;
        return Objects.equals(colors, that.colors)
                && Objects.equals(densityPct, that.densityPct)
                && Objects.equals(font, that.font)
                && Objects.equals(radiusPx, that.radiusPx)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(colors, densityPct, font, radiusPx, additionalProperties);
    }

    @Override
    public String toString() {
        return "StyleValues{"
                + "colors="
                + colors
                + ", densityPct="
                + densityPct
                + ", font="
                + font
                + ", radiusPx="
                + radiusPx
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StyleValues}. */
    public static final class Builder {
        private Map<String, String> colors;
        private JsonField<Integer> densityPct = JsonField.missing();
        private JsonField<StyleFont> font = JsonField.missing();
        private JsonField<Integer> radiusPx = JsonField.missing();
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
         * 75 to 150, in steps of 5.
         *
         * @param densityPct the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder densityPct(Integer densityPct) {
            this.densityPct = JsonField.ofNullable(densityPct);
            return this;
        }

        /**
         * The {@code font} property.
         *
         * @param font the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder font(StyleFont font) {
            this.font = JsonField.ofNullable(font);
            return this;
        }

        /**
         * 0 to 24 px.
         *
         * @param radiusPx the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder radiusPx(Integer radiusPx) {
            this.radiusPx = JsonField.ofNullable(radiusPx);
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
         * The {@code StyleValues}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StyleValues build() {
            return new StyleValues(this);
        }
    }

    /**
     * Parse {@code json} as {@code StyleValues}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StyleValues fromJson(String json) {
        return Utils.parse(json, StyleValues.class);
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
