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
 * One source of a principal's access.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessLine {
    @JsonProperty("can_relinquish")
    private Boolean canRelinquish;

    @JsonProperty("can_renew")
    private Boolean canRenew;

    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> createdAt = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("grant_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> grantId = JsonField.missing();

    @JsonProperty("group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<GroupRef> group = JsonField.missing();

    @JsonProperty("origin")
    private AccessOrigin origin;

    @JsonProperty("permission_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> permissionKey = JsonField.missing();

    @JsonProperty("principal")
    private PrincipalRef principal;

    @JsonProperty("resource_uuid")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> resourceUuid = JsonField.missing();

    @JsonProperty("role")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RoleRef> role = JsonField.missing();

    @JsonProperty("scope_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopePath = JsonField.missing();

    @JsonProperty("through")
    private AccessThrough through;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessLine() {}

    private AccessLine(Builder builder) {
        this.canRelinquish = builder.canRelinquish;
        this.canRenew = builder.canRenew;
        this.createdAt = builder.createdAt;
        this.expiresAt = builder.expiresAt;
        this.grantId = builder.grantId;
        this.group = builder.group;
        this.origin = builder.origin;
        this.permissionKey = builder.permissionKey;
        this.principal = builder.principal;
        this.resourceUuid = builder.resourceUuid;
        this.role = builder.role;
        this.scopePath = builder.scopePath;
        this.through = builder.through;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessLine}.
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
        builder.canRelinquish = canRelinquish;
        builder.canRenew = canRenew;
        builder.createdAt = createdAt;
        builder.expiresAt = expiresAt;
        builder.grantId = grantId;
        builder.group = group;
        builder.origin = origin;
        builder.permissionKey = permissionKey;
        builder.principal = principal;
        builder.resourceUuid = resourceUuid;
        builder.role = role;
        builder.scopePath = scopePath;
        builder.through = through;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The caller can give this access back (a request wrote it and they hold it).
     *
     * @return the value, never null
     */
    public Boolean canRelinquish() {
        return Utils.required(canRelinquish, "can_relinquish");
    }

    /**
     * The caller can ask for more time on this access.
     *
     * @return the value, never null
     */
    public Boolean canRenew() {
        return Utils.required(canRenew, "can_renew");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> createdAt() {
        return createdAt.asOptional();
    }

    /**
     * When the access ends; <code>None</code> lasts until revoked.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The grant row; <code>None</code> for an organization role, which is not a grant.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> grantId() {
        return grantId.asOptional();
    }

    /**
     * The {@code group} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<GroupRef> group() {
        return group.asOptional();
    }

    /**
     * The {@code origin} property.
     *
     * @return the value, never null
     */
    public AccessOrigin origin() {
        return Utils.required(origin, "origin");
    }

    /**
     * The permission key, for a direct grant.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> permissionKey() {
        return permissionKey.asOptional();
    }

    /**
     * The {@code principal} property.
     *
     * @return the value, never null
     */
    public PrincipalRef principal() {
        return Utils.required(principal, "principal");
    }

    /**
     * The resource a grant is pinned to.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> resourceUuid() {
        return resourceUuid.asOptional();
    }

    /**
     * The {@code role} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RoleRef> role() {
        return role.asOptional();
    }

    /**
     * <code>None</code> is organization-wide.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scopePath() {
        return scopePath.asOptional();
    }

    /**
     * The {@code through} property.
     *
     * @return the value, never null
     */
    public AccessThrough through() {
        return Utils.required(through, "through");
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
        AccessLine that = (AccessLine) o;
        return Objects.equals(canRelinquish, that.canRelinquish)
                && Objects.equals(canRenew, that.canRenew)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(grantId, that.grantId)
                && Objects.equals(group, that.group)
                && Objects.equals(origin, that.origin)
                && Objects.equals(permissionKey, that.permissionKey)
                && Objects.equals(principal, that.principal)
                && Objects.equals(resourceUuid, that.resourceUuid)
                && Objects.equals(role, that.role)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(through, that.through)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                canRelinquish,
                canRenew,
                createdAt,
                expiresAt,
                grantId,
                group,
                origin,
                permissionKey,
                principal,
                resourceUuid,
                role,
                scopePath,
                through,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessLine{"
                + "canRelinquish="
                + canRelinquish
                + ", canRenew="
                + canRenew
                + ", createdAt="
                + createdAt
                + ", expiresAt="
                + expiresAt
                + ", grantId="
                + grantId
                + ", group="
                + group
                + ", origin="
                + origin
                + ", permissionKey="
                + permissionKey
                + ", principal="
                + principal
                + ", resourceUuid="
                + resourceUuid
                + ", role="
                + role
                + ", scopePath="
                + scopePath
                + ", through="
                + through
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessLine}. */
    public static final class Builder {
        private Boolean canRelinquish;
        private Boolean canRenew;
        private JsonField<OffsetDateTime> createdAt = JsonField.missing();
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<UUID> grantId = JsonField.missing();
        private JsonField<GroupRef> group = JsonField.missing();
        private AccessOrigin origin;
        private JsonField<String> permissionKey = JsonField.missing();
        private PrincipalRef principal;
        private JsonField<UUID> resourceUuid = JsonField.missing();
        private JsonField<RoleRef> role = JsonField.missing();
        private JsonField<String> scopePath = JsonField.missing();
        private AccessThrough through;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The caller can give this access back (a request wrote it and they hold it).
         *
         * @param canRelinquish the value
         * @return this builder
         */
        public Builder canRelinquish(Boolean canRelinquish) {
            this.canRelinquish = canRelinquish;
            return this;
        }

        /**
         * The caller can ask for more time on this access.
         *
         * @param canRenew the value
         * @return this builder
         */
        public Builder canRenew(Boolean canRenew) {
            this.canRenew = canRenew;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = JsonField.ofNullable(createdAt);
            return this;
        }

        /**
         * When the access ends; <code>None</code> lasts until revoked.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The grant row; <code>None</code> for an organization role, which is not a grant.
         *
         * @param grantId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder grantId(UUID grantId) {
            this.grantId = JsonField.ofNullable(grantId);
            return this;
        }

        /**
         * The {@code group} property.
         *
         * @param group the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder group(GroupRef group) {
            this.group = JsonField.ofNullable(group);
            return this;
        }

        /**
         * The {@code origin} property.
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(AccessOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * The permission key, for a direct grant.
         *
         * @param permissionKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder permissionKey(String permissionKey) {
            this.permissionKey = JsonField.ofNullable(permissionKey);
            return this;
        }

        /**
         * The {@code principal} property.
         *
         * @param principal the value
         * @return this builder
         */
        public Builder principal(PrincipalRef principal) {
            this.principal = principal;
            return this;
        }

        /**
         * The resource a grant is pinned to.
         *
         * @param resourceUuid the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceUuid(UUID resourceUuid) {
            this.resourceUuid = JsonField.ofNullable(resourceUuid);
            return this;
        }

        /**
         * The {@code role} property.
         *
         * @param role the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder role(RoleRef role) {
            this.role = JsonField.ofNullable(role);
            return this;
        }

        /**
         * <code>None</code> is organization-wide.
         *
         * @param scopePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopePath(String scopePath) {
            this.scopePath = JsonField.ofNullable(scopePath);
            return this;
        }

        /**
         * The {@code through} property.
         *
         * @param through the value
         * @return this builder
         */
        public Builder through(AccessThrough through) {
            this.through = through;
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
         * The {@code AccessLine}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessLine build() {
            Utils.checkRequired(canRelinquish, "can_relinquish");
            Utils.checkRequired(canRenew, "can_renew");
            Utils.checkRequired(origin, "origin");
            Utils.checkRequired(principal, "principal");
            Utils.checkRequired(through, "through");
            return new AccessLine(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessLine}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessLine fromJson(String json) {
        return Utils.parse(json, AccessLine.class);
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
