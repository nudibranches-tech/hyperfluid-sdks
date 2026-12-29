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
public final class KafkaMessage {
    @JsonProperty("headers")
    private List<KafkaHeader> headers;

    @JsonProperty("key")
    private KafkaPayload key;

    @JsonProperty("offset")
    private Long offset;

    @JsonProperty("partition")
    private Integer partition;

    @JsonProperty("timestamp_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> timestampMs = JsonField.missing();

    @JsonProperty("timestamp_type")
    private KafkaTimestampType timestampType;

    @JsonProperty("value")
    private KafkaPayload value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaMessage() {}

    private KafkaMessage(Builder builder) {
        this.headers = Utils.copyList(builder.headers);
        this.key = builder.key;
        this.offset = builder.offset;
        this.partition = builder.partition;
        this.timestampMs = builder.timestampMs;
        this.timestampType = builder.timestampType;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaMessage}.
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
        builder.headers = Utils.mutableList(headers);
        builder.key = key;
        builder.offset = offset;
        builder.partition = partition;
        builder.timestampMs = timestampMs;
        builder.timestampType = timestampType;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code headers} property.
     *
     * @return the value, never null
     */
    public List<KafkaHeader> headers() {
        return Utils.required(headers, "headers");
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public KafkaPayload key() {
        return Utils.required(key, "key");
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
     * Milliseconds since the Unix epoch; <code>null</code> when the broker holds none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> timestampMs() {
        return timestampMs.asOptional();
    }

    /**
     * The {@code timestamp_type} property.
     *
     * @return the value, never null
     */
    public KafkaTimestampType timestampType() {
        return Utils.required(timestampType, "timestamp_type");
    }

    /**
     * The {@code value} property.
     *
     * @return the value, never null
     */
    public KafkaPayload value() {
        return Utils.required(value, "value");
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
        KafkaMessage that = (KafkaMessage) o;
        return Objects.equals(headers, that.headers)
                && Objects.equals(key, that.key)
                && Objects.equals(offset, that.offset)
                && Objects.equals(partition, that.partition)
                && Objects.equals(timestampMs, that.timestampMs)
                && Objects.equals(timestampType, that.timestampType)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                headers,
                key,
                offset,
                partition,
                timestampMs,
                timestampType,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaMessage{"
                + "headers="
                + headers
                + ", key="
                + key
                + ", offset="
                + offset
                + ", partition="
                + partition
                + ", timestampMs="
                + timestampMs
                + ", timestampType="
                + timestampType
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaMessage}. */
    public static final class Builder {
        private List<KafkaHeader> headers;
        private KafkaPayload key;
        private Long offset;
        private Integer partition;
        private JsonField<Long> timestampMs = JsonField.missing();
        private KafkaTimestampType timestampType;
        private KafkaPayload value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code headers} property.
         *
         * @param headers the value
         * @return this builder
         */
        public Builder headers(List<KafkaHeader> headers) {
            this.headers = Utils.mutableList(headers);
            return this;
        }

        /**
         * Adds an item to {@code headers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHeadersItem(KafkaHeader item) {
            if (this.headers == null) {
                this.headers = new ArrayList<>();
            }
            this.headers.add(item);
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(KafkaPayload key) {
            this.key = key;
            return this;
        }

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
         * Milliseconds since the Unix epoch; <code>null</code> when the broker holds none.
         *
         * @param timestampMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder timestampMs(Long timestampMs) {
            this.timestampMs = JsonField.ofNullable(timestampMs);
            return this;
        }

        /**
         * The {@code timestamp_type} property.
         *
         * @param timestampType the value
         * @return this builder
         */
        public Builder timestampType(KafkaTimestampType timestampType) {
            this.timestampType = timestampType;
            return this;
        }

        /**
         * The {@code value} property.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(KafkaPayload value) {
            this.value = value;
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
         * The {@code KafkaMessage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaMessage build() {
            Utils.checkRequired(headers, "headers");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(offset, "offset");
            Utils.checkRequired(partition, "partition");
            Utils.checkRequired(timestampType, "timestamp_type");
            Utils.checkRequired(value, "value");
            return new KafkaMessage(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaMessage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaMessage fromJson(String json) {
        return Utils.parse(json, KafkaMessage.class);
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
