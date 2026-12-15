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
import java.util.UUID;

/**
 * The describe Change opened.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DescribeStarted {
    @JsonProperty("change_id")
    private UUID changeId;

    @JsonProperty("number")
    private Integer number;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DescribeStarted() {}

    private DescribeStarted(Builder builder) {
        this.changeId = builder.changeId;
        this.number = builder.number;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DescribeStarted}.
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
        builder.changeId = changeId;
        builder.number = number;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code change_id} property.
     *
     * @return the value, never null
     */
    public UUID changeId() {
        return Utils.required(changeId, "change_id");
    }

    /**
     * The {@code number} property.
     *
     * @return the value, never null
     */
    public Integer number() {
        return Utils.required(number, "number");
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
        DescribeStarted that = (DescribeStarted) o;
        return Objects.equals(changeId, that.changeId)
                && Objects.equals(number, that.number)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(changeId, number, additionalProperties);
    }

    @Override
    public String toString() {
        return "DescribeStarted{"
                + "changeId="
                + changeId
                + ", number="
                + number
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DescribeStarted}. */
    public static final class Builder {
        private UUID changeId;
        private Integer number;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code change_id} property.
         *
         * @param changeId the value
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = changeId;
            return this;
        }

        /**
         * The {@code number} property.
         *
         * @param number the value
         * @return this builder
         */
        public Builder number(Integer number) {
            this.number = number;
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
         * The {@code DescribeStarted}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DescribeStarted build() {
            Utils.checkRequired(changeId, "change_id");
            Utils.checkRequired(number, "number");
            return new DescribeStarted(this);
        }
    }

    /**
     * Parse {@code json} as {@code DescribeStarted}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DescribeStarted fromJson(String json) {
        return Utils.parse(json, DescribeStarted.class);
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
