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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * One permission a session's agent asked its owner for, and what became of it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeAccessAsk {
    @JsonProperty("agent_not_told")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> agentNotTold = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("decided_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> decidedAt = JsonField.missing();

    @JsonProperty("decision_note")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> decisionNote = JsonField.missing();

    @JsonProperty("granted_scopes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> grantedScopes = JsonField.missing();

    @JsonProperty("group_id")
    private UUID groupId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("owner_can_grant")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> ownerCanGrant = JsonField.missing();

    @JsonProperty("permission")
    private String permission;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("resume_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> resumeId = JsonField.missing();

    @JsonProperty("scope")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scope = JsonField.missing();

    @JsonProperty("session_id")
    private UUID sessionId;

    @JsonProperty("state")
    private CodeAccessAskStateDto state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeAccessAsk() {}

    private CodeAccessAsk(Builder builder) {
        this.agentNotTold = builder.agentNotTold;
        this.createdAt = builder.createdAt;
        this.decidedAt = builder.decidedAt;
        this.decisionNote = builder.decisionNote;
        this.grantedScopes = builder.grantedScopes.map(Utils::copyList);
        this.groupId = builder.groupId;
        this.id = builder.id;
        this.ownerCanGrant = builder.ownerCanGrant;
        this.permission = builder.permission;
        this.reason = builder.reason;
        this.resumeId = builder.resumeId;
        this.scope = builder.scope;
        this.sessionId = builder.sessionId;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeAccessAsk}.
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
        builder.agentNotTold = agentNotTold;
        builder.createdAt = createdAt;
        builder.decidedAt = decidedAt;
        builder.decisionNote = decisionNote;
        builder.grantedScopes = grantedScopes.map(Utils::mutableList);
        builder.groupId = groupId;
        builder.id = id;
        builder.ownerCanGrant = ownerCanGrant;
        builder.permission = permission;
        builder.reason = reason;
        builder.resumeId = resumeId;
        builder.scope = scope;
        builder.sessionId = sessionId;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * On a decision's answer: the agent could not be told of it, the owner should write to it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> agentNotTold() {
        return agentNotTold.asOptional();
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
     * The {@code decided_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> decidedAt() {
        return decidedAt.asOptional();
    }

    /**
     * The owner's note to the agent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> decisionNote() {
        return decisionNote.asOptional();
    }

    /**
     * On a granted ask, the scopes granted, the one asked for or narrower ones; empty is
     * organization-wide. The access lasts until the session is deleted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> grantedScopes() {
        return grantedScopes.asOptional();
    }

    /**
     * Shared by the permissions the agent asked for together.
     *
     * @return the value, never null
     */
    public UUID groupId() {
        return Utils.required(groupId, "group_id");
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
     * On a pending ask listed by the session's owner who may decide it: whether they hold the
     * permission on the scope asked for, so they can give it as asked.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> ownerCanGrant() {
        return ownerCanGrant.asOptional();
    }

    /**
     * The permission key (<code>container_app:read</code>).
     *
     * @return the value, never null
     */
    public String permission() {
        return Utils.required(permission, "permission");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The queued message that resumes the agent with its group's decisions, until delivered: the
     * agent acknowledges it once it read them itself.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> resumeId() {
        return resumeId.asOptional();
    }

    /**
     * The scope asked for; absent is organization-wide.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scope() {
        return scope.asOptional();
    }

    /**
     * The {@code session_id} property.
     *
     * @return the value, never null
     */
    public UUID sessionId() {
        return Utils.required(sessionId, "session_id");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public CodeAccessAskStateDto state() {
        return Utils.required(state, "state");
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
        CodeAccessAsk that = (CodeAccessAsk) o;
        return Objects.equals(agentNotTold, that.agentNotTold)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(decidedAt, that.decidedAt)
                && Objects.equals(decisionNote, that.decisionNote)
                && Objects.equals(grantedScopes, that.grantedScopes)
                && Objects.equals(groupId, that.groupId)
                && Objects.equals(id, that.id)
                && Objects.equals(ownerCanGrant, that.ownerCanGrant)
                && Objects.equals(permission, that.permission)
                && Objects.equals(reason, that.reason)
                && Objects.equals(resumeId, that.resumeId)
                && Objects.equals(scope, that.scope)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agentNotTold,
                createdAt,
                decidedAt,
                decisionNote,
                grantedScopes,
                groupId,
                id,
                ownerCanGrant,
                permission,
                reason,
                resumeId,
                scope,
                sessionId,
                state,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeAccessAsk{"
                + "agentNotTold="
                + agentNotTold
                + ", createdAt="
                + createdAt
                + ", decidedAt="
                + decidedAt
                + ", decisionNote="
                + decisionNote
                + ", grantedScopes="
                + grantedScopes
                + ", groupId="
                + groupId
                + ", id="
                + id
                + ", ownerCanGrant="
                + ownerCanGrant
                + ", permission="
                + permission
                + ", reason="
                + reason
                + ", resumeId="
                + resumeId
                + ", scope="
                + scope
                + ", sessionId="
                + sessionId
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeAccessAsk}. */
    public static final class Builder {
        private JsonField<Boolean> agentNotTold = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<OffsetDateTime> decidedAt = JsonField.missing();
        private JsonField<String> decisionNote = JsonField.missing();
        private JsonField<List<String>> grantedScopes = JsonField.missing();
        private UUID groupId;
        private UUID id;
        private JsonField<Boolean> ownerCanGrant = JsonField.missing();
        private String permission;
        private String reason;
        private JsonField<UUID> resumeId = JsonField.missing();
        private JsonField<String> scope = JsonField.missing();
        private UUID sessionId;
        private CodeAccessAskStateDto state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * On a decision's answer: the agent could not be told of it, the owner should write to it.
         *
         * @param agentNotTold the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder agentNotTold(Boolean agentNotTold) {
            this.agentNotTold = JsonField.ofNullable(agentNotTold);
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
         * The {@code decided_at} property.
         *
         * @param decidedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decidedAt(OffsetDateTime decidedAt) {
            this.decidedAt = JsonField.ofNullable(decidedAt);
            return this;
        }

        /**
         * The owner's note to the agent.
         *
         * @param decisionNote the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decisionNote(String decisionNote) {
            this.decisionNote = JsonField.ofNullable(decisionNote);
            return this;
        }

        /**
         * On a granted ask, the scopes granted, the one asked for or narrower ones; empty is
         * organization-wide. The access lasts until the session is deleted.
         *
         * @param grantedScopes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder grantedScopes(List<String> grantedScopes) {
            this.grantedScopes = JsonField.ofNullable(Utils.mutableList(grantedScopes));
            return this;
        }

        /**
         * Adds an item to {@code granted_scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantedScopesItem(String item) {
            List<String> items = this.grantedScopes.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.grantedScopes = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Shared by the permissions the agent asked for together.
         *
         * @param groupId the value
         * @return this builder
         */
        public Builder groupId(UUID groupId) {
            this.groupId = groupId;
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
         * On a pending ask listed by the session's owner who may decide it: whether they hold the
         * permission on the scope asked for, so they can give it as asked.
         *
         * @param ownerCanGrant the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerCanGrant(Boolean ownerCanGrant) {
            this.ownerCanGrant = JsonField.ofNullable(ownerCanGrant);
            return this;
        }

        /**
         * The permission key (<code>container_app:read</code>).
         *
         * @param permission the value
         * @return this builder
         */
        public Builder permission(String permission) {
            this.permission = permission;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The queued message that resumes the agent with its group's decisions, until delivered:
         * the agent acknowledges it once it read them itself.
         *
         * @param resumeId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resumeId(UUID resumeId) {
            this.resumeId = JsonField.ofNullable(resumeId);
            return this;
        }

        /**
         * The scope asked for; absent is organization-wide.
         *
         * @param scope the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scope(String scope) {
            this.scope = JsonField.ofNullable(scope);
            return this;
        }

        /**
         * The {@code session_id} property.
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(UUID sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(CodeAccessAskStateDto state) {
            this.state = state;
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
         * The {@code CodeAccessAsk}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeAccessAsk build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(groupId, "group_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(permission, "permission");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(sessionId, "session_id");
            Utils.checkRequired(state, "state");
            return new CodeAccessAsk(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeAccessAsk}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeAccessAsk fromJson(String json) {
        return Utils.parse(json, CodeAccessAsk.class);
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
