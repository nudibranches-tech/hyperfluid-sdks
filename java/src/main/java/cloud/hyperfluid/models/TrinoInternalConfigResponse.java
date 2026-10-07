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
public final class TrinoInternalConfigResponse {
    @JsonProperty("coordinator_cpu")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> coordinatorCpu = JsonField.missing();

    @JsonProperty("coordinator_memory")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> coordinatorMemory = JsonField.missing();

    @JsonProperty("hash_partition_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> hashPartitionCount = JsonField.missing();

    @JsonProperty("max_memory_per_node")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> maxMemoryPerNode = JsonField.missing();

    @JsonProperty("query_max_execution_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> queryMaxExecutionTime = JsonField.missing();

    @JsonProperty("query_max_memory")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> queryMaxMemory = JsonField.missing();

    @JsonProperty("task_concurrency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> taskConcurrency = JsonField.missing();

    @JsonProperty("worker_auto_scaling")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkerAutoScalingResponse> workerAutoScaling = JsonField.missing();

    @JsonProperty("worker_cpu")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> workerCpu = JsonField.missing();

    @JsonProperty("worker_memory")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> workerMemory = JsonField.missing();

    @JsonProperty("worker_replicas")
    private Integer workerReplicas;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrinoInternalConfigResponse() {}

    private TrinoInternalConfigResponse(Builder builder) {
        this.coordinatorCpu = builder.coordinatorCpu;
        this.coordinatorMemory = builder.coordinatorMemory;
        this.hashPartitionCount = builder.hashPartitionCount;
        this.maxMemoryPerNode = builder.maxMemoryPerNode;
        this.queryMaxExecutionTime = builder.queryMaxExecutionTime;
        this.queryMaxMemory = builder.queryMaxMemory;
        this.taskConcurrency = builder.taskConcurrency;
        this.workerAutoScaling = builder.workerAutoScaling;
        this.workerCpu = builder.workerCpu;
        this.workerMemory = builder.workerMemory;
        this.workerReplicas = builder.workerReplicas;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrinoInternalConfigResponse}.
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
        builder.coordinatorCpu = coordinatorCpu;
        builder.coordinatorMemory = coordinatorMemory;
        builder.hashPartitionCount = hashPartitionCount;
        builder.maxMemoryPerNode = maxMemoryPerNode;
        builder.queryMaxExecutionTime = queryMaxExecutionTime;
        builder.queryMaxMemory = queryMaxMemory;
        builder.taskConcurrency = taskConcurrency;
        builder.workerAutoScaling = workerAutoScaling;
        builder.workerCpu = workerCpu;
        builder.workerMemory = workerMemory;
        builder.workerReplicas = workerReplicas;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code coordinator_cpu} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> coordinatorCpu() {
        return coordinatorCpu.asOptional();
    }

    /**
     * The {@code coordinator_memory} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> coordinatorMemory() {
        return coordinatorMemory.asOptional();
    }

    /**
     * The {@code hash_partition_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> hashPartitionCount() {
        return hashPartitionCount.asOptional();
    }

    /**
     * The {@code max_memory_per_node} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> maxMemoryPerNode() {
        return maxMemoryPerNode.asOptional();
    }

    /**
     * The {@code query_max_execution_time} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> queryMaxExecutionTime() {
        return queryMaxExecutionTime.asOptional();
    }

    /**
     * The {@code query_max_memory} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> queryMaxMemory() {
        return queryMaxMemory.asOptional();
    }

    /**
     * The {@code task_concurrency} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> taskConcurrency() {
        return taskConcurrency.asOptional();
    }

    /**
     * The {@code worker_auto_scaling} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkerAutoScalingResponse> workerAutoScaling() {
        return workerAutoScaling.asOptional();
    }

    /**
     * The {@code worker_cpu} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> workerCpu() {
        return workerCpu.asOptional();
    }

    /**
     * The {@code worker_memory} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> workerMemory() {
        return workerMemory.asOptional();
    }

    /**
     * The {@code worker_replicas} property.
     *
     * @return the value, never null
     */
    public Integer workerReplicas() {
        return Utils.required(workerReplicas, "worker_replicas");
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
        TrinoInternalConfigResponse that = (TrinoInternalConfigResponse) o;
        return Objects.equals(coordinatorCpu, that.coordinatorCpu)
                && Objects.equals(coordinatorMemory, that.coordinatorMemory)
                && Objects.equals(hashPartitionCount, that.hashPartitionCount)
                && Objects.equals(maxMemoryPerNode, that.maxMemoryPerNode)
                && Objects.equals(queryMaxExecutionTime, that.queryMaxExecutionTime)
                && Objects.equals(queryMaxMemory, that.queryMaxMemory)
                && Objects.equals(taskConcurrency, that.taskConcurrency)
                && Objects.equals(workerAutoScaling, that.workerAutoScaling)
                && Objects.equals(workerCpu, that.workerCpu)
                && Objects.equals(workerMemory, that.workerMemory)
                && Objects.equals(workerReplicas, that.workerReplicas)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                coordinatorCpu,
                coordinatorMemory,
                hashPartitionCount,
                maxMemoryPerNode,
                queryMaxExecutionTime,
                queryMaxMemory,
                taskConcurrency,
                workerAutoScaling,
                workerCpu,
                workerMemory,
                workerReplicas,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TrinoInternalConfigResponse{"
                + "coordinatorCpu="
                + coordinatorCpu
                + ", coordinatorMemory="
                + coordinatorMemory
                + ", hashPartitionCount="
                + hashPartitionCount
                + ", maxMemoryPerNode="
                + maxMemoryPerNode
                + ", queryMaxExecutionTime="
                + queryMaxExecutionTime
                + ", queryMaxMemory="
                + queryMaxMemory
                + ", taskConcurrency="
                + taskConcurrency
                + ", workerAutoScaling="
                + workerAutoScaling
                + ", workerCpu="
                + workerCpu
                + ", workerMemory="
                + workerMemory
                + ", workerReplicas="
                + workerReplicas
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrinoInternalConfigResponse}. */
    public static final class Builder {
        private JsonField<String> coordinatorCpu = JsonField.missing();
        private JsonField<String> coordinatorMemory = JsonField.missing();
        private JsonField<Integer> hashPartitionCount = JsonField.missing();
        private JsonField<String> maxMemoryPerNode = JsonField.missing();
        private JsonField<String> queryMaxExecutionTime = JsonField.missing();
        private JsonField<String> queryMaxMemory = JsonField.missing();
        private JsonField<Integer> taskConcurrency = JsonField.missing();
        private JsonField<WorkerAutoScalingResponse> workerAutoScaling = JsonField.missing();
        private JsonField<String> workerCpu = JsonField.missing();
        private JsonField<String> workerMemory = JsonField.missing();
        private Integer workerReplicas;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code coordinator_cpu} property.
         *
         * @param coordinatorCpu the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder coordinatorCpu(String coordinatorCpu) {
            this.coordinatorCpu = JsonField.ofNullable(coordinatorCpu);
            return this;
        }

        /**
         * The {@code coordinator_memory} property.
         *
         * @param coordinatorMemory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder coordinatorMemory(String coordinatorMemory) {
            this.coordinatorMemory = JsonField.ofNullable(coordinatorMemory);
            return this;
        }

        /**
         * The {@code hash_partition_count} property.
         *
         * @param hashPartitionCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hashPartitionCount(Integer hashPartitionCount) {
            this.hashPartitionCount = JsonField.ofNullable(hashPartitionCount);
            return this;
        }

        /**
         * The {@code max_memory_per_node} property.
         *
         * @param maxMemoryPerNode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxMemoryPerNode(String maxMemoryPerNode) {
            this.maxMemoryPerNode = JsonField.ofNullable(maxMemoryPerNode);
            return this;
        }

        /**
         * The {@code query_max_execution_time} property.
         *
         * @param queryMaxExecutionTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder queryMaxExecutionTime(String queryMaxExecutionTime) {
            this.queryMaxExecutionTime = JsonField.ofNullable(queryMaxExecutionTime);
            return this;
        }

        /**
         * The {@code query_max_memory} property.
         *
         * @param queryMaxMemory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder queryMaxMemory(String queryMaxMemory) {
            this.queryMaxMemory = JsonField.ofNullable(queryMaxMemory);
            return this;
        }

        /**
         * The {@code task_concurrency} property.
         *
         * @param taskConcurrency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder taskConcurrency(Integer taskConcurrency) {
            this.taskConcurrency = JsonField.ofNullable(taskConcurrency);
            return this;
        }

        /**
         * The {@code worker_auto_scaling} property.
         *
         * @param workerAutoScaling the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder workerAutoScaling(WorkerAutoScalingResponse workerAutoScaling) {
            this.workerAutoScaling = JsonField.ofNullable(workerAutoScaling);
            return this;
        }

        /**
         * The {@code worker_cpu} property.
         *
         * @param workerCpu the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder workerCpu(String workerCpu) {
            this.workerCpu = JsonField.ofNullable(workerCpu);
            return this;
        }

        /**
         * The {@code worker_memory} property.
         *
         * @param workerMemory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder workerMemory(String workerMemory) {
            this.workerMemory = JsonField.ofNullable(workerMemory);
            return this;
        }

        /**
         * The {@code worker_replicas} property.
         *
         * @param workerReplicas the value
         * @return this builder
         */
        public Builder workerReplicas(Integer workerReplicas) {
            this.workerReplicas = workerReplicas;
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
         * The {@code TrinoInternalConfigResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrinoInternalConfigResponse build() {
            Utils.checkRequired(workerReplicas, "worker_replicas");
            return new TrinoInternalConfigResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrinoInternalConfigResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TrinoInternalConfigResponse fromJson(String json) {
        return Utils.parse(json, TrinoInternalConfigResponse.class);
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
