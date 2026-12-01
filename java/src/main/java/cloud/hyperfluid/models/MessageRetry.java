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
 * A provider call failed and the engine tries again. It sits on a message that is still streaming.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MessageRetry {
    @JsonProperty("at")
    private String at;

    @JsonProperty("attempt")
    private Integer attempt;

    @JsonProperty("error")
    private String error;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MessageRetry() {}

    private MessageRetry(Builder builder) {
        this.at = builder.at;
        this.attempt = builder.attempt;
        this.error = builder.error;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MessageRetry}.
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
        builder.at = at;
        builder.attempt = attempt;
        builder.error = error;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * ISO-8601 time of the attempt, empty when unknown.
     *
     * @return the value, never null
     */
    public String at() {
        return Utils.required(at, "at");
    }

    /**
     * The attempt about to run, starting at 2.
     *
     * @return the value, never null
     */
    public Integer attempt() {
        return Utils.required(attempt, "attempt");
    }

    /**
     * What the failed attempt reported.
     *
     * @return the value, never null
     */
    public String error() {
        return Utils.required(error, "error");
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
        MessageRetry that = (MessageRetry) o;
        return Objects.equals(at, that.at)
                && Objects.equals(attempt, that.attempt)
                && Objects.equals(error, that.error)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(at, attempt, error, additionalProperties);
    }

    @Override
    public String toString() {
        return "MessageRetry{"
                + "at="
                + at
                + ", attempt="
                + attempt
                + ", error="
                + error
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MessageRetry}. */
    public static final class Builder {
        private String at;
        private Integer attempt;
        private String error;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * ISO-8601 time of the attempt, empty when unknown.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(String at) {
            this.at = at;
            return this;
        }

        /**
         * The attempt about to run, starting at 2.
         *
         * @param attempt the value
         * @return this builder
         */
        public Builder attempt(Integer attempt) {
            this.attempt = attempt;
            return this;
        }

        /**
         * What the failed attempt reported.
         *
         * @param error the value
         * @return this builder
         */
        public Builder error(String error) {
            this.error = error;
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
         * The {@code MessageRetry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MessageRetry build() {
            Utils.checkRequired(at, "at");
            Utils.checkRequired(attempt, "attempt");
            Utils.checkRequired(error, "error");
            return new MessageRetry(this);
        }
    }

    /**
     * Parse {@code json} as {@code MessageRetry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MessageRetry fromJson(String json) {
        return Utils.parse(json, MessageRetry.class);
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
