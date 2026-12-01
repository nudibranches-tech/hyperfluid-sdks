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
import java.util.UUID;

/**
 * The access, bucket, prefix or source restriction of an SFTP account changed. Only the fields the
 * change touches are present, as <code>{ previous, current }</code> pairs.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpAccountUpdatedLog {
    @JsonProperty("access")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SftpAccessChange> access = JsonField.missing();

    @JsonProperty("account_id")
    private UUID accountId;

    @JsonProperty("actor")
    private UUID actor;

    @JsonProperty("allowed_source_cidrs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SftpSourceCidrsChange> allowedSourceCidrs = JsonField.missing();

    @JsonProperty("bucket")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SftpTextChange> bucket = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("login")
    private String login;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SftpTextChange> prefix = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpAccountUpdatedLog() {}

    private SftpAccountUpdatedLog(Builder builder) {
        this.access = builder.access;
        this.accountId = builder.accountId;
        this.actor = builder.actor;
        this.allowedSourceCidrs = builder.allowedSourceCidrs;
        this.bucket = builder.bucket;
        this.harborId = builder.harborId;
        this.login = builder.login;
        this.organizationId = builder.organizationId;
        this.prefix = builder.prefix;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpAccountUpdatedLog}.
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
        builder.allowedSourceCidrs = allowedSourceCidrs;
        builder.bucket = bucket;
        builder.harborId = harborId;
        builder.login = login;
        builder.organizationId = organizationId;
        builder.prefix = prefix;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SftpAccessChange> access() {
        return access.asOptional();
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
     * The {@code actor} property.
     *
     * @return the value, never null
     */
    public UUID actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The {@code allowed_source_cidrs} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SftpSourceCidrsChange> allowedSourceCidrs() {
        return allowedSourceCidrs.asOptional();
    }

    /**
     * The {@code bucket} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SftpTextChange> bucket() {
        return bucket.asOptional();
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
     * @return the value, empty when unset or null
     */
    public Optional<SftpTextChange> prefix() {
        return prefix.asOptional();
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
        SftpAccountUpdatedLog that = (SftpAccountUpdatedLog) o;
        return Objects.equals(access, that.access)
                && Objects.equals(accountId, that.accountId)
                && Objects.equals(actor, that.actor)
                && Objects.equals(allowedSourceCidrs, that.allowedSourceCidrs)
                && Objects.equals(bucket, that.bucket)
                && Objects.equals(harborId, that.harborId)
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
                login,
                organizationId,
                prefix,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpAccountUpdatedLog{"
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

    /** Builds {@link SftpAccountUpdatedLog}. */
    public static final class Builder {
        private JsonField<SftpAccessChange> access = JsonField.missing();
        private UUID accountId;
        private UUID actor;
        private JsonField<SftpSourceCidrsChange> allowedSourceCidrs = JsonField.missing();
        private JsonField<SftpTextChange> bucket = JsonField.missing();
        private UUID harborId;
        private String login;
        private UUID organizationId;
        private JsonField<SftpTextChange> prefix = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder access(SftpAccessChange access) {
            this.access = JsonField.ofNullable(access);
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
         * The {@code actor} property.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(UUID actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The {@code allowed_source_cidrs} property.
         *
         * @param allowedSourceCidrs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder allowedSourceCidrs(SftpSourceCidrsChange allowedSourceCidrs) {
            this.allowedSourceCidrs = JsonField.ofNullable(allowedSourceCidrs);
            return this;
        }

        /**
         * The {@code bucket} property.
         *
         * @param bucket the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucket(SftpTextChange bucket) {
            this.bucket = JsonField.ofNullable(bucket);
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
         * @param prefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prefix(SftpTextChange prefix) {
            this.prefix = JsonField.ofNullable(prefix);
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
         * The {@code SftpAccountUpdatedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpAccountUpdatedLog build() {
            Utils.checkRequired(accountId, "account_id");
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(login, "login");
            Utils.checkRequired(organizationId, "organization_id");
            return new SftpAccountUpdatedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpAccountUpdatedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpAccountUpdatedLog fromJson(String json) {
        return Utils.parse(json, SftpAccountUpdatedLog.class);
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
