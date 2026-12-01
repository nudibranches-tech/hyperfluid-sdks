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

/**
 * An SFTP account was created, with its first keys.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpAccountCreatedLog {
    @JsonProperty("access")
    private SftpAccessSetting access;

    @JsonProperty("account_id")
    private UUID accountId;

    @JsonProperty("actor")
    private UUID actor;

    @JsonProperty("allowed_source_cidrs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> allowedSourceCidrs = JsonField.missing();

    @JsonProperty("bucket")
    private String bucket;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("key_fingerprints")
    private List<String> keyFingerprints;

    @JsonProperty("login")
    private String login;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("prefix")
    private String prefix;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpAccountCreatedLog() {}

    private SftpAccountCreatedLog(Builder builder) {
        this.access = builder.access;
        this.accountId = builder.accountId;
        this.actor = builder.actor;
        this.allowedSourceCidrs = builder.allowedSourceCidrs.map(Utils::copyList);
        this.bucket = builder.bucket;
        this.harborId = builder.harborId;
        this.keyFingerprints = Utils.copyList(builder.keyFingerprints);
        this.login = builder.login;
        this.organizationId = builder.organizationId;
        this.prefix = builder.prefix;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpAccountCreatedLog}.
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
        builder.accountId = accountId;
        builder.actor = actor;
        builder.allowedSourceCidrs = allowedSourceCidrs.map(Utils::mutableList);
        builder.bucket = bucket;
        builder.harborId = harborId;
        builder.keyFingerprints = Utils.mutableList(keyFingerprints);
        builder.login = login;
        builder.organizationId = organizationId;
        builder.prefix = prefix;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, never null
     */
    public SftpAccessSetting access() {
        return Utils.required(access, "access");
    }

    /**
     * The {@code account_id} property.
     *
     * @return the value, never null
     */
    public UUID accountId() {
        return Utils.required(accountId, "account_id");
    }

    /**
     * The caller's validated Keycloak subject, the same value as the entry's <code>oauth_id</code>.
     *
     * @return the value, never null
     */
    public UUID actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * <code>null</code>: no source restriction; <code>[]</code>: no source allowed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> allowedSourceCidrs() {
        return allowedSourceCidrs.asOptional();
    }

    /**
     * The {@code bucket} property.
     *
     * @return the value, never null
     */
    public String bucket() {
        return Utils.required(bucket, "bucket");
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
     * Fingerprints of the keys the account is created with.
     *
     * @return the value, never null
     */
    public List<String> keyFingerprints() {
        return Utils.required(keyFingerprints, "key_fingerprints");
    }

    /**
     * The {@code login} property.
     *
     * @return the value, never null
     */
    public String login() {
        return Utils.required(login, "login");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code prefix} property.
     *
     * @return the value, never null
     */
    public String prefix() {
        return Utils.required(prefix, "prefix");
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
        SftpAccountCreatedLog that = (SftpAccountCreatedLog) o;
        return Objects.equals(access, that.access)
                && Objects.equals(accountId, that.accountId)
                && Objects.equals(actor, that.actor)
                && Objects.equals(allowedSourceCidrs, that.allowedSourceCidrs)
                && Objects.equals(bucket, that.bucket)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(keyFingerprints, that.keyFingerprints)
                && Objects.equals(login, that.login)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                access,
                accountId,
                actor,
                allowedSourceCidrs,
                bucket,
                harborId,
                keyFingerprints,
                login,
                organizationId,
                prefix,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpAccountCreatedLog{"
                + "access="
                + access
                + ", accountId="
                + accountId
                + ", actor="
                + actor
                + ", allowedSourceCidrs="
                + allowedSourceCidrs
                + ", bucket="
                + bucket
                + ", harborId="
                + harborId
                + ", keyFingerprints="
                + keyFingerprints
                + ", login="
                + login
                + ", organizationId="
                + organizationId
                + ", prefix="
                + prefix
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SftpAccountCreatedLog}. */
    public static final class Builder {
        private SftpAccessSetting access;
        private UUID accountId;
        private UUID actor;
        private JsonField<List<String>> allowedSourceCidrs = JsonField.missing();
        private String bucket;
        private UUID harborId;
        private List<String> keyFingerprints;
        private String login;
        private UUID organizationId;
        private String prefix;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value
         * @return this builder
         */
        public Builder access(SftpAccessSetting access) {
            this.access = access;
            return this;
        }

        /**
         * The {@code account_id} property.
         *
         * @param accountId the value
         * @return this builder
         */
        public Builder accountId(UUID accountId) {
            this.accountId = accountId;
            return this;
        }

        /**
         * The caller's validated Keycloak subject, the same value as the entry's <code>oauth_id
         * </code>.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(UUID actor) {
            this.actor = actor;
            return this;
        }

        /**
         * <code>null</code>: no source restriction; <code>[]</code>: no source allowed.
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
         * The {@code bucket} property.
         *
         * @param bucket the value
         * @return this builder
         */
        public Builder bucket(String bucket) {
            this.bucket = bucket;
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
         * Fingerprints of the keys the account is created with.
         *
         * @param keyFingerprints the value
         * @return this builder
         */
        public Builder keyFingerprints(List<String> keyFingerprints) {
            this.keyFingerprints = Utils.mutableList(keyFingerprints);
            return this;
        }

        /**
         * Adds an item to {@code key_fingerprints}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKeyFingerprintsItem(String item) {
            if (this.keyFingerprints == null) {
                this.keyFingerprints = new ArrayList<>();
            }
            this.keyFingerprints.add(item);
            return this;
        }

        /**
         * The {@code login} property.
         *
         * @param login the value
         * @return this builder
         */
        public Builder login(String login) {
            this.login = login;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code prefix} property.
         *
         * @param prefix the value
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = prefix;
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
         * The {@code SftpAccountCreatedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpAccountCreatedLog build() {
            Utils.checkRequired(access, "access");
            Utils.checkRequired(accountId, "account_id");
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(bucket, "bucket");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(keyFingerprints, "key_fingerprints");
            Utils.checkRequired(login, "login");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(prefix, "prefix");
            return new SftpAccountCreatedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpAccountCreatedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpAccountCreatedLog fromJson(String json) {
        return Utils.parse(json, SftpAccountCreatedLog.class);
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
