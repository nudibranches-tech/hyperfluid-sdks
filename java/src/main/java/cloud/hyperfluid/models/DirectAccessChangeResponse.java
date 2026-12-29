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
 * One change of access made outside a request.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DirectAccessChangeResponse {
    @JsonProperty("acknowledgement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Acknowledgement> acknowledgement = JsonField.missing();

    @JsonProperty("actor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PrincipalRef> actor = JsonField.missing();

    @JsonProperty("actor_unknown")
    private Boolean actorUnknown;

    @JsonProperty("attribute_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> attributeKey = JsonField.missing();

    @JsonProperty("bypassed_rule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ApprovalRuleKey> bypassedRule = JsonField.missing();

    @JsonProperty("change")
    private String change;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("effect")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> effect = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<GroupRef> group = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("permission_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> permissionKey = JsonField.missing();

    @JsonProperty("role")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RoleRef> role = JsonField.missing();

    @JsonProperty("scope_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopePath = JsonField.missing();

    @JsonProperty("target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PrincipalRef> target = JsonField.missing();

    @JsonProperty("untrusted_text")
    private DirectChangeText untrustedText;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DirectAccessChangeResponse() {}

    private DirectAccessChangeResponse(Builder builder) {
        this.acknowledgement = builder.acknowledgement;
        this.actor = builder.actor;
        this.actorUnknown = builder.actorUnknown;
        this.attributeKey = builder.attributeKey;
        this.bypassedRule = builder.bypassedRule;
        this.change = builder.change;
        this.createdAt = builder.createdAt;
        this.effect = builder.effect;
        this.expiresAt = builder.expiresAt;
        this.group = builder.group;
        this.id = builder.id;
        this.permissionKey = builder.permissionKey;
        this.role = builder.role;
        this.scopePath = builder.scopePath;
        this.target = builder.target;
        this.untrustedText = builder.untrustedText;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DirectAccessChangeResponse}.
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
        builder.acknowledgement = acknowledgement;
        builder.actor = actor;
        builder.actorUnknown = actorUnknown;
        builder.attributeKey = attributeKey;
        builder.bypassedRule = bypassedRule;
        builder.change = change;
        builder.createdAt = createdAt;
        builder.effect = effect;
        builder.expiresAt = expiresAt;
        builder.group = group;
        builder.id = id;
        builder.permissionKey = permissionKey;
        builder.role = role;
        builder.scopePath = scopePath;
        builder.target = target;
        builder.untrustedText = untrustedText;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code acknowledgement} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Acknowledgement> acknowledgement() {
        return acknowledgement.asOptional();
    }

    /**
     * The {@code actor} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PrincipalRef> actor() {
        return actor.asOptional();
    }

    /**
     * The {@code actor_unknown} property.
     *
     * @return the value, never null
     */
    public Boolean actorUnknown() {
        return Utils.required(actorUnknown, "actor_unknown");
    }

    /**
     * The {@code attribute_key} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> attributeKey() {
        return attributeKey.asOptional();
    }

    /**
     * The {@code bypassed_rule} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ApprovalRuleKey> bypassedRule() {
        return bypassedRule.asOptional();
    }

    /**
     * <code>grant</code>, <code>revoke</code>, <code>role_bind</code>, <code>role_unbind</code>,
     * <code>member_add</code>, <code>member_remove</code>, <code>org_member_remove</code>, <code>
     * role_widen</code>, <code>role_narrow</code>, <code>org_role_assign</code>, <code>
     * invitation_role</code>, <code>deny_lifted</code>, <code>attribute_set</code> or <code>
     * guardrail_removed</code>.
     *
     * @return the value, never null
     */
    public String change() {
        return Utils.required(change, "change");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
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
     * The {@code group} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<GroupRef> group() {
        return group.asOptional();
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
     * The {@code permission_key} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> permissionKey() {
        return permissionKey.asOptional();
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
     * The {@code scope_path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scopePath() {
        return scopePath.asOptional();
    }

    /**
     * The {@code target} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PrincipalRef> target() {
        return target.asOptional();
    }

    /**
     * The {@code untrusted_text} property.
     *
     * @return the value, never null
     */
    public DirectChangeText untrustedText() {
        return Utils.required(untrustedText, "untrusted_text");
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
        DirectAccessChangeResponse that = (DirectAccessChangeResponse) o;
        return Objects.equals(acknowledgement, that.acknowledgement)
                && Objects.equals(actor, that.actor)
                && Objects.equals(actorUnknown, that.actorUnknown)
                && Objects.equals(attributeKey, that.attributeKey)
                && Objects.equals(bypassedRule, that.bypassedRule)
                && Objects.equals(change, that.change)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(effect, that.effect)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(group, that.group)
                && Objects.equals(id, that.id)
                && Objects.equals(permissionKey, that.permissionKey)
                && Objects.equals(role, that.role)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(target, that.target)
                && Objects.equals(untrustedText, that.untrustedText)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acknowledgement,
                actor,
                actorUnknown,
                attributeKey,
                bypassedRule,
                change,
                createdAt,
                effect,
                expiresAt,
                group,
                id,
                permissionKey,
                role,
                scopePath,
                target,
                untrustedText,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DirectAccessChangeResponse{"
                + "acknowledgement="
                + acknowledgement
                + ", actor="
                + actor
                + ", actorUnknown="
                + actorUnknown
                + ", attributeKey="
                + attributeKey
                + ", bypassedRule="
                + bypassedRule
                + ", change="
                + change
                + ", createdAt="
                + createdAt
                + ", effect="
                + effect
                + ", expiresAt="
                + expiresAt
                + ", group="
                + group
                + ", id="
                + id
                + ", permissionKey="
                + permissionKey
                + ", role="
                + role
                + ", scopePath="
                + scopePath
                + ", target="
                + target
                + ", untrustedText="
                + untrustedText
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DirectAccessChangeResponse}. */
    public static final class Builder {
        private JsonField<Acknowledgement> acknowledgement = JsonField.missing();
        private JsonField<PrincipalRef> actor = JsonField.missing();
        private Boolean actorUnknown;
        private JsonField<String> attributeKey = JsonField.missing();
        private JsonField<ApprovalRuleKey> bypassedRule = JsonField.missing();
        private String change;
        private OffsetDateTime createdAt;
        private JsonField<String> effect = JsonField.missing();
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<GroupRef> group = JsonField.missing();
        private UUID id;
        private JsonField<String> permissionKey = JsonField.missing();
        private JsonField<RoleRef> role = JsonField.missing();
        private JsonField<String> scopePath = JsonField.missing();
        private JsonField<PrincipalRef> target = JsonField.missing();
        private DirectChangeText untrustedText;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code acknowledgement} property.
         *
         * @param acknowledgement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder acknowledgement(Acknowledgement acknowledgement) {
            this.acknowledgement = JsonField.ofNullable(acknowledgement);
            return this;
        }

        /**
         * The {@code actor} property.
         *
         * @param actor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actor(PrincipalRef actor) {
            this.actor = JsonField.ofNullable(actor);
            return this;
        }

        /**
         * The {@code actor_unknown} property.
         *
         * @param actorUnknown the value
         * @return this builder
         */
        public Builder actorUnknown(Boolean actorUnknown) {
            this.actorUnknown = actorUnknown;
            return this;
        }

        /**
         * The {@code attribute_key} property.
         *
         * @param attributeKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder attributeKey(String attributeKey) {
            this.attributeKey = JsonField.ofNullable(attributeKey);
            return this;
        }

        /**
         * The {@code bypassed_rule} property.
         *
         * @param bypassedRule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bypassedRule(ApprovalRuleKey bypassedRule) {
            this.bypassedRule = JsonField.ofNullable(bypassedRule);
            return this;
        }

        /**
         * <code>grant</code>, <code>revoke</code>, <code>role_bind</code>, <code>role_unbind</code>
         * , <code>member_add</code>, <code>member_remove</code>, <code>org_member_remove</code>,
         * <code>role_widen</code>, <code>role_narrow</code>, <code>org_role_assign</code>, <code>
         * invitation_role</code>, <code>deny_lifted</code>, <code>attribute_set</code> or <code>
         * guardrail_removed</code>.
         *
         * @param change the value
         * @return this builder
         */
        public Builder change(String change) {
            this.change = change;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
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
         * The {@code target} property.
         *
         * @param target the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder target(PrincipalRef target) {
            this.target = JsonField.ofNullable(target);
            return this;
        }

        /**
         * The {@code untrusted_text} property.
         *
         * @param untrustedText the value
         * @return this builder
         */
        public Builder untrustedText(DirectChangeText untrustedText) {
            this.untrustedText = untrustedText;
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
         * The {@code DirectAccessChangeResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DirectAccessChangeResponse build() {
            Utils.checkRequired(actorUnknown, "actor_unknown");
            Utils.checkRequired(change, "change");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(untrustedText, "untrusted_text");
            return new DirectAccessChangeResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DirectAccessChangeResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DirectAccessChangeResponse fromJson(String json) {
        return Utils.parse(json, DirectAccessChangeResponse.class);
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
