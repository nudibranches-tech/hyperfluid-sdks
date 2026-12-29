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
 * Access was granted directly, without a request, where the organization's rule for it requires two
 * approvers. The change stands; this is the record that the rule was stepped around.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DirectAccessChangeBypassedRuleLog {
    @JsonProperty("actor_user_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> actorUserId = JsonField.missing();

    @JsonProperty("grant_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> grantId = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("permission_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> permissionId = JsonField.missing();

    @JsonProperty("required_approvals")
    private Integer requiredApprovals;

    @JsonProperty("role_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> roleId = JsonField.missing();

    @JsonProperty("rule_key")
    private String ruleKey;

    @JsonProperty("rule_unsatisfiable")
    private Boolean ruleUnsatisfiable;

    @JsonProperty("scope_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopePath = JsonField.missing();

    @JsonProperty("target_principal_id")
    private UUID targetPrincipalId;

    @JsonProperty("target_principal_type")
    private String targetPrincipalType;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DirectAccessChangeBypassedRuleLog() {}

    private DirectAccessChangeBypassedRuleLog(Builder builder) {
        this.actorUserId = builder.actorUserId;
        this.grantId = builder.grantId;
        this.organizationId = builder.organizationId;
        this.permissionId = builder.permissionId;
        this.requiredApprovals = builder.requiredApprovals;
        this.roleId = builder.roleId;
        this.ruleKey = builder.ruleKey;
        this.ruleUnsatisfiable = builder.ruleUnsatisfiable;
        this.scopePath = builder.scopePath;
        this.targetPrincipalId = builder.targetPrincipalId;
        this.targetPrincipalType = builder.targetPrincipalType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DirectAccessChangeBypassedRuleLog}.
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
        builder.actorUserId = actorUserId;
        builder.grantId = grantId;
        builder.organizationId = organizationId;
        builder.permissionId = permissionId;
        builder.requiredApprovals = requiredApprovals;
        builder.roleId = roleId;
        builder.ruleKey = ruleKey;
        builder.ruleUnsatisfiable = ruleUnsatisfiable;
        builder.scopePath = scopePath;
        builder.targetPrincipalId = targetPrincipalId;
        builder.targetPrincipalType = targetPrincipalType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>users.id</code> of the person who made the change; absent for a service account.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> actorUserId() {
        return actorUserId.asOptional();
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
     * The {@code required_approvals} property.
     *
     * @return the value, never null
     */
    public Integer requiredApprovals() {
        return Utils.required(requiredApprovals, "required_approvals");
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
     * The {@code rule_key} property.
     *
     * @return the value, never null
     */
    public String ruleKey() {
        return Utils.required(ruleKey, "rule_key");
    }

    /**
     * The change passed because no request for it could ever be decided: the organization had too
     * few eligible approvers besides the actor. Absent when the organization lets such changes
     * through and reports them (<code>allow_and_report</code>).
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
     * @return the value, never null
     */
    public UUID targetPrincipalId() {
        return Utils.required(targetPrincipalId, "target_principal_id");
    }

    /**
     * The {@code target_principal_type} property.
     *
     * @return the value, never null
     */
    public String targetPrincipalType() {
        return Utils.required(targetPrincipalType, "target_principal_type");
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
        DirectAccessChangeBypassedRuleLog that = (DirectAccessChangeBypassedRuleLog) o;
        return Objects.equals(actorUserId, that.actorUserId)
                && Objects.equals(grantId, that.grantId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(permissionId, that.permissionId)
                && Objects.equals(requiredApprovals, that.requiredApprovals)
                && Objects.equals(roleId, that.roleId)
                && Objects.equals(ruleKey, that.ruleKey)
                && Objects.equals(ruleUnsatisfiable, that.ruleUnsatisfiable)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(targetPrincipalId, that.targetPrincipalId)
                && Objects.equals(targetPrincipalType, that.targetPrincipalType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actorUserId,
                grantId,
                organizationId,
                permissionId,
                requiredApprovals,
                roleId,
                ruleKey,
                ruleUnsatisfiable,
                scopePath,
                targetPrincipalId,
                targetPrincipalType,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DirectAccessChangeBypassedRuleLog{"
                + "actorUserId="
                + actorUserId
                + ", grantId="
                + grantId
                + ", organizationId="
                + organizationId
                + ", permissionId="
                + permissionId
                + ", requiredApprovals="
                + requiredApprovals
                + ", roleId="
                + roleId
                + ", ruleKey="
                + ruleKey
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

    /** Builds {@link DirectAccessChangeBypassedRuleLog}. */
    public static final class Builder {
        private JsonField<UUID> actorUserId = JsonField.missing();
        private JsonField<UUID> grantId = JsonField.missing();
        private UUID organizationId;
        private JsonField<UUID> permissionId = JsonField.missing();
        private Integer requiredApprovals;
        private JsonField<UUID> roleId = JsonField.missing();
        private String ruleKey;
        private Boolean ruleUnsatisfiable;
        private JsonField<String> scopePath = JsonField.missing();
        private UUID targetPrincipalId;
        private String targetPrincipalType;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>users.id</code> of the person who made the change; absent for a service account.
         *
         * @param actorUserId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actorUserId(UUID actorUserId) {
            this.actorUserId = JsonField.ofNullable(actorUserId);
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
         * The {@code required_approvals} property.
         *
         * @param requiredApprovals the value
         * @return this builder
         */
        public Builder requiredApprovals(Integer requiredApprovals) {
            this.requiredApprovals = requiredApprovals;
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
         * The {@code rule_key} property.
         *
         * @param ruleKey the value
         * @return this builder
         */
        public Builder ruleKey(String ruleKey) {
            this.ruleKey = ruleKey;
            return this;
        }

        /**
         * The change passed because no request for it could ever be decided: the organization had
         * too few eligible approvers besides the actor. Absent when the organization lets such
         * changes through and reports them (<code>allow_and_report</code>).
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
         * @param targetPrincipalId the value
         * @return this builder
         */
        public Builder targetPrincipalId(UUID targetPrincipalId) {
            this.targetPrincipalId = targetPrincipalId;
            return this;
        }

        /**
         * The {@code target_principal_type} property.
         *
         * @param targetPrincipalType the value
         * @return this builder
         */
        public Builder targetPrincipalType(String targetPrincipalType) {
            this.targetPrincipalType = targetPrincipalType;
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
         * The {@code DirectAccessChangeBypassedRuleLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DirectAccessChangeBypassedRuleLog build() {
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(requiredApprovals, "required_approvals");
            Utils.checkRequired(ruleKey, "rule_key");
            Utils.checkRequired(targetPrincipalId, "target_principal_id");
            Utils.checkRequired(targetPrincipalType, "target_principal_type");
            return new DirectAccessChangeBypassedRuleLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code DirectAccessChangeBypassedRuleLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DirectAccessChangeBypassedRuleLog fromJson(String json) {
        return Utils.parse(json, DirectAccessChangeBypassedRuleLog.class);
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
