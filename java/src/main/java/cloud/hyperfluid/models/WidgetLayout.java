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
 * Position and size on the dashboard's 12-column grid.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WidgetLayout {
    @JsonProperty("h")
    private Integer h;

    @JsonProperty("w")
    private Integer w;

    @JsonProperty("x")
    private Integer x;

    @JsonProperty("y")
    private Integer y;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WidgetLayout() {}

    private WidgetLayout(Builder builder) {
        this.h = builder.h;
        this.w = builder.w;
        this.x = builder.x;
        this.y = builder.y;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WidgetLayout}.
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
        builder.h = h;
        builder.w = w;
        builder.x = x;
        builder.y = y;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code h} property.
     *
     * @return the value, never null
     */
    public Integer h() {
        return Utils.required(h, "h");
    }

    /**
     * The {@code w} property.
     *
     * @return the value, never null
     */
    public Integer w() {
        return Utils.required(w, "w");
    }

    /**
     * The {@code x} property.
     *
     * @return the value, never null
     */
    public Integer x() {
        return Utils.required(x, "x");
    }

    /**
     * The {@code y} property.
     *
     * @return the value, never null
     */
    public Integer y() {
        return Utils.required(y, "y");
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
        WidgetLayout that = (WidgetLayout) o;
        return Objects.equals(h, that.h)
                && Objects.equals(w, that.w)
                && Objects.equals(x, that.x)
                && Objects.equals(y, that.y)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(h, w, x, y, additionalProperties);
    }

    @Override
    public String toString() {
        return "WidgetLayout{"
                + "h="
                + h
                + ", w="
                + w
                + ", x="
                + x
                + ", y="
                + y
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WidgetLayout}. */
    public static final class Builder {
        private Integer h;
        private Integer w;
        private Integer x;
        private Integer y;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code h} property.
         *
         * @param h the value
         * @return this builder
         */
        public Builder h(Integer h) {
            this.h = h;
            return this;
        }

        /**
         * The {@code w} property.
         *
         * @param w the value
         * @return this builder
         */
        public Builder w(Integer w) {
            this.w = w;
            return this;
        }

        /**
         * The {@code x} property.
         *
         * @param x the value
         * @return this builder
         */
        public Builder x(Integer x) {
            this.x = x;
            return this;
        }

        /**
         * The {@code y} property.
         *
         * @param y the value
         * @return this builder
         */
        public Builder y(Integer y) {
            this.y = y;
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
         * The {@code WidgetLayout}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WidgetLayout build() {
            Utils.checkRequired(h, "h");
            Utils.checkRequired(w, "w");
            Utils.checkRequired(x, "x");
            Utils.checkRequired(y, "y");
            return new WidgetLayout(this);
        }
    }

    /**
     * Parse {@code json} as {@code WidgetLayout}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WidgetLayout fromJson(String json) {
        return Utils.parse(json, WidgetLayout.class);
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
