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
 * What a flavor resolves to on the pod, as the operator renders it — request = limit on each
 * container, and the data-root PVC size.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunnerResourcesDto {
    @JsonProperty("dind_cpu")
    private String dindCpu;

    @JsonProperty("dind_memory")
    private String dindMemory;

    @JsonProperty("disk")
    private String disk;

    @JsonProperty("runner_cpu")
    private String runnerCpu;

    @JsonProperty("runner_memory")
    private String runnerMemory;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunnerResourcesDto() {}

    private RunnerResourcesDto(Builder builder) {
        this.dindCpu = builder.dindCpu;
        this.dindMemory = builder.dindMemory;
        this.disk = builder.disk;
        this.runnerCpu = builder.runnerCpu;
        this.runnerMemory = builder.runnerMemory;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunnerResourcesDto}.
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
        builder.dindCpu = dindCpu;
        builder.dindMemory = dindMemory;
        builder.disk = disk;
        builder.runnerCpu = runnerCpu;
        builder.runnerMemory = runnerMemory;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code dind_cpu} property.
     *
     * @return the value, never null
     */
    public String dindCpu() {
        return Utils.required(dindCpu, "dind_cpu");
    }

    /**
     * The {@code dind_memory} property.
     *
     * @return the value, never null
     */
    public String dindMemory() {
        return Utils.required(dindMemory, "dind_memory");
    }

    /**
     * Docker data root (the Block-mode OCI store PVC).
     *
     * @return the value, never null
     */
    public String disk() {
        return Utils.required(disk, "disk");
    }

    /**
     * The {@code runner_cpu} property.
     *
     * @return the value, never null
     */
    public String runnerCpu() {
        return Utils.required(runnerCpu, "runner_cpu");
    }

    /**
     * The {@code runner_memory} property.
     *
     * @return the value, never null
     */
    public String runnerMemory() {
        return Utils.required(runnerMemory, "runner_memory");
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
        RunnerResourcesDto that = (RunnerResourcesDto) o;
        return Objects.equals(dindCpu, that.dindCpu)
                && Objects.equals(dindMemory, that.dindMemory)
                && Objects.equals(disk, that.disk)
                && Objects.equals(runnerCpu, that.runnerCpu)
                && Objects.equals(runnerMemory, that.runnerMemory)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                dindCpu, dindMemory, disk, runnerCpu, runnerMemory, additionalProperties);
    }

    @Override
    public String toString() {
        return "RunnerResourcesDto{"
                + "dindCpu="
                + dindCpu
                + ", dindMemory="
                + dindMemory
                + ", disk="
                + disk
                + ", runnerCpu="
                + runnerCpu
                + ", runnerMemory="
                + runnerMemory
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunnerResourcesDto}. */
    public static final class Builder {
        private String dindCpu;
        private String dindMemory;
        private String disk;
        private String runnerCpu;
        private String runnerMemory;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code dind_cpu} property.
         *
         * @param dindCpu the value
         * @return this builder
         */
        public Builder dindCpu(String dindCpu) {
            this.dindCpu = dindCpu;
            return this;
        }

        /**
         * The {@code dind_memory} property.
         *
         * @param dindMemory the value
         * @return this builder
         */
        public Builder dindMemory(String dindMemory) {
            this.dindMemory = dindMemory;
            return this;
        }

        /**
         * Docker data root (the Block-mode OCI store PVC).
         *
         * @param disk the value
         * @return this builder
         */
        public Builder disk(String disk) {
            this.disk = disk;
            return this;
        }

        /**
         * The {@code runner_cpu} property.
         *
         * @param runnerCpu the value
         * @return this builder
         */
        public Builder runnerCpu(String runnerCpu) {
            this.runnerCpu = runnerCpu;
            return this;
        }

        /**
         * The {@code runner_memory} property.
         *
         * @param runnerMemory the value
         * @return this builder
         */
        public Builder runnerMemory(String runnerMemory) {
            this.runnerMemory = runnerMemory;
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
         * The {@code RunnerResourcesDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunnerResourcesDto build() {
            Utils.checkRequired(dindCpu, "dind_cpu");
            Utils.checkRequired(dindMemory, "dind_memory");
            Utils.checkRequired(disk, "disk");
            Utils.checkRequired(runnerCpu, "runner_cpu");
            Utils.checkRequired(runnerMemory, "runner_memory");
            return new RunnerResourcesDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunnerResourcesDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunnerResourcesDto fromJson(String json) {
        return Utils.parse(json, RunnerResourcesDto.class);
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
