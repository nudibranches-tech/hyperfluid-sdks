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
 * One timeline entry.
 *
 * <p>On the tenant plane <code>actor_display</code> has already been redacted to a generic label
 * for a platform actor, and assignment rows are absent entirely — both in SQL, by <code>
 * list_events_for_tenant</code>. Which member of the platform team acted is internal routing,
 * exactly as it is on [<code>SupportTicketResponse</code>]; the timeline is the one surface where
 * that could otherwise leak, because <code>PlatformAdminIdentity::actor()</code> is an email
 * address.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SupportTicketEventResponse {
    @JsonProperty("actor_display")
    private String actorDisplay;

    @JsonProperty("actor_kind")
    private MessageAuthorKind actorKind;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("from_value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> fromValue = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("to_value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> toValue = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SupportTicketEventResponse() {}

    private SupportTicketEventResponse(Builder builder) {
        this.actorDisplay = builder.actorDisplay;
        this.actorKind = builder.actorKind;
        this.createdAt = builder.createdAt;
        this.fromValue = builder.fromValue;
        this.id = builder.id;
        this.kind = builder.kind;
        this.toValue = builder.toValue;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SupportTicketEventResponse}.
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
        builder.actorDisplay = actorDisplay;
        builder.actorKind = actorKind;
        builder.createdAt = createdAt;
        builder.fromValue = fromValue;
        builder.id = id;
        builder.kind = kind;
        builder.toValue = toValue;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code actor_display} property.
     *
     * @return the value, never null
     */
    public String actorDisplay() {
        return Utils.required(actorDisplay, "actor_display");
    }

    /**
     * The {@code actor_kind} property.
     *
     * @return the value, never null
     */
    public MessageAuthorKind actorKind() {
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
     * The {@code from_value} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> fromValue() {
        return fromValue.asOptional();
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
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code to_value} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> toValue() {
        return toValue.asOptional();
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
        SupportTicketEventResponse that = (SupportTicketEventResponse) o;
        return Objects.equals(actorDisplay, that.actorDisplay)
                && Objects.equals(actorKind, that.actorKind)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(fromValue, that.fromValue)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(toValue, that.toValue)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actorDisplay,
                actorKind,
                createdAt,
                fromValue,
                id,
                kind,
                toValue,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SupportTicketEventResponse{"
                + "actorDisplay="
                + actorDisplay
                + ", actorKind="
                + actorKind
                + ", createdAt="
                + createdAt
                + ", fromValue="
                + fromValue
                + ", id="
                + id
                + ", kind="
                + kind
                + ", toValue="
                + toValue
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SupportTicketEventResponse}. */
    public static final class Builder {
        private String actorDisplay;
        private MessageAuthorKind actorKind;
        private OffsetDateTime createdAt;
        private JsonField<String> fromValue = JsonField.missing();
        private UUID id;
        private String kind;
        private JsonField<String> toValue = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code actor_display} property.
         *
         * @param actorDisplay the value
         * @return this builder
         */
        public Builder actorDisplay(String actorDisplay) {
            this.actorDisplay = actorDisplay;
            return this;
        }

        /**
         * The {@code actor_kind} property.
         *
         * @param actorKind the value
         * @return this builder
         */
        public Builder actorKind(MessageAuthorKind actorKind) {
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
         * The {@code from_value} property.
         *
         * @param fromValue the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fromValue(String fromValue) {
            this.fromValue = JsonField.ofNullable(fromValue);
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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code to_value} property.
         *
         * @param toValue the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder toValue(String toValue) {
            this.toValue = JsonField.ofNullable(toValue);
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
         * The {@code SupportTicketEventResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SupportTicketEventResponse build() {
            Utils.checkRequired(actorDisplay, "actor_display");
            Utils.checkRequired(actorKind, "actor_kind");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            return new SupportTicketEventResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SupportTicketEventResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SupportTicketEventResponse fromJson(String json) {
        return Utils.parse(json, SupportTicketEventResponse.class);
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
