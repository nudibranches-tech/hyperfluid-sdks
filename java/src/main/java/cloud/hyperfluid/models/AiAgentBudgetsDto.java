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
 * What the agent may spend answering one question. Both unset means the runtime derives them from
 * the serving's advertised context window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentBudgetsDto {
    @JsonProperty("max_completion_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxCompletionTokens = JsonField.missing();

    @JsonProperty("max_turns")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxTurns = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentBudgetsDto() {}

    private AiAgentBudgetsDto(Builder builder) {
        this.maxCompletionTokens = builder.maxCompletionTokens;
        this.maxTurns = builder.maxTurns;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentBudgetsDto}.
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
        builder.maxCompletionTokens = maxCompletionTokens;
        builder.maxTurns = maxTurns;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Completion tokens per turn.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxCompletionTokens() {
        return maxCompletionTokens.asOptional();
    }

    /**
     * Tool-call round-trips per question (runtime default 10).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxTurns() {
        return maxTurns.asOptional();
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
        AiAgentBudgetsDto that = (AiAgentBudgetsDto) o;
        return Objects.equals(maxCompletionTokens, that.maxCompletionTokens)
                && Objects.equals(maxTurns, that.maxTurns)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maxCompletionTokens, maxTurns, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentBudgetsDto{"
                + "maxCompletionTokens="
                + maxCompletionTokens
                + ", maxTurns="
                + maxTurns
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentBudgetsDto}. */
    public static final class Builder {
        private JsonField<Integer> maxCompletionTokens = JsonField.missing();
        private JsonField<Integer> maxTurns = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Completion tokens per turn.
         *
         * @param maxCompletionTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxCompletionTokens(Integer maxCompletionTokens) {
            this.maxCompletionTokens = JsonField.ofNullable(maxCompletionTokens);
            return this;
        }

        /**
         * Tool-call round-trips per question (runtime default 10).
         *
         * @param maxTurns the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxTurns(Integer maxTurns) {
            this.maxTurns = JsonField.ofNullable(maxTurns);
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
         * The {@code AiAgentBudgetsDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentBudgetsDto build() {
            return new AiAgentBudgetsDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentBudgetsDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentBudgetsDto fromJson(String json) {
        return Utils.parse(json, AiAgentBudgetsDto.class);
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
