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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What the proposal of a rebalance would move.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaRebalanceProposalResponse {
    @JsonProperty("data_to_move_mb")
    private Long dataToMoveMb;

    @JsonProperty("leader_movements")
    private Long leaderMovements;

    @JsonProperty("replica_movements")
    private Long replicaMovements;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaRebalanceProposalResponse() {}

    private KafkaRebalanceProposalResponse(Builder builder) {
        this.dataToMoveMb = builder.dataToMoveMb;
        this.leaderMovements = builder.leaderMovements;
        this.replicaMovements = builder.replicaMovements;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaRebalanceProposalResponse}.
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
        builder.dataToMoveMb = dataToMoveMb;
        builder.leaderMovements = leaderMovements;
        builder.replicaMovements = replicaMovements;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code data_to_move_mb} property.
     *
     * @return the value, never null
     */
    public Long dataToMoveMb() {
        return Utils.required(dataToMoveMb, "data_to_move_mb");
    }

    /**
     * The {@code leader_movements} property.
     *
     * @return the value, never null
     */
    public Long leaderMovements() {
        return Utils.required(leaderMovements, "leader_movements");
    }

    /**
     * The {@code replica_movements} property.
     *
     * @return the value, never null
     */
    public Long replicaMovements() {
        return Utils.required(replicaMovements, "replica_movements");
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
        KafkaRebalanceProposalResponse that = (KafkaRebalanceProposalResponse) o;
        return Objects.equals(dataToMoveMb, that.dataToMoveMb)
                && Objects.equals(leaderMovements, that.leaderMovements)
                && Objects.equals(replicaMovements, that.replicaMovements)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataToMoveMb, leaderMovements, replicaMovements, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaRebalanceProposalResponse{"
                + "dataToMoveMb="
                + dataToMoveMb
                + ", leaderMovements="
                + leaderMovements
                + ", replicaMovements="
                + replicaMovements
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaRebalanceProposalResponse}. */
    public static final class Builder {
        private Long dataToMoveMb;
        private Long leaderMovements;
        private Long replicaMovements;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data_to_move_mb} property.
         *
         * @param dataToMoveMb the value
         * @return this builder
         */
        public Builder dataToMoveMb(Long dataToMoveMb) {
            this.dataToMoveMb = dataToMoveMb;
            return this;
        }

        /**
         * The {@code leader_movements} property.
         *
         * @param leaderMovements the value
         * @return this builder
         */
        public Builder leaderMovements(Long leaderMovements) {
            this.leaderMovements = leaderMovements;
            return this;
        }

        /**
         * The {@code replica_movements} property.
         *
         * @param replicaMovements the value
         * @return this builder
         */
        public Builder replicaMovements(Long replicaMovements) {
            this.replicaMovements = replicaMovements;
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
         * The {@code KafkaRebalanceProposalResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaRebalanceProposalResponse build() {
            Utils.checkRequired(dataToMoveMb, "data_to_move_mb");
            Utils.checkRequired(leaderMovements, "leader_movements");
            Utils.checkRequired(replicaMovements, "replica_movements");
            return new KafkaRebalanceProposalResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaRebalanceProposalResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaRebalanceProposalResponse fromJson(String json) {
        return Utils.parse(json, KafkaRebalanceProposalResponse.class);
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
