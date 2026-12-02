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
public final class HelmConversionUsageResponse {
    @JsonProperty("cache_creation_input_tokens")
    private Long cacheCreationInputTokens;

    @JsonProperty("cache_read_input_tokens")
    private Long cacheReadInputTokens;

    @JsonProperty("input_tokens")
    private Long inputTokens;

    @JsonProperty("output_tokens")
    private Long outputTokens;

    @JsonProperty("requests")
    private Long requests;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionUsageResponse() {}

    private HelmConversionUsageResponse(Builder builder) {
        this.cacheCreationInputTokens = builder.cacheCreationInputTokens;
        this.cacheReadInputTokens = builder.cacheReadInputTokens;
        this.inputTokens = builder.inputTokens;
        this.outputTokens = builder.outputTokens;
        this.requests = builder.requests;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionUsageResponse}.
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
        builder.cacheCreationInputTokens = cacheCreationInputTokens;
        builder.cacheReadInputTokens = cacheReadInputTokens;
        builder.inputTokens = inputTokens;
        builder.outputTokens = outputTokens;
        builder.requests = requests;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cache_creation_input_tokens} property.
     *
     * @return the value, never null
     */
    public Long cacheCreationInputTokens() {
        return Utils.required(cacheCreationInputTokens, "cache_creation_input_tokens");
    }

    /**
     * The {@code cache_read_input_tokens} property.
     *
     * @return the value, never null
     */
    public Long cacheReadInputTokens() {
        return Utils.required(cacheReadInputTokens, "cache_read_input_tokens");
    }

    /**
     * The {@code input_tokens} property.
     *
     * @return the value, never null
     */
    public Long inputTokens() {
        return Utils.required(inputTokens, "input_tokens");
    }

    /**
     * The {@code output_tokens} property.
     *
     * @return the value, never null
     */
    public Long outputTokens() {
        return Utils.required(outputTokens, "output_tokens");
    }

    /**
     * The {@code requests} property.
     *
     * @return the value, never null
     */
    public Long requests() {
        return Utils.required(requests, "requests");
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
        HelmConversionUsageResponse that = (HelmConversionUsageResponse) o;
        return Objects.equals(cacheCreationInputTokens, that.cacheCreationInputTokens)
                && Objects.equals(cacheReadInputTokens, that.cacheReadInputTokens)
                && Objects.equals(inputTokens, that.inputTokens)
                && Objects.equals(outputTokens, that.outputTokens)
                && Objects.equals(requests, that.requests)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cacheCreationInputTokens,
                cacheReadInputTokens,
                inputTokens,
                outputTokens,
                requests,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionUsageResponse{"
                + "cacheCreationInputTokens="
                + cacheCreationInputTokens
                + ", cacheReadInputTokens="
                + cacheReadInputTokens
                + ", inputTokens="
                + inputTokens
                + ", outputTokens="
                + outputTokens
                + ", requests="
                + requests
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionUsageResponse}. */
    public static final class Builder {
        private Long cacheCreationInputTokens;
        private Long cacheReadInputTokens;
        private Long inputTokens;
        private Long outputTokens;
        private Long requests;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cache_creation_input_tokens} property.
         *
         * @param cacheCreationInputTokens the value
         * @return this builder
         */
        public Builder cacheCreationInputTokens(Long cacheCreationInputTokens) {
            this.cacheCreationInputTokens = cacheCreationInputTokens;
            return this;
        }

        /**
         * The {@code cache_read_input_tokens} property.
         *
         * @param cacheReadInputTokens the value
         * @return this builder
         */
        public Builder cacheReadInputTokens(Long cacheReadInputTokens) {
            this.cacheReadInputTokens = cacheReadInputTokens;
            return this;
        }

        /**
         * The {@code input_tokens} property.
         *
         * @param inputTokens the value
         * @return this builder
         */
        public Builder inputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }

        /**
         * The {@code output_tokens} property.
         *
         * @param outputTokens the value
         * @return this builder
         */
        public Builder outputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }

        /**
         * The {@code requests} property.
         *
         * @param requests the value
         * @return this builder
         */
        public Builder requests(Long requests) {
            this.requests = requests;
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
         * The {@code HelmConversionUsageResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionUsageResponse build() {
            Utils.checkRequired(cacheCreationInputTokens, "cache_creation_input_tokens");
            Utils.checkRequired(cacheReadInputTokens, "cache_read_input_tokens");
            Utils.checkRequired(inputTokens, "input_tokens");
            Utils.checkRequired(outputTokens, "output_tokens");
            Utils.checkRequired(requests, "requests");
            return new HelmConversionUsageResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionUsageResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionUsageResponse fromJson(String json) {
        return Utils.parse(json, HelmConversionUsageResponse.class);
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
