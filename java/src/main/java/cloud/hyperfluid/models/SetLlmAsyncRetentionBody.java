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
 * The organization's new retention.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetLlmAsyncRetentionBody {
    @JsonProperty("hours")
    private Integer hours;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetLlmAsyncRetentionBody() {}

    private SetLlmAsyncRetentionBody(Builder builder) {
        this.hours = builder.hours;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetLlmAsyncRetentionBody}.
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
        builder.hours = hours;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whole hours, within the rule's bounds (1 to 720).
     *
     * @return the value, never null
     */
    public Integer hours() {
        return Utils.required(hours, "hours");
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
        SetLlmAsyncRetentionBody that = (SetLlmAsyncRetentionBody) o;
        return Objects.equals(hours, that.hours)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hours, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetLlmAsyncRetentionBody{"
                + "hours="
                + hours
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetLlmAsyncRetentionBody}. */
    public static final class Builder {
        private Integer hours;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whole hours, within the rule's bounds (1 to 720).
         *
         * @param hours the value
         * @return this builder
         */
        public Builder hours(Integer hours) {
            this.hours = hours;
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
         * The {@code SetLlmAsyncRetentionBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetLlmAsyncRetentionBody build() {
            Utils.checkRequired(hours, "hours");
            return new SetLlmAsyncRetentionBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetLlmAsyncRetentionBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetLlmAsyncRetentionBody fromJson(String json) {
        return Utils.parse(json, SetLlmAsyncRetentionBody.class);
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
