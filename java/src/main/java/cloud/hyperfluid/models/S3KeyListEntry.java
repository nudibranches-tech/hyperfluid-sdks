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
public final class S3KeyListEntry {
    @JsonProperty("access_key_id")
    private String accessKeyId;

    @JsonProperty("active")
    private Boolean active;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("is_generated")
    private Boolean isGenerated;

    @JsonProperty("is_platform_managed")
    private Boolean isPlatformManaged;

    @JsonProperty("key_epoch")
    private Integer keyEpoch;

    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> label = JsonField.missing();

    @JsonProperty("permissions")
    private List<String> permissions;

    @JsonProperty("revoked_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> revokedAt = JsonField.missing();

    @JsonProperty("scopes")
    private List<String> scopes;

    @JsonProperty("service_account_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> serviceAccountId = JsonField.missing();

    @JsonProperty("subject")
    private String subject;

    @JsonProperty("tenant")
    private String tenant;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private S3KeyListEntry() {}

    private S3KeyListEntry(Builder builder) {
        this.accessKeyId = builder.accessKeyId;
        this.active = builder.active;
        this.createdAt = builder.createdAt;
        this.id = builder.id;
        this.isGenerated = builder.isGenerated;
        this.isPlatformManaged = builder.isPlatformManaged;
        this.keyEpoch = builder.keyEpoch;
        this.label = builder.label;
        this.permissions = Utils.copyList(builder.permissions);
        this.revokedAt = builder.revokedAt;
        this.scopes = Utils.copyList(builder.scopes);
        this.serviceAccountId = builder.serviceAccountId;
        this.subject = builder.subject;
        this.tenant = builder.tenant;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code S3KeyListEntry}.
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
        builder.accessKeyId = accessKeyId;
        builder.active = active;
        builder.createdAt = createdAt;
        builder.id = id;
        builder.isGenerated = isGenerated;
        builder.isPlatformManaged = isPlatformManaged;
        builder.keyEpoch = keyEpoch;
        builder.label = label;
        builder.permissions = Utils.mutableList(permissions);
        builder.revokedAt = revokedAt;
        builder.scopes = Utils.mutableList(scopes);
        builder.serviceAccountId = serviceAccountId;
        builder.subject = subject;
        builder.tenant = tenant;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access_key_id} property.
     *
     * @return the value, never null
     */
    public String accessKeyId() {
        return Utils.required(accessKeyId, "access_key_id");
    }

    /**
     * The {@code active} property.
     *
     * @return the value, never null
     */
    public Boolean active() {
        return Utils.required(active, "active");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * <code>true</code> when the backing account was auto-generated by the scoped-key flow (client
     * id <code>s3key-…</code>), so it exists only to hold this key's grants and can be deleted
     * alongside the key. <code>false</code> for a customer's own account (the "for a service
     * account" path) or a key whose account was deleted.
     *
     * @return the value, never null
     */
    public Boolean isGenerated() {
        return Utils.required(isGenerated, "is_generated");
    }

    /**
     * <code>true</code> when the backing service account is platform-managed (e.g. the
     * backup/registry/dag-sync identities the platform provisions). Such a key is shown for audit
     * but is not the customer's to revoke or rotate — that is the platform's lifecycle. <code>false
     * </code> when the account is customer-owned, or has outlived (its account was deleted).
     *
     * @return the value, never null
     */
    public Boolean isPlatformManaged() {
        return Utils.required(isPlatformManaged, "is_platform_managed");
    }

    /**
     * The {@code key_epoch} property.
     *
     * @return the value, never null
     */
    public Integer keyEpoch() {
        return Utils.required(keyEpoch, "key_epoch");
    }

    /**
     * The {@code label} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> label() {
        return label.asOptional();
    }

    /**
     * Distinct bucket permission keys (e.g. <code>bucket:read_objects</code>) granted at those
     * scopes. Same emptiness rules as <code>scopes</code>.
     *
     * @return the value, never null
     */
    public List<String> permissions() {
        return Utils.required(permissions, "permissions");
    }

    /**
     * The {@code revoked_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> revokedAt() {
        return revokedAt.asOptional();
    }

    /**
     * Distinct bucket-grant <code>scope_path</code>s held by the key's backing service account, at
     * the time of listing. Empty when the key has outlived its account (there is deliberately no FK
     * from the ledger to <code>service_accounts</code> — see <code>record_s3_long_lived_key</code>
     * ), or when the account holds no bucket grants (e.g. an org-wide grant, which is deliberately
     * excluded — see <code>list_s3_keys</code>).
     *
     * @return the value, never null
     */
    public List<String> scopes() {
        return Utils.required(scopes, "scopes");
    }

    /**
     * The backing service account's id, so the ledger can rotate the key (mint a successor for the
     * same account). <code>None</code> when the key has outlived its account, in which case it can
     * be revoked but not rotated.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> serviceAccountId() {
        return serviceAccountId.asOptional();
    }

    /**
     * The {@code subject} property.
     *
     * @return the value, never null
     */
    public String subject() {
        return Utils.required(subject, "subject");
    }

    /**
     * The {@code tenant} property.
     *
     * @return the value, never null
     */
    public String tenant() {
        return Utils.required(tenant, "tenant");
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
        S3KeyListEntry that = (S3KeyListEntry) o;
        return Objects.equals(accessKeyId, that.accessKeyId)
                && Objects.equals(active, that.active)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(id, that.id)
                && Objects.equals(isGenerated, that.isGenerated)
                && Objects.equals(isPlatformManaged, that.isPlatformManaged)
                && Objects.equals(keyEpoch, that.keyEpoch)
                && Objects.equals(label, that.label)
                && Objects.equals(permissions, that.permissions)
                && Objects.equals(revokedAt, that.revokedAt)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(subject, that.subject)
                && Objects.equals(tenant, that.tenant)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessKeyId,
                active,
                createdAt,
                id,
                isGenerated,
                isPlatformManaged,
                keyEpoch,
                label,
                permissions,
                revokedAt,
                scopes,
                serviceAccountId,
                subject,
                tenant,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "S3KeyListEntry{"
                + "accessKeyId="
                + accessKeyId
                + ", active="
                + active
                + ", createdAt="
                + createdAt
                + ", id="
                + id
                + ", isGenerated="
                + isGenerated
                + ", isPlatformManaged="
                + isPlatformManaged
                + ", keyEpoch="
                + keyEpoch
                + ", label="
                + label
                + ", permissions="
                + permissions
                + ", revokedAt="
                + revokedAt
                + ", scopes="
                + scopes
                + ", serviceAccountId="
                + serviceAccountId
                + ", subject="
                + subject
                + ", tenant="
                + tenant
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link S3KeyListEntry}. */
    public static final class Builder {
        private String accessKeyId;
        private Boolean active;
        private OffsetDateTime createdAt;
        private UUID id;
        private Boolean isGenerated;
        private Boolean isPlatformManaged;
        private Integer keyEpoch;
        private JsonField<String> label = JsonField.missing();
        private List<String> permissions;
        private JsonField<OffsetDateTime> revokedAt = JsonField.missing();
        private List<String> scopes;
        private JsonField<UUID> serviceAccountId = JsonField.missing();
        private String subject;
        private String tenant;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access_key_id} property.
         *
         * @param accessKeyId the value
         * @return this builder
         */
        public Builder accessKeyId(String accessKeyId) {
            this.accessKeyId = accessKeyId;
            return this;
        }

        /**
         * The {@code active} property.
         *
         * @param active the value
         * @return this builder
         */
        public Builder active(Boolean active) {
            this.active = active;
            return this;
        }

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
         * <code>true</code> when the backing account was auto-generated by the scoped-key flow
         * (client id <code>s3key-…</code>), so it exists only to hold this key's grants and can be
         * deleted alongside the key. <code>false</code> for a customer's own account (the "for a
         * service account" path) or a key whose account was deleted.
         *
         * @param isGenerated the value
         * @return this builder
         */
        public Builder isGenerated(Boolean isGenerated) {
            this.isGenerated = isGenerated;
            return this;
        }

        /**
         * <code>true</code> when the backing service account is platform-managed (e.g. the
         * backup/registry/dag-sync identities the platform provisions). Such a key is shown for
         * audit but is not the customer's to revoke or rotate — that is the platform's lifecycle.
         * <code>false</code> when the account is customer-owned, or has outlived (its account was
         * deleted).
         *
         * @param isPlatformManaged the value
         * @return this builder
         */
        public Builder isPlatformManaged(Boolean isPlatformManaged) {
            this.isPlatformManaged = isPlatformManaged;
            return this;
        }

        /**
         * The {@code key_epoch} property.
         *
         * @param keyEpoch the value
         * @return this builder
         */
        public Builder keyEpoch(Integer keyEpoch) {
            this.keyEpoch = keyEpoch;
            return this;
        }

        /**
         * The {@code label} property.
         *
         * @param label the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder label(String label) {
            this.label = JsonField.ofNullable(label);
            return this;
        }

        /**
         * Distinct bucket permission keys (e.g. <code>bucket:read_objects</code>) granted at those
         * scopes. Same emptiness rules as <code>scopes</code>.
         *
         * @param permissions the value
         * @return this builder
         */
        public Builder permissions(List<String> permissions) {
            this.permissions = Utils.mutableList(permissions);
            return this;
        }

        /**
         * Adds an item to {@code permissions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPermissionsItem(String item) {
            if (this.permissions == null) {
                this.permissions = new ArrayList<>();
            }
            this.permissions.add(item);
            return this;
        }

        /**
         * The {@code revoked_at} property.
         *
         * @param revokedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revokedAt(OffsetDateTime revokedAt) {
            this.revokedAt = JsonField.ofNullable(revokedAt);
            return this;
        }

        /**
         * Distinct bucket-grant <code>scope_path</code>s held by the key's backing service account,
         * at the time of listing. Empty when the key has outlived its account (there is
         * deliberately no FK from the ledger to <code>service_accounts</code> — see <code>
         * record_s3_long_lived_key</code>), or when the account holds no bucket grants (e.g. an
         * org-wide grant, which is deliberately excluded — see <code>list_s3_keys</code>).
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
         * The backing service account's id, so the ledger can rotate the key (mint a successor for
         * the same account). <code>None</code> when the key has outlived its account, in which case
         * it can be revoked but not rotated.
         *
         * @param serviceAccountId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = JsonField.ofNullable(serviceAccountId);
            return this;
        }

        /**
         * The {@code subject} property.
         *
         * @param subject the value
         * @return this builder
         */
        public Builder subject(String subject) {
            this.subject = subject;
            return this;
        }

        /**
         * The {@code tenant} property.
         *
         * @param tenant the value
         * @return this builder
         */
        public Builder tenant(String tenant) {
            this.tenant = tenant;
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
         * The {@code S3KeyListEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public S3KeyListEntry build() {
            Utils.checkRequired(accessKeyId, "access_key_id");
            Utils.checkRequired(active, "active");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(isGenerated, "is_generated");
            Utils.checkRequired(isPlatformManaged, "is_platform_managed");
            Utils.checkRequired(keyEpoch, "key_epoch");
            Utils.checkRequired(permissions, "permissions");
            Utils.checkRequired(scopes, "scopes");
            Utils.checkRequired(subject, "subject");
            Utils.checkRequired(tenant, "tenant");
            return new S3KeyListEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code S3KeyListEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static S3KeyListEntry fromJson(String json) {
        return Utils.parse(json, S3KeyListEntry.class);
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
