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
 * How much of the model's context the conversation uses, from the last assistant message's tokens.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeContextUsage {
    @JsonProperty("cache_read")
    private Long cacheRead;

    @JsonProperty("cache_write")
    private Long cacheWrite;

    @JsonProperty("cost")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> cost = JsonField.missing();

    @JsonProperty("input")
    private Long input;

    @JsonProperty("limit_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> limitTokens = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("output")
    private Long output;

    @JsonProperty("reasoning")
    private Long reasoning;

    @JsonProperty("used_tokens")
    private Long usedTokens;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeContextUsage() {}

    private CodeContextUsage(Builder builder) {
        this.cacheRead = builder.cacheRead;
        this.cacheWrite = builder.cacheWrite;
        this.cost = builder.cost;
        this.input = builder.input;
        this.limitTokens = builder.limitTokens;
        this.model = builder.model;
        this.output = builder.output;
        this.reasoning = builder.reasoning;
        this.usedTokens = builder.usedTokens;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeContextUsage}.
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
        builder.cacheRead = cacheRead;
        builder.cacheWrite = cacheWrite;
        builder.cost = cost;
        builder.input = input;
        builder.limitTokens = limitTokens;
        builder.model = model;
        builder.output = output;
        builder.reasoning = reasoning;
        builder.usedTokens = usedTokens;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cache_read} property.
     *
     * @return the value, never null
     */
    public Long cacheRead() {
        return Utils.required(cacheRead, "cache_read");
    }

    /**
     * The {@code cache_write} property.
     *
     * @return the value, never null
     */
    public Long cacheWrite() {
        return Utils.required(cacheWrite, "cache_write");
    }

    /**
     * Cost of the conversation so far, in USD, when reported.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> cost() {
        return cost.asOptional();
    }

    /**
     * The {@code input} property.
     *
     * @return the value, never null
     */
    public Long input() {
        return Utils.required(input, "input");
    }

    /**
     * The model's context window, when known.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> limitTokens() {
        return limitTokens.asOptional();
    }

    /**
     * The model of the last assistant message, <code>&lt;provider&gt;/&lt;model&gt;</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The {@code output} property.
     *
     * @return the value, never null
     */
    public Long output() {
        return Utils.required(output, "output");
    }

    /**
     * The {@code reasoning} property.
     *
     * @return the value, never null
     */
    public Long reasoning() {
        return Utils.required(reasoning, "reasoning");
    }

    /**
     * input + cache read + output + reasoning.
     *
     * @return the value, never null
     */
    public Long usedTokens() {
        return Utils.required(usedTokens, "used_tokens");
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
        CodeContextUsage that = (CodeContextUsage) o;
        return Objects.equals(cacheRead, that.cacheRead)
                && Objects.equals(cacheWrite, that.cacheWrite)
                && Objects.equals(cost, that.cost)
                && Objects.equals(input, that.input)
                && Objects.equals(limitTokens, that.limitTokens)
                && Objects.equals(model, that.model)
                && Objects.equals(output, that.output)
                && Objects.equals(reasoning, that.reasoning)
                && Objects.equals(usedTokens, that.usedTokens)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cacheRead,
                cacheWrite,
                cost,
                input,
                limitTokens,
                model,
                output,
                reasoning,
                usedTokens,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeContextUsage{"
                + "cacheRead="
                + cacheRead
                + ", cacheWrite="
                + cacheWrite
                + ", cost="
                + cost
                + ", input="
                + input
                + ", limitTokens="
                + limitTokens
                + ", model="
                + model
                + ", output="
                + output
                + ", reasoning="
                + reasoning
                + ", usedTokens="
                + usedTokens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeContextUsage}. */
    public static final class Builder {
        private Long cacheRead;
        private Long cacheWrite;
        private JsonField<Double> cost = JsonField.missing();
        private Long input;
        private JsonField<Long> limitTokens = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private Long output;
        private Long reasoning;
        private Long usedTokens;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cache_read} property.
         *
         * @param cacheRead the value
         * @return this builder
         */
        public Builder cacheRead(Long cacheRead) {
            this.cacheRead = cacheRead;
            return this;
        }

        /**
         * The {@code cache_write} property.
         *
         * @param cacheWrite the value
         * @return this builder
         */
        public Builder cacheWrite(Long cacheWrite) {
            this.cacheWrite = cacheWrite;
            return this;
        }

        /**
         * Cost of the conversation so far, in USD, when reported.
         *
         * @param cost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cost(Double cost) {
            this.cost = JsonField.ofNullable(cost);
            return this;
        }

        /**
         * The {@code input} property.
         *
         * @param input the value
         * @return this builder
         */
        public Builder input(Long input) {
            this.input = input;
            return this;
        }

        /**
         * The model's context window, when known.
         *
         * @param limitTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limitTokens(Long limitTokens) {
            this.limitTokens = JsonField.ofNullable(limitTokens);
            return this;
        }

        /**
         * The model of the last assistant message, <code>&lt;provider&gt;/&lt;model&gt;</code>.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The {@code output} property.
         *
         * @param output the value
         * @return this builder
         */
        public Builder output(Long output) {
            this.output = output;
            return this;
        }

        /**
         * The {@code reasoning} property.
         *
         * @param reasoning the value
         * @return this builder
         */
        public Builder reasoning(Long reasoning) {
            this.reasoning = reasoning;
            return this;
        }

        /**
         * input + cache read + output + reasoning.
         *
         * @param usedTokens the value
         * @return this builder
         */
        public Builder usedTokens(Long usedTokens) {
            this.usedTokens = usedTokens;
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
         * The {@code CodeContextUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeContextUsage build() {
            Utils.checkRequired(cacheRead, "cache_read");
            Utils.checkRequired(cacheWrite, "cache_write");
            Utils.checkRequired(input, "input");
            Utils.checkRequired(output, "output");
            Utils.checkRequired(reasoning, "reasoning");
            Utils.checkRequired(usedTokens, "used_tokens");
            return new CodeContextUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeContextUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeContextUsage fromJson(String json) {
        return Utils.parse(json, CodeContextUsage.class);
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
