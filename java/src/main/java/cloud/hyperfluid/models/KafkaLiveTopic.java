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
public final class KafkaLiveTopic {
    @JsonProperty("drift")
    private KafkaTopicDrift drift;

    @JsonProperty("internal")
    private Boolean internal;

    @JsonProperty("managed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaManagedTopicRef> managed = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("partitions")
    private Integer partitions;

    @JsonProperty("replication_factor")
    private Integer replicationFactor;

    @JsonProperty("size_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> sizeBytes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaLiveTopic() {}

    private KafkaLiveTopic(Builder builder) {
        this.drift = builder.drift;
        this.internal = builder.internal;
        this.managed = builder.managed;
        this.name = builder.name;
        this.partitions = builder.partitions;
        this.replicationFactor = builder.replicationFactor;
        this.sizeBytes = builder.sizeBytes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaLiveTopic}.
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
        builder.drift = drift;
        builder.internal = internal;
        builder.managed = managed;
        builder.name = name;
        builder.partitions = partitions;
        builder.replicationFactor = replicationFactor;
        builder.sizeBytes = sizeBytes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code drift} property.
     *
     * @return the value, never null
     */
    public KafkaTopicDrift drift() {
        return Utils.required(drift, "drift");
    }

    /**
     * The {@code internal} property.
     *
     * @return the value, never null
     */
    public Boolean internal() {
        return Utils.required(internal, "internal");
    }

    /**
     * The {@code managed} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaManagedTopicRef> managed() {
        return managed.asOptional();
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
     * The {@code size_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> sizeBytes() {
        return sizeBytes.asOptional();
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
        KafkaLiveTopic that = (KafkaLiveTopic) o;
        return Objects.equals(drift, that.drift)
                && Objects.equals(internal, that.internal)
                && Objects.equals(managed, that.managed)
                && Objects.equals(name, that.name)
                && Objects.equals(partitions, that.partitions)
                && Objects.equals(replicationFactor, that.replicationFactor)
                && Objects.equals(sizeBytes, that.sizeBytes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                drift,
                internal,
                managed,
                name,
                partitions,
                replicationFactor,
                sizeBytes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaLiveTopic{"
                + "drift="
                + drift
                + ", internal="
                + internal
                + ", managed="
                + managed
                + ", name="
                + name
                + ", partitions="
                + partitions
                + ", replicationFactor="
                + replicationFactor
                + ", sizeBytes="
                + sizeBytes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaLiveTopic}. */
    public static final class Builder {
        private KafkaTopicDrift drift;
        private Boolean internal;
        private JsonField<KafkaManagedTopicRef> managed = JsonField.missing();
        private String name;
        private Integer partitions;
        private Integer replicationFactor;
        private JsonField<Long> sizeBytes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code drift} property.
         *
         * @param drift the value
         * @return this builder
         */
        public Builder drift(KafkaTopicDrift drift) {
            this.drift = drift;
            return this;
        }

        /**
         * The {@code internal} property.
         *
         * @param internal the value
         * @return this builder
         */
        public Builder internal(Boolean internal) {
            this.internal = internal;
            return this;
        }

        /**
         * The {@code managed} property.
         *
         * @param managed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managed(KafkaManagedTopicRef managed) {
            this.managed = JsonField.ofNullable(managed);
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
         * The {@code size_bytes} property.
         *
         * @param sizeBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sizeBytes(Long sizeBytes) {
            this.sizeBytes = JsonField.ofNullable(sizeBytes);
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
         * The {@code KafkaLiveTopic}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaLiveTopic build() {
            Utils.checkRequired(drift, "drift");
            Utils.checkRequired(internal, "internal");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(partitions, "partitions");
            Utils.checkRequired(replicationFactor, "replication_factor");
            return new KafkaLiveTopic(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaLiveTopic}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaLiveTopic fromJson(String json) {
        return Utils.parse(json, KafkaLiveTopic.class);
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
