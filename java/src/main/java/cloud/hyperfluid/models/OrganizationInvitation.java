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
 * An invitation row as returned to API callers.
 *
 * <p>The token itself is deliberately absent: only its SHA-256 hash is persisted (<code>token_hash
 * </code>), and the raw token only ever leaves the console once, by email or in the response that
 * generated a link. This keeps the org-viewer-gated list endpoint from ever exposing a usable
 * token.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrganizationInvitation {
    @JsonProperty("access_mode")
    private AccessMode accessMode;

    @JsonProperty("access_summary")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InvitationAccessSummary> accessSummary = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("delivery")
    private InvitationDelivery delivery;

    @JsonProperty("email")
    private String email;

    @JsonProperty("email_error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> emailError = JsonField.missing();

    @JsonProperty("email_last_attempt_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> emailLastAttemptAt = JsonField.missing();

    @JsonProperty("email_status")
    private InvitationEmailStatus emailStatus;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("invited_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> invitedBy = JsonField.missing();

    @JsonProperty("kind")
    private InvitationKind kind;

    @JsonProperty("link_generated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> linkGeneratedAt = JsonField.missing();

    @JsonProperty("link_generated_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> linkGeneratedBy = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("responded_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> respondedAt = JsonField.missing();

    @JsonProperty("role_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> roleId = JsonField.missing();

    @JsonProperty("status")
    private String status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrganizationInvitation() {}

    private OrganizationInvitation(Builder builder) {
        this.accessMode = builder.accessMode;
        this.accessSummary = builder.accessSummary;
        this.createdAt = builder.createdAt;
        this.delivery = builder.delivery;
        this.email = builder.email;
        this.emailError = builder.emailError;
        this.emailLastAttemptAt = builder.emailLastAttemptAt;
        this.emailStatus = builder.emailStatus;
        this.expiresAt = builder.expiresAt;
        this.id = builder.id;
        this.invitedBy = builder.invitedBy;
        this.kind = builder.kind;
        this.linkGeneratedAt = builder.linkGeneratedAt;
        this.linkGeneratedBy = builder.linkGeneratedBy;
        this.organizationId = builder.organizationId;
        this.respondedAt = builder.respondedAt;
        this.roleId = builder.roleId;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrganizationInvitation}.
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
        builder.accessMode = accessMode;
        builder.accessSummary = accessSummary;
        builder.createdAt = createdAt;
        builder.delivery = delivery;
        builder.email = email;
        builder.emailError = emailError;
        builder.emailLastAttemptAt = emailLastAttemptAt;
        builder.emailStatus = emailStatus;
        builder.expiresAt = expiresAt;
        builder.id = id;
        builder.invitedBy = invitedBy;
        builder.kind = kind;
        builder.linkGeneratedAt = linkGeneratedAt;
        builder.linkGeneratedBy = linkGeneratedBy;
        builder.organizationId = organizationId;
        builder.respondedAt = respondedAt;
        builder.roleId = roleId;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access_mode} property.
     *
     * @return the value, empty when unset
     */
    public Optional<AccessMode> accessMode() {
        return Optional.ofNullable(accessMode);
    }

    /**
     * The {@code access_summary} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InvitationAccessSummary> accessSummary() {
        return accessSummary.asOptional();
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
     * The {@code delivery} property.
     *
     * @return the value, empty when unset
     */
    public Optional<InvitationDelivery> delivery() {
        return Optional.ofNullable(delivery);
    }

    /**
     * The {@code email} property.
     *
     * @return the value, never null
     */
    public String email() {
        return Utils.required(email, "email");
    }

    /**
     * Why the latest attempt failed, set only when <code>email_status</code> is <code>failed</code>
     * .
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> emailError() {
        return emailError.asOptional();
    }

    /**
     * When the invitation e-mail was last attempted, <code>None</code> before any attempt.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> emailLastAttemptAt() {
        return emailLastAttemptAt.asOptional();
    }

    /**
     * The {@code email_status} property.
     *
     * @return the value, never null
     */
    public InvitationEmailStatus emailStatus() {
        return Utils.required(emailStatus, "email_status");
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime expiresAt() {
        return Utils.required(expiresAt, "expires_at");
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
     * <code>None</code> for invitations sent by the platform cockpit, whose admins are not console
     * users.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> invitedBy() {
        return invitedBy.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, empty when unset
     */
    public Optional<InvitationKind> kind() {
        return Optional.ofNullable(kind);
    }

    /**
     * When a shareable link was last generated for this invitation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> linkGeneratedAt() {
        return linkGeneratedAt.asOptional();
    }

    /**
     * Who last generated a shareable link: the console user's email, or the platform label for
     * owner invitations (the admin is logged by the cockpit).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> linkGeneratedBy() {
        return linkGeneratedBy.asOptional();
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
     * The {@code responded_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> respondedAt() {
        return respondedAt.asOptional();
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
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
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
        OrganizationInvitation that = (OrganizationInvitation) o;
        return Objects.equals(accessMode, that.accessMode)
                && Objects.equals(accessSummary, that.accessSummary)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(delivery, that.delivery)
                && Objects.equals(email, that.email)
                && Objects.equals(emailError, that.emailError)
                && Objects.equals(emailLastAttemptAt, that.emailLastAttemptAt)
                && Objects.equals(emailStatus, that.emailStatus)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(id, that.id)
                && Objects.equals(invitedBy, that.invitedBy)
                && Objects.equals(kind, that.kind)
                && Objects.equals(linkGeneratedAt, that.linkGeneratedAt)
                && Objects.equals(linkGeneratedBy, that.linkGeneratedBy)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(respondedAt, that.respondedAt)
                && Objects.equals(roleId, that.roleId)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessMode,
                accessSummary,
                createdAt,
                delivery,
                email,
                emailError,
                emailLastAttemptAt,
                emailStatus,
                expiresAt,
                id,
                invitedBy,
                kind,
                linkGeneratedAt,
                linkGeneratedBy,
                organizationId,
                respondedAt,
                roleId,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OrganizationInvitation{"
                + "accessMode="
                + accessMode
                + ", accessSummary="
                + accessSummary
                + ", createdAt="
                + createdAt
                + ", delivery="
                + delivery
                + ", email="
                + email
                + ", emailError="
                + emailError
                + ", emailLastAttemptAt="
                + emailLastAttemptAt
                + ", emailStatus="
                + emailStatus
                + ", expiresAt="
                + expiresAt
                + ", id="
                + id
                + ", invitedBy="
                + invitedBy
                + ", kind="
                + kind
                + ", linkGeneratedAt="
                + linkGeneratedAt
                + ", linkGeneratedBy="
                + linkGeneratedBy
                + ", organizationId="
                + organizationId
                + ", respondedAt="
                + respondedAt
                + ", roleId="
                + roleId
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrganizationInvitation}. */
    public static final class Builder {
        private AccessMode accessMode;
        private JsonField<InvitationAccessSummary> accessSummary = JsonField.missing();
        private OffsetDateTime createdAt;
        private InvitationDelivery delivery;
        private String email;
        private JsonField<String> emailError = JsonField.missing();
        private JsonField<OffsetDateTime> emailLastAttemptAt = JsonField.missing();
        private InvitationEmailStatus emailStatus;
        private OffsetDateTime expiresAt;
        private UUID id;
        private JsonField<UUID> invitedBy = JsonField.missing();
        private InvitationKind kind;
        private JsonField<OffsetDateTime> linkGeneratedAt = JsonField.missing();
        private JsonField<String> linkGeneratedBy = JsonField.missing();
        private UUID organizationId;
        private JsonField<OffsetDateTime> respondedAt = JsonField.missing();
        private JsonField<UUID> roleId = JsonField.missing();
        private String status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access_mode} property.
         *
         * @param accessMode the value
         * @return this builder
         */
        public Builder accessMode(AccessMode accessMode) {
            this.accessMode = accessMode;
            return this;
        }

        /**
         * The {@code access_summary} property.
         *
         * @param accessSummary the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder accessSummary(InvitationAccessSummary accessSummary) {
            this.accessSummary = JsonField.ofNullable(accessSummary);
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
         * The {@code delivery} property.
         *
         * @param delivery the value
         * @return this builder
         */
        public Builder delivery(InvitationDelivery delivery) {
            this.delivery = delivery;
            return this;
        }

        /**
         * The {@code email} property.
         *
         * @param email the value
         * @return this builder
         */
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /**
         * Why the latest attempt failed, set only when <code>email_status</code> is <code>failed
         * </code>.
         *
         * @param emailError the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder emailError(String emailError) {
            this.emailError = JsonField.ofNullable(emailError);
            return this;
        }

        /**
         * When the invitation e-mail was last attempted, <code>None</code> before any attempt.
         *
         * @param emailLastAttemptAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder emailLastAttemptAt(OffsetDateTime emailLastAttemptAt) {
            this.emailLastAttemptAt = JsonField.ofNullable(emailLastAttemptAt);
            return this;
        }

        /**
         * The {@code email_status} property.
         *
         * @param emailStatus the value
         * @return this builder
         */
        public Builder emailStatus(InvitationEmailStatus emailStatus) {
            this.emailStatus = emailStatus;
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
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
         * <code>None</code> for invitations sent by the platform cockpit, whose admins are not
         * console users.
         *
         * @param invitedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder invitedBy(UUID invitedBy) {
            this.invitedBy = JsonField.ofNullable(invitedBy);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(InvitationKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * When a shareable link was last generated for this invitation.
         *
         * @param linkGeneratedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder linkGeneratedAt(OffsetDateTime linkGeneratedAt) {
            this.linkGeneratedAt = JsonField.ofNullable(linkGeneratedAt);
            return this;
        }

        /**
         * Who last generated a shareable link: the console user's email, or the platform label for
         * owner invitations (the admin is logged by the cockpit).
         *
         * @param linkGeneratedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder linkGeneratedBy(String linkGeneratedBy) {
            this.linkGeneratedBy = JsonField.ofNullable(linkGeneratedBy);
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
         * The {@code responded_at} property.
         *
         * @param respondedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder respondedAt(OffsetDateTime respondedAt) {
            this.respondedAt = JsonField.ofNullable(respondedAt);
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
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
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
         * The {@code OrganizationInvitation}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrganizationInvitation build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(email, "email");
            Utils.checkRequired(emailStatus, "email_status");
            Utils.checkRequired(expiresAt, "expires_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(status, "status");
            return new OrganizationInvitation(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrganizationInvitation}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrganizationInvitation fromJson(String json) {
        return Utils.parse(json, OrganizationInvitation.class);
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
