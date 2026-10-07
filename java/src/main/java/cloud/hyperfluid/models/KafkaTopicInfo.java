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
public final class KafkaTopicInfo {
    @JsonProperty("cleanup_policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cleanupPolicy = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("partitions")
    private Integer partitions;

    @JsonProperty("replication_factor")
    private Integer replicationFactor;

    @JsonProperty("retention_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> retentionMs = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaTopicInfo() {}

    private KafkaTopicInfo(Builder builder) {
        this.cleanupPolicy = builder.cleanupPolicy;
        this.name = builder.name;
        this.partitions = builder.partitions;
        this.replicationFactor = builder.replicationFactor;
        this.retentionMs = builder.retentionMs;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaTopicInfo}.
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
        builder.cleanupPolicy = cleanupPolicy;
        builder.name = name;
        builder.partitions = partitions;
        builder.replicationFactor = replicationFactor;
        builder.retentionMs = retentionMs;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cleanup_policy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cleanupPolicy() {
        return cleanupPolicy.asOptional();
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
     * The {@code partitions} property.
     *
     * @return the value, never null
     */
    public Integer partitions() {
        return Utils.required(partitions, "partitions");
    }

    /**
     * The {@code replication_factor} property.
     *
     * @return the value, never null
     */
    public Integer replicationFactor() {
        return Utils.required(replicationFactor, "replication_factor");
    }

    /**
     * The {@code retention_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> retentionMs() {
        return retentionMs.asOptional();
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
        KafkaTopicInfo that = (KafkaTopicInfo) o;
        return Objects.equals(cleanupPolicy, that.cleanupPolicy)
                && Objects.equals(name, that.name)
                && Objects.equals(partitions, that.partitions)
                && Objects.equals(replicationFactor, that.replicationFactor)
                && Objects.equals(retentionMs, that.retentionMs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cleanupPolicy,
                name,
                partitions,
                replicationFactor,
                retentionMs,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaTopicInfo{"
                + "cleanupPolicy="
                + cleanupPolicy
                + ", name="
                + name
                + ", partitions="
                + partitions
                + ", replicationFactor="
                + replicationFactor
                + ", retentionMs="
                + retentionMs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaTopicInfo}. */
    public static final class Builder {
        private JsonField<String> cleanupPolicy = JsonField.missing();
        private String name;
        private Integer partitions;
        private Integer replicationFactor;
        private JsonField<Long> retentionMs = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cleanup_policy} property.
         *
         * @param cleanupPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cleanupPolicy(String cleanupPolicy) {
            this.cleanupPolicy = JsonField.ofNullable(cleanupPolicy);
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
         * The {@code replication_factor} property.
         *
         * @param replicationFactor the value
         * @return this builder
         */
        public Builder replicationFactor(Integer replicationFactor) {
            this.replicationFactor = replicationFactor;
            return this;
        }

        /**
         * The {@code retention_ms} property.
         *
         * @param retentionMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder retentionMs(Long retentionMs) {
            this.retentionMs = JsonField.ofNullable(retentionMs);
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
         * The {@code KafkaTopicInfo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaTopicInfo build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(partitions, "partitions");
            Utils.checkRequired(replicationFactor, "replication_factor");
            return new KafkaTopicInfo(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaTopicInfo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaTopicInfo fromJson(String json) {
        return Utils.parse(json, KafkaTopicInfo.class);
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
