// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/**
 * One message in a thread.
 *
 * <p>There is no <code>internal_note</code> field, and that is deliberate: the tenant read filters
 * internal notes out in SQL, so a flag here could only ever be <code>false</code> — and publishing
 * it would invite a future caller to trust it instead of the query.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SupportTicketMessageResponse {
    @JsonProperty("author_display")
    private String authorDisplay;

    @JsonProperty("author_kind")
    private MessageAuthorKind authorKind;

    @JsonProperty("body_markdown")
    private String bodyMarkdown;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("ticket_id")
    private UUID ticketId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SupportTicketMessageResponse() {}

    private SupportTicketMessageResponse(Builder builder) {
        this.authorDisplay = builder.authorDisplay;
        this.authorKind = builder.authorKind;
        this.bodyMarkdown = builder.bodyMarkdown;
        this.createdAt = builder.createdAt;
        this.id = builder.id;
        this.ticketId = builder.ticketId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SupportTicketMessageResponse}.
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
        builder.authorDisplay = authorDisplay;
        builder.authorKind = authorKind;
        builder.bodyMarkdown = bodyMarkdown;
        builder.createdAt = createdAt;
        builder.id = id;
        builder.ticketId = ticketId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code author_display} property.
     *
     * @return the value, never null
     */
    public String authorDisplay() {
        return Utils.required(authorDisplay, "author_display");
    }

    /**
     * The {@code author_kind} property.
     *
     * @return the value, never null
     */
    public MessageAuthorKind authorKind() {
        return Utils.required(authorKind, "author_kind");
    }

    /**
     * The {@code body_markdown} property.
     *
     * @return the value, never null
     */
    public String bodyMarkdown() {
        return Utils.required(bodyMarkdown, "body_markdown");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code ticket_id} property.
     *
     * @return the value, never null
     */
    public UUID ticketId() {
        return Utils.required(ticketId, "ticket_id");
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
        SupportTicketMessageResponse that = (SupportTicketMessageResponse) o;
        return Objects.equals(authorDisplay, that.authorDisplay)
                && Objects.equals(authorKind, that.authorKind)
                && Objects.equals(bodyMarkdown, that.bodyMarkdown)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(id, that.id)
                && Objects.equals(ticketId, that.ticketId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                authorDisplay,
                authorKind,
                bodyMarkdown,
                createdAt,
                id,
                ticketId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SupportTicketMessageResponse{"
                + "authorDisplay="
                + authorDisplay
                + ", authorKind="
                + authorKind
                + ", bodyMarkdown="
                + bodyMarkdown
                + ", createdAt="
                + createdAt
                + ", id="
                + id
                + ", ticketId="
                + ticketId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SupportTicketMessageResponse}. */
    public static final class Builder {
        private String authorDisplay;
        private MessageAuthorKind authorKind;
        private String bodyMarkdown;
        private OffsetDateTime createdAt;
        private UUID id;
        private UUID ticketId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code author_display} property.
         *
         * @param authorDisplay the value
         * @return this builder
         */
        public Builder authorDisplay(String authorDisplay) {
            this.authorDisplay = authorDisplay;
            return this;
        }

        /**
         * The {@code author_kind} property.
         *
         * @param authorKind the value
         * @return this builder
         */
        public Builder authorKind(MessageAuthorKind authorKind) {
            this.authorKind = authorKind;
            return this;
        }

        /**
         * The {@code body_markdown} property.
         *
         * @param bodyMarkdown the value
         * @return this builder
         */
        public Builder bodyMarkdown(String bodyMarkdown) {
            this.bodyMarkdown = bodyMarkdown;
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
         * The {@code ticket_id} property.
         *
         * @param ticketId the value
         * @return this builder
         */
        public Builder ticketId(UUID ticketId) {
            this.ticketId = ticketId;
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
         * The {@code SupportTicketMessageResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SupportTicketMessageResponse build() {
            Utils.checkRequired(authorDisplay, "author_display");
            Utils.checkRequired(authorKind, "author_kind");
            Utils.checkRequired(bodyMarkdown, "body_markdown");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(ticketId, "ticket_id");
            return new SupportTicketMessageResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SupportTicketMessageResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SupportTicketMessageResponse fromJson(String json) {
        return Utils.parse(json, SupportTicketMessageResponse.class);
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
