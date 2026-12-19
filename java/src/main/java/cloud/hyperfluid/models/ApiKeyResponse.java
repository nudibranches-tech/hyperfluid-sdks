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

import java.time.OffsetDateTime;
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
public final class ApiKeyResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    private UUID createdBy;

    @JsonProperty("data_tags")
    private List<String> dataTags;

    @JsonProperty("default_lane")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> defaultLane = JsonField.missing();

    @JsonProperty("effective_max_llm_rpm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> effectiveMaxLlmRpm = JsonField.missing();

    @JsonProperty("effective_max_llm_tpm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> effectiveMaxLlmTpm = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("key_prefix")
    private String keyPrefix;

    @JsonProperty("last_used_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastUsedAt = JsonField.missing();

    @JsonProperty("managed")
    private Boolean managed;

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
    private Boolean offPeakOnly;

    @JsonProperty("owner_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ownerName = JsonField.missing();

    @JsonProperty("personal")
    private Boolean personal;

    @JsonProperty("platform_max_llm_rpm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> platformMaxLlmRpm = JsonField.missing();

    @JsonProperty("platform_max_llm_tpm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> platformMaxLlmTpm = JsonField.missing();

    @JsonProperty("scopes")
    private List<String> scopes;

    @JsonProperty("slot_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> slotTokens = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApiKeyResponse() {}

    private ApiKeyResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.dataTags = Utils.copyList(builder.dataTags);
        this.defaultLane = builder.defaultLane;
        this.effectiveMaxLlmRpm = builder.effectiveMaxLlmRpm;
        this.effectiveMaxLlmTpm = builder.effectiveMaxLlmTpm;
        this.expiresAt = builder.expiresAt;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.keyPrefix = builder.keyPrefix;
        this.lastUsedAt = builder.lastUsedAt;
        this.managed = builder.managed;
        this.maxLlmRpm = builder.maxLlmRpm;
        this.maxLlmTpm = builder.maxLlmTpm;
        this.monthTokens = builder.monthTokens;
        this.name = builder.name;
        this.offPeakOnly = builder.offPeakOnly;
        this.ownerName = builder.ownerName;
        this.personal = builder.personal;
        this.platformMaxLlmRpm = builder.platformMaxLlmRpm;
        this.platformMaxLlmTpm = builder.platformMaxLlmTpm;
        this.scopes = Utils.copyList(builder.scopes);
        this.slotTokens = builder.slotTokens;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApiKeyResponse}.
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
        builder.createdAt = createdAt;
        builder.createdBy = createdBy;
        builder.dataTags = Utils.mutableList(dataTags);
        builder.defaultLane = defaultLane;
        builder.effectiveMaxLlmRpm = effectiveMaxLlmRpm;
        builder.effectiveMaxLlmTpm = effectiveMaxLlmTpm;
        builder.expiresAt = expiresAt;
        builder.harborId = harborId;
        builder.id = id;
        builder.keyPrefix = keyPrefix;
        builder.lastUsedAt = lastUsedAt;
        builder.managed = managed;
        builder.maxLlmRpm = maxLlmRpm;
        builder.maxLlmTpm = maxLlmTpm;
        builder.monthTokens = monthTokens;
        builder.name = name;
        builder.offPeakOnly = offPeakOnly;
        builder.ownerName = ownerName;
        builder.personal = personal;
        builder.platformMaxLlmRpm = platformMaxLlmRpm;
        builder.platformMaxLlmTpm = platformMaxLlmTpm;
        builder.scopes = Utils.mutableList(scopes);
        builder.slotTokens = slotTokens;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The Keycloak subject of the member who created the key. Only the creator may ask for a higher
     * limit on it (ADR-0077, <code>API_KEY_NOT_OWNED</code>), so the console compares it with the
     * reader's.
     *
     * @return the value, never null
     */
    public UUID createdBy() {
        return Utils.required(createdBy, "created_by");
    }

    /**
     * The data tags bound to the key at creation (ADR-0098). Fixed for the life of the key.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> dataTags() {
        return Optional.ofNullable(dataTags);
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
     * What the gateway enforces: the tighter of the two above, per axis.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> effectiveMaxLlmRpm() {
        return effectiveMaxLlmRpm.asOptional();
    }

    /**
     * The {@code effective_max_llm_tpm} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> effectiveMaxLlmTpm() {
        return effectiveMaxLlmTpm.asOptional();
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The environment the key is bound to (ADR-0084 D14). Absent: the key counts under the <code>
     * unassigned</code> environment.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code key_prefix} property.
     *
     * @return the value, never null
     */
    public String keyPrefix() {
        return Utils.required(keyPrefix, "key_prefix");
    }

    /**
     * The {@code last_used_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastUsedAt() {
        return lastUsedAt.asOptional();
    }

    /**
     * The platform minted this key and finds it again by its name (a workstation's, an agent's, a
     * pipeline's...): the name cannot be changed.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> managed() {
        return Optional.ofNullable(managed);
    }

    /**
     * This organization's own ceilings for this key (ADR-0040), editable here.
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
     * The organization's own month budget on this key, in counted tokens.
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
     * The key is refused outside the off-peak windows. The key's own flag: a pipeline's
     * restriction, which a tenant cannot change, is not shown here.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> offPeakOnly() {
        return Optional.ofNullable(offPeakOnly);
    }

    /**
     * The creator's name on the organization listing; <code>None</code> there when no member of the
     * organization holds that subject or has a name, and on every other response.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ownerName() {
        return ownerName.asOptional();
    }

    /**
     * A personal key acts for its creator: its traffic also counts against their user token budget.
     * An organization key is limited on its own.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> personal() {
        return Optional.ofNullable(personal);
    }

    /**
     * The platform admin's cap on this key. Read-only for the tenant, and shown rather than hidden:
     * a key silently capped below what its owner set would produce refusals nobody in the org could
     * explain.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> platformMaxLlmRpm() {
        return platformMaxLlmRpm.asOptional();
    }

    /**
     * The {@code platform_max_llm_tpm} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> platformMaxLlmTpm() {
        return platformMaxLlmTpm.asOptional();
    }

    /**
     * The {@code scopes} property.
     *
     * @return the value, never null
     */
    public List<String> scopes() {
        return Utils.required(scopes, "scopes");
    }

    /**
     * The organization's own slot budget on this key, in counted tokens.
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
        ApiKeyResponse that = (ApiKeyResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(dataTags, that.dataTags)
                && Objects.equals(defaultLane, that.defaultLane)
                && Objects.equals(effectiveMaxLlmRpm, that.effectiveMaxLlmRpm)
                && Objects.equals(effectiveMaxLlmTpm, that.effectiveMaxLlmTpm)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(keyPrefix, that.keyPrefix)
                && Objects.equals(lastUsedAt, that.lastUsedAt)
                && Objects.equals(managed, that.managed)
                && Objects.equals(maxLlmRpm, that.maxLlmRpm)
                && Objects.equals(maxLlmTpm, that.maxLlmTpm)
                && Objects.equals(monthTokens, that.monthTokens)
                && Objects.equals(name, that.name)
                && Objects.equals(offPeakOnly, that.offPeakOnly)
                && Objects.equals(ownerName, that.ownerName)
                && Objects.equals(personal, that.personal)
                && Objects.equals(platformMaxLlmRpm, that.platformMaxLlmRpm)
                && Objects.equals(platformMaxLlmTpm, that.platformMaxLlmTpm)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(slotTokens, that.slotTokens)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                createdBy,
                dataTags,
                defaultLane,
                effectiveMaxLlmRpm,
                effectiveMaxLlmTpm,
                expiresAt,
                harborId,
                id,
                keyPrefix,
                lastUsedAt,
                managed,
                maxLlmRpm,
                maxLlmTpm,
                monthTokens,
                name,
                offPeakOnly,
                ownerName,
                personal,
                platformMaxLlmRpm,
                platformMaxLlmTpm,
                scopes,
                slotTokens,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ApiKeyResponse{"
                + "createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", dataTags="
                + dataTags
                + ", defaultLane="
                + defaultLane
                + ", effectiveMaxLlmRpm="
                + effectiveMaxLlmRpm
                + ", effectiveMaxLlmTpm="
                + effectiveMaxLlmTpm
                + ", expiresAt="
                + expiresAt
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", keyPrefix="
                + keyPrefix
                + ", lastUsedAt="
                + lastUsedAt
                + ", managed="
                + managed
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
                + ", ownerName="
                + ownerName
                + ", personal="
                + personal
                + ", platformMaxLlmRpm="
                + platformMaxLlmRpm
                + ", platformMaxLlmTpm="
                + platformMaxLlmTpm
                + ", scopes="
                + scopes
                + ", slotTokens="
                + slotTokens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApiKeyResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private UUID createdBy;
        private List<String> dataTags;
        private JsonField<String> defaultLane = JsonField.missing();
        private JsonField<Integer> effectiveMaxLlmRpm = JsonField.missing();
        private JsonField<Long> effectiveMaxLlmTpm = JsonField.missing();
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<UUID> harborId = JsonField.missing();
        private UUID id;
        private String keyPrefix;
        private JsonField<OffsetDateTime> lastUsedAt = JsonField.missing();
        private Boolean managed;
        private JsonField<Integer> maxLlmRpm = JsonField.missing();
        private JsonField<Long> maxLlmTpm = JsonField.missing();
        private JsonField<Long> monthTokens = JsonField.missing();
        private String name;
        private Boolean offPeakOnly;
        private JsonField<String> ownerName = JsonField.missing();
        private Boolean personal;
        private JsonField<Integer> platformMaxLlmRpm = JsonField.missing();
        private JsonField<Long> platformMaxLlmTpm = JsonField.missing();
        private List<String> scopes;
        private JsonField<Long> slotTokens = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The Keycloak subject of the member who created the key. Only the creator may ask for a
         * higher limit on it (ADR-0077, <code>API_KEY_NOT_OWNED</code>), so the console compares it
         * with the reader's.
         *
         * @param createdBy the value
         * @return this builder
         */
        public Builder createdBy(UUID createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * The data tags bound to the key at creation (ADR-0098). Fixed for the life of the key.
         *
         * @param dataTags the value
         * @return this builder
         */
        public Builder dataTags(List<String> dataTags) {
            this.dataTags = Utils.mutableList(dataTags);
            return this;
        }

        /**
         * Adds an item to {@code data_tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataTagsItem(String item) {
            if (this.dataTags == null) {
                this.dataTags = new ArrayList<>();
            }
            this.dataTags.add(item);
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
         * What the gateway enforces: the tighter of the two above, per axis.
         *
         * @param effectiveMaxLlmRpm the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveMaxLlmRpm(Integer effectiveMaxLlmRpm) {
            this.effectiveMaxLlmRpm = JsonField.ofNullable(effectiveMaxLlmRpm);
            return this;
        }

        /**
         * The {@code effective_max_llm_tpm} property.
         *
         * @param effectiveMaxLlmTpm the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveMaxLlmTpm(Long effectiveMaxLlmTpm) {
            this.effectiveMaxLlmTpm = JsonField.ofNullable(effectiveMaxLlmTpm);
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The environment the key is bound to (ADR-0084 D14). Absent: the key counts under the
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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code key_prefix} property.
         *
         * @param keyPrefix the value
         * @return this builder
         */
        public Builder keyPrefix(String keyPrefix) {
            this.keyPrefix = keyPrefix;
            return this;
        }

        /**
         * The {@code last_used_at} property.
         *
         * @param lastUsedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastUsedAt(OffsetDateTime lastUsedAt) {
            this.lastUsedAt = JsonField.ofNullable(lastUsedAt);
            return this;
        }

        /**
         * The platform minted this key and finds it again by its name (a workstation's, an agent's,
         * a pipeline's...): the name cannot be changed.
         *
         * @param managed the value
         * @return this builder
         */
        public Builder managed(Boolean managed) {
            this.managed = managed;
            return this;
        }

        /**
         * This organization's own ceilings for this key (ADR-0040), editable here.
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
         * The organization's own month budget on this key, in counted tokens.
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
         * The key is refused outside the off-peak windows. The key's own flag: a pipeline's
         * restriction, which a tenant cannot change, is not shown here.
         *
         * @param offPeakOnly the value
         * @return this builder
         */
        public Builder offPeakOnly(Boolean offPeakOnly) {
            this.offPeakOnly = offPeakOnly;
            return this;
        }

        /**
         * The creator's name on the organization listing; <code>None</code> there when no member of
         * the organization holds that subject or has a name, and on every other response.
         *
         * @param ownerName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerName(String ownerName) {
            this.ownerName = JsonField.ofNullable(ownerName);
            return this;
        }

        /**
         * A personal key acts for its creator: its traffic also counts against their user token
         * budget. An organization key is limited on its own.
         *
         * @param personal the value
         * @return this builder
         */
        public Builder personal(Boolean personal) {
            this.personal = personal;
            return this;
        }

        /**
         * The platform admin's cap on this key. Read-only for the tenant, and shown rather than
         * hidden: a key silently capped below what its owner set would produce refusals nobody in
         * the org could explain.
         *
         * @param platformMaxLlmRpm the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder platformMaxLlmRpm(Integer platformMaxLlmRpm) {
            this.platformMaxLlmRpm = JsonField.ofNullable(platformMaxLlmRpm);
            return this;
        }

        /**
         * The {@code platform_max_llm_tpm} property.
         *
         * @param platformMaxLlmTpm the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder platformMaxLlmTpm(Long platformMaxLlmTpm) {
            this.platformMaxLlmTpm = JsonField.ofNullable(platformMaxLlmTpm);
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
         * The organization's own slot budget on this key, in counted tokens.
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
         * The {@code ApiKeyResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApiKeyResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(createdBy, "created_by");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(keyPrefix, "key_prefix");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(scopes, "scopes");
            return new ApiKeyResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApiKeyResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApiKeyResponse fromJson(String json) {
        return Utils.parse(json, ApiKeyResponse.class);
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
