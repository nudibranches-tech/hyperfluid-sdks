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
 * How many times the slot was lengthened and for how long in all, inside the window the extension
 * cap counts (D-C2-8).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExtensionChain {
    @JsonProperty("count")
    private Integer count;

    @JsonProperty("cumulative_hours")
    private Integer cumulativeHours;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExtensionChain() {}

    private ExtensionChain(Builder builder) {
        this.count = builder.count;
        this.cumulativeHours = builder.cumulativeHours;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExtensionChain}.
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
        builder.count = count;
        builder.cumulativeHours = cumulativeHours;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code count} property.
     *
     * @return the value, never null
     */
    public Integer count() {
        return Utils.required(count, "count");
    }

    /**
     * The {@code cumulative_hours} property.
     *
     * @return the value, never null
     */
    public Integer cumulativeHours() {
        return Utils.required(cumulativeHours, "cumulative_hours");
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
        ExtensionChain that = (ExtensionChain) o;
        return Objects.equals(count, that.count)
                && Objects.equals(cumulativeHours, that.cumulativeHours)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(count, cumulativeHours, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExtensionChain{"
                + "count="
                + count
                + ", cumulativeHours="
                + cumulativeHours
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExtensionChain}. */
    public static final class Builder {
        private Integer count;
        private Integer cumulativeHours;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code count} property.
         *
         * @param count the value
         * @return this builder
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * The {@code cumulative_hours} property.
         *
         * @param cumulativeHours the value
         * @return this builder
         */
        public Builder cumulativeHours(Integer cumulativeHours) {
            this.cumulativeHours = cumulativeHours;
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
         * The {@code ExtensionChain}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExtensionChain build() {
            Utils.checkRequired(count, "count");
            Utils.checkRequired(cumulativeHours, "cumulative_hours");
            return new ExtensionChain(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExtensionChain}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExtensionChain fromJson(String json) {
        return Utils.parse(json, ExtensionChain.class);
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
