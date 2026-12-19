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
    @JsonProperty("data_tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> dataTags = JsonField.missing();

    @JsonProperty("default_lane")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> defaultLane = JsonField.missing();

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

    @JsonProperty("month_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> monthTokens = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("off_peak_only")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> offPeakOnly = JsonField.missing();

    @JsonProperty("personal")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> personal = JsonField.missing();

    @JsonProperty("scopes")
    private List<String> scopes;

    @JsonProperty("slot_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> slotTokens = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateApiKeyRequest() {}

    private CreateApiKeyRequest(Builder builder) {
        this.dataTags = builder.dataTags.map(Utils::copyList);
        this.defaultLane = builder.defaultLane;
        this.expiresInDays = builder.expiresInDays;
        this.harborId = builder.harborId;
        this.maxLlmRpm = builder.maxLlmRpm;
        this.maxLlmTpm = builder.maxLlmTpm;
        this.monthTokens = builder.monthTokens;
        this.name = builder.name;
        this.offPeakOnly = builder.offPeakOnly;
        this.personal = builder.personal;
        this.scopes = Utils.copyList(builder.scopes);
        this.slotTokens = builder.slotTokens;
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
        builder.dataTags = dataTags.map(Utils::mutableList);
        builder.defaultLane = defaultLane;
        builder.expiresInDays = expiresInDays;
        builder.harborId = harborId;
        builder.maxLlmRpm = maxLlmRpm;
        builder.maxLlmTpm = maxLlmTpm;
        builder.monthTokens = monthTokens;
        builder.name = name;
        builder.offPeakOnly = offPeakOnly;
        builder.personal = personal;
        builder.scopes = Utils.mutableList(scopes);
        builder.slotTokens = slotTokens;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Data tags bound to the key (ADR-0098), for example <code>sante</code>: every call made with
     * the key is served only by sites that meet what the tag requires. Each matches <code>
     * ^[a-z0-9][a-z0-9-]{0,31}$</code>, at most 8. Needs the <code>api_key:set_data_tags</code>
     * permission (403 without it). Whether a tag exists is the gateway's to say: an unknown tag
     * answers <code>400 unknown_data_tag</code> on the first call. Absent or empty: no tag.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> dataTags() {
        return dataTags.asOptional();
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
     * Tokens the key may count per calendar month. Same rules as <code>slot_tokens</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> monthTokens() {
        return monthTokens.asOptional();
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
     * Refuse the key outside the off-peak windows.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> offPeakOnly() {
        return offPeakOnly.asOptional();
    }

    /**
     * A personal key acts for the user creating it: its traffic also counts against their user
     * token budget. <code>false</code>: an organization key, for an application, limited on its
     * own, which needs <code>api_key:create_organization_key</code>. Absent: personal for a user,
     * organization for a service account (which cannot hold a personal key).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> personal() {
        return personal.asOptional();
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
     * Tokens an organization key may count per 2h slot, stored as the organization's own <code>
     * api_key</code> budget (ADR-0084). Positive, not above the contract, its environment's budget
     * nor the organization budget. Refused on a personal key, which draws on its owner's user
     * limit.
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
        CreateApiKeyRequest that = (CreateApiKeyRequest) o;
        return Objects.equals(dataTags, that.dataTags)
                && Objects.equals(defaultLane, that.defaultLane)
                && Objects.equals(expiresInDays, that.expiresInDays)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(maxLlmRpm, that.maxLlmRpm)
                && Objects.equals(maxLlmTpm, that.maxLlmTpm)
                && Objects.equals(monthTokens, that.monthTokens)
                && Objects.equals(name, that.name)
                && Objects.equals(offPeakOnly, that.offPeakOnly)
                && Objects.equals(personal, that.personal)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(slotTokens, that.slotTokens)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                dataTags,
                defaultLane,
                expiresInDays,
                harborId,
                maxLlmRpm,
                maxLlmTpm,
                monthTokens,
                name,
                offPeakOnly,
                personal,
                scopes,
                slotTokens,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateApiKeyRequest{"
                + "dataTags="
                + dataTags
                + ", defaultLane="
                + defaultLane
                + ", expiresInDays="
                + expiresInDays
                + ", harborId="
                + harborId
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
                + ", personal="
                + personal
                + ", scopes="
                + scopes
                + ", slotTokens="
                + slotTokens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateApiKeyRequest}. */
    public static final class Builder {
        private JsonField<List<String>> dataTags = JsonField.missing();
        private JsonField<String> defaultLane = JsonField.missing();
        private JsonField<Integer> expiresInDays = JsonField.missing();
        private JsonField<UUID> harborId = JsonField.missing();
        private JsonField<Integer> maxLlmRpm = JsonField.missing();
        private JsonField<Long> maxLlmTpm = JsonField.missing();
        private JsonField<Long> monthTokens = JsonField.missing();
        private String name;
        private JsonField<Boolean> offPeakOnly = JsonField.missing();
        private JsonField<Boolean> personal = JsonField.missing();
        private List<String> scopes;
        private JsonField<Long> slotTokens = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Data tags bound to the key (ADR-0098), for example <code>sante</code>: every call made
         * with the key is served only by sites that meet what the tag requires. Each matches <code>
         * ^[a-z0-9][a-z0-9-]{0,31}$</code>, at most 8. Needs the <code>api_key:set_data_tags</code>
         * permission (403 without it). Whether a tag exists is the gateway's to say: an unknown tag
         * answers <code>400 unknown_data_tag</code> on the first call. Absent or empty: no tag.
         *
         * @param dataTags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataTags(List<String> dataTags) {
            this.dataTags = JsonField.ofNullable(Utils.mutableList(dataTags));
            return this;
        }

        /**
         * Adds an item to {@code data_tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataTagsItem(String item) {
            List<String> items = this.dataTags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.dataTags = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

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
         * Tokens the key may count per calendar month. Same rules as <code>slot_tokens</code>.
         *
         * @param monthTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder monthTokens(Long monthTokens) {
            this.monthTokens = JsonField.ofNullable(monthTokens);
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
         * Refuse the key outside the off-peak windows.
         *
         * @param offPeakOnly the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offPeakOnly(Boolean offPeakOnly) {
            this.offPeakOnly = JsonField.ofNullable(offPeakOnly);
            return this;
        }

        /**
         * A personal key acts for the user creating it: its traffic also counts against their user
         * token budget. <code>false</code>: an organization key, for an application, limited on its
         * own, which needs <code>api_key:create_organization_key</code>. Absent: personal for a
         * user, organization for a service account (which cannot hold a personal key).
         *
         * @param personal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder personal(Boolean personal) {
            this.personal = JsonField.ofNullable(personal);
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
         * Tokens an organization key may count per 2h slot, stored as the organization's own <code>
         * api_key</code> budget (ADR-0084). Positive, not above the contract, its environment's
         * budget nor the organization budget. Refused on a personal key, which draws on its owner's
         * user limit.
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
