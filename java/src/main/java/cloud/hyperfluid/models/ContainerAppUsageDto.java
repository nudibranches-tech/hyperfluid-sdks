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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppUsageDto {
    @JsonProperty("app_id")
    private UUID appId;

    @JsonProperty("cpu_allocation_millicores")
    private Integer cpuAllocationMillicores;

    @JsonProperty("cpu_millicores")
    private List<MetricPointDto> cpuMillicores;

    @JsonProperty("instances")
    private List<InstanceUsageDto> instances;

    @JsonProperty("memory_limit_mib")
    private Integer memoryLimitMib;

    @JsonProperty("memory_mib")
    private List<MetricPointDto> memoryMib;

    @JsonProperty("restarts")
    private Long restarts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppUsageDto() {}

    private ContainerAppUsageDto(Builder builder) {
        this.appId = builder.appId;
        this.cpuAllocationMillicores = builder.cpuAllocationMillicores;
        this.cpuMillicores = Utils.copyList(builder.cpuMillicores);
        this.instances = Utils.copyList(builder.instances);
        this.memoryLimitMib = builder.memoryLimitMib;
        this.memoryMib = Utils.copyList(builder.memoryMib);
        this.restarts = builder.restarts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppUsageDto}.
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
        builder.appId = appId;
        builder.cpuAllocationMillicores = cpuAllocationMillicores;
        builder.cpuMillicores = Utils.mutableList(cpuMillicores);
        builder.instances = Utils.mutableList(instances);
        builder.memoryLimitMib = memoryLimitMib;
        builder.memoryMib = Utils.mutableList(memoryMib);
        builder.restarts = restarts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code app_id} property.
     *
     * @return the value, never null
     */
    public UUID appId() {
        return Utils.required(appId, "app_id");
    }

    /**
     * The vCPU sold per instance, in millicores: what a CPU percentage is read against. The
     * instance may burst a little above it.
     *
     * @return the value, never null
     */
    public Integer cpuAllocationMillicores() {
        return Utils.required(cpuAllocationMillicores, "cpu_allocation_millicores");
    }

    /**
     * CPU in use, in millicores, summed over the app's instances. Every container of an instance
     * counts, sidecars included, as on the app's own metrics panels.
     *
     * @return the value, never null
     */
    public List<MetricPointDto> cpuMillicores() {
        return Utils.required(cpuMillicores, "cpu_millicores");
    }

    /**
     * Instances running at the end of the range, with their latest figures.
     *
     * @return the value, never null
     */
    public List<InstanceUsageDto> instances() {
        return Utils.required(instances, "instances");
    }

    /**
     * The memory limit of each instance, in MiB. An instance that reaches it is killed and
     * restarted.
     *
     * @return the value, never null
     */
    public Integer memoryLimitMib() {
        return Utils.required(memoryLimitMib, "memory_limit_mib");
    }

    /**
     * Memory working set, in MiB, summed over the app's instances (every container, sidecars
     * included). Read against <code>memory_limit_mib</code>, the app container's own limit, it
     * slightly overstates how close the app is to being killed when it runs a sidecar.
     *
     * @return the value, never null
     */
    public List<MetricPointDto> memoryMib() {
        return Utils.required(memoryMib, "memory_mib");
    }

    /**
     * Container restarts over the range, replaced instances included.
     *
     * @return the value, never null
     */
    public Long restarts() {
        return Utils.required(restarts, "restarts");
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
        ContainerAppUsageDto that = (ContainerAppUsageDto) o;
        return Objects.equals(appId, that.appId)
                && Objects.equals(cpuAllocationMillicores, that.cpuAllocationMillicores)
                && Objects.equals(cpuMillicores, that.cpuMillicores)
                && Objects.equals(instances, that.instances)
                && Objects.equals(memoryLimitMib, that.memoryLimitMib)
                && Objects.equals(memoryMib, that.memoryMib)
                && Objects.equals(restarts, that.restarts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appId,
                cpuAllocationMillicores,
                cpuMillicores,
                instances,
                memoryLimitMib,
                memoryMib,
                restarts,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppUsageDto{"
                + "appId="
                + appId
                + ", cpuAllocationMillicores="
                + cpuAllocationMillicores
                + ", cpuMillicores="
                + cpuMillicores
                + ", instances="
                + instances
                + ", memoryLimitMib="
                + memoryLimitMib
                + ", memoryMib="
                + memoryMib
                + ", restarts="
                + restarts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppUsageDto}. */
    public static final class Builder {
        private UUID appId;
        private Integer cpuAllocationMillicores;
        private List<MetricPointDto> cpuMillicores;
        private List<InstanceUsageDto> instances;
        private Integer memoryLimitMib;
        private List<MetricPointDto> memoryMib;
        private Long restarts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code app_id} property.
         *
         * @param appId the value
         * @return this builder
         */
        public Builder appId(UUID appId) {
            this.appId = appId;
            return this;
        }

        /**
         * The vCPU sold per instance, in millicores: what a CPU percentage is read against. The
         * instance may burst a little above it.
         *
         * @param cpuAllocationMillicores the value
         * @return this builder
         */
        public Builder cpuAllocationMillicores(Integer cpuAllocationMillicores) {
            this.cpuAllocationMillicores = cpuAllocationMillicores;
            return this;
        }

        /**
         * CPU in use, in millicores, summed over the app's instances. Every container of an
         * instance counts, sidecars included, as on the app's own metrics panels.
         *
         * @param cpuMillicores the value
         * @return this builder
         */
        public Builder cpuMillicores(List<MetricPointDto> cpuMillicores) {
            this.cpuMillicores = Utils.mutableList(cpuMillicores);
            return this;
        }

        /**
         * Adds an item to {@code cpu_millicores}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCpuMillicoresItem(MetricPointDto item) {
            if (this.cpuMillicores == null) {
                this.cpuMillicores = new ArrayList<>();
            }
            this.cpuMillicores.add(item);
            return this;
        }

        /**
         * Instances running at the end of the range, with their latest figures.
         *
         * @param instances the value
         * @return this builder
         */
        public Builder instances(List<InstanceUsageDto> instances) {
            this.instances = Utils.mutableList(instances);
            return this;
        }

        /**
         * Adds an item to {@code instances}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInstancesItem(InstanceUsageDto item) {
            if (this.instances == null) {
                this.instances = new ArrayList<>();
            }
            this.instances.add(item);
            return this;
        }

        /**
         * The memory limit of each instance, in MiB. An instance that reaches it is killed and
         * restarted.
         *
         * @param memoryLimitMib the value
         * @return this builder
         */
        public Builder memoryLimitMib(Integer memoryLimitMib) {
            this.memoryLimitMib = memoryLimitMib;
            return this;
        }

        /**
         * Memory working set, in MiB, summed over the app's instances (every container, sidecars
         * included). Read against <code>memory_limit_mib</code>, the app container's own limit, it
         * slightly overstates how close the app is to being killed when it runs a sidecar.
         *
         * @param memoryMib the value
         * @return this builder
         */
        public Builder memoryMib(List<MetricPointDto> memoryMib) {
            this.memoryMib = Utils.mutableList(memoryMib);
            return this;
        }

        /**
         * Adds an item to {@code memory_mib}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMemoryMibItem(MetricPointDto item) {
            if (this.memoryMib == null) {
                this.memoryMib = new ArrayList<>();
            }
            this.memoryMib.add(item);
            return this;
        }

        /**
         * Container restarts over the range, replaced instances included.
         *
         * @param restarts the value
         * @return this builder
         */
        public Builder restarts(Long restarts) {
            this.restarts = restarts;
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
         * The {@code ContainerAppUsageDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppUsageDto build() {
            Utils.checkRequired(appId, "app_id");
            Utils.checkRequired(cpuAllocationMillicores, "cpu_allocation_millicores");
            Utils.checkRequired(cpuMillicores, "cpu_millicores");
            Utils.checkRequired(instances, "instances");
            Utils.checkRequired(memoryLimitMib, "memory_limit_mib");
            Utils.checkRequired(memoryMib, "memory_mib");
            Utils.checkRequired(restarts, "restarts");
            return new ContainerAppUsageDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppUsageDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppUsageDto fromJson(String json) {
        return Utils.parse(json, ContainerAppUsageDto.class);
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
