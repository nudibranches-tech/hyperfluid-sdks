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
 * Horizontal autoscaling of a container app.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AutoscalingSpec {
    @JsonProperty("kafka")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaLagTrigger> kafka = JsonField.missing();

    @JsonProperty("maxReplicas")
    private Integer maxReplicas;

    @JsonProperty("minReplicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> minReplicas = JsonField.missing();

    @JsonProperty("scaleToZeroAfterSeconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> scaleToZeroAfterSeconds = JsonField.missing();

    @JsonProperty("targetCpuUtilization")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> targetCpuUtilization = JsonField.missing();

    @JsonProperty("targetHttpConcurrency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> targetHttpConcurrency = JsonField.missing();

    @JsonProperty("targetMemoryUtilization")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> targetMemoryUtilization = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AutoscalingSpec() {}

    private AutoscalingSpec(Builder builder) {
        this.kafka = builder.kafka;
        this.maxReplicas = builder.maxReplicas;
        this.minReplicas = builder.minReplicas;
        this.scaleToZeroAfterSeconds = builder.scaleToZeroAfterSeconds;
        this.targetCpuUtilization = builder.targetCpuUtilization;
        this.targetHttpConcurrency = builder.targetHttpConcurrency;
        this.targetMemoryUtilization = builder.targetMemoryUtilization;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AutoscalingSpec}.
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
        builder.kafka = kafka;
        builder.maxReplicas = maxReplicas;
        builder.minReplicas = minReplicas;
        builder.scaleToZeroAfterSeconds = scaleToZeroAfterSeconds;
        builder.targetCpuUtilization = targetCpuUtilization;
        builder.targetHttpConcurrency = targetHttpConcurrency;
        builder.targetMemoryUtilization = targetMemoryUtilization;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kafka} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaLagTrigger> kafka() {
        return kafka.asOptional();
    }

    /**
     * Most replicas the autoscaler may run. The quota reserves this many.
     *
     * @return the value, never null
     */
    public Integer maxReplicas() {
        return Utils.required(maxReplicas, "maxReplicas");
    }

    /**
     * Fewest replicas kept running. Absent means 1. <code>0</code> lets the app scale to zero when
     * it receives no HTTP traffic: the first request is then held while a replica starts.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> minReplicas() {
        return minReplicas.asOptional();
    }

    /**
     * Seconds without traffic before an app with <code>minReplicas: 0</code> is scaled to zero.
     * Absent means 300.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> scaleToZeroAfterSeconds() {
        return scaleToZeroAfterSeconds.asOptional();
    }

    /**
     * Target average CPU use per replica, in percent of the vCPU sold to the app (<code>
     * resources.entitlement.cpu</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> targetCpuUtilization() {
        return targetCpuUtilization.asOptional();
    }

    /**
     * Target concurrent HTTP requests per replica.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> targetHttpConcurrency() {
        return targetHttpConcurrency.asOptional();
    }

    /**
     * Target average memory use per replica, in percent of the memory sold to the app (<code>
     * resources.requests.memory</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> targetMemoryUtilization() {
        return targetMemoryUtilization.asOptional();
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
        AutoscalingSpec that = (AutoscalingSpec) o;
        return Objects.equals(kafka, that.kafka)
                && Objects.equals(maxReplicas, that.maxReplicas)
                && Objects.equals(minReplicas, that.minReplicas)
                && Objects.equals(scaleToZeroAfterSeconds, that.scaleToZeroAfterSeconds)
                && Objects.equals(targetCpuUtilization, that.targetCpuUtilization)
                && Objects.equals(targetHttpConcurrency, that.targetHttpConcurrency)
                && Objects.equals(targetMemoryUtilization, that.targetMemoryUtilization)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                kafka,
                maxReplicas,
                minReplicas,
                scaleToZeroAfterSeconds,
                targetCpuUtilization,
                targetHttpConcurrency,
                targetMemoryUtilization,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AutoscalingSpec{"
                + "kafka="
                + kafka
                + ", maxReplicas="
                + maxReplicas
                + ", minReplicas="
                + minReplicas
                + ", scaleToZeroAfterSeconds="
                + scaleToZeroAfterSeconds
                + ", targetCpuUtilization="
                + targetCpuUtilization
                + ", targetHttpConcurrency="
                + targetHttpConcurrency
                + ", targetMemoryUtilization="
                + targetMemoryUtilization
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AutoscalingSpec}. */
    public static final class Builder {
        private JsonField<KafkaLagTrigger> kafka = JsonField.missing();
        private Integer maxReplicas;
        private JsonField<Integer> minReplicas = JsonField.missing();
        private JsonField<Integer> scaleToZeroAfterSeconds = JsonField.missing();
        private JsonField<Integer> targetCpuUtilization = JsonField.missing();
        private JsonField<Integer> targetHttpConcurrency = JsonField.missing();
        private JsonField<Integer> targetMemoryUtilization = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kafka} property.
         *
         * @param kafka the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kafka(KafkaLagTrigger kafka) {
            this.kafka = JsonField.ofNullable(kafka);
            return this;
        }

        /**
         * Most replicas the autoscaler may run. The quota reserves this many.
         *
         * @param maxReplicas the value
         * @return this builder
         */
        public Builder maxReplicas(Integer maxReplicas) {
            this.maxReplicas = maxReplicas;
            return this;
        }

        /**
         * Fewest replicas kept running. Absent means 1. <code>0</code> lets the app scale to zero
         * when it receives no HTTP traffic: the first request is then held while a replica starts.
         *
         * @param minReplicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minReplicas(Integer minReplicas) {
            this.minReplicas = JsonField.ofNullable(minReplicas);
            return this;
        }

        /**
         * Seconds without traffic before an app with <code>minReplicas: 0</code> is scaled to zero.
         * Absent means 300.
         *
         * @param scaleToZeroAfterSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scaleToZeroAfterSeconds(Integer scaleToZeroAfterSeconds) {
            this.scaleToZeroAfterSeconds = JsonField.ofNullable(scaleToZeroAfterSeconds);
            return this;
        }

        /**
         * Target average CPU use per replica, in percent of the vCPU sold to the app (<code>
         * resources.entitlement.cpu</code>).
         *
         * @param targetCpuUtilization the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetCpuUtilization(Integer targetCpuUtilization) {
            this.targetCpuUtilization = JsonField.ofNullable(targetCpuUtilization);
            return this;
        }

        /**
         * Target concurrent HTTP requests per replica.
         *
         * @param targetHttpConcurrency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetHttpConcurrency(Integer targetHttpConcurrency) {
            this.targetHttpConcurrency = JsonField.ofNullable(targetHttpConcurrency);
            return this;
        }

        /**
         * Target average memory use per replica, in percent of the memory sold to the app (<code>
         * resources.requests.memory</code>).
         *
         * @param targetMemoryUtilization the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetMemoryUtilization(Integer targetMemoryUtilization) {
            this.targetMemoryUtilization = JsonField.ofNullable(targetMemoryUtilization);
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
         * The {@code AutoscalingSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AutoscalingSpec build() {
            Utils.checkRequired(maxReplicas, "maxReplicas");
            return new AutoscalingSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code AutoscalingSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AutoscalingSpec fromJson(String json) {
        return Utils.parse(json, AutoscalingSpec.class);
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
