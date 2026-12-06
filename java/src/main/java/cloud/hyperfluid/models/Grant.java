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
 * A persisted authorization grant. Exactly one of <code>role_id</code> / <code>permission_id</code>
 * is set (role-bundle grant vs fine-grained grant). The resource *type* is not stored: it is
 * derived from each permission's family at projection time, so a grant can't drift from the
 * permission it gates.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Grant {
    @JsonProperty("condition")
    private Object condition;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> createdBy = JsonField.missing();

    @JsonProperty("effect")
    private String effect;

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("permission_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> permissionId = JsonField.missing();

    @JsonProperty("principal_id")
    private UUID principalId;

    @JsonProperty("principal_type")
    private String principalType;

    @JsonProperty("resource_uuid")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> resourceUuid = JsonField.missing();

    @JsonProperty("role_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> roleId = JsonField.missing();

    @JsonProperty("scope_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopePath = JsonField.missing();

    @JsonProperty("source_request_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> sourceRequestId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Grant() {}

    private Grant(Builder builder) {
        this.condition = builder.condition;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.effect = builder.effect;
        this.expiresAt = builder.expiresAt;
        this.id = builder.id;
        this.organizationId = builder.organizationId;
        this.permissionId = builder.permissionId;
        this.principalId = builder.principalId;
        this.principalType = builder.principalType;
        this.resourceUuid = builder.resourceUuid;
        this.roleId = builder.roleId;
        this.scopePath = builder.scopePath;
        this.sourceRequestId = builder.sourceRequestId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Grant}.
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
        builder.condition = condition;
        builder.createdAt = createdAt;
        builder.createdBy = createdBy;
        builder.effect = effect;
        builder.expiresAt = expiresAt;
        builder.id = id;
        builder.organizationId = organizationId;
        builder.permissionId = permissionId;
        builder.principalId = principalId;
        builder.principalType = principalType;
        builder.resourceUuid = resourceUuid;
        builder.roleId = roleId;
        builder.scopePath = scopePath;
        builder.sourceRequestId = sourceRequestId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Optional principal-attribute condition (JSONB), echoed verbatim.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> condition() {
        return Optional.ofNullable(condition);
    }

    /**
     * When the row was written.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * Who wrote it: <code>user:&lt;id&gt;</code>, <code>service_account:&lt;id&gt;</code>, <code>
     * request:&lt;id&gt;</code> or <code>system</code>. <code>None</code> for a row that predates
     * the column.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> createdBy() {
        return createdBy.asOptional();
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
     * When set, the grant is temporary: every reader ignores it from this instant on and a job
     * deletes it afterwards. Only a plain, unconditional allow can expire (<code>
     * grants_expiring_is_plain_allow</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code permission_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> permissionId() {
        return permissionId.asOptional();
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
     * <code>"user"</code> | <code>"service_account"</code>.
     *
     * @return the value, never null
     */
    public String principalType() {
        return Utils.required(principalType, "principal_type");
    }

    /**
     * Two-tier key. <code>Some</code> = ATTACHED tier: bound to one concrete resource by its
     * immutable DB id, so it survives a slug rename and is cascade-GC'd by exact uuid match on that
     * resource's delete (and <code>scope_path</code> is that resource's exact path, never a
     * wildcard). <code>None</code> = PATTERN tier: keyed only by <code>scope_path</code>. Never
     * enters the OPA projection — GC/identity only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> resourceUuid() {
        return resourceUuid.asOptional();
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
     * A path in the org's resource tree the grant is scoped to: exact, an ancestor folder (matches
     * descendants), or a <code>*</code>-suffixed wildcard. <code>None</code> = org-wide. The
     * enforcement key the OPA projection composes into an HRN.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scopePath() {
        return scopePath.asOptional();
    }

    /**
     * The access request (ADR-0077) that produced this grant, if any.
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
        Grant that = (Grant) o;
        return Objects.equals(condition, that.condition)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(effect, that.effect)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(id, that.id)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(permissionId, that.permissionId)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(resourceUuid, that.resourceUuid)
                && Objects.equals(roleId, that.roleId)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(sourceRequestId, that.sourceRequestId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                condition,
                createdAt,
                createdBy,
                effect,
                expiresAt,
                id,
                organizationId,
                permissionId,
                principalId,
                principalType,
                resourceUuid,
                roleId,
                scopePath,
                sourceRequestId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Grant{"
                + "condition="
                + condition
                + ", createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", effect="
                + effect
                + ", expiresAt="
                + expiresAt
                + ", id="
                + id
                + ", organizationId="
                + organizationId
                + ", permissionId="
                + permissionId
                + ", principalId="
                + principalId
                + ", principalType="
                + principalType
                + ", resourceUuid="
                + resourceUuid
                + ", roleId="
                + roleId
                + ", scopePath="
                + scopePath
                + ", sourceRequestId="
                + sourceRequestId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Grant}. */
    public static final class Builder {
        private Object condition;
        private OffsetDateTime createdAt;
        private JsonField<String> createdBy = JsonField.missing();
        private String effect;
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private UUID id;
        private UUID organizationId;
        private JsonField<UUID> permissionId = JsonField.missing();
        private UUID principalId;
        private String principalType;
        private JsonField<UUID> resourceUuid = JsonField.missing();
        private JsonField<UUID> roleId = JsonField.missing();
        private JsonField<String> scopePath = JsonField.missing();
        private JsonField<UUID> sourceRequestId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Optional principal-attribute condition (JSONB), echoed verbatim.
         *
         * @param condition the value
         * @return this builder
         */
        public Builder condition(Object condition) {
            this.condition = condition;
            return this;
        }

        /**
         * When the row was written.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * Who wrote it: <code>user:&lt;id&gt;</code>, <code>service_account:&lt;id&gt;</code>,
         * <code>request:&lt;id&gt;</code> or <code>system</code>. <code>None</code> for a row that
         * predates the column.
         *
         * @param createdBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdBy(String createdBy) {
            this.createdBy = JsonField.ofNullable(createdBy);
            return this;
        }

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
         * When set, the grant is temporary: every reader ignores it from this instant on and a job
         * deletes it afterwards. Only a plain, unconditional allow can expire (<code>
         * grants_expiring_is_plain_allow</code>).
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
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
         * The {@code permission_id} property.
         *
         * @param permissionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder permissionId(UUID permissionId) {
            this.permissionId = JsonField.ofNullable(permissionId);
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
         * Two-tier key. <code>Some</code> = ATTACHED tier: bound to one concrete resource by its
         * immutable DB id, so it survives a slug rename and is cascade-GC'd by exact uuid match on
         * that resource's delete (and <code>scope_path</code> is that resource's exact path, never
         * a wildcard). <code>None</code> = PATTERN tier: keyed only by <code>scope_path</code>.
         * Never enters the OPA projection — GC/identity only.
         *
         * @param resourceUuid the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceUuid(UUID resourceUuid) {
            this.resourceUuid = JsonField.ofNullable(resourceUuid);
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
         * A path in the org's resource tree the grant is scoped to: exact, an ancestor folder
         * (matches descendants), or a <code>*</code>-suffixed wildcard. <code>None</code> =
         * org-wide. The enforcement key the OPA projection composes into an HRN.
         *
         * @param scopePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopePath(String scopePath) {
            this.scopePath = JsonField.ofNullable(scopePath);
            return this;
        }

        /**
         * The access request (ADR-0077) that produced this grant, if any.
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
         * The {@code Grant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Grant build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(principalId, "principal_id");
            Utils.checkRequired(principalType, "principal_type");
            return new Grant(this);
        }
    }

    /**
     * Parse {@code json} as {@code Grant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Grant fromJson(String json) {
        return Utils.parse(json, Grant.class);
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
