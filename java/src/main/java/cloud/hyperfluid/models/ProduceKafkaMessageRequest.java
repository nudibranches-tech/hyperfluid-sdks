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
public final class ProduceKafkaMessageRequest {
    @JsonProperty("headers")
    private List<KafkaHeaderInput> headers;

    @JsonProperty("key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> key = JsonField.missing();

    @JsonProperty("partition")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> partition = JsonField.missing();

    @JsonProperty("value")
    private String value;

    @JsonProperty("value_encoding")
    private KafkaValueEncoding valueEncoding;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProduceKafkaMessageRequest() {}

    private ProduceKafkaMessageRequest(Builder builder) {
        this.headers = Utils.copyList(builder.headers);
        this.key = builder.key;
        this.partition = builder.partition;
        this.value = builder.value;
        this.valueEncoding = builder.valueEncoding;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProduceKafkaMessageRequest}.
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
        builder.partition = partition;
        builder.value = value;
        builder.valueEncoding = valueEncoding;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code headers} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<KafkaHeaderInput>> headers() {
        return Optional.ofNullable(headers);
    }

    /**
     * Produced as UTF-8.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> key() {
        return key.asOptional();
    }

    /**
     * Absent: the broker's partitioner picks.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> partition() {
        return partition.asOptional();
    }

    /**
     * At most 1 MiB once decoded.
     *
     * @return the value, never null
     */
    public String value() {
        return Utils.required(value, "value");
    }

    /**
     * The {@code value_encoding} property.
     *
     * @return the value, never null
     */
    public KafkaValueEncoding valueEncoding() {
        return Utils.required(valueEncoding, "value_encoding");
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
        ProduceKafkaMessageRequest that = (ProduceKafkaMessageRequest) o;
        return Objects.equals(headers, that.headers)
                && Objects.equals(key, that.key)
                && Objects.equals(partition, that.partition)
                && Objects.equals(value, that.value)
                && Objects.equals(valueEncoding, that.valueEncoding)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(headers, key, partition, value, valueEncoding, additionalProperties);
    }

    @Override
    public String toString() {
        return "ProduceKafkaMessageRequest{"
                + "headers="
                + headers
                + ", key="
                + key
                + ", partition="
                + partition
                + ", value="
                + value
                + ", valueEncoding="
                + valueEncoding
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProduceKafkaMessageRequest}. */
    public static final class Builder {
        private List<KafkaHeaderInput> headers;
        private JsonField<String> key = JsonField.missing();
        private JsonField<Integer> partition = JsonField.missing();
        private String value;
        private KafkaValueEncoding valueEncoding;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code headers} property.
         *
         * @param headers the value
         * @return this builder
         */
        public Builder headers(List<KafkaHeaderInput> headers) {
            this.headers = Utils.mutableList(headers);
            return this;
        }

        /**
         * Adds an item to {@code headers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHeadersItem(KafkaHeaderInput item) {
            if (this.headers == null) {
                this.headers = new ArrayList<>();
            }
            this.headers.add(item);
            return this;
        }

        /**
         * Produced as UTF-8.
         *
         * @param key the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder key(String key) {
            this.key = JsonField.ofNullable(key);
            return this;
        }

        /**
         * Absent: the broker's partitioner picks.
         *
         * @param partition the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder partition(Integer partition) {
            this.partition = JsonField.ofNullable(partition);
            return this;
        }

        /**
         * At most 1 MiB once decoded.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(String value) {
            this.value = value;
            return this;
        }

        /**
         * The {@code value_encoding} property.
         *
         * @param valueEncoding the value
         * @return this builder
         */
        public Builder valueEncoding(KafkaValueEncoding valueEncoding) {
            this.valueEncoding = valueEncoding;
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
         * The {@code ProduceKafkaMessageRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProduceKafkaMessageRequest build() {
            Utils.checkRequired(value, "value");
            Utils.checkRequired(valueEncoding, "value_encoding");
            return new ProduceKafkaMessageRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProduceKafkaMessageRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProduceKafkaMessageRequest fromJson(String json) {
        return Utils.parse(json, ProduceKafkaMessageRequest.class);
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
