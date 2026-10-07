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
public final class WorkerAutoScalingResponse {
    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("max_replicas")
    private Integer maxReplicas;

    @JsonProperty("min_replicas")
    private Integer minReplicas;

    @JsonProperty("target_cpu_utilization")
    private Integer targetCpuUtilization;

    @JsonProperty("target_memory_utilization")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> targetMemoryUtilization = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkerAutoScalingResponse() {}

    private WorkerAutoScalingResponse(Builder builder) {
        this.enabled = builder.enabled;
        this.maxReplicas = builder.maxReplicas;
        this.minReplicas = builder.minReplicas;
        this.targetCpuUtilization = builder.targetCpuUtilization;
        this.targetMemoryUtilization = builder.targetMemoryUtilization;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkerAutoScalingResponse}.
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
        builder.enabled = enabled;
        builder.maxReplicas = maxReplicas;
        builder.minReplicas = minReplicas;
        builder.targetCpuUtilization = targetCpuUtilization;
        builder.targetMemoryUtilization = targetMemoryUtilization;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The {@code max_replicas} property.
     *
     * @return the value, never null
     */
    public Integer maxReplicas() {
        return Utils.required(maxReplicas, "max_replicas");
    }

    /**
     * The {@code min_replicas} property.
     *
     * @return the value, never null
     */
    public Integer minReplicas() {
        return Utils.required(minReplicas, "min_replicas");
    }

    /**
     * The {@code target_cpu_utilization} property.
     *
     * @return the value, never null
     */
    public Integer targetCpuUtilization() {
        return Utils.required(targetCpuUtilization, "target_cpu_utilization");
    }

    /**
     * The {@code target_memory_utilization} property.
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
        WorkerAutoScalingResponse that = (WorkerAutoScalingResponse) o;
        return Objects.equals(enabled, that.enabled)
                && Objects.equals(maxReplicas, that.maxReplicas)
                && Objects.equals(minReplicas, that.minReplicas)
                && Objects.equals(targetCpuUtilization, that.targetCpuUtilization)
                && Objects.equals(targetMemoryUtilization, that.targetMemoryUtilization)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                enabled,
                maxReplicas,
                minReplicas,
                targetCpuUtilization,
                targetMemoryUtilization,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkerAutoScalingResponse{"
                + "enabled="
                + enabled
                + ", maxReplicas="
                + maxReplicas
                + ", minReplicas="
                + minReplicas
                + ", targetCpuUtilization="
                + targetCpuUtilization
                + ", targetMemoryUtilization="
                + targetMemoryUtilization
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkerAutoScalingResponse}. */
    public static final class Builder {
        private Boolean enabled;
        private Integer maxReplicas;
        private Integer minReplicas;
        private Integer targetCpuUtilization;
        private JsonField<Integer> targetMemoryUtilization = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code max_replicas} property.
         *
         * @param maxReplicas the value
         * @return this builder
         */
        public Builder maxReplicas(Integer maxReplicas) {
            this.maxReplicas = maxReplicas;
            return this;
        }

        /**
         * The {@code min_replicas} property.
         *
         * @param minReplicas the value
         * @return this builder
         */
        public Builder minReplicas(Integer minReplicas) {
            this.minReplicas = minReplicas;
            return this;
        }

        /**
         * The {@code target_cpu_utilization} property.
         *
         * @param targetCpuUtilization the value
         * @return this builder
         */
        public Builder targetCpuUtilization(Integer targetCpuUtilization) {
            this.targetCpuUtilization = targetCpuUtilization;
            return this;
        }

        /**
         * The {@code target_memory_utilization} property.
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
         * The {@code WorkerAutoScalingResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkerAutoScalingResponse build() {
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(maxReplicas, "max_replicas");
            Utils.checkRequired(minReplicas, "min_replicas");
            Utils.checkRequired(targetCpuUtilization, "target_cpu_utilization");
            return new WorkerAutoScalingResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkerAutoScalingResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkerAutoScalingResponse fromJson(String json) {
        return Utils.parse(json, WorkerAutoScalingResponse.class);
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
