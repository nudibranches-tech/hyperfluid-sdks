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
 * One ticket as the tenant sees it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SupportTicketResponse {
    @JsonProperty("category")
    private TicketCategory category;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by_display")
    private String createdByDisplay;

    @JsonProperty("created_by_user_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> createdByUserId = JsonField.missing();

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("hyperfluid_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> hyperfluidVersion = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("last_activity_at")
    private OffsetDateTime lastActivityAt;

    @JsonProperty("locale")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> locale = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("priority")
    private TicketPriority priority;

    @JsonProperty("reference")
    private String reference;

    @JsonProperty("resource_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceId = JsonField.missing();

    @JsonProperty("resource_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceKind = JsonField.missing();

    @JsonProperty("route")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> route = JsonField.missing();

    @JsonProperty("status")
    private TicketStatus status;

    @JsonProperty("subject")
    private String subject;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SupportTicketResponse() {}

    private SupportTicketResponse(Builder builder) {
        this.category = builder.category;
        this.createdAt = builder.createdAt;
        this.createdByDisplay = builder.createdByDisplay;
        this.createdByUserId = builder.createdByUserId;
        this.harborId = builder.harborId;
        this.hyperfluidVersion = builder.hyperfluidVersion;
        this.id = builder.id;
        this.lastActivityAt = builder.lastActivityAt;
        this.locale = builder.locale;
        this.organizationId = builder.organizationId;
        this.priority = builder.priority;
        this.reference = builder.reference;
        this.resourceId = builder.resourceId;
        this.resourceKind = builder.resourceKind;
        this.route = builder.route;
        this.status = builder.status;
        this.subject = builder.subject;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SupportTicketResponse}.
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
        builder.category = category;
        builder.createdAt = createdAt;
        builder.createdByDisplay = createdByDisplay;
        builder.createdByUserId = createdByUserId;
        builder.harborId = harborId;
        builder.hyperfluidVersion = hyperfluidVersion;
        builder.id = id;
        builder.lastActivityAt = lastActivityAt;
        builder.locale = locale;
        builder.organizationId = organizationId;
        builder.priority = priority;
        builder.reference = reference;
        builder.resourceId = resourceId;
        builder.resourceKind = resourceKind;
        builder.route = route;
        builder.status = status;
        builder.subject = subject;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code category} property.
     *
     * @return the value, never null
     */
    public TicketCategory category() {
        return Utils.required(category, "category");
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
     * The {@code created_by_display} property.
     *
     * @return the value, never null
     */
    public String createdByDisplay() {
        return Utils.required(createdByDisplay, "created_by_display");
    }

    /**
     * The {@code created_by_user_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> createdByUserId() {
        return createdByUserId.asOptional();
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * The {@code hyperfluid_version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> hyperfluidVersion() {
        return hyperfluidVersion.asOptional();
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
     * The {@code last_activity_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastActivityAt() {
        return Utils.required(lastActivityAt, "last_activity_at");
    }

    /**
     * The {@code locale} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> locale() {
        return locale.asOptional();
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
     * The {@code priority} property.
     *
     * @return the value, never null
     */
    public TicketPriority priority() {
        return Utils.required(priority, "priority");
    }

    /**
     * Human-readable handle, <code>HF-&lt;n&gt;</code> — what to quote on a call.
     *
     * @return the value, never null
     */
    public String reference() {
        return Utils.required(reference, "reference");
    }

    /**
     * The {@code resource_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceId() {
        return resourceId.asOptional();
    }

    /**
     * The {@code resource_kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceKind() {
        return resourceKind.asOptional();
    }

    /**
     * The {@code route} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> route() {
        return route.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public TicketStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code subject} property.
     *
     * @return the value, never null
     */
    public String subject() {
        return Utils.required(subject, "subject");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        SupportTicketResponse that = (SupportTicketResponse) o;
        return Objects.equals(category, that.category)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdByDisplay, that.createdByDisplay)
                && Objects.equals(createdByUserId, that.createdByUserId)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(hyperfluidVersion, that.hyperfluidVersion)
                && Objects.equals(id, that.id)
                && Objects.equals(lastActivityAt, that.lastActivityAt)
                && Objects.equals(locale, that.locale)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(priority, that.priority)
                && Objects.equals(reference, that.reference)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(resourceKind, that.resourceKind)
                && Objects.equals(route, that.route)
                && Objects.equals(status, that.status)
                && Objects.equals(subject, that.subject)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                category,
                createdAt,
                createdByDisplay,
                createdByUserId,
                harborId,
                hyperfluidVersion,
                id,
                lastActivityAt,
                locale,
                organizationId,
                priority,
                reference,
                resourceId,
                resourceKind,
                route,
                status,
                subject,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SupportTicketResponse{"
                + "category="
                + category
                + ", createdAt="
                + createdAt
                + ", createdByDisplay="
                + createdByDisplay
                + ", createdByUserId="
                + createdByUserId
                + ", harborId="
                + harborId
                + ", hyperfluidVersion="
                + hyperfluidVersion
                + ", id="
                + id
                + ", lastActivityAt="
                + lastActivityAt
                + ", locale="
                + locale
                + ", organizationId="
                + organizationId
                + ", priority="
                + priority
                + ", reference="
                + reference
                + ", resourceId="
                + resourceId
                + ", resourceKind="
                + resourceKind
                + ", route="
                + route
                + ", status="
                + status
                + ", subject="
                + subject
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SupportTicketResponse}. */
    public static final class Builder {
        private TicketCategory category;
        private OffsetDateTime createdAt;
        private String createdByDisplay;
        private JsonField<UUID> createdByUserId = JsonField.missing();
        private JsonField<UUID> harborId = JsonField.missing();
        private JsonField<String> hyperfluidVersion = JsonField.missing();
        private UUID id;
        private OffsetDateTime lastActivityAt;
        private JsonField<String> locale = JsonField.missing();
        private UUID organizationId;
        private TicketPriority priority;
        private String reference;
        private JsonField<String> resourceId = JsonField.missing();
        private JsonField<String> resourceKind = JsonField.missing();
        private JsonField<String> route = JsonField.missing();
        private TicketStatus status;
        private String subject;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code category} property.
         *
         * @param category the value
         * @return this builder
         */
        public Builder category(TicketCategory category) {
            this.category = category;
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
         * The {@code created_by_display} property.
         *
         * @param createdByDisplay the value
         * @return this builder
         */
        public Builder createdByDisplay(String createdByDisplay) {
            this.createdByDisplay = createdByDisplay;
            return this;
        }

        /**
         * The {@code created_by_user_id} property.
         *
         * @param createdByUserId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdByUserId(UUID createdByUserId) {
            this.createdByUserId = JsonField.ofNullable(createdByUserId);
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * The {@code hyperfluid_version} property.
         *
         * @param hyperfluidVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hyperfluidVersion(String hyperfluidVersion) {
            this.hyperfluidVersion = JsonField.ofNullable(hyperfluidVersion);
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
         * The {@code last_activity_at} property.
         *
         * @param lastActivityAt the value
         * @return this builder
         */
        public Builder lastActivityAt(OffsetDateTime lastActivityAt) {
            this.lastActivityAt = lastActivityAt;
            return this;
        }

        /**
         * The {@code locale} property.
         *
         * @param locale the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder locale(String locale) {
            this.locale = JsonField.ofNullable(locale);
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
         * The {@code priority} property.
         *
         * @param priority the value
         * @return this builder
         */
        public Builder priority(TicketPriority priority) {
            this.priority = priority;
            return this;
        }

        /**
         * Human-readable handle, <code>HF-&lt;n&gt;</code> — what to quote on a call.
         *
         * @param reference the value
         * @return this builder
         */
        public Builder reference(String reference) {
            this.reference = reference;
            return this;
        }

        /**
         * The {@code resource_id} property.
         *
         * @param resourceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = JsonField.ofNullable(resourceId);
            return this;
        }

        /**
         * The {@code resource_kind} property.
         *
         * @param resourceKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceKind(String resourceKind) {
            this.resourceKind = JsonField.ofNullable(resourceKind);
            return this;
        }

        /**
         * The {@code route} property.
         *
         * @param route the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder route(String route) {
            this.route = JsonField.ofNullable(route);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(TicketStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code subject} property.
         *
         * @param subject the value
         * @return this builder
         */
        public Builder subject(String subject) {
            this.subject = subject;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code SupportTicketResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SupportTicketResponse build() {
            Utils.checkRequired(category, "category");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(createdByDisplay, "created_by_display");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(lastActivityAt, "last_activity_at");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(priority, "priority");
            Utils.checkRequired(reference, "reference");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(subject, "subject");
            Utils.checkRequired(updatedAt, "updated_at");
            return new SupportTicketResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SupportTicketResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SupportTicketResponse fromJson(String json) {
        return Utils.parse(json, SupportTicketResponse.class);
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
