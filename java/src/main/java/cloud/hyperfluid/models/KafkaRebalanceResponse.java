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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The rebalance of a cluster.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaRebalanceResponse {
    @JsonProperty("mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> mode = JsonField.missing();

    @JsonProperty("proposal")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaRebalanceProposalResponse> proposal = JsonField.missing();

    @JsonProperty("request_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> requestId = JsonField.missing();

    @JsonProperty("state")
    private String state;

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> updatedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaRebalanceResponse() {}

    private KafkaRebalanceResponse(Builder builder) {
        this.mode = builder.mode;
        this.proposal = builder.proposal;
        this.requestId = builder.requestId;
        this.state = builder.state;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaRebalanceResponse}.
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
        builder.mode = mode;
        builder.proposal = proposal;
        builder.requestId = requestId;
        builder.state = state;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>full</code>, <code>add-brokers</code> or <code>remove-brokers</code>; absent until the
     * platform picked the request up.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> mode() {
        return mode.asOptional();
    }

    /**
     * The {@code proposal} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaRebalanceProposalResponse> proposal() {
        return proposal.asOptional();
    }

    /**
     * The request in flight; absent once the rebalance ended, or when it was started by a change of
     * the broker count.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> requestId() {
        return requestId.asOptional();
    }

    /**
     * <code>Requested</code> (the platform has not picked the request up), <code>PendingProposal
     * </code>, <code>ProposalReady</code> (waits for the approval), <code>Rebalancing</code>,
     * <code>Ready</code>, <code>NotReady</code>, <code>Stopped</code>, or absent when the cluster
     * was never rebalanced.
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
    }

    /**
     * RFC 3339 time of the last state change.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> updatedAt() {
        return updatedAt.asOptional();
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
        KafkaRebalanceResponse that = (KafkaRebalanceResponse) o;
        return Objects.equals(mode, that.mode)
                && Objects.equals(proposal, that.proposal)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(state, that.state)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mode, proposal, requestId, state, updatedAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaRebalanceResponse{"
                + "mode="
                + mode
                + ", proposal="
                + proposal
                + ", requestId="
                + requestId
                + ", state="
                + state
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaRebalanceResponse}. */
    public static final class Builder {
        private JsonField<String> mode = JsonField.missing();
        private JsonField<KafkaRebalanceProposalResponse> proposal = JsonField.missing();
        private JsonField<String> requestId = JsonField.missing();
        private String state;
        private JsonField<String> updatedAt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>full</code>, <code>add-brokers</code> or <code>remove-brokers</code>; absent until
         * the platform picked the request up.
         *
         * @param mode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mode(String mode) {
            this.mode = JsonField.ofNullable(mode);
            return this;
        }

        /**
         * The {@code proposal} property.
         *
         * @param proposal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder proposal(KafkaRebalanceProposalResponse proposal) {
            this.proposal = JsonField.ofNullable(proposal);
            return this;
        }

        /**
         * The request in flight; absent once the rebalance ended, or when it was started by a
         * change of the broker count.
         *
         * @param requestId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requestId(String requestId) {
            this.requestId = JsonField.ofNullable(requestId);
            return this;
        }

        /**
         * <code>Requested</code> (the platform has not picked the request up), <code>
         * PendingProposal</code>, <code>ProposalReady</code> (waits for the approval), <code>
         * Rebalancing</code>, <code>Ready</code>, <code>NotReady</code>, <code>Stopped</code>, or
         * absent when the cluster was never rebalanced.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * RFC 3339 time of the last state change.
         *
         * @param updatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAt(String updatedAt) {
            this.updatedAt = JsonField.ofNullable(updatedAt);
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
         * The {@code KafkaRebalanceResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaRebalanceResponse build() {
            Utils.checkRequired(state, "state");
            return new KafkaRebalanceResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaRebalanceResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaRebalanceResponse fromJson(String json) {
        return Utils.parse(json, KafkaRebalanceResponse.class);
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
