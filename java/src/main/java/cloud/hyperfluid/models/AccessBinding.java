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
 * One access binding at a resource scope, for the resource-anchored "Access" view (who can do what
 * *here*). A flattened <code>grants</code> row joined with the principal's display name and the
 * role/permission name, so the UI can list bindings on a resource without N per-principal lookups.
 * Each binding is a <code>grants</code> row, so <code>grant_id</code> is what the delete-grant
 * endpoint revokes.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessBinding {
    @JsonProperty("effect")
    private String effect;

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("grant_id")
    private UUID grantId;

    @JsonProperty("inherited")
    private Boolean inherited;

    @JsonProperty("permission_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> permissionId = JsonField.missing();

    @JsonProperty("permission_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> permissionKey = JsonField.missing();

    @JsonProperty("principal_id")
    private UUID principalId;

    @JsonProperty("principal_name")
    private String principalName;

    @JsonProperty("principal_type")
    private String principalType;

    @JsonProperty("resource_uuid")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> resourceUuid = JsonField.missing();

    @JsonProperty("role_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> roleId = JsonField.missing();

    @JsonProperty("role_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> roleName = JsonField.missing();

    @JsonProperty("scope_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopePath = JsonField.missing();

    @JsonProperty("source_request_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> sourceRequestId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessBinding() {}

    private AccessBinding(Builder builder) {
        this.effect = builder.effect;
        this.expiresAt = builder.expiresAt;
        this.grantId = builder.grantId;
        this.inherited = builder.inherited;
        this.permissionId = builder.permissionId;
        this.permissionKey = builder.permissionKey;
        this.principalId = builder.principalId;
        this.principalName = builder.principalName;
        this.principalType = builder.principalType;
        this.resourceUuid = builder.resourceUuid;
        this.roleId = builder.roleId;
        this.roleName = builder.roleName;
        this.scopePath = builder.scopePath;
        this.sourceRequestId = builder.sourceRequestId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessBinding}.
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
        builder.effect = effect;
        builder.expiresAt = expiresAt;
        builder.grantId = grantId;
        builder.inherited = inherited;
        builder.permissionId = permissionId;
        builder.permissionKey = permissionKey;
        builder.principalId = principalId;
        builder.principalName = principalName;
        builder.principalType = principalType;
        builder.resourceUuid = resourceUuid;
        builder.roleId = roleId;
        builder.roleName = roleName;
        builder.scopePath = scopePath;
        builder.sourceRequestId = sourceRequestId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>"allow"</code> | <code>"deny"</code>.
     *
     * @return the value, never null
     */
    public String effect() {
        return Utils.required(effect, "effect");
    }

    /**
     * When set, the binding is temporary and ends at this instant.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The <code>grants</code> row id — pass to the delete-grant endpoint to revoke.
     *
     * @return the value, never null
     */
    public UUID grantId() {
        return Utils.required(grantId, "grant_id");
    }

    /**
     * <code>true</code> when the binding is not attached to exactly this resource but reaches it
     * through inheritance — an org-wide grant, an ancestor folder, or a covering wildcard.
     * Inherited bindings are read-only on this resource (managed on the ancestor they are attached
     * to). Only populated by the inheritance-aware listing; defaults to <code>false</code> for the
     * exact-scope list.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> inherited() {
        return Optional.ofNullable(inherited);
    }

    /**
     * Set when the binding confers a single permission; <code>permission_key</code> is its <code>
     * resource:action</code> label.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> permissionId() {
        return permissionId.asOptional();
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
     * Human-readable principal: a user's email or a service account's name (falls back to the id
     * for an orphaned row).
     *
     * @return the value, never null
     */
    public String principalName() {
        return Utils.required(principalName, "principal_name");
    }

    /**
     * <code>"user"</code> | <code>"service_account"</code>.
     *
     * @return the value, never null
     */
    public String principalType() {
        return Utils.required(principalType, "principal_type");
    }

    /**
     * Attached-tier anchor: the concrete resource id when bound from the resource itself (survives
     * a slug rename). <code>None</code> = pattern-tier.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> resourceUuid() {
        return resourceUuid.asOptional();
    }

    /**
     * Set when the binding confers a whole role bundle; <code>role_name</code> is its label.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> roleId() {
        return roleId.asOptional();
    }

    /**
     * The {@code role_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> roleName() {
        return roleName.asOptional();
    }

    /**
     * The resource path the binding is scoped to (matches the query <code>scope_path</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scopePath() {
        return scopePath.asOptional();
    }

    /**
     * The access request (ADR-0077) that produced the binding, if any.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> sourceRequestId() {
        return sourceRequestId.asOptional();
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
        AccessBinding that = (AccessBinding) o;
        return Objects.equals(effect, that.effect)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(grantId, that.grantId)
                && Objects.equals(inherited, that.inherited)
                && Objects.equals(permissionId, that.permissionId)
                && Objects.equals(permissionKey, that.permissionKey)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(principalName, that.principalName)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(resourceUuid, that.resourceUuid)
                && Objects.equals(roleId, that.roleId)
                && Objects.equals(roleName, that.roleName)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(sourceRequestId, that.sourceRequestId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                effect,
                expiresAt,
                grantId,
                inherited,
                permissionId,
                permissionKey,
                principalId,
                principalName,
                principalType,
                resourceUuid,
                roleId,
                roleName,
                scopePath,
                sourceRequestId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessBinding{"
                + "effect="
                + effect
                + ", expiresAt="
                + expiresAt
                + ", grantId="
                + grantId
                + ", inherited="
                + inherited
                + ", permissionId="
                + permissionId
                + ", permissionKey="
                + permissionKey
                + ", principalId="
                + principalId
                + ", principalName="
                + principalName
                + ", principalType="
                + principalType
                + ", resourceUuid="
                + resourceUuid
                + ", roleId="
                + roleId
                + ", roleName="
                + roleName
                + ", scopePath="
                + scopePath
                + ", sourceRequestId="
                + sourceRequestId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessBinding}. */
    public static final class Builder {
        private String effect;
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private UUID grantId;
        private Boolean inherited;
        private JsonField<UUID> permissionId = JsonField.missing();
        private JsonField<String> permissionKey = JsonField.missing();
        private UUID principalId;
        private String principalName;
        private String principalType;
        private JsonField<UUID> resourceUuid = JsonField.missing();
        private JsonField<UUID> roleId = JsonField.missing();
        private JsonField<String> roleName = JsonField.missing();
        private JsonField<String> scopePath = JsonField.missing();
        private JsonField<UUID> sourceRequestId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>"allow"</code> | <code>"deny"</code>.
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(String effect) {
            this.effect = effect;
            return this;
        }

        /**
         * When set, the binding is temporary and ends at this instant.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The <code>grants</code> row id — pass to the delete-grant endpoint to revoke.
         *
         * @param grantId the value
         * @return this builder
         */
        public Builder grantId(UUID grantId) {
            this.grantId = grantId;
            return this;
        }

        /**
         * <code>true</code> when the binding is not attached to exactly this resource but reaches
         * it through inheritance — an org-wide grant, an ancestor folder, or a covering wildcard.
         * Inherited bindings are read-only on this resource (managed on the ancestor they are
         * attached to). Only populated by the inheritance-aware listing; defaults to <code>false
         * </code> for the exact-scope list.
         *
         * @param inherited the value
         * @return this builder
         */
        public Builder inherited(Boolean inherited) {
            this.inherited = inherited;
            return this;
        }

        /**
         * Set when the binding confers a single permission; <code>permission_key</code> is its
         * <code>resource:action</code> label.
         *
         * @param permissionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder permissionId(UUID permissionId) {
            this.permissionId = JsonField.ofNullable(permissionId);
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
         * Human-readable principal: a user's email or a service account's name (falls back to the
         * id for an orphaned row).
         *
         * @param principalName the value
         * @return this builder
         */
        public Builder principalName(String principalName) {
            this.principalName = principalName;
            return this;
        }

        /**
         * <code>"user"</code> | <code>"service_account"</code>.
         *
         * @param principalType the value
         * @return this builder
         */
        public Builder principalType(String principalType) {
            this.principalType = principalType;
            return this;
        }

        /**
         * Attached-tier anchor: the concrete resource id when bound from the resource itself
         * (survives a slug rename). <code>None</code> = pattern-tier.
         *
         * @param resourceUuid the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceUuid(UUID resourceUuid) {
            this.resourceUuid = JsonField.ofNullable(resourceUuid);
            return this;
        }

        /**
         * Set when the binding confers a whole role bundle; <code>role_name</code> is its label.
         *
         * @param roleId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder roleId(UUID roleId) {
            this.roleId = JsonField.ofNullable(roleId);
            return this;
        }

        /**
         * The {@code role_name} property.
         *
         * @param roleName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder roleName(String roleName) {
            this.roleName = JsonField.ofNullable(roleName);
            return this;
        }

        /**
         * The resource path the binding is scoped to (matches the query <code>scope_path</code>).
         *
         * @param scopePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopePath(String scopePath) {
            this.scopePath = JsonField.ofNullable(scopePath);
            return this;
        }

        /**
         * The access request (ADR-0077) that produced the binding, if any.
         *
         * @param sourceRequestId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceRequestId(UUID sourceRequestId) {
            this.sourceRequestId = JsonField.ofNullable(sourceRequestId);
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
         * The {@code AccessBinding}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessBinding build() {
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(grantId, "grant_id");
            Utils.checkRequired(principalId, "principal_id");
            Utils.checkRequired(principalName, "principal_name");
            Utils.checkRequired(principalType, "principal_type");
            return new AccessBinding(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessBinding}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessBinding fromJson(String json) {
        return Utils.parse(json, AccessBinding.class);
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
