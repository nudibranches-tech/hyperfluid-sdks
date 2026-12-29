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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaBrokerOverview {
    @JsonProperty("brokers")
    private List<KafkaBrokerNode> brokers;

    @JsonProperty("cluster_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clusterId = JsonField.missing();

    @JsonProperty("controller_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> controllerId = JsonField.missing();

    @JsonProperty("partition_count")
    private Long partitionCount;

    @JsonProperty("reachability")
    private KafkaBrokerReachability reachability;

    @JsonProperty("topic_count")
    private Long topicCount;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaBrokerOverview() {}

    private KafkaBrokerOverview(Builder builder) {
        this.brokers = Utils.copyList(builder.brokers);
        this.clusterId = builder.clusterId;
        this.controllerId = builder.controllerId;
        this.partitionCount = builder.partitionCount;
        this.reachability = builder.reachability;
        this.topicCount = builder.topicCount;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaBrokerOverview}.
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
        builder.brokers = Utils.mutableList(brokers);
        builder.clusterId = clusterId;
        builder.controllerId = controllerId;
        builder.partitionCount = partitionCount;
        builder.reachability = reachability;
        builder.topicCount = topicCount;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code brokers} property.
     *
     * @return the value, never null
     */
    public List<KafkaBrokerNode> brokers() {
        return Utils.required(brokers, "brokers");
    }

    /**
     * The {@code cluster_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clusterId() {
        return clusterId.asOptional();
    }

    /**
     * The {@code controller_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> controllerId() {
        return controllerId.asOptional();
    }

    /**
     * The {@code partition_count} property.
     *
     * @return the value, never null
     */
    public Long partitionCount() {
        return Utils.required(partitionCount, "partition_count");
    }

    /**
     * The {@code reachability} property.
     *
     * @return the value, never null
     */
    public KafkaBrokerReachability reachability() {
        return Utils.required(reachability, "reachability");
    }

    /**
     * From the broker, or from the console's records when it cannot be reached.
     *
     * @return the value, never null
     */
    public Long topicCount() {
        return Utils.required(topicCount, "topic_count");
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
        KafkaBrokerOverview that = (KafkaBrokerOverview) o;
        return Objects.equals(brokers, that.brokers)
                && Objects.equals(clusterId, that.clusterId)
                && Objects.equals(controllerId, that.controllerId)
                && Objects.equals(partitionCount, that.partitionCount)
                && Objects.equals(reachability, that.reachability)
                && Objects.equals(topicCount, that.topicCount)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                brokers,
                clusterId,
                controllerId,
                partitionCount,
                reachability,
                topicCount,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaBrokerOverview{"
                + "brokers="
                + brokers
                + ", clusterId="
                + clusterId
                + ", controllerId="
                + controllerId
                + ", partitionCount="
                + partitionCount
                + ", reachability="
                + reachability
                + ", topicCount="
                + topicCount
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaBrokerOverview}. */
    public static final class Builder {
        private List<KafkaBrokerNode> brokers;
        private JsonField<String> clusterId = JsonField.missing();
        private JsonField<Integer> controllerId = JsonField.missing();
        private Long partitionCount;
        private KafkaBrokerReachability reachability;
        private Long topicCount;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code brokers} property.
         *
         * @param brokers the value
         * @return this builder
         */
        public Builder brokers(List<KafkaBrokerNode> brokers) {
            this.brokers = Utils.mutableList(brokers);
            return this;
        }

        /**
         * Adds an item to {@code brokers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBrokersItem(KafkaBrokerNode item) {
            if (this.brokers == null) {
                this.brokers = new ArrayList<>();
            }
            this.brokers.add(item);
            return this;
        }

        /**
         * The {@code cluster_id} property.
         *
         * @param clusterId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clusterId(String clusterId) {
            this.clusterId = JsonField.ofNullable(clusterId);
            return this;
        }

        /**
         * The {@code controller_id} property.
         *
         * @param controllerId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder controllerId(Integer controllerId) {
            this.controllerId = JsonField.ofNullable(controllerId);
            return this;
        }

        /**
         * The {@code partition_count} property.
         *
         * @param partitionCount the value
         * @return this builder
         */
        public Builder partitionCount(Long partitionCount) {
            this.partitionCount = partitionCount;
            return this;
        }

        /**
         * The {@code reachability} property.
         *
         * @param reachability the value
         * @return this builder
         */
        public Builder reachability(KafkaBrokerReachability reachability) {
            this.reachability = reachability;
            return this;
        }

        /**
         * From the broker, or from the console's records when it cannot be reached.
         *
         * @param topicCount the value
         * @return this builder
         */
        public Builder topicCount(Long topicCount) {
            this.topicCount = topicCount;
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
         * The {@code KafkaBrokerOverview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaBrokerOverview build() {
            Utils.checkRequired(brokers, "brokers");
            Utils.checkRequired(partitionCount, "partition_count");
            Utils.checkRequired(reachability, "reachability");
            Utils.checkRequired(topicCount, "topic_count");
            return new KafkaBrokerOverview(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaBrokerOverview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaBrokerOverview fromJson(String json) {
        return Utils.parse(json, KafkaBrokerOverview.class);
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
