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
public final class ProduceKafkaMessageResponse {
    @JsonProperty("offset")
    private Long offset;

    @JsonProperty("partition")
    private Integer partition;

    @JsonProperty("timestamp_ms")
    private Long timestampMs;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProduceKafkaMessageResponse() {}

    private ProduceKafkaMessageResponse(Builder builder) {
        this.offset = builder.offset;
        this.partition = builder.partition;
        this.timestampMs = builder.timestampMs;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProduceKafkaMessageResponse}.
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
        builder.offset = offset;
        builder.partition = partition;
        builder.timestampMs = timestampMs;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code offset} property.
     *
     * @return the value, never null
     */
    public Long offset() {
        return Utils.required(offset, "offset");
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
     * The {@code timestamp_ms} property.
     *
     * @return the value, never null
     */
    public Long timestampMs() {
        return Utils.required(timestampMs, "timestamp_ms");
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
        ProduceKafkaMessageResponse that = (ProduceKafkaMessageResponse) o;
        return Objects.equals(offset, that.offset)
                && Objects.equals(partition, that.partition)
                && Objects.equals(timestampMs, that.timestampMs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(offset, partition, timestampMs, additionalProperties);
    }

    @Override
    public String toString() {
        return "ProduceKafkaMessageResponse{"
                + "offset="
                + offset
                + ", partition="
                + partition
                + ", timestampMs="
                + timestampMs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProduceKafkaMessageResponse}. */
    public static final class Builder {
        private Long offset;
        private Integer partition;
        private Long timestampMs;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code offset} property.
         *
         * @param offset the value
         * @return this builder
         */
        public Builder offset(Long offset) {
            this.offset = offset;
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
         * The {@code timestamp_ms} property.
         *
         * @param timestampMs the value
         * @return this builder
         */
        public Builder timestampMs(Long timestampMs) {
            this.timestampMs = timestampMs;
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
         * The {@code ProduceKafkaMessageResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProduceKafkaMessageResponse build() {
            Utils.checkRequired(offset, "offset");
            Utils.checkRequired(partition, "partition");
            Utils.checkRequired(timestampMs, "timestamp_ms");
            return new ProduceKafkaMessageResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProduceKafkaMessageResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProduceKafkaMessageResponse fromJson(String json) {
        return Utils.parse(json, ProduceKafkaMessageResponse.class);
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
