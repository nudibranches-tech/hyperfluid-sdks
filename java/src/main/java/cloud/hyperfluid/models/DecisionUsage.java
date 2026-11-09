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
public final class DecisionUsage {
    @JsonProperty("decisions")
    private Integer decisions;

    @JsonProperty("prompt_tokens")
    private Long promptTokens;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DecisionUsage() {}

    private DecisionUsage(Builder builder) {
        this.decisions = builder.decisions;
        this.promptTokens = builder.promptTokens;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DecisionUsage}.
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
        builder.decisions = decisions;
        builder.promptTokens = promptTokens;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code decisions} property.
     *
     * @return the value, never null
     */
    public Integer decisions() {
        return Utils.required(decisions, "decisions");
    }

    /**
     * The {@code prompt_tokens} property.
     *
     * @return the value, never null
     */
    public Long promptTokens() {
        return Utils.required(promptTokens, "prompt_tokens");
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
        DecisionUsage that = (DecisionUsage) o;
        return Objects.equals(decisions, that.decisions)
                && Objects.equals(promptTokens, that.promptTokens)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(decisions, promptTokens, additionalProperties);
    }

    @Override
    public String toString() {
        return "DecisionUsage{"
                + "decisions="
                + decisions
                + ", promptTokens="
                + promptTokens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DecisionUsage}. */
    public static final class Builder {
        private Integer decisions;
        private Long promptTokens;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code decisions} property.
         *
         * @param decisions the value
         * @return this builder
         */
        public Builder decisions(Integer decisions) {
            this.decisions = decisions;
            return this;
        }

        /**
         * The {@code prompt_tokens} property.
         *
         * @param promptTokens the value
         * @return this builder
         */
        public Builder promptTokens(Long promptTokens) {
            this.promptTokens = promptTokens;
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
         * The {@code DecisionUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DecisionUsage build() {
            Utils.checkRequired(decisions, "decisions");
            Utils.checkRequired(promptTokens, "prompt_tokens");
            return new DecisionUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code DecisionUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DecisionUsage fromJson(String json) {
        return Utils.parse(json, DecisionUsage.class);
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
