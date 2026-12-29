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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Change a key. Every field follows one rule: omitted = unchanged, <code>null</code> = removed, a
 * value = set. The two rate ceilings move independently: sending one leaves the other as it is.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateApiKeyRequest {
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

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("off_peak_only")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> offPeakOnly = JsonField.missing();

    @JsonProperty("scopes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> scopes = JsonField.missing();

    @JsonProperty("slot_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> slotTokens = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateApiKeyRequest() {}

    private UpdateApiKeyRequest(Builder builder) {
        this.defaultLane = builder.defaultLane;
        this.maxLlmRpm = builder.maxLlmRpm;
        this.maxLlmTpm = builder.maxLlmTpm;
        this.monthTokens = builder.monthTokens;
        this.name = builder.name;
        this.offPeakOnly = builder.offPeakOnly;
        this.scopes = builder.scopes.map(Utils::copyList);
        this.slotTokens = builder.slotTokens;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateApiKeyRequest}.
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
        builder.name = name;
        builder.offPeakOnly = offPeakOnly;
        builder.scopes = scopes.map(Utils::mutableList);
        builder.slotTokens = slotTokens;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The lane (<code>interactive</code> or <code>batch</code>) the key's calls take when the call
     * names none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> defaultLane() {
        return defaultLane.asOptional();
    }

    /**
     * This organization's own requests-per-minute ceiling for the key.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxLlmRpm() {
        return maxLlmRpm.asOptional();
    }

    /**
     * This organization's own tokens-per-minute ceiling for the key.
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
     * The new name. A key cannot lose its name: <code>null</code> is refused (400), and so is a
     * name reserved for keys the platform manages. A key the platform manages (<code>managed</code>
     * on the key) cannot be renamed (409).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * Refuse the key outside the off-peak windows. A flag has no "removed" state: <code>null</code>
     * reads as omitted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> offPeakOnly() {
        return offPeakOnly.asOptional();
    }

    /**
     * What the key may call, replacing the whole list: <code>model:*</code> or <code>
     * model:&lt;name&gt;</code> for models, <code>mcp:&lt;server&gt;</code> or <code>
     * mcp:&lt;server&gt;/&lt;tool&gt;</code> for tool servers. A key cannot have none: <code>null
     * </code> and an empty list are refused (400). Every tool server named needs <code>
     * mcp_server:invoke</code> on it (403 without it). Refused for a managed key (409), like <code>
     * name</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> scopes() {
        return scopes.asOptional();
    }

    /**
     * Tokens this organization key may count per 2h slot, stored as the organization's own <code>
     * api_key</code> budget. Same rules as on creation; <code>null</code> removes it, on a personal
     * key too.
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
        UpdateApiKeyRequest that = (UpdateApiKeyRequest) o;
        return Objects.equals(defaultLane, that.defaultLane)
                && Objects.equals(maxLlmRpm, that.maxLlmRpm)
                && Objects.equals(maxLlmTpm, that.maxLlmTpm)
                && Objects.equals(monthTokens, that.monthTokens)
                && Objects.equals(name, that.name)
                && Objects.equals(offPeakOnly, that.offPeakOnly)
                && Objects.equals(scopes, that.scopes)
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
                name,
                offPeakOnly,
                scopes,
                slotTokens,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateApiKeyRequest{"
                + "defaultLane="
                + defaultLane
                + ", maxLlmRpm="
                + maxLlmRpm
                + ", maxLlmTpm="
                + maxLlmTpm
                + ", monthTokens="
                + monthTokens
                + ", name="
                + name
                + ", offPeakOnly="
                + offPeakOnly
                + ", scopes="
                + scopes
                + ", slotTokens="
                + slotTokens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateApiKeyRequest}. */
    public static final class Builder {
        private JsonField<String> defaultLane = JsonField.missing();
        private JsonField<Integer> maxLlmRpm = JsonField.missing();
        private JsonField<Long> maxLlmTpm = JsonField.missing();
        private JsonField<Long> monthTokens = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<Boolean> offPeakOnly = JsonField.missing();
        private JsonField<List<String>> scopes = JsonField.missing();
        private JsonField<Long> slotTokens = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The lane (<code>interactive</code> or <code>batch</code>) the key's calls take when the
         * call names none.
         *
         * @param defaultLane the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultLane(String defaultLane) {
            this.defaultLane = JsonField.ofNullable(defaultLane);
            return this;
        }

        /**
         * This organization's own requests-per-minute ceiling for the key.
         *
         * @param maxLlmRpm the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxLlmRpm(Integer maxLlmRpm) {
            this.maxLlmRpm = JsonField.ofNullable(maxLlmRpm);
            return this;
        }

        /**
         * This organization's own tokens-per-minute ceiling for the key.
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
         * The new name. A key cannot lose its name: <code>null</code> is refused (400), and so is a
         * name reserved for keys the platform manages. A key the platform manages (<code>managed
         * </code> on the key) cannot be renamed (409).
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * Refuse the key outside the off-peak windows. A flag has no "removed" state: <code>null
         * </code> reads as omitted.
         *
         * @param offPeakOnly the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offPeakOnly(Boolean offPeakOnly) {
            this.offPeakOnly = JsonField.ofNullable(offPeakOnly);
            return this;
        }

        /**
         * What the key may call, replacing the whole list: <code>model:*</code> or <code>
         * model:&lt;name&gt;</code> for models, <code>mcp:&lt;server&gt;</code> or <code>
         * mcp:&lt;server&gt;/&lt;tool&gt;</code> for tool servers. A key cannot have none: <code>
         * null</code> and an empty list are refused (400). Every tool server named needs <code>
         * mcp_server:invoke</code> on it (403 without it). Refused for a managed key (409), like
         * <code>name</code>.
         *
         * @param scopes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopes(List<String> scopes) {
            this.scopes = JsonField.ofNullable(Utils.mutableList(scopes));
            return this;
        }

        /**
         * Adds an item to {@code scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopesItem(String item) {
            List<String> items = this.scopes.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.scopes = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Tokens this organization key may count per 2h slot, stored as the organization's own
         * <code>api_key</code> budget. Same rules as on creation; <code>null</code> removes it, on
         * a personal key too.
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
         * The {@code UpdateApiKeyRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateApiKeyRequest build() {
            return new UpdateApiKeyRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateApiKeyRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateApiKeyRequest fromJson(String json) {
        return Utils.parse(json, UpdateApiKeyRequest.class);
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
