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
 * The requester gave access back (ADR-0077 cycle 2, B11): the writes of the request and of the
 * renewals chained to it were undone on the slot, and the renewals still waiting were cancelled in
 * the same transaction.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRelinquishedLog {
    @JsonProperty("cancelled_request_ids")
    private List<UUID> cancelledRequestIds;

    @JsonProperty("grant_id")
    private UUID grantId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("outcome")
    private String outcome;

    @JsonProperty("request_id")
    private UUID requestId;

    @JsonProperty("requester_id")
    private UUID requesterId;

    @JsonProperty("restored_expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> restoredExpiresAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRelinquishedLog() {}

    private AccessRelinquishedLog(Builder builder) {
        this.cancelledRequestIds = Utils.copyList(builder.cancelledRequestIds);
        this.grantId = builder.grantId;
        this.organizationId = builder.organizationId;
        this.outcome = builder.outcome;
        this.requestId = builder.requestId;
        this.requesterId = builder.requesterId;
        this.restoredExpiresAt = builder.restoredExpiresAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRelinquishedLog}.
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
        builder.cancelledRequestIds = Utils.mutableList(cancelledRequestIds);
        builder.grantId = grantId;
        builder.organizationId = organizationId;
        builder.outcome = outcome;
        builder.requestId = requestId;
        builder.requesterId = requesterId;
        builder.restoredExpiresAt = restoredExpiresAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The open or approved renewals that were cancelled with it.
     *
     * @return the value, empty when unset
     */
    public Optional<List<UUID>> cancelledRequestIds() {
        return Optional.ofNullable(cancelledRequestIds);
    }

    /**
     * The grant the slot was held by.
     *
     * @return the value, never null
     */
    public UUID grantId() {
        return Utils.required(grantId, "grant_id");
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
     * <code>relinquished</code> (the grant was deleted) or <code>reverted</code> (an earlier writer
     * outside the chain still holds the slot, so its end came back).
     *
     * @return the value, never null
     */
    public String outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The request the member gave back.
     *
     * @return the value, never null
     */
    public UUID requestId() {
        return Utils.required(requestId, "request_id");
    }

    /**
     * The {@code requester_id} property.
     *
     * @return the value, never null
     */
    public UUID requesterId() {
        return Utils.required(requesterId, "requester_id");
    }

    /**
     * The end the slot went back to, for <code>reverted</code>; absent when the earlier writer's
     * access has no end.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> restoredExpiresAt() {
        return restoredExpiresAt.asOptional();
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
        AccessRelinquishedLog that = (AccessRelinquishedLog) o;
        return Objects.equals(cancelledRequestIds, that.cancelledRequestIds)
                && Objects.equals(grantId, that.grantId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(requesterId, that.requesterId)
                && Objects.equals(restoredExpiresAt, that.restoredExpiresAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cancelledRequestIds,
                grantId,
                organizationId,
                outcome,
                requestId,
                requesterId,
                restoredExpiresAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRelinquishedLog{"
                + "cancelledRequestIds="
                + cancelledRequestIds
                + ", grantId="
                + grantId
                + ", organizationId="
                + organizationId
                + ", outcome="
                + outcome
                + ", requestId="
                + requestId
                + ", requesterId="
                + requesterId
                + ", restoredExpiresAt="
                + restoredExpiresAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRelinquishedLog}. */
    public static final class Builder {
        private List<UUID> cancelledRequestIds;
        private UUID grantId;
        private UUID organizationId;
        private String outcome;
        private UUID requestId;
        private UUID requesterId;
        private JsonField<OffsetDateTime> restoredExpiresAt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The open or approved renewals that were cancelled with it.
         *
         * @param cancelledRequestIds the value
         * @return this builder
         */
        public Builder cancelledRequestIds(List<UUID> cancelledRequestIds) {
            this.cancelledRequestIds = Utils.mutableList(cancelledRequestIds);
            return this;
        }

        /**
         * Adds an item to {@code cancelled_request_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCancelledRequestIdsItem(UUID item) {
            if (this.cancelledRequestIds == null) {
                this.cancelledRequestIds = new ArrayList<>();
            }
            this.cancelledRequestIds.add(item);
            return this;
        }

        /**
         * The grant the slot was held by.
         *
         * @param grantId the value
         * @return this builder
         */
        public Builder grantId(UUID grantId) {
            this.grantId = grantId;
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
         * <code>relinquished</code> (the grant was deleted) or <code>reverted</code> (an earlier
         * writer outside the chain still holds the slot, so its end came back).
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(String outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The request the member gave back.
         *
         * @param requestId the value
         * @return this builder
         */
        public Builder requestId(UUID requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * The {@code requester_id} property.
         *
         * @param requesterId the value
         * @return this builder
         */
        public Builder requesterId(UUID requesterId) {
            this.requesterId = requesterId;
            return this;
        }

        /**
         * The end the slot went back to, for <code>reverted</code>; absent when the earlier
         * writer's access has no end.
         *
         * @param restoredExpiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder restoredExpiresAt(OffsetDateTime restoredExpiresAt) {
            this.restoredExpiresAt = JsonField.ofNullable(restoredExpiresAt);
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
         * The {@code AccessRelinquishedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRelinquishedLog build() {
            Utils.checkRequired(grantId, "grant_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(requestId, "request_id");
            Utils.checkRequired(requesterId, "requester_id");
            return new AccessRelinquishedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRelinquishedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRelinquishedLog fromJson(String json) {
        return Utils.parse(json, AccessRelinquishedLog.class);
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
