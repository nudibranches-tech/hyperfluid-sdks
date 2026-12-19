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
 * One role binding of a member of an organization.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MemberRoleBinding {
    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> createdAt = JsonField.missing();

    @JsonProperty("created_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> createdBy = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("grant_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> grantId = JsonField.missing();

    @JsonProperty("group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MemberRoleGroup> group = JsonField.missing();

    @JsonProperty("invitation_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> invitationId = JsonField.missing();

    @JsonProperty("role_id")
    private UUID roleId;

    @JsonProperty("role_is_system")
    private Boolean roleIsSystem;

    @JsonProperty("role_name")
    private String roleName;

    @JsonProperty("scope")
    private MemberRoleScope scope;

    @JsonProperty("source")
    private String source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MemberRoleBinding() {}

    private MemberRoleBinding(Builder builder) {
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.expiresAt = builder.expiresAt;
        this.grantId = builder.grantId;
        this.group = builder.group;
        this.invitationId = builder.invitationId;
        this.roleId = builder.roleId;
        this.roleIsSystem = builder.roleIsSystem;
        this.roleName = builder.roleName;
        this.scope = builder.scope;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MemberRoleBinding}.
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
        builder.createdAt = createdAt;
        builder.createdBy = createdBy;
        builder.expiresAt = expiresAt;
        builder.grantId = grantId;
        builder.group = group;
        builder.invitationId = invitationId;
        builder.roleId = roleId;
        builder.roleIsSystem = roleIsSystem;
        builder.roleName = roleName;
        builder.scope = scope;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * Who wrote it: <code>user:&lt;id&gt;</code>, <code>service_account:&lt;id&gt;</code>, <code>
     * request:&lt;id&gt;</code> or <code>system</code>; <code>None</code> when unknown.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> createdBy() {
        return createdBy.asOptional();
    }

    /**
     * When the binding ends; <code>None</code> lasts until revoked.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The grant row; <code>None</code> for a <code>user_roles</code> membership that has no grant.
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
    public Optional<MemberRoleGroup> group() {
        return group.asOptional();
    }

    /**
     * The invitation that gave the binding, when one did.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> invitationId() {
        return invitationId.asOptional();
    }

    /**
     * The {@code role_id} property.
     *
     * @return the value, never null
     */
    public UUID roleId() {
        return Utils.required(roleId, "role_id");
    }

    /**
     * The {@code role_is_system} property.
     *
     * @return the value, never null
     */
    public Boolean roleIsSystem() {
        return Utils.required(roleIsSystem, "role_is_system");
    }

    /**
     * The {@code role_name} property.
     *
     * @return the value, never null
     */
    public String roleName() {
        return Utils.required(roleName, "role_name");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public MemberRoleScope scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * <code>user_role</code> (an organization-wide role, with its mirror grant), <code>role_binding
     * </code> (a role bound to the user at a scope) or <code>group_role_binding</code> (a role
     * bound to a group the user belongs to).
     *
     * @return the value, never null
     */
    public String source() {
        return Utils.required(source, "source");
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
        MemberRoleBinding that = (MemberRoleBinding) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(grantId, that.grantId)
                && Objects.equals(group, that.group)
                && Objects.equals(invitationId, that.invitationId)
                && Objects.equals(roleId, that.roleId)
                && Objects.equals(roleIsSystem, that.roleIsSystem)
                && Objects.equals(roleName, that.roleName)
                && Objects.equals(scope, that.scope)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                createdBy,
                expiresAt,
                grantId,
                group,
                invitationId,
                roleId,
                roleIsSystem,
                roleName,
                scope,
                source,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "MemberRoleBinding{"
                + "createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", expiresAt="
                + expiresAt
                + ", grantId="
                + grantId
                + ", group="
                + group
                + ", invitationId="
                + invitationId
                + ", roleId="
                + roleId
                + ", roleIsSystem="
                + roleIsSystem
                + ", roleName="
                + roleName
                + ", scope="
                + scope
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MemberRoleBinding}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> createdAt = JsonField.missing();
        private JsonField<String> createdBy = JsonField.missing();
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<UUID> grantId = JsonField.missing();
        private JsonField<MemberRoleGroup> group = JsonField.missing();
        private JsonField<UUID> invitationId = JsonField.missing();
        private UUID roleId;
        private Boolean roleIsSystem;
        private String roleName;
        private MemberRoleScope scope;
        private String source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * Who wrote it: <code>user:&lt;id&gt;</code>, <code>service_account:&lt;id&gt;</code>,
         * <code>request:&lt;id&gt;</code> or <code>system</code>; <code>None</code> when unknown.
         *
         * @param createdBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdBy(String createdBy) {
            this.createdBy = JsonField.ofNullable(createdBy);
            return this;
        }

        /**
         * When the binding ends; <code>None</code> lasts until revoked.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The grant row; <code>None</code> for a <code>user_roles</code> membership that has no
         * grant.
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
        public Builder group(MemberRoleGroup group) {
            this.group = JsonField.ofNullable(group);
            return this;
        }

        /**
         * The invitation that gave the binding, when one did.
         *
         * @param invitationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder invitationId(UUID invitationId) {
            this.invitationId = JsonField.ofNullable(invitationId);
            return this;
        }

        /**
         * The {@code role_id} property.
         *
         * @param roleId the value
         * @return this builder
         */
        public Builder roleId(UUID roleId) {
            this.roleId = roleId;
            return this;
        }

        /**
         * The {@code role_is_system} property.
         *
         * @param roleIsSystem the value
         * @return this builder
         */
        public Builder roleIsSystem(Boolean roleIsSystem) {
            this.roleIsSystem = roleIsSystem;
            return this;
        }

        /**
         * The {@code role_name} property.
         *
         * @param roleName the value
         * @return this builder
         */
        public Builder roleName(String roleName) {
            this.roleName = roleName;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(MemberRoleScope scope) {
            this.scope = scope;
            return this;
        }

        /**
         * <code>user_role</code> (an organization-wide role, with its mirror grant), <code>
         * role_binding</code> (a role bound to the user at a scope) or <code>group_role_binding
         * </code> (a role bound to a group the user belongs to).
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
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
         * The {@code MemberRoleBinding}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MemberRoleBinding build() {
            Utils.checkRequired(roleId, "role_id");
            Utils.checkRequired(roleIsSystem, "role_is_system");
            Utils.checkRequired(roleName, "role_name");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(source, "source");
            return new MemberRoleBinding(this);
        }
    }

    /**
     * Parse {@code json} as {@code MemberRoleBinding}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MemberRoleBinding fromJson(String json) {
        return Utils.parse(json, MemberRoleBinding.class);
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
