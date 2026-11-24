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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualMachineUsageDto {
    @JsonProperty("cpu_millicores")
    private List<MetricPointDto> cpuMillicores;

    @JsonProperty("memory_mib")
    private List<MetricPointDto> memoryMib;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachineUsageDto() {}

    private VirtualMachineUsageDto(Builder builder) {
        this.cpuMillicores = Utils.copyList(builder.cpuMillicores);
        this.memoryMib = Utils.copyList(builder.memoryMib);
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachineUsageDto}.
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
        builder.cpuMillicores = Utils.mutableList(cpuMillicores);
        builder.memoryMib = Utils.mutableList(memoryMib);
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * CPU in use by the guest, in millicores (1000 = one vCPU busy).
     *
     * @return the value, never null
     */
    public List<MetricPointDto> cpuMillicores() {
        return Utils.required(cpuMillicores, "cpu_millicores");
    }

    /**
     * Memory the host holds for the guest (its QEMU working set), in MiB: the guest memory it has
     * touched, which only grows towards the VM's memory until the VM restarts.
     *
     * @return the value, never null
     */
    public List<MetricPointDto> memoryMib() {
        return Utils.required(memoryMib, "memory_mib");
    }

    /**
     * The VM's name, as the VM list shows it.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
        VirtualMachineUsageDto that = (VirtualMachineUsageDto) o;
        return Objects.equals(cpuMillicores, that.cpuMillicores)
                && Objects.equals(memoryMib, that.memoryMib)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpuMillicores, memoryMib, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachineUsageDto{"
                + "cpuMillicores="
                + cpuMillicores
                + ", memoryMib="
                + memoryMib
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachineUsageDto}. */
    public static final class Builder {
        private List<MetricPointDto> cpuMillicores;
        private List<MetricPointDto> memoryMib;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * CPU in use by the guest, in millicores (1000 = one vCPU busy).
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
         * Memory the host holds for the guest (its QEMU working set), in MiB: the guest memory it
         * has touched, which only grows towards the VM's memory until the VM restarts.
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
         * The VM's name, as the VM list shows it.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code VirtualMachineUsageDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachineUsageDto build() {
            Utils.checkRequired(cpuMillicores, "cpu_millicores");
            Utils.checkRequired(memoryMib, "memory_mib");
            Utils.checkRequired(name, "name");
            return new VirtualMachineUsageDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachineUsageDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachineUsageDto fromJson(String json) {
        return Utils.parse(json, VirtualMachineUsageDto.class);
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
