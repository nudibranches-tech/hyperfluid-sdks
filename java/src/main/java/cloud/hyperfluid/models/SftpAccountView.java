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
public final class SftpAccountView {
    @JsonProperty("access")
    private SftpAccess access;

    @JsonProperty("allowed_source_cidrs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> allowedSourceCidrs = JsonField.missing();

    @JsonProperty("authorized_keys")
    private List<SftpKeyView> authorizedKeys;

    @JsonProperty("bucket")
    private String bucket;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("login")
    private String login;

    @JsonProperty("prefix")
    private String prefix;

    @JsonProperty("service_account_id")
    private UUID serviceAccountId;

    @JsonProperty("source_restriction_unenforceable")
    private Boolean sourceRestrictionUnenforceable;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpAccountView() {}

    private SftpAccountView(Builder builder) {
        this.access = builder.access;
        this.allowedSourceCidrs = builder.allowedSourceCidrs.map(Utils::copyList);
        this.authorizedKeys = Utils.copyList(builder.authorizedKeys);
        this.bucket = builder.bucket;
        this.createdAt = builder.createdAt;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.login = builder.login;
        this.prefix = builder.prefix;
        this.serviceAccountId = builder.serviceAccountId;
        this.sourceRestrictionUnenforceable = builder.sourceRestrictionUnenforceable;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpAccountView}.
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
        builder.access = access;
        builder.allowedSourceCidrs = allowedSourceCidrs.map(Utils::mutableList);
        builder.authorizedKeys = Utils.mutableList(authorizedKeys);
        builder.bucket = bucket;
        builder.createdAt = createdAt;
        builder.harborId = harborId;
        builder.id = id;
        builder.login = login;
        builder.prefix = prefix;
        builder.serviceAccountId = serviceAccountId;
        builder.sourceRestrictionUnenforceable = sourceRestrictionUnenforceable;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, never null
     */
    public SftpAccess access() {
        return Utils.required(access, "access");
    }

    /**
     * Absent: no source restriction. An empty list: no source is allowed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> allowedSourceCidrs() {
        return allowedSourceCidrs.asOptional();
    }

    /**
     * The {@code authorized_keys} property.
     *
     * @return the value, never null
     */
    public List<SftpKeyView> authorizedKeys() {
        return Utils.required(authorizedKeys, "authorized_keys");
    }

    /**
     * The bucket's name in the environment (its <code>HFBucket</code> name).
     *
     * @return the value, never null
     */
    public String bucket() {
        return Utils.required(bucket, "bucket");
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
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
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
     * The SSH login name.
     *
     * @return the value, never null
     */
    public String login() {
        return Utils.required(login, "login");
    }

    /**
     * Empty, or <code>/</code>-terminated: the directory the login lands in.
     *
     * @return the value, never null
     */
    public String prefix() {
        return Utils.required(prefix, "prefix");
    }

    /**
     * The console-managed service account that holds the account's grants.
     *
     * @return the value, never null
     */
    public UUID serviceAccountId() {
        return Utils.required(serviceAccountId, "service_account_id");
    }

    /**
     * The account has a source restriction that the SFTP front of its bucket's storage zone cannot
     * check (client address <code>untrusted</code>, or not published yet): every login of the
     * account is refused until the site's datapath preserves the client address. The restriction is
     * kept as set, never stripped, since dropping it would widen access.
     *
     * @return the value, never null
     */
    public Boolean sourceRestrictionUnenforceable() {
        return Utils.required(sourceRestrictionUnenforceable, "source_restriction_unenforceable");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        SftpAccountView that = (SftpAccountView) o;
        return Objects.equals(access, that.access)
                && Objects.equals(allowedSourceCidrs, that.allowedSourceCidrs)
                && Objects.equals(authorizedKeys, that.authorizedKeys)
                && Objects.equals(bucket, that.bucket)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(login, that.login)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(
                        sourceRestrictionUnenforceable, that.sourceRestrictionUnenforceable)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                access,
                allowedSourceCidrs,
                authorizedKeys,
                bucket,
                createdAt,
                harborId,
                id,
                login,
                prefix,
                serviceAccountId,
                sourceRestrictionUnenforceable,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpAccountView{"
                + "access="
                + access
                + ", allowedSourceCidrs="
                + allowedSourceCidrs
                + ", authorizedKeys="
                + authorizedKeys
                + ", bucket="
                + bucket
                + ", createdAt="
                + createdAt
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", login="
                + login
                + ", prefix="
                + prefix
                + ", serviceAccountId="
                + serviceAccountId
                + ", sourceRestrictionUnenforceable="
                + sourceRestrictionUnenforceable
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SftpAccountView}. */
    public static final class Builder {
        private SftpAccess access;
        private JsonField<List<String>> allowedSourceCidrs = JsonField.missing();
        private List<SftpKeyView> authorizedKeys;
        private String bucket;
        private OffsetDateTime createdAt;
        private UUID harborId;
        private UUID id;
        private String login;
        private String prefix;
        private UUID serviceAccountId;
        private Boolean sourceRestrictionUnenforceable;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value
         * @return this builder
         */
        public Builder access(SftpAccess access) {
            this.access = access;
            return this;
        }

        /**
         * Absent: no source restriction. An empty list: no source is allowed.
         *
         * @param allowedSourceCidrs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder allowedSourceCidrs(List<String> allowedSourceCidrs) {
            this.allowedSourceCidrs = JsonField.ofNullable(Utils.mutableList(allowedSourceCidrs));
            return this;
        }

        /**
         * Adds an item to {@code allowed_source_cidrs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedSourceCidrsItem(String item) {
            List<String> items = this.allowedSourceCidrs.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.allowedSourceCidrs = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code authorized_keys} property.
         *
         * @param authorizedKeys the value
         * @return this builder
         */
        public Builder authorizedKeys(List<SftpKeyView> authorizedKeys) {
            this.authorizedKeys = Utils.mutableList(authorizedKeys);
            return this;
        }

        /**
         * Adds an item to {@code authorized_keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAuthorizedKeysItem(SftpKeyView item) {
            if (this.authorizedKeys == null) {
                this.authorizedKeys = new ArrayList<>();
            }
            this.authorizedKeys.add(item);
            return this;
        }

        /**
         * The bucket's name in the environment (its <code>HFBucket</code> name).
         *
         * @param bucket the value
         * @return this builder
         */
        public Builder bucket(String bucket) {
            this.bucket = bucket;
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
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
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
         * The SSH login name.
         *
         * @param login the value
         * @return this builder
         */
        public Builder login(String login) {
            this.login = login;
            return this;
        }

        /**
         * Empty, or <code>/</code>-terminated: the directory the login lands in.
         *
         * @param prefix the value
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = prefix;
            return this;
        }

        /**
         * The console-managed service account that holds the account's grants.
         *
         * @param serviceAccountId the value
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = serviceAccountId;
            return this;
        }

        /**
         * The account has a source restriction that the SFTP front of its bucket's storage zone
         * cannot check (client address <code>untrusted</code>, or not published yet): every login
         * of the account is refused until the site's datapath preserves the client address. The
         * restriction is kept as set, never stripped, since dropping it would widen access.
         *
         * @param sourceRestrictionUnenforceable the value
         * @return this builder
         */
        public Builder sourceRestrictionUnenforceable(Boolean sourceRestrictionUnenforceable) {
            this.sourceRestrictionUnenforceable = sourceRestrictionUnenforceable;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code SftpAccountView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpAccountView build() {
            Utils.checkRequired(access, "access");
            Utils.checkRequired(authorizedKeys, "authorized_keys");
            Utils.checkRequired(bucket, "bucket");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(login, "login");
            Utils.checkRequired(prefix, "prefix");
            Utils.checkRequired(serviceAccountId, "service_account_id");
            Utils.checkRequired(sourceRestrictionUnenforceable, "source_restriction_unenforceable");
            Utils.checkRequired(updatedAt, "updated_at");
            return new SftpAccountView(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpAccountView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpAccountView fromJson(String json) {
        return Utils.parse(json, SftpAccountView.class);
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
