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
 * An approval that stopped counting, kept in the record of the request.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvalidatedApprovalView {
    @JsonProperty("approved_at")
    private OffsetDateTime approvedAt;

    @JsonProperty("approver_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> approverId = JsonField.missing();

    @JsonProperty("display")
    private String display;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("invalidated_at")
    private OffsetDateTime invalidatedAt;

    @JsonProperty("reason")
    private InvalidationReason reason;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvalidatedApprovalView() {}

    private InvalidatedApprovalView(Builder builder) {
        this.approvedAt = builder.approvedAt;
        this.approverId = builder.approverId;
        this.display = builder.display;
        this.id = builder.id;
        this.invalidatedAt = builder.invalidatedAt;
        this.reason = builder.reason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvalidatedApprovalView}.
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
        builder.approvedAt = approvedAt;
        builder.approverId = approverId;
        builder.display = display;
        builder.id = id;
        builder.invalidatedAt = invalidatedAt;
        builder.reason = reason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code approved_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime approvedAt() {
        return Utils.required(approvedAt, "approved_at");
    }

    /**
     * The approver; absent once their account is gone.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> approverId() {
        return approverId.asOptional();
    }

    /**
     * The name the approver had, never an address.
     *
     * @return the value, never null
     */
    public String display() {
        return Utils.required(display, "display");
    }

    /**
     * The id the approval had while it counted.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code invalidated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime invalidatedAt() {
        return Utils.required(invalidatedAt, "invalidated_at");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public InvalidationReason reason() {
        return Utils.required(reason, "reason");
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
        InvalidatedApprovalView that = (InvalidatedApprovalView) o;
        return Objects.equals(approvedAt, that.approvedAt)
                && Objects.equals(approverId, that.approverId)
                && Objects.equals(display, that.display)
                && Objects.equals(id, that.id)
                && Objects.equals(invalidatedAt, that.invalidatedAt)
                && Objects.equals(reason, that.reason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approvedAt, approverId, display, id, invalidatedAt, reason, additionalProperties);
    }

    @Override
    public String toString() {
        return "InvalidatedApprovalView{"
                + "approvedAt="
                + approvedAt
                + ", approverId="
                + approverId
                + ", display="
                + display
                + ", id="
                + id
                + ", invalidatedAt="
                + invalidatedAt
                + ", reason="
                + reason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvalidatedApprovalView}. */
    public static final class Builder {
        private OffsetDateTime approvedAt;
        private JsonField<UUID> approverId = JsonField.missing();
        private String display;
        private UUID id;
        private OffsetDateTime invalidatedAt;
        private InvalidationReason reason;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code approved_at} property.
         *
         * @param approvedAt the value
         * @return this builder
         */
        public Builder approvedAt(OffsetDateTime approvedAt) {
            this.approvedAt = approvedAt;
            return this;
        }

        /**
         * The approver; absent once their account is gone.
         *
         * @param approverId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder approverId(UUID approverId) {
            this.approverId = JsonField.ofNullable(approverId);
            return this;
        }

        /**
         * The name the approver had, never an address.
         *
         * @param display the value
         * @return this builder
         */
        public Builder display(String display) {
            this.display = display;
            return this;
        }

        /**
         * The id the approval had while it counted.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code invalidated_at} property.
         *
         * @param invalidatedAt the value
         * @return this builder
         */
        public Builder invalidatedAt(OffsetDateTime invalidatedAt) {
            this.invalidatedAt = invalidatedAt;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(InvalidationReason reason) {
            this.reason = reason;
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
         * The {@code InvalidatedApprovalView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvalidatedApprovalView build() {
            Utils.checkRequired(approvedAt, "approved_at");
            Utils.checkRequired(display, "display");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(invalidatedAt, "invalidated_at");
            Utils.checkRequired(reason, "reason");
            return new InvalidatedApprovalView(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvalidatedApprovalView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InvalidatedApprovalView fromJson(String json) {
        return Utils.parse(json, InvalidatedApprovalView.class);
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
