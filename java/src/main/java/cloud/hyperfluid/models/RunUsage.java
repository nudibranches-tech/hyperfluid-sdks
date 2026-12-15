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
 * What a run read, wrote and cost.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunUsage {
    @JsonProperty("cost_micros")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> costMicros = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("tokens_cache_read")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> tokensCacheRead = JsonField.missing();

    @JsonProperty("tokens_cache_write")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> tokensCacheWrite = JsonField.missing();

    @JsonProperty("tokens_fresh")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> tokensFresh = JsonField.missing();

    @JsonProperty("tokens_in")
    private Long tokensIn;

    @JsonProperty("tokens_out")
    private Long tokensOut;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunUsage() {}

    private RunUsage(Builder builder) {
        this.costMicros = builder.costMicros;
        this.model = builder.model;
        this.tokensCacheRead = builder.tokensCacheRead;
        this.tokensCacheWrite = builder.tokensCacheWrite;
        this.tokensFresh = builder.tokensFresh;
        this.tokensIn = builder.tokensIn;
        this.tokensOut = builder.tokensOut;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunUsage}.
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
        builder.costMicros = costMicros;
        builder.model = model;
        builder.tokensCacheRead = tokensCacheRead;
        builder.tokensCacheWrite = tokensCacheWrite;
        builder.tokensFresh = tokensFresh;
        builder.tokensIn = tokensIn;
        builder.tokensOut = tokensOut;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In millionths of a US dollar, at opencode's rates for the model; absent when the model's
     * price is unknown.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> costMicros() {
        return costMicros.asOptional();
    }

    /**
     * The {@code model} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * Read from the prompt cache. A long run that reads none resends its whole context at full
     * price every step: the cache is missing.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> tokensCacheRead() {
        return tokensCacheRead.asOptional();
    }

    /**
     * Written to the prompt cache.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> tokensCacheWrite() {
        return tokensCacheWrite.asOptional();
    }

    /**
     * What was read at full price: <code>tokens_in</code> less the cache. Absent for a run that did
     * not record its cache usage.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> tokensFresh() {
        return tokensFresh.asOptional();
    }

    /**
     * Every token read: fresh input and prompt cache.
     *
     * @return the value, never null
     */
    public Long tokensIn() {
        return Utils.required(tokensIn, "tokens_in");
    }

    /**
     * Written: output and reasoning.
     *
     * @return the value, never null
     */
    public Long tokensOut() {
        return Utils.required(tokensOut, "tokens_out");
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
        RunUsage that = (RunUsage) o;
        return Objects.equals(costMicros, that.costMicros)
                && Objects.equals(model, that.model)
                && Objects.equals(tokensCacheRead, that.tokensCacheRead)
                && Objects.equals(tokensCacheWrite, that.tokensCacheWrite)
                && Objects.equals(tokensFresh, that.tokensFresh)
                && Objects.equals(tokensIn, that.tokensIn)
                && Objects.equals(tokensOut, that.tokensOut)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                costMicros,
                model,
                tokensCacheRead,
                tokensCacheWrite,
                tokensFresh,
                tokensIn,
                tokensOut,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RunUsage{"
                + "costMicros="
                + costMicros
                + ", model="
                + model
                + ", tokensCacheRead="
                + tokensCacheRead
                + ", tokensCacheWrite="
                + tokensCacheWrite
                + ", tokensFresh="
                + tokensFresh
                + ", tokensIn="
                + tokensIn
                + ", tokensOut="
                + tokensOut
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunUsage}. */
    public static final class Builder {
        private JsonField<Long> costMicros = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<Long> tokensCacheRead = JsonField.missing();
        private JsonField<Long> tokensCacheWrite = JsonField.missing();
        private JsonField<Long> tokensFresh = JsonField.missing();
        private Long tokensIn;
        private Long tokensOut;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In millionths of a US dollar, at opencode's rates for the model; absent when the model's
         * price is unknown.
         *
         * @param costMicros the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder costMicros(Long costMicros) {
            this.costMicros = JsonField.ofNullable(costMicros);
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * Read from the prompt cache. A long run that reads none resends its whole context at full
         * price every step: the cache is missing.
         *
         * @param tokensCacheRead the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokensCacheRead(Long tokensCacheRead) {
            this.tokensCacheRead = JsonField.ofNullable(tokensCacheRead);
            return this;
        }

        /**
         * Written to the prompt cache.
         *
         * @param tokensCacheWrite the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokensCacheWrite(Long tokensCacheWrite) {
            this.tokensCacheWrite = JsonField.ofNullable(tokensCacheWrite);
            return this;
        }

        /**
         * What was read at full price: <code>tokens_in</code> less the cache. Absent for a run that
         * did not record its cache usage.
         *
         * @param tokensFresh the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokensFresh(Long tokensFresh) {
            this.tokensFresh = JsonField.ofNullable(tokensFresh);
            return this;
        }

        /**
         * Every token read: fresh input and prompt cache.
         *
         * @param tokensIn the value
         * @return this builder
         */
        public Builder tokensIn(Long tokensIn) {
            this.tokensIn = tokensIn;
            return this;
        }

        /**
         * Written: output and reasoning.
         *
         * @param tokensOut the value
         * @return this builder
         */
        public Builder tokensOut(Long tokensOut) {
            this.tokensOut = tokensOut;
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
         * The {@code RunUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunUsage build() {
            Utils.checkRequired(tokensIn, "tokens_in");
            Utils.checkRequired(tokensOut, "tokens_out");
            return new RunUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunUsage fromJson(String json) {
        return Utils.parse(json, RunUsage.class);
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
