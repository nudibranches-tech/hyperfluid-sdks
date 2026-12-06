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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateApiKeyRequest {
    @JsonProperty("expires_in_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> expiresInDays = JsonField.missing();

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("max_llm_rpm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxLlmRpm = JsonField.missing();

    @JsonProperty("max_llm_tpm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxLlmTpm = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("scopes")
    private List<String> scopes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateApiKeyRequest() {}

    private CreateApiKeyRequest(Builder builder) {
        this.expiresInDays = builder.expiresInDays;
        this.harborId = builder.harborId;
        this.maxLlmRpm = builder.maxLlmRpm;
        this.maxLlmTpm = builder.maxLlmTpm;
        this.name = builder.name;
        this.scopes = Utils.copyList(builder.scopes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateApiKeyRequest}.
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
        builder.expiresInDays = expiresInDays;
        builder.harborId = harborId;
        builder.maxLlmRpm = maxLlmRpm;
        builder.maxLlmTpm = maxLlmTpm;
        builder.name = name;
        builder.scopes = Utils.mutableList(scopes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code expires_in_days} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> expiresInDays() {
        return expiresInDays.asOptional();
    }

    /**
     * The environment (harbor) the key is bound to, for the LLM token budgets (ADR-0084 D14). It
     * must belong to the organization, is fixed at creation, and is REQUIRED once the organization
     * has an environment-scoped token budget: an unbound key would otherwise be a way out of it.
     * Absent on an organization with no such budget: the key counts under the <code>unassigned
     * </code> environment.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * Optional per-key inference rate ceilings (ADR-0040) — how much of the organization's own rate
     * this key may use. Absent = no key-level ceiling; the org's ceiling and the platform policy
     * still apply.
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code scopes} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> scopes() {
        return Optional.ofNullable(scopes);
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
        CreateApiKeyRequest that = (CreateApiKeyRequest) o;
        return Objects.equals(expiresInDays, that.expiresInDays)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(maxLlmRpm, that.maxLlmRpm)
                && Objects.equals(maxLlmTpm, that.maxLlmTpm)
                && Objects.equals(name, that.name)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                expiresInDays, harborId, maxLlmRpm, maxLlmTpm, name, scopes, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateApiKeyRequest{"
                + "expiresInDays="
                + expiresInDays
                + ", harborId="
                + harborId
                + ", maxLlmRpm="
                + maxLlmRpm
                + ", maxLlmTpm="
                + maxLlmTpm
                + ", name="
                + name
                + ", scopes="
                + scopes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateApiKeyRequest}. */
    public static final class Builder {
        private JsonField<Integer> expiresInDays = JsonField.missing();
        private JsonField<UUID> harborId = JsonField.missing();
        private JsonField<Integer> maxLlmRpm = JsonField.missing();
        private JsonField<Long> maxLlmTpm = JsonField.missing();
        private String name;
        private List<String> scopes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code expires_in_days} property.
         *
         * @param expiresInDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresInDays(Integer expiresInDays) {
            this.expiresInDays = JsonField.ofNullable(expiresInDays);
            return this;
        }

        /**
         * The environment (harbor) the key is bound to, for the LLM token budgets (ADR-0084 D14).
         * It must belong to the organization, is fixed at creation, and is REQUIRED once the
         * organization has an environment-scoped token budget: an unbound key would otherwise be a
         * way out of it. Absent on an organization with no such budget: the key counts under the
         * <code>unassigned</code> environment.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * Optional per-key inference rate ceilings (ADR-0040) — how much of the organization's own
         * rate this key may use. Absent = no key-level ceiling; the org's ceiling and the platform
         * policy still apply.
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
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code scopes} property.
         *
         * @param scopes the value
         * @return this builder
         */
        public Builder scopes(List<String> scopes) {
            this.scopes = Utils.mutableList(scopes);
            return this;
        }

        /**
         * Adds an item to {@code scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopesItem(String item) {
            if (this.scopes == null) {
                this.scopes = new ArrayList<>();
            }
            this.scopes.add(item);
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
         * The {@code CreateApiKeyRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateApiKeyRequest build() {
            Utils.checkRequired(name, "name");
            return new CreateApiKeyRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateApiKeyRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateApiKeyRequest fromJson(String json) {
        return Utils.parse(json, CreateApiKeyRequest.class);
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
