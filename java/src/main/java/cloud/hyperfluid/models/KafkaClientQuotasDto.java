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
public final class KafkaClientQuotasDto {
    @JsonProperty("consumer_byte_rate")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> consumerByteRate = JsonField.missing();

    @JsonProperty("producer_byte_rate")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> producerByteRate = JsonField.missing();

    @JsonProperty("request_percentage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> requestPercentage = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaClientQuotasDto() {}

    private KafkaClientQuotasDto(Builder builder) {
        this.consumerByteRate = builder.consumerByteRate;
        this.producerByteRate = builder.producerByteRate;
        this.requestPercentage = builder.requestPercentage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaClientQuotasDto}.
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
        builder.consumerByteRate = consumerByteRate;
        builder.producerByteRate = producerByteRate;
        builder.requestPercentage = requestPercentage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Bytes per second a client may consume.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> consumerByteRate() {
        return consumerByteRate.asOptional();
    }

    /**
     * Bytes per second a client may produce.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> producerByteRate() {
        return producerByteRate.asOptional();
    }

    /**
     * Share of the broker request handling time, in percent (1 to 1000).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> requestPercentage() {
        return requestPercentage.asOptional();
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
        KafkaClientQuotasDto that = (KafkaClientQuotasDto) o;
        return Objects.equals(consumerByteRate, that.consumerByteRate)
                && Objects.equals(producerByteRate, that.producerByteRate)
                && Objects.equals(requestPercentage, that.requestPercentage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                consumerByteRate, producerByteRate, requestPercentage, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaClientQuotasDto{"
                + "consumerByteRate="
                + consumerByteRate
                + ", producerByteRate="
                + producerByteRate
                + ", requestPercentage="
                + requestPercentage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaClientQuotasDto}. */
    public static final class Builder {
        private JsonField<Long> consumerByteRate = JsonField.missing();
        private JsonField<Long> producerByteRate = JsonField.missing();
        private JsonField<Integer> requestPercentage = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Bytes per second a client may consume.
         *
         * @param consumerByteRate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder consumerByteRate(Long consumerByteRate) {
            this.consumerByteRate = JsonField.ofNullable(consumerByteRate);
            return this;
        }

        /**
         * Bytes per second a client may produce.
         *
         * @param producerByteRate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder producerByteRate(Long producerByteRate) {
            this.producerByteRate = JsonField.ofNullable(producerByteRate);
            return this;
        }

        /**
         * Share of the broker request handling time, in percent (1 to 1000).
         *
         * @param requestPercentage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requestPercentage(Integer requestPercentage) {
            this.requestPercentage = JsonField.ofNullable(requestPercentage);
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
         * The {@code KafkaClientQuotasDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaClientQuotasDto build() {
            return new KafkaClientQuotasDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaClientQuotasDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaClientQuotasDto fromJson(String json) {
        return Utils.parse(json, KafkaClientQuotasDto.class);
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
