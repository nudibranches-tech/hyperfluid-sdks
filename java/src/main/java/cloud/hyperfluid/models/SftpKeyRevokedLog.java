// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/**
 * An authorized key of an SFTP account was revoked.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpKeyRevokedLog {
    @JsonProperty("account_id")
    private UUID accountId;

    @JsonProperty("actor")
    private UUID actor;

    @JsonProperty("fingerprint")
    private String fingerprint;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("key_type")
    private String keyType;

    @JsonProperty("login")
    private String login;

    @JsonProperty("organization_id")
    private UUID organizationId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpKeyRevokedLog() {}

    private SftpKeyRevokedLog(Builder builder) {
        this.accountId = builder.accountId;
        this.actor = builder.actor;
        this.fingerprint = builder.fingerprint;
        this.harborId = builder.harborId;
        this.keyType = builder.keyType;
        this.login = builder.login;
        this.organizationId = builder.organizationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpKeyRevokedLog}.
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
        builder.accountId = accountId;
        builder.actor = actor;
        builder.fingerprint = fingerprint;
        builder.harborId = harborId;
        builder.keyType = keyType;
        builder.login = login;
        builder.organizationId = organizationId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * <code>SHA256:&lt;base64&gt;</code> fingerprint of the key. Never the key itself.
     *
     * @return the value, never null
     */
    public String fingerprint() {
        return Utils.required(fingerprint, "fingerprint");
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
     * The {@code key_type} property.
     *
     * @return the value, never null
     */
    public String keyType() {
        return Utils.required(keyType, "key_type");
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
        SftpKeyRevokedLog that = (SftpKeyRevokedLog) o;
        return Objects.equals(accountId, that.accountId)
                && Objects.equals(actor, that.actor)
                && Objects.equals(fingerprint, that.fingerprint)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(keyType, that.keyType)
                && Objects.equals(login, that.login)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accountId,
                actor,
                fingerprint,
                harborId,
                keyType,
                login,
                organizationId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpKeyRevokedLog{"
                + "accountId="
                + accountId
                + ", actor="
                + actor
                + ", fingerprint="
                + fingerprint
                + ", harborId="
                + harborId
                + ", keyType="
                + keyType
                + ", login="
                + login
                + ", organizationId="
                + organizationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SftpKeyRevokedLog}. */
    public static final class Builder {
        private UUID accountId;
        private UUID actor;
        private String fingerprint;
        private UUID harborId;
        private String keyType;
        private String login;
        private UUID organizationId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * <code>SHA256:&lt;base64&gt;</code> fingerprint of the key. Never the key itself.
         *
         * @param fingerprint the value
         * @return this builder
         */
        public Builder fingerprint(String fingerprint) {
            this.fingerprint = fingerprint;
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
         * The {@code key_type} property.
         *
         * @param keyType the value
         * @return this builder
         */
        public Builder keyType(String keyType) {
            this.keyType = keyType;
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
         * The {@code SftpKeyRevokedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpKeyRevokedLog build() {
            Utils.checkRequired(accountId, "account_id");
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(fingerprint, "fingerprint");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(keyType, "key_type");
            Utils.checkRequired(login, "login");
            Utils.checkRequired(organizationId, "organization_id");
            return new SftpKeyRevokedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpKeyRevokedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpKeyRevokedLog fromJson(String json) {
        return Utils.parse(json, SftpKeyRevokedLog.class);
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
