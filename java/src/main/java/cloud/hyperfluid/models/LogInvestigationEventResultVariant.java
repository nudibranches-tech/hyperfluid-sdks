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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LogInvestigationEventResultVariant {
    @JsonProperty("kind")
    private String kind = "result";

    @JsonProperty("result")
    private LogInvestigationResult result;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogInvestigationEventResultVariant() {}

    private LogInvestigationEventResultVariant(Builder builder) {
        this.kind = builder.kind;
        this.result = builder.result;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogInvestigationEventResultVariant}.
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
        builder.kind = kind;
        builder.result = result;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code result} property.
     *
     * @return the value, never null
     */
    public LogInvestigationResult result() {
        return Utils.required(result, "result");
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
        LogInvestigationEventResultVariant that = (LogInvestigationEventResultVariant) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(result, that.result)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, result, additionalProperties);
    }

    @Override
    public String toString() {
        return "LogInvestigationEventResultVariant{"
                + "kind="
                + kind
                + ", result="
                + result
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogInvestigationEventResultVariant}. */
    public static final class Builder {
        private String kind = "result";
        private LogInvestigationResult result;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code result} property.
         *
         * @param result the value
         * @return this builder
         */
        public Builder result(LogInvestigationResult result) {
            this.result = result;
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
         * The {@code LogInvestigationEventResultVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogInvestigationEventResultVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(result, "result");
            return new LogInvestigationEventResultVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationEventResultVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationEventResultVariant fromJson(String json) {
        return Utils.parse(json, LogInvestigationEventResultVariant.class);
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
