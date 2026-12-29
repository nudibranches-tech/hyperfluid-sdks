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
 * Scales the app on the lag of a consumer group of a <code>KafkaHFService</code> of the harbor,
 * read as one of its <code>application</code> clients.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaLagTrigger {
    @JsonProperty("activationLagThreshold")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> activationLagThreshold = JsonField.missing();

    @JsonProperty("client")
    private String client;

    @JsonProperty("consumerGroup")
    private String consumerGroup;

    @JsonProperty("lagThreshold")
    private Integer lagThreshold;

    @JsonProperty("service")
    private String service;

    @JsonProperty("topic")
    private String topic;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaLagTrigger() {}

    private KafkaLagTrigger(Builder builder) {
        this.activationLagThreshold = builder.activationLagThreshold;
        this.client = builder.client;
        this.consumerGroup = builder.consumerGroup;
        this.lagThreshold = builder.lagThreshold;
        this.service = builder.service;
        this.topic = builder.topic;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaLagTrigger}.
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
        builder.activationLagThreshold = activationLagThreshold;
        builder.client = client;
        builder.consumerGroup = consumerGroup;
        builder.lagThreshold = lagThreshold;
        builder.service = service;
        builder.topic = topic;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Lag at which the app wakes from zero replicas. Absent: the autoscaler's default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> activationLagThreshold() {
        return activationLagThreshold.asOptional();
    }

    /**
     * Name of the <code>KafkaHFClient</code> in the app's namespace. It must belong to <code>
     * service</code> and have the <code>application</code> role.
     *
     * @return the value, never null
     */
    public String client() {
        return Utils.required(client, "client");
    }

    /**
     * Consumer group whose lag is measured.
     *
     * @return the value, never null
     */
    public String consumerGroup() {
        return Utils.required(consumerGroup, "consumerGroup");
    }

    /**
     * Messages of lag per replica above which the app scales out.
     *
     * @return the value, never null
     */
    public Integer lagThreshold() {
        return Utils.required(lagThreshold, "lagThreshold");
    }

    /**
     * Name of the <code>KafkaHFService</code> in the app's namespace.
     *
     * @return the value, never null
     */
    public String service() {
        return Utils.required(service, "service");
    }

    /**
     * Topic the group consumes. One literal topic name, no pattern.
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
        KafkaLagTrigger that = (KafkaLagTrigger) o;
        return Objects.equals(activationLagThreshold, that.activationLagThreshold)
                && Objects.equals(client, that.client)
                && Objects.equals(consumerGroup, that.consumerGroup)
                && Objects.equals(lagThreshold, that.lagThreshold)
                && Objects.equals(service, that.service)
                && Objects.equals(topic, that.topic)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activationLagThreshold,
                client,
                consumerGroup,
                lagThreshold,
                service,
                topic,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaLagTrigger{"
                + "activationLagThreshold="
                + activationLagThreshold
                + ", client="
                + client
                + ", consumerGroup="
                + consumerGroup
                + ", lagThreshold="
                + lagThreshold
                + ", service="
                + service
                + ", topic="
                + topic
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaLagTrigger}. */
    public static final class Builder {
        private JsonField<Integer> activationLagThreshold = JsonField.missing();
        private String client;
        private String consumerGroup;
        private Integer lagThreshold;
        private String service;
        private String topic;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Lag at which the app wakes from zero replicas. Absent: the autoscaler's default.
         *
         * @param activationLagThreshold the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder activationLagThreshold(Integer activationLagThreshold) {
            this.activationLagThreshold = JsonField.ofNullable(activationLagThreshold);
            return this;
        }

        /**
         * Name of the <code>KafkaHFClient</code> in the app's namespace. It must belong to <code>
         * service</code> and have the <code>application</code> role.
         *
         * @param client the value
         * @return this builder
         */
        public Builder client(String client) {
            this.client = client;
            return this;
        }

        /**
         * Consumer group whose lag is measured.
         *
         * @param consumerGroup the value
         * @return this builder
         */
        public Builder consumerGroup(String consumerGroup) {
            this.consumerGroup = consumerGroup;
            return this;
        }

        /**
         * Messages of lag per replica above which the app scales out.
         *
         * @param lagThreshold the value
         * @return this builder
         */
        public Builder lagThreshold(Integer lagThreshold) {
            this.lagThreshold = lagThreshold;
            return this;
        }

        /**
         * Name of the <code>KafkaHFService</code> in the app's namespace.
         *
         * @param service the value
         * @return this builder
         */
        public Builder service(String service) {
            this.service = service;
            return this;
        }

        /**
         * Topic the group consumes. One literal topic name, no pattern.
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
         * The {@code KafkaLagTrigger}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaLagTrigger build() {
            Utils.checkRequired(client, "client");
            Utils.checkRequired(consumerGroup, "consumerGroup");
            Utils.checkRequired(lagThreshold, "lagThreshold");
            Utils.checkRequired(service, "service");
            Utils.checkRequired(topic, "topic");
            return new KafkaLagTrigger(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaLagTrigger}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaLagTrigger fromJson(String json) {
        return Utils.parse(json, KafkaLagTrigger.class);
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
