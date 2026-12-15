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
 * The fixed output of increment 1, scaled in the page.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BluewarpOutput {
    @JsonProperty("fps")
    private Integer fps;

    @JsonProperty("height")
    private Integer height;

    @JsonProperty("width")
    private Integer width;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BluewarpOutput() {}

    private BluewarpOutput(Builder builder) {
        this.fps = builder.fps;
        this.height = builder.height;
        this.width = builder.width;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BluewarpOutput}.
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
        builder.fps = fps;
        builder.height = height;
        builder.width = width;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code fps} property.
     *
     * @return the value, never null
     */
    public Integer fps() {
        return Utils.required(fps, "fps");
    }

    /**
     * The {@code height} property.
     *
     * @return the value, never null
     */
    public Integer height() {
        return Utils.required(height, "height");
    }

    /**
     * The {@code width} property.
     *
     * @return the value, never null
     */
    public Integer width() {
        return Utils.required(width, "width");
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
        BluewarpOutput that = (BluewarpOutput) o;
        return Objects.equals(fps, that.fps)
                && Objects.equals(height, that.height)
                && Objects.equals(width, that.width)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fps, height, width, additionalProperties);
    }

    @Override
    public String toString() {
        return "BluewarpOutput{"
                + "fps="
                + fps
                + ", height="
                + height
                + ", width="
                + width
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BluewarpOutput}. */
    public static final class Builder {
        private Integer fps;
        private Integer height;
        private Integer width;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code fps} property.
         *
         * @param fps the value
         * @return this builder
         */
        public Builder fps(Integer fps) {
            this.fps = fps;
            return this;
        }

        /**
         * The {@code height} property.
         *
         * @param height the value
         * @return this builder
         */
        public Builder height(Integer height) {
            this.height = height;
            return this;
        }

        /**
         * The {@code width} property.
         *
         * @param width the value
         * @return this builder
         */
        public Builder width(Integer width) {
            this.width = width;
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
         * The {@code BluewarpOutput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BluewarpOutput build() {
            Utils.checkRequired(fps, "fps");
            Utils.checkRequired(height, "height");
            Utils.checkRequired(width, "width");
            return new BluewarpOutput(this);
        }
    }

    /**
     * Parse {@code json} as {@code BluewarpOutput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BluewarpOutput fromJson(String json) {
        return Utils.parse(json, BluewarpOutput.class);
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
