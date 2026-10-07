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
 * Replace this key's tenant-set rate ceilings. Sent whole, never merged: an absent (or null) axis
 * CLEARS that ceiling, because clearing one is exactly the operation an admin performs to loosen a
 * limit and a merge patch would read it as "leave it alone" (the same rule ADR-0039 applies to
 * policies).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetApiKeyRateLimitsRequest {
    @JsonProperty("max_llm_rpm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxLlmRpm = JsonField.missing();

    @JsonProperty("max_llm_tpm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxLlmTpm = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetApiKeyRateLimitsRequest() {}

    private SetApiKeyRateLimitsRequest(Builder builder) {
        this.maxLlmRpm = builder.maxLlmRpm;
        this.maxLlmTpm = builder.maxLlmTpm;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetApiKeyRateLimitsRequest}.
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
        builder.maxLlmRpm = maxLlmRpm;
        builder.maxLlmTpm = maxLlmTpm;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code max_llm_rpm} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxLlmRpm() {
        return maxLlmRpm.asOptional();
    }

    /**
     * The {@code max_llm_tpm} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maxLlmTpm() {
        return maxLlmTpm.asOptional();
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
        SetApiKeyRateLimitsRequest that = (SetApiKeyRateLimitsRequest) o;
        return Objects.equals(maxLlmRpm, that.maxLlmRpm)
                && Objects.equals(maxLlmTpm, that.maxLlmTpm)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maxLlmRpm, maxLlmTpm, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetApiKeyRateLimitsRequest{"
                + "maxLlmRpm="
                + maxLlmRpm
                + ", maxLlmTpm="
                + maxLlmTpm
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetApiKeyRateLimitsRequest}. */
    public static final class Builder {
        private JsonField<Integer> maxLlmRpm = JsonField.missing();
        private JsonField<Long> maxLlmTpm = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code max_llm_rpm} property.
         *
         * @param maxLlmRpm the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxLlmRpm(Integer maxLlmRpm) {
            this.maxLlmRpm = JsonField.ofNullable(maxLlmRpm);
            return this;
        }

        /**
         * The {@code max_llm_tpm} property.
         *
         * @param maxLlmTpm the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxLlmTpm(Long maxLlmTpm) {
            this.maxLlmTpm = JsonField.ofNullable(maxLlmTpm);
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
         * The {@code SetApiKeyRateLimitsRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetApiKeyRateLimitsRequest build() {
            return new SetApiKeyRateLimitsRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetApiKeyRateLimitsRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetApiKeyRateLimitsRequest fromJson(String json) {
        return Utils.parse(json, SetApiKeyRateLimitsRequest.class);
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
