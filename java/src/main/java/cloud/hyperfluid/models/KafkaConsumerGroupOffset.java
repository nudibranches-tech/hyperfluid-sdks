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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaConsumerGroupOffset {
    @JsonProperty("committed_offset")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> committedOffset = JsonField.missing();

    @JsonProperty("end_offset")
    private Long endOffset;

    @JsonProperty("lag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> lag = JsonField.missing();

    @JsonProperty("partition")
    private Integer partition;

    @JsonProperty("topic")
    private String topic;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaConsumerGroupOffset() {}

    private KafkaConsumerGroupOffset(Builder builder) {
        this.committedOffset = builder.committedOffset;
        this.endOffset = builder.endOffset;
        this.lag = builder.lag;
        this.partition = builder.partition;
        this.topic = builder.topic;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaConsumerGroupOffset}.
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
        builder.committedOffset = committedOffset;
        builder.endOffset = endOffset;
        builder.lag = lag;
        builder.partition = partition;
        builder.topic = topic;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code committed_offset} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> committedOffset() {
        return committedOffset.asOptional();
    }

    /**
     * The {@code end_offset} property.
     *
     * @return the value, never null
     */
    public Long endOffset() {
        return Utils.required(endOffset, "end_offset");
    }

    /**
     * <code>end_offset - committed_offset</code>, never negative; absent without a commit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> lag() {
        return lag.asOptional();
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
        KafkaConsumerGroupOffset that = (KafkaConsumerGroupOffset) o;
        return Objects.equals(committedOffset, that.committedOffset)
                && Objects.equals(endOffset, that.endOffset)
                && Objects.equals(lag, that.lag)
                && Objects.equals(partition, that.partition)
                && Objects.equals(topic, that.topic)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                committedOffset, endOffset, lag, partition, topic, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaConsumerGroupOffset{"
                + "committedOffset="
                + committedOffset
                + ", endOffset="
                + endOffset
                + ", lag="
                + lag
                + ", partition="
                + partition
                + ", topic="
                + topic
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaConsumerGroupOffset}. */
    public static final class Builder {
        private JsonField<Long> committedOffset = JsonField.missing();
        private Long endOffset;
        private JsonField<Long> lag = JsonField.missing();
        private Integer partition;
        private String topic;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code committed_offset} property.
         *
         * @param committedOffset the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder committedOffset(Long committedOffset) {
            this.committedOffset = JsonField.ofNullable(committedOffset);
            return this;
        }

        /**
         * The {@code end_offset} property.
         *
         * @param endOffset the value
         * @return this builder
         */
        public Builder endOffset(Long endOffset) {
            this.endOffset = endOffset;
            return this;
        }

        /**
         * <code>end_offset - committed_offset</code>, never negative; absent without a commit.
         *
         * @param lag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lag(Long lag) {
            this.lag = JsonField.ofNullable(lag);
            return this;
        }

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
         * The {@code KafkaConsumerGroupOffset}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaConsumerGroupOffset build() {
            Utils.checkRequired(endOffset, "end_offset");
            Utils.checkRequired(partition, "partition");
            Utils.checkRequired(topic, "topic");
            return new KafkaConsumerGroupOffset(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaConsumerGroupOffset}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaConsumerGroupOffset fromJson(String json) {
        return Utils.parse(json, KafkaConsumerGroupOffset.class);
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
