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
 * <p>The LLM token budget fields (ADR-0084) behave the other way round: omitted is KEPT, so a
 * client that predates them cannot wipe a budget by saving a rate limit, and an explicit <code>null
 * </code> clears a budget or the lane.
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
    @JsonProperty("default_lane")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> defaultLane = JsonField.missing();

    @JsonProperty("max_llm_rpm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxLlmRpm = JsonField.missing();

    @JsonProperty("max_llm_tpm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxLlmTpm = JsonField.missing();

    @JsonProperty("month_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> monthTokens = JsonField.missing();

    @JsonProperty("off_peak_only")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> offPeakOnly = JsonField.missing();

    @JsonProperty("slot_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> slotTokens = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetApiKeyRateLimitsRequest() {}

    private SetApiKeyRateLimitsRequest(Builder builder) {
        this.defaultLane = builder.defaultLane;
        this.maxLlmRpm = builder.maxLlmRpm;
        this.maxLlmTpm = builder.maxLlmTpm;
        this.monthTokens = builder.monthTokens;
        this.offPeakOnly = builder.offPeakOnly;
        this.slotTokens = builder.slotTokens;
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
        builder.defaultLane = defaultLane;
        builder.maxLlmRpm = maxLlmRpm;
        builder.maxLlmTpm = maxLlmTpm;
        builder.monthTokens = monthTokens;
        builder.offPeakOnly = offPeakOnly;
        builder.slotTokens = slotTokens;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The lane (<code>interactive</code> or <code>batch</code>) the key's calls take when the call
     * names none. Omitted: kept; <code>null</code>: cleared.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> defaultLane() {
        return defaultLane.asOptional();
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
     * Tokens this key may count per calendar month. Same rules as <code>slot_tokens</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> monthTokens() {
        return monthTokens.asOptional();
    }

    /**
     * Refuse the key outside the off-peak windows. Omitted: kept.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> offPeakOnly() {
        return offPeakOnly.asOptional();
    }

    /**
     * Tokens this key may count per 2h slot, stored as the organization's own <code>api_key</code>
     * budget. Positive and not above the contract. Omitted: kept; <code>null</code>: removed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> slotTokens() {
        return slotTokens.asOptional();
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
        return Objects.equals(defaultLane, that.defaultLane)
                && Objects.equals(maxLlmRpm, that.maxLlmRpm)
                && Objects.equals(maxLlmTpm, that.maxLlmTpm)
                && Objects.equals(monthTokens, that.monthTokens)
                && Objects.equals(offPeakOnly, that.offPeakOnly)
                && Objects.equals(slotTokens, that.slotTokens)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                defaultLane,
                maxLlmRpm,
                maxLlmTpm,
                monthTokens,
                offPeakOnly,
                slotTokens,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SetApiKeyRateLimitsRequest{"
                + "defaultLane="
                + defaultLane
                + ", maxLlmRpm="
                + maxLlmRpm
                + ", maxLlmTpm="
                + maxLlmTpm
                + ", monthTokens="
                + monthTokens
                + ", offPeakOnly="
                + offPeakOnly
                + ", slotTokens="
                + slotTokens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetApiKeyRateLimitsRequest}. */
    public static final class Builder {
        private JsonField<String> defaultLane = JsonField.missing();
        private JsonField<Integer> maxLlmRpm = JsonField.missing();
        private JsonField<Long> maxLlmTpm = JsonField.missing();
        private JsonField<Long> monthTokens = JsonField.missing();
        private JsonField<Boolean> offPeakOnly = JsonField.missing();
        private JsonField<Long> slotTokens = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The lane (<code>interactive</code> or <code>batch</code>) the key's calls take when the
         * call names none. Omitted: kept; <code>null</code>: cleared.
         *
         * @param defaultLane the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultLane(String defaultLane) {
            this.defaultLane = JsonField.ofNullable(defaultLane);
            return this;
        }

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
         * Tokens this key may count per calendar month. Same rules as <code>slot_tokens</code>.
         *
         * @param monthTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder monthTokens(Long monthTokens) {
            this.monthTokens = JsonField.ofNullable(monthTokens);
            return this;
        }

        /**
         * Refuse the key outside the off-peak windows. Omitted: kept.
         *
         * @param offPeakOnly the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offPeakOnly(Boolean offPeakOnly) {
            this.offPeakOnly = JsonField.ofNullable(offPeakOnly);
            return this;
        }

        /**
         * Tokens this key may count per 2h slot, stored as the organization's own <code>api_key
         * </code> budget. Positive and not above the contract. Omitted: kept; <code>null</code>:
         * removed.
         *
         * @param slotTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder slotTokens(Long slotTokens) {
            this.slotTokens = JsonField.ofNullable(slotTokens);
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
