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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaHfTopicResponse {
    @JsonProperty("config")
    private Map<String, String> config;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("kafka_service_id")
    private UUID kafkaServiceId;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("observed_partitions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> observedPartitions = JsonField.missing();

    @JsonProperty("observed_replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> observedReplicas = JsonField.missing();

    @JsonProperty("partitions")
    private Integer partitions;

    @JsonProperty("replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> replicas = JsonField.missing();

    @JsonProperty("status")
    private String status;

    @JsonProperty("topic_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> topicId = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaHfTopicResponse() {}

    private KafkaHfTopicResponse(Builder builder) {
        this.config = Utils.copyMap(builder.config);
        this.createdAt = builder.createdAt;
        this.id = builder.id;
        this.kafkaServiceId = builder.kafkaServiceId;
        this.message = builder.message;
        this.name = builder.name;
        this.observedPartitions = builder.observedPartitions;
        this.observedReplicas = builder.observedReplicas;
        this.partitions = builder.partitions;
        this.replicas = builder.replicas;
        this.status = builder.status;
        this.topicId = builder.topicId;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaHfTopicResponse}.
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
        builder.config = Utils.mutableMap(config);
        builder.createdAt = createdAt;
        builder.id = id;
        builder.kafkaServiceId = kafkaServiceId;
        builder.message = message;
        builder.name = name;
        builder.observedPartitions = observedPartitions;
        builder.observedReplicas = observedReplicas;
        builder.partitions = partitions;
        builder.replicas = replicas;
        builder.status = status;
        builder.topicId = topicId;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code config} property.
     *
     * @return the value, never null
     */
    public Map<String, String> config() {
        return Utils.required(config, "config");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code kafka_service_id} property.
     *
     * @return the value, never null
     */
    public UUID kafkaServiceId() {
        return Utils.required(kafkaServiceId, "kafka_service_id");
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code observed_partitions} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> observedPartitions() {
        return observedPartitions.asOptional();
    }

    /**
     * The {@code observed_replicas} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> observedReplicas() {
        return observedReplicas.asOptional();
    }

    /**
     * The {@code partitions} property.
     *
     * @return the value, never null
     */
    public Integer partitions() {
        return Utils.required(partitions, "partitions");
    }

    /**
     * The {@code replicas} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> replicas() {
        return replicas.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code topic_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> topicId() {
        return topicId.asOptional();
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        KafkaHfTopicResponse that = (KafkaHfTopicResponse) o;
        return Objects.equals(config, that.config)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(id, that.id)
                && Objects.equals(kafkaServiceId, that.kafkaServiceId)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(observedPartitions, that.observedPartitions)
                && Objects.equals(observedReplicas, that.observedReplicas)
                && Objects.equals(partitions, that.partitions)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(status, that.status)
                && Objects.equals(topicId, that.topicId)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                config,
                createdAt,
                id,
                kafkaServiceId,
                message,
                name,
                observedPartitions,
                observedReplicas,
                partitions,
                replicas,
                status,
                topicId,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaHfTopicResponse{"
                + "config="
                + config
                + ", createdAt="
                + createdAt
                + ", id="
                + id
                + ", kafkaServiceId="
                + kafkaServiceId
                + ", message="
                + message
                + ", name="
                + name
                + ", observedPartitions="
                + observedPartitions
                + ", observedReplicas="
                + observedReplicas
                + ", partitions="
                + partitions
                + ", replicas="
                + replicas
                + ", status="
                + status
                + ", topicId="
                + topicId
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaHfTopicResponse}. */
    public static final class Builder {
        private Map<String, String> config;
        private OffsetDateTime createdAt;
        private UUID id;
        private UUID kafkaServiceId;
        private JsonField<String> message = JsonField.missing();
        private String name;
        private JsonField<Integer> observedPartitions = JsonField.missing();
        private JsonField<Integer> observedReplicas = JsonField.missing();
        private Integer partitions;
        private JsonField<Integer> replicas = JsonField.missing();
        private String status;
        private JsonField<String> topicId = JsonField.missing();
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code config} property.
         *
         * @param config the value
         * @return this builder
         */
        public Builder config(Map<String, String> config) {
            this.config = Utils.mutableMap(config);
            return this;
        }

        /**
         * Puts an entry in {@code config}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putConfigItem(String key, String item) {
            if (this.config == null) {
                this.config = new LinkedHashMap<>();
            }
            this.config.put(key, item);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code kafka_service_id} property.
         *
         * @param kafkaServiceId the value
         * @return this builder
         */
        public Builder kafkaServiceId(UUID kafkaServiceId) {
            this.kafkaServiceId = kafkaServiceId;
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code observed_partitions} property.
         *
         * @param observedPartitions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder observedPartitions(Integer observedPartitions) {
            this.observedPartitions = JsonField.ofNullable(observedPartitions);
            return this;
        }

        /**
         * The {@code observed_replicas} property.
         *
         * @param observedReplicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder observedReplicas(Integer observedReplicas) {
            this.observedReplicas = JsonField.ofNullable(observedReplicas);
            return this;
        }

        /**
         * The {@code partitions} property.
         *
         * @param partitions the value
         * @return this builder
         */
        public Builder partitions(Integer partitions) {
            this.partitions = partitions;
            return this;
        }

        /**
         * The {@code replicas} property.
         *
         * @param replicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder replicas(Integer replicas) {
            this.replicas = JsonField.ofNullable(replicas);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code topic_id} property.
         *
         * @param topicId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder topicId(String topicId) {
            this.topicId = JsonField.ofNullable(topicId);
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code KafkaHfTopicResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaHfTopicResponse build() {
            Utils.checkRequired(config, "config");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kafkaServiceId, "kafka_service_id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(partitions, "partitions");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(updatedAt, "updated_at");
            return new KafkaHfTopicResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaHfTopicResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaHfTopicResponse fromJson(String json) {
        return Utils.parse(json, KafkaHfTopicResponse.class);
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
