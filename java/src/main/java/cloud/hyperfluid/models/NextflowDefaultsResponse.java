// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * Platform defaults an absent environment/run field resolves to at reconcile (ADR-0050 §5) - read
 * straight off <code>hf_lib_domain_nextflow</code>'s constants, so this is the single source of
 * truth the frontend's placeholders follow instead of a hand-copied TypeScript duplicate that can
 * drift.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NextflowDefaultsResponse {
    @JsonProperty("head_cpu")
    private String headCpu;

    @JsonProperty("head_memory")
    private String headMemory;

    @JsonProperty("max_buckets")
    private Integer maxBuckets;

    @JsonProperty("max_config_bytes")
    private Integer maxConfigBytes;

    @JsonProperty("max_params_bytes")
    private Integer maxParamsBytes;

    @JsonProperty("max_run_name_len")
    private Integer maxRunNameLen;

    @JsonProperty("nextflow_version")
    private String nextflowVersion;

    @JsonProperty("run_timeout_minutes")
    private Integer runTimeoutMinutes;

    @JsonProperty("task_cpu")
    private String taskCpu;

    @JsonProperty("task_max_pods")
    private Integer taskMaxPods;

    @JsonProperty("task_memory")
    private String taskMemory;

    @JsonProperty("work_volume_size")
    private String workVolumeSize;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NextflowDefaultsResponse() {}

    private NextflowDefaultsResponse(Builder builder) {
        this.headCpu = builder.headCpu;
        this.headMemory = builder.headMemory;
        this.maxBuckets = builder.maxBuckets;
        this.maxConfigBytes = builder.maxConfigBytes;
        this.maxParamsBytes = builder.maxParamsBytes;
        this.maxRunNameLen = builder.maxRunNameLen;
        this.nextflowVersion = builder.nextflowVersion;
        this.runTimeoutMinutes = builder.runTimeoutMinutes;
        this.taskCpu = builder.taskCpu;
        this.taskMaxPods = builder.taskMaxPods;
        this.taskMemory = builder.taskMemory;
        this.workVolumeSize = builder.workVolumeSize;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NextflowDefaultsResponse}.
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
        builder.headCpu = headCpu;
        builder.headMemory = headMemory;
        builder.maxBuckets = maxBuckets;
        builder.maxConfigBytes = maxConfigBytes;
        builder.maxParamsBytes = maxParamsBytes;
        builder.maxRunNameLen = maxRunNameLen;
        builder.nextflowVersion = nextflowVersion;
        builder.runTimeoutMinutes = runTimeoutMinutes;
        builder.taskCpu = taskCpu;
        builder.taskMaxPods = taskMaxPods;
        builder.taskMemory = taskMemory;
        builder.workVolumeSize = workVolumeSize;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Default head CPU (request and limit).
     *
     * @return the value, never null
     */
    public String headCpu() {
        return Utils.required(headCpu, "head_cpu");
    }

    /**
     * Default head memory (request and limit).
     *
     * @return the value, never null
     */
    public String headMemory() {
        return Utils.required(headMemory, "head_memory");
    }

    /**
     * Ceiling on <code>spec.buckets</code>.
     *
     * @return the value, never null
     */
    public Integer maxBuckets() {
        return Utils.required(maxBuckets, "max_buckets");
    }

    /**
     * Largest accepted environment <code>config</code> text, in bytes.
     *
     * @return the value, never null
     */
    public Integer maxConfigBytes() {
        return Utils.required(maxConfigBytes, "max_config_bytes");
    }

    /**
     * Largest accepted <code>params</code> document, in bytes.
     *
     * @return the value, never null
     */
    public Integer maxParamsBytes() {
        return Utils.required(maxParamsBytes, "max_params_bytes");
    }

    /**
     * Longest accepted run name.
     *
     * @return the value, never null
     */
    public Integer maxRunNameLen() {
        return Utils.required(maxRunNameLen, "max_run_name_len");
    }

    /**
     * Nextflow release the platform runtime image is built on.
     *
     * @return the value, never null
     */
    public String nextflowVersion() {
        return Utils.required(nextflowVersion, "nextflow_version");
    }

    /**
     * Default head wall-clock ceiling of a run, in minutes.
     *
     * @return the value, never null
     */
    public Integer runTimeoutMinutes() {
        return Utils.required(runTimeoutMinutes, "run_timeout_minutes");
    }

    /**
     * Default total CPU of the task namespace.
     *
     * @return the value, never null
     */
    public String taskCpu() {
        return Utils.required(taskCpu, "task_cpu");
    }

    /**
     * Default <code>count/pods</code> ceiling of the task namespace.
     *
     * @return the value, never null
     */
    public Integer taskMaxPods() {
        return Utils.required(taskMaxPods, "task_max_pods");
    }

    /**
     * Default total memory of the task namespace.
     *
     * @return the value, never null
     */
    public String taskMemory() {
        return Utils.required(taskMemory, "task_memory");
    }

    /**
     * Default size of the shared work volume (a Kubernetes quantity).
     *
     * @return the value, never null
     */
    public String workVolumeSize() {
        return Utils.required(workVolumeSize, "work_volume_size");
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
        NextflowDefaultsResponse that = (NextflowDefaultsResponse) o;
        return Objects.equals(headCpu, that.headCpu)
                && Objects.equals(headMemory, that.headMemory)
                && Objects.equals(maxBuckets, that.maxBuckets)
                && Objects.equals(maxConfigBytes, that.maxConfigBytes)
                && Objects.equals(maxParamsBytes, that.maxParamsBytes)
                && Objects.equals(maxRunNameLen, that.maxRunNameLen)
                && Objects.equals(nextflowVersion, that.nextflowVersion)
                && Objects.equals(runTimeoutMinutes, that.runTimeoutMinutes)
                && Objects.equals(taskCpu, that.taskCpu)
                && Objects.equals(taskMaxPods, that.taskMaxPods)
                && Objects.equals(taskMemory, that.taskMemory)
                && Objects.equals(workVolumeSize, that.workVolumeSize)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                headCpu,
                headMemory,
                maxBuckets,
                maxConfigBytes,
                maxParamsBytes,
                maxRunNameLen,
                nextflowVersion,
                runTimeoutMinutes,
                taskCpu,
                taskMaxPods,
                taskMemory,
                workVolumeSize,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NextflowDefaultsResponse{"
                + "headCpu="
                + headCpu
                + ", headMemory="
                + headMemory
                + ", maxBuckets="
                + maxBuckets
                + ", maxConfigBytes="
                + maxConfigBytes
                + ", maxParamsBytes="
                + maxParamsBytes
                + ", maxRunNameLen="
                + maxRunNameLen
                + ", nextflowVersion="
                + nextflowVersion
                + ", runTimeoutMinutes="
                + runTimeoutMinutes
                + ", taskCpu="
                + taskCpu
                + ", taskMaxPods="
                + taskMaxPods
                + ", taskMemory="
                + taskMemory
                + ", workVolumeSize="
                + workVolumeSize
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NextflowDefaultsResponse}. */
    public static final class Builder {
        private String headCpu;
        private String headMemory;
        private Integer maxBuckets;
        private Integer maxConfigBytes;
        private Integer maxParamsBytes;
        private Integer maxRunNameLen;
        private String nextflowVersion;
        private Integer runTimeoutMinutes;
        private String taskCpu;
        private Integer taskMaxPods;
        private String taskMemory;
        private String workVolumeSize;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Default head CPU (request and limit).
         *
         * @param headCpu the value
         * @return this builder
         */
        public Builder headCpu(String headCpu) {
            this.headCpu = headCpu;
            return this;
        }

        /**
         * Default head memory (request and limit).
         *
         * @param headMemory the value
         * @return this builder
         */
        public Builder headMemory(String headMemory) {
            this.headMemory = headMemory;
            return this;
        }

        /**
         * Ceiling on <code>spec.buckets</code>.
         *
         * @param maxBuckets the value
         * @return this builder
         */
        public Builder maxBuckets(Integer maxBuckets) {
            this.maxBuckets = maxBuckets;
            return this;
        }

        /**
         * Largest accepted environment <code>config</code> text, in bytes.
         *
         * @param maxConfigBytes the value
         * @return this builder
         */
        public Builder maxConfigBytes(Integer maxConfigBytes) {
            this.maxConfigBytes = maxConfigBytes;
            return this;
        }

        /**
         * Largest accepted <code>params</code> document, in bytes.
         *
         * @param maxParamsBytes the value
         * @return this builder
         */
        public Builder maxParamsBytes(Integer maxParamsBytes) {
            this.maxParamsBytes = maxParamsBytes;
            return this;
        }

        /**
         * Longest accepted run name.
         *
         * @param maxRunNameLen the value
         * @return this builder
         */
        public Builder maxRunNameLen(Integer maxRunNameLen) {
            this.maxRunNameLen = maxRunNameLen;
            return this;
        }

        /**
         * Nextflow release the platform runtime image is built on.
         *
         * @param nextflowVersion the value
         * @return this builder
         */
        public Builder nextflowVersion(String nextflowVersion) {
            this.nextflowVersion = nextflowVersion;
            return this;
        }

        /**
         * Default head wall-clock ceiling of a run, in minutes.
         *
         * @param runTimeoutMinutes the value
         * @return this builder
         */
        public Builder runTimeoutMinutes(Integer runTimeoutMinutes) {
            this.runTimeoutMinutes = runTimeoutMinutes;
            return this;
        }

        /**
         * Default total CPU of the task namespace.
         *
         * @param taskCpu the value
         * @return this builder
         */
        public Builder taskCpu(String taskCpu) {
            this.taskCpu = taskCpu;
            return this;
        }

        /**
         * Default <code>count/pods</code> ceiling of the task namespace.
         *
         * @param taskMaxPods the value
         * @return this builder
         */
        public Builder taskMaxPods(Integer taskMaxPods) {
            this.taskMaxPods = taskMaxPods;
            return this;
        }

        /**
         * Default total memory of the task namespace.
         *
         * @param taskMemory the value
         * @return this builder
         */
        public Builder taskMemory(String taskMemory) {
            this.taskMemory = taskMemory;
            return this;
        }

        /**
         * Default size of the shared work volume (a Kubernetes quantity).
         *
         * @param workVolumeSize the value
         * @return this builder
         */
        public Builder workVolumeSize(String workVolumeSize) {
            this.workVolumeSize = workVolumeSize;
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
         * The {@code NextflowDefaultsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NextflowDefaultsResponse build() {
            Utils.checkRequired(headCpu, "head_cpu");
            Utils.checkRequired(headMemory, "head_memory");
            Utils.checkRequired(maxBuckets, "max_buckets");
            Utils.checkRequired(maxConfigBytes, "max_config_bytes");
            Utils.checkRequired(maxParamsBytes, "max_params_bytes");
            Utils.checkRequired(maxRunNameLen, "max_run_name_len");
            Utils.checkRequired(nextflowVersion, "nextflow_version");
            Utils.checkRequired(runTimeoutMinutes, "run_timeout_minutes");
            Utils.checkRequired(taskCpu, "task_cpu");
            Utils.checkRequired(taskMaxPods, "task_max_pods");
            Utils.checkRequired(taskMemory, "task_memory");
            Utils.checkRequired(workVolumeSize, "work_volume_size");
            return new NextflowDefaultsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code NextflowDefaultsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextflowDefaultsResponse fromJson(String json) {
        return Utils.parse(json, NextflowDefaultsResponse.class);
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
