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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PaginatedResponseListAuditLogItemDataItem {
    @JsonProperty("actor_kind")
    private AuditActorKind actorKind;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("event")
    private AuditLogEvent event;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("oauth_id")
    private UUID oauthId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("original_timestamp")
    private OffsetDateTime originalTimestamp;

    @JsonProperty("platform_client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> platformClientId = JsonField.missing();

    @JsonProperty("service_account_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> serviceAccountId = JsonField.missing();

    @JsonProperty("service_account_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> serviceAccountName = JsonField.missing();

    @JsonProperty("user")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<User> user = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PaginatedResponseListAuditLogItemDataItem() {}

    private PaginatedResponseListAuditLogItemDataItem(Builder builder) {
        this.actorKind = builder.actorKind;
        this.createdAt = builder.createdAt;
        this.event = builder.event;
        this.id = builder.id;
        this.oauthId = builder.oauthId;
        this.organizationId = builder.organizationId;
        this.originalTimestamp = builder.originalTimestamp;
        this.platformClientId = builder.platformClientId;
        this.serviceAccountId = builder.serviceAccountId;
        this.serviceAccountName = builder.serviceAccountName;
        this.user = builder.user;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PaginatedResponseListAuditLogItemDataItem}.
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
        builder.actorKind = actorKind;
        builder.createdAt = createdAt;
        builder.event = event;
        builder.id = id;
        builder.oauthId = oauthId;
        builder.organizationId = organizationId;
        builder.originalTimestamp = originalTimestamp;
        builder.platformClientId = platformClientId;
        builder.serviceAccountId = serviceAccountId;
        builder.serviceAccountName = serviceAccountName;
        builder.user = user;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code actor_kind} property.
     *
     * @return the value, never null
     */
    public AuditActorKind actorKind() {
        return Utils.required(actorKind, "actor_kind");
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
     * The {@code event} property.
     *
     * @return the value, never null
     */
    public AuditLogEvent event() {
        return Utils.required(event, "event");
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
     * The {@code oauth_id} property.
     *
     * @return the value, never null
     */
    public UUID oauthId() {
        return Utils.required(oauthId, "oauth_id");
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
     * The {@code original_timestamp} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime originalTimestamp() {
        return Utils.required(originalTimestamp, "original_timestamp");
    }

    /**
     * Set only when <code>actor_kind</code> is <code>platform</code> — see <code>
     * AuditEntry::platform_client_id</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> platformClientId() {
        return platformClientId.asOptional();
    }

    /**
     * Set only when <code>actor_kind</code> is <code>service_account</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> serviceAccountId() {
        return serviceAccountId.asOptional();
    }

    /**
     * The {@code service_account_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> serviceAccountName() {
        return serviceAccountName.asOptional();
    }

    /**
     * The {@code user} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<User> user() {
        return user.asOptional();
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
        PaginatedResponseListAuditLogItemDataItem that =
                (PaginatedResponseListAuditLogItemDataItem) o;
        return Objects.equals(actorKind, that.actorKind)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(event, that.event)
                && Objects.equals(id, that.id)
                && Objects.equals(oauthId, that.oauthId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(originalTimestamp, that.originalTimestamp)
                && Objects.equals(platformClientId, that.platformClientId)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(serviceAccountName, that.serviceAccountName)
                && Objects.equals(user, that.user)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actorKind,
                createdAt,
                event,
                id,
                oauthId,
                organizationId,
                originalTimestamp,
                platformClientId,
                serviceAccountId,
                serviceAccountName,
                user,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PaginatedResponseListAuditLogItemDataItem{"
                + "actorKind="
                + actorKind
                + ", createdAt="
                + createdAt
                + ", event="
                + event
                + ", id="
                + id
                + ", oauthId="
                + oauthId
                + ", organizationId="
                + organizationId
                + ", originalTimestamp="
                + originalTimestamp
                + ", platformClientId="
                + platformClientId
                + ", serviceAccountId="
                + serviceAccountId
                + ", serviceAccountName="
                + serviceAccountName
                + ", user="
                + user
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PaginatedResponseListAuditLogItemDataItem}. */
    public static final class Builder {
        private AuditActorKind actorKind;
        private OffsetDateTime createdAt;
        private AuditLogEvent event;
        private UUID id;
        private UUID oauthId;
        private UUID organizationId;
        private OffsetDateTime originalTimestamp;
        private JsonField<String> platformClientId = JsonField.missing();
        private JsonField<UUID> serviceAccountId = JsonField.missing();
        private JsonField<String> serviceAccountName = JsonField.missing();
        private JsonField<User> user = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code actor_kind} property.
         *
         * @param actorKind the value
         * @return this builder
         */
        public Builder actorKind(AuditActorKind actorKind) {
            this.actorKind = actorKind;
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
         * The {@code event} property.
         *
         * @param event the value
         * @return this builder
         */
        public Builder event(AuditLogEvent event) {
            this.event = event;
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
         * The {@code oauth_id} property.
         *
         * @param oauthId the value
         * @return this builder
         */
        public Builder oauthId(UUID oauthId) {
            this.oauthId = oauthId;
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
         * The {@code original_timestamp} property.
         *
         * @param originalTimestamp the value
         * @return this builder
         */
        public Builder originalTimestamp(OffsetDateTime originalTimestamp) {
            this.originalTimestamp = originalTimestamp;
            return this;
        }

        /**
         * Set only when <code>actor_kind</code> is <code>platform</code> — see <code>
         * AuditEntry::platform_client_id</code>.
         *
         * @param platformClientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder platformClientId(String platformClientId) {
            this.platformClientId = JsonField.ofNullable(platformClientId);
            return this;
        }

        /**
         * Set only when <code>actor_kind</code> is <code>service_account</code>.
         *
         * @param serviceAccountId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = JsonField.ofNullable(serviceAccountId);
            return this;
        }

        /**
         * The {@code service_account_name} property.
         *
         * @param serviceAccountName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountName(String serviceAccountName) {
            this.serviceAccountName = JsonField.ofNullable(serviceAccountName);
            return this;
        }

        /**
         * The {@code user} property.
         *
         * @param user the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder user(User user) {
            this.user = JsonField.ofNullable(user);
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
         * The {@code PaginatedResponseListAuditLogItemDataItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PaginatedResponseListAuditLogItemDataItem build() {
            Utils.checkRequired(actorKind, "actor_kind");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(event, "event");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(oauthId, "oauth_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(originalTimestamp, "original_timestamp");
            return new PaginatedResponseListAuditLogItemDataItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code PaginatedResponseListAuditLogItemDataItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PaginatedResponseListAuditLogItemDataItem fromJson(String json) {
        return Utils.parse(json, PaginatedResponseListAuditLogItemDataItem.class);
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
