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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaConsumerGroupAssignment {
    @JsonProperty("partition")
    private Integer partition;

    @JsonProperty("topic")
    private String topic;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaConsumerGroupAssignment() {}

    private KafkaConsumerGroupAssignment(Builder builder) {
        this.partition = builder.partition;
        this.topic = builder.topic;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaConsumerGroupAssignment}.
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
        builder.partition = partition;
        builder.topic = topic;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code partition} property.
     *
     * @return the value, never null
     */
    public Integer partition() {
        return Utils.required(partition, "partition");
    }

    /**
     * The {@code topic} property.
     *
     * @return the value, never null
     */
    public String topic() {
        return Utils.required(topic, "topic");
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
        KafkaConsumerGroupAssignment that = (KafkaConsumerGroupAssignment) o;
        return Objects.equals(partition, that.partition)
                && Objects.equals(topic, that.topic)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(partition, topic, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaConsumerGroupAssignment{"
                + "partition="
                + partition
                + ", topic="
                + topic
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaConsumerGroupAssignment}. */
    public static final class Builder {
        private Integer partition;
        private String topic;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code partition} property.
         *
         * @param partition the value
         * @return this builder
         */
        public Builder partition(Integer partition) {
            this.partition = partition;
            return this;
        }

        /**
         * The {@code topic} property.
         *
         * @param topic the value
         * @return this builder
         */
        public Builder topic(String topic) {
            this.topic = topic;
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
         * The {@code KafkaConsumerGroupAssignment}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaConsumerGroupAssignment build() {
            Utils.checkRequired(partition, "partition");
            Utils.checkRequired(topic, "topic");
            return new KafkaConsumerGroupAssignment(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaConsumerGroupAssignment}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaConsumerGroupAssignment fromJson(String json) {
        return Utils.parse(json, KafkaConsumerGroupAssignment.class);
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
