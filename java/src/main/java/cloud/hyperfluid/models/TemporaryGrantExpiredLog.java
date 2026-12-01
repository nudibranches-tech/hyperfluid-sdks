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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A temporary grant reached its end and was deleted. Enforcement stopped at <code>expired_at</code>
 * whether or not this record exists: every reader ignores an expired row.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TemporaryGrantExpiredLog {
    @JsonProperty("expired_at")
    private OffsetDateTime expiredAt;

    @JsonProperty("grant_id")
    private UUID grantId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("permission_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> permissionKey = JsonField.missing();

    @JsonProperty("principal_id")
    private UUID principalId;

    @JsonProperty("principal_type")
    private String principalType;

    @JsonProperty("request_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> requestId = JsonField.missing();

    @JsonProperty("role_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> roleId = JsonField.missing();

    @JsonProperty("scope_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopePath = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TemporaryGrantExpiredLog() {}

    private TemporaryGrantExpiredLog(Builder builder) {
        this.expiredAt = builder.expiredAt;
        this.grantId = builder.grantId;
        this.organizationId = builder.organizationId;
        this.permissionKey = builder.permissionKey;
        this.principalId = builder.principalId;
        this.principalType = builder.principalType;
        this.requestId = builder.requestId;
        this.roleId = builder.roleId;
        this.scopePath = builder.scopePath;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TemporaryGrantExpiredLog}.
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
        builder.expiredAt = expiredAt;
        builder.grantId = grantId;
        builder.organizationId = organizationId;
        builder.permissionKey = permissionKey;
        builder.principalId = principalId;
        builder.principalType = principalType;
        builder.requestId = requestId;
        builder.roleId = roleId;
        builder.scopePath = scopePath;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code expired_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime expiredAt() {
        return Utils.required(expiredAt, "expired_at");
    }

    /**
     * The {@code grant_id} property.
     *
     * @return the value, never null
     */
    public UUID grantId() {
        return Utils.required(grantId, "grant_id");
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
     * The {@code permission_key} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> permissionKey() {
        return permissionKey.asOptional();
    }

    /**
     * The {@code principal_id} property.
     *
     * @return the value, never null
     */
    public UUID principalId() {
        return Utils.required(principalId, "principal_id");
    }

    /**
     * The {@code principal_type} property.
     *
     * @return the value, never null
     */
    public String principalType() {
        return Utils.required(principalType, "principal_type");
    }

    /**
     * The request that produced the grant, when it still exists.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> requestId() {
        return requestId.asOptional();
    }

    /**
     * The {@code role_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> roleId() {
        return roleId.asOptional();
    }

    /**
     * The {@code scope_path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scopePath() {
        return scopePath.asOptional();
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
        TemporaryGrantExpiredLog that = (TemporaryGrantExpiredLog) o;
        return Objects.equals(expiredAt, that.expiredAt)
                && Objects.equals(grantId, that.grantId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(permissionKey, that.permissionKey)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(roleId, that.roleId)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                expiredAt,
                grantId,
                organizationId,
                permissionKey,
                principalId,
                principalType,
                requestId,
                roleId,
                scopePath,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TemporaryGrantExpiredLog{"
                + "expiredAt="
                + expiredAt
                + ", grantId="
                + grantId
                + ", organizationId="
                + organizationId
                + ", permissionKey="
                + permissionKey
                + ", principalId="
                + principalId
                + ", principalType="
                + principalType
                + ", requestId="
                + requestId
                + ", roleId="
                + roleId
                + ", scopePath="
                + scopePath
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TemporaryGrantExpiredLog}. */
    public static final class Builder {
        private OffsetDateTime expiredAt;
        private UUID grantId;
        private UUID organizationId;
        private JsonField<String> permissionKey = JsonField.missing();
        private UUID principalId;
        private String principalType;
        private JsonField<UUID> requestId = JsonField.missing();
        private JsonField<UUID> roleId = JsonField.missing();
        private JsonField<String> scopePath = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code expired_at} property.
         *
         * @param expiredAt the value
         * @return this builder
         */
        public Builder expiredAt(OffsetDateTime expiredAt) {
            this.expiredAt = expiredAt;
            return this;
        }

        /**
         * The {@code grant_id} property.
         *
         * @param grantId the value
         * @return this builder
         */
        public Builder grantId(UUID grantId) {
            this.grantId = grantId;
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
         * The {@code permission_key} property.
         *
         * @param permissionKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder permissionKey(String permissionKey) {
            this.permissionKey = JsonField.ofNullable(permissionKey);
            return this;
        }

        /**
         * The {@code principal_id} property.
         *
         * @param principalId the value
         * @return this builder
         */
        public Builder principalId(UUID principalId) {
            this.principalId = principalId;
            return this;
        }

        /**
         * The {@code principal_type} property.
         *
         * @param principalType the value
         * @return this builder
         */
        public Builder principalType(String principalType) {
            this.principalType = principalType;
            return this;
        }

        /**
         * The request that produced the grant, when it still exists.
         *
         * @param requestId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requestId(UUID requestId) {
            this.requestId = JsonField.ofNullable(requestId);
            return this;
        }

        /**
         * The {@code role_id} property.
         *
         * @param roleId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder roleId(UUID roleId) {
            this.roleId = JsonField.ofNullable(roleId);
            return this;
        }

        /**
         * The {@code scope_path} property.
         *
         * @param scopePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopePath(String scopePath) {
            this.scopePath = JsonField.ofNullable(scopePath);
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
         * The {@code TemporaryGrantExpiredLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TemporaryGrantExpiredLog build() {
            Utils.checkRequired(expiredAt, "expired_at");
            Utils.checkRequired(grantId, "grant_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(principalId, "principal_id");
            Utils.checkRequired(principalType, "principal_type");
            return new TemporaryGrantExpiredLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code TemporaryGrantExpiredLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TemporaryGrantExpiredLog fromJson(String json) {
        return Utils.parse(json, TemporaryGrantExpiredLog.class);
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
