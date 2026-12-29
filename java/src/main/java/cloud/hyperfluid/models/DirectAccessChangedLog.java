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
 * Access was changed outside an access request: one record per change, whether or not it stepped
 * around a two-approver rule (<code>DirectAccessChangeBypassedRuleLog</code> says that). Grants,
 * revocations, role bindings, group members, role edits, invitation roles, attribute writes and
 * guardrail removals all land here, so a change made without a request leaves the same kind of
 * evidence as one made with it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DirectAccessChangedLog {
    @JsonProperty("actor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> actor = JsonField.missing();

    @JsonProperty("attribute_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> attributeKey = JsonField.missing();

    @JsonProperty("change")
    private String change;

    @JsonProperty("effect")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> effect = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("grant_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> grantId = JsonField.missing();

    @JsonProperty("group_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> groupId = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("permission_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> permissionId = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("role_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> roleId = JsonField.missing();

    @JsonProperty("rule_unsatisfiable")
    private Boolean ruleUnsatisfiable;

    @JsonProperty("scope_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopePath = JsonField.missing();

    @JsonProperty("target_principal_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> targetPrincipalId = JsonField.missing();

    @JsonProperty("target_principal_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> targetPrincipalType = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DirectAccessChangedLog() {}

    private DirectAccessChangedLog(Builder builder) {
        this.actor = builder.actor;
        this.attributeKey = builder.attributeKey;
        this.change = builder.change;
        this.effect = builder.effect;
        this.expiresAt = builder.expiresAt;
        this.grantId = builder.grantId;
        this.groupId = builder.groupId;
        this.organizationId = builder.organizationId;
        this.permissionId = builder.permissionId;
        this.reason = builder.reason;
        this.roleId = builder.roleId;
        this.ruleUnsatisfiable = builder.ruleUnsatisfiable;
        this.scopePath = builder.scopePath;
        this.targetPrincipalId = builder.targetPrincipalId;
        this.targetPrincipalType = builder.targetPrincipalType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DirectAccessChangedLog}.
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
        builder.actor = actor;
        builder.attributeKey = attributeKey;
        builder.change = change;
        builder.effect = effect;
        builder.expiresAt = expiresAt;
        builder.grantId = grantId;
        builder.groupId = groupId;
        builder.organizationId = organizationId;
        builder.permissionId = permissionId;
        builder.reason = reason;
        builder.roleId = roleId;
        builder.ruleUnsatisfiable = ruleUnsatisfiable;
        builder.scopePath = scopePath;
        builder.targetPrincipalId = targetPrincipalId;
        builder.targetPrincipalType = targetPrincipalType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>user:&lt;id&gt;</code> or <code>service_account:&lt;id&gt;</code>; absent for a change
     * of the platform.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> actor() {
        return actor.asOptional();
    }

    /**
     * For <code>attribute_set</code>: the attribute that was written, or <code>*</code> for a whole
     * set.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> attributeKey() {
        return attributeKey.asOptional();
    }

    /**
     * What changed: <code>grant</code>, <code>revoke</code>, <code>role_bind</code>, <code>
     * role_unbind</code>, <code>member_add</code>, <code>member_remove</code>, <code>
     * org_member_remove</code>, <code>role_widen</code>, <code>role_narrow</code>, <code>
     * org_role_assign</code>, <code>invitation_role</code>, <code>deny_lifted</code>, <code>
     * attribute_set</code> or <code>guardrail_removed</code>.
     *
     * @return the value, never null
     */
    public String change() {
        return Utils.required(change, "change");
    }

    /**
     * <code>allow</code> or <code>deny</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> effect() {
        return effect.asOptional();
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
     * The {@code grant_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> grantId() {
        return grantId.asOptional();
    }

    /**
     * The {@code group_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> groupId() {
        return groupId.asOptional();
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
     * The {@code reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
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
     * The change passed a two-approver rule nobody could satisfy.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> ruleUnsatisfiable() {
        return Optional.ofNullable(ruleUnsatisfiable);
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
     * The {@code target_principal_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> targetPrincipalId() {
        return targetPrincipalId.asOptional();
    }

    /**
     * The {@code target_principal_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> targetPrincipalType() {
        return targetPrincipalType.asOptional();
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
        DirectAccessChangedLog that = (DirectAccessChangedLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(attributeKey, that.attributeKey)
                && Objects.equals(change, that.change)
                && Objects.equals(effect, that.effect)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(grantId, that.grantId)
                && Objects.equals(groupId, that.groupId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(permissionId, that.permissionId)
                && Objects.equals(reason, that.reason)
                && Objects.equals(roleId, that.roleId)
                && Objects.equals(ruleUnsatisfiable, that.ruleUnsatisfiable)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(targetPrincipalId, that.targetPrincipalId)
                && Objects.equals(targetPrincipalType, that.targetPrincipalType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                attributeKey,
                change,
                effect,
                expiresAt,
                grantId,
                groupId,
                organizationId,
                permissionId,
                reason,
                roleId,
                ruleUnsatisfiable,
                scopePath,
                targetPrincipalId,
                targetPrincipalType,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DirectAccessChangedLog{"
                + "actor="
                + actor
                + ", attributeKey="
                + attributeKey
                + ", change="
                + change
                + ", effect="
                + effect
                + ", expiresAt="
                + expiresAt
                + ", grantId="
                + grantId
                + ", groupId="
                + groupId
                + ", organizationId="
                + organizationId
                + ", permissionId="
                + permissionId
                + ", reason="
                + reason
                + ", roleId="
                + roleId
                + ", ruleUnsatisfiable="
                + ruleUnsatisfiable
                + ", scopePath="
                + scopePath
                + ", targetPrincipalId="
                + targetPrincipalId
                + ", targetPrincipalType="
                + targetPrincipalType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DirectAccessChangedLog}. */
    public static final class Builder {
        private JsonField<String> actor = JsonField.missing();
        private JsonField<String> attributeKey = JsonField.missing();
        private String change;
        private JsonField<String> effect = JsonField.missing();
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<UUID> grantId = JsonField.missing();
        private JsonField<UUID> groupId = JsonField.missing();
        private UUID organizationId;
        private JsonField<UUID> permissionId = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<UUID> roleId = JsonField.missing();
        private Boolean ruleUnsatisfiable;
        private JsonField<String> scopePath = JsonField.missing();
        private JsonField<UUID> targetPrincipalId = JsonField.missing();
        private JsonField<String> targetPrincipalType = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>user:&lt;id&gt;</code> or <code>service_account:&lt;id&gt;</code>; absent for a
         * change of the platform.
         *
         * @param actor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = JsonField.ofNullable(actor);
            return this;
        }

        /**
         * For <code>attribute_set</code>: the attribute that was written, or <code>*</code> for a
         * whole set.
         *
         * @param attributeKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder attributeKey(String attributeKey) {
            this.attributeKey = JsonField.ofNullable(attributeKey);
            return this;
        }

        /**
         * What changed: <code>grant</code>, <code>revoke</code>, <code>role_bind</code>, <code>
         * role_unbind</code>, <code>member_add</code>, <code>member_remove</code>, <code>
         * org_member_remove</code>, <code>role_widen</code>, <code>role_narrow</code>, <code>
         * org_role_assign</code>, <code>invitation_role</code>, <code>deny_lifted</code>, <code>
         * attribute_set</code> or <code>guardrail_removed</code>.
         *
         * @param change the value
         * @return this builder
         */
        public Builder change(String change) {
            this.change = change;
            return this;
        }

        /**
         * <code>allow</code> or <code>deny</code>.
         *
         * @param effect the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effect(String effect) {
            this.effect = JsonField.ofNullable(effect);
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
         * The {@code grant_id} property.
         *
         * @param grantId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder grantId(UUID grantId) {
            this.grantId = JsonField.ofNullable(grantId);
            return this;
        }

        /**
         * The {@code group_id} property.
         *
         * @param groupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder groupId(UUID groupId) {
            this.groupId = JsonField.ofNullable(groupId);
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
         * The {@code reason} property.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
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
         * The change passed a two-approver rule nobody could satisfy.
         *
         * @param ruleUnsatisfiable the value
         * @return this builder
         */
        public Builder ruleUnsatisfiable(Boolean ruleUnsatisfiable) {
            this.ruleUnsatisfiable = ruleUnsatisfiable;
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
         * The {@code target_principal_id} property.
         *
         * @param targetPrincipalId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetPrincipalId(UUID targetPrincipalId) {
            this.targetPrincipalId = JsonField.ofNullable(targetPrincipalId);
            return this;
        }

        /**
         * The {@code target_principal_type} property.
         *
         * @param targetPrincipalType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetPrincipalType(String targetPrincipalType) {
            this.targetPrincipalType = JsonField.ofNullable(targetPrincipalType);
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
         * The {@code DirectAccessChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DirectAccessChangedLog build() {
            Utils.checkRequired(change, "change");
            Utils.checkRequired(organizationId, "organization_id");
            return new DirectAccessChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code DirectAccessChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DirectAccessChangedLog fromJson(String json) {
        return Utils.parse(json, DirectAccessChangedLog.class);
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
