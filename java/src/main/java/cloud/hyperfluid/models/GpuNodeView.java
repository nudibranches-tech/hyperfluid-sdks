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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One GPU node's inventory + allocation, projected from <code>GpuNode.status</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GpuNodeView {
    @JsonProperty("allocatable")
    private Integer allocatable;

    @JsonProperty("allocated")
    private Integer allocated;

    @JsonProperty("capacity")
    private Integer capacity;

    @JsonProperty("consumers")
    private List<GpuConsumerView> consumers;

    @JsonProperty("free")
    private Integer free;

    @JsonProperty("gpu_resource_key")
    private String gpuResourceKey;

    @JsonProperty("last_observed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastObserved = JsonField.missing();

    @JsonProperty("node_name")
    private String nodeName;

    @JsonProperty("product_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> productName = JsonField.missing();

    @JsonProperty("schedulable")
    private Boolean schedulable;

    @JsonProperty("taints")
    private List<String> taints;

    @JsonProperty("vendor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> vendor = JsonField.missing();

    @JsonProperty("vram_per_device")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> vramPerDevice = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GpuNodeView() {}

    private GpuNodeView(Builder builder) {
        this.allocatable = builder.allocatable;
        this.allocated = builder.allocated;
        this.capacity = builder.capacity;
        this.consumers = Utils.copyList(builder.consumers);
        this.free = builder.free;
        this.gpuResourceKey = builder.gpuResourceKey;
        this.lastObserved = builder.lastObserved;
        this.nodeName = builder.nodeName;
        this.productName = builder.productName;
        this.schedulable = builder.schedulable;
        this.taints = Utils.copyList(builder.taints);
        this.vendor = builder.vendor;
        this.vramPerDevice = builder.vramPerDevice;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GpuNodeView}.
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
        builder.allocatable = allocatable;
        builder.allocated = allocated;
        builder.capacity = capacity;
        builder.consumers = Utils.mutableList(consumers);
        builder.free = free;
        builder.gpuResourceKey = gpuResourceKey;
        builder.lastObserved = lastObserved;
        builder.nodeName = nodeName;
        builder.productName = productName;
        builder.schedulable = schedulable;
        builder.taints = Utils.mutableList(taints);
        builder.vendor = vendor;
        builder.vramPerDevice = vramPerDevice;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Allocatable GPUs (<code>Node.status.allocatable[key]</code>).
     *
     * @return the value, never null
     */
    public Integer allocatable() {
        return Utils.required(allocatable, "allocatable");
    }

    /**
     * GPUs claimed by scheduled workloads on this node.
     *
     * @return the value, never null
     */
    public Integer allocated() {
        return Utils.required(allocated, "allocated");
    }

    /**
     * Total GPUs on the node (<code>Node.status.capacity[key]</code>).
     *
     * @return the value, never null
     */
    public Integer capacity() {
        return Utils.required(capacity, "capacity");
    }

    /**
     * Workloads consuming GPUs on this node, tenancy-redacted (see [<code>GpuConsumerView</code>]).
     *
     * @return the value, never null
     */
    public List<GpuConsumerView> consumers() {
        return Utils.required(consumers, "consumers");
    }

    /**
     * Free GPUs (<code>allocatable − allocated</code>).
     *
     * @return the value, never null
     */
    public Integer free() {
        return Utils.required(free, "free");
    }

    /**
     * GPU extended-resource key, e.g. "amd.com/gpu".
     *
     * @return the value, never null
     */
    public String gpuResourceKey() {
        return Utils.required(gpuResourceKey, "gpu_resource_key");
    }

    /**
     * When the operator last observed this node (RFC3339).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastObserved() {
        return lastObserved.asOptional();
    }

    /**
     * Node name (== <code>GpuNode</code> CR name).
     *
     * @return the value, never null
     */
    public String nodeName() {
        return Utils.required(nodeName, "node_name");
    }

    /**
     * GPU product model (from the <code>*.product-name</code> label).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> productName() {
        return productName.asOptional();
    }

    /**
     * Node Ready &amp; not cordoned / NoSchedule-tainted.
     *
     * @return the value, never null
     */
    public Boolean schedulable() {
        return Utils.required(schedulable, "schedulable");
    }

    /**
     * Node taints, e.g. ["chimera-hdi=true:NoSchedule"].
     *
     * @return the value, never null
     */
    public List<String> taints() {
        return Utils.required(taints, "taints");
    }

    /**
     * Vendor: "amd" | "nvidia".
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> vendor() {
        return vendor.asOptional();
    }

    /**
     * Per-device VRAM (from the <code>*.vram</code> label).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> vramPerDevice() {
        return vramPerDevice.asOptional();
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
        GpuNodeView that = (GpuNodeView) o;
        return Objects.equals(allocatable, that.allocatable)
                && Objects.equals(allocated, that.allocated)
                && Objects.equals(capacity, that.capacity)
                && Objects.equals(consumers, that.consumers)
                && Objects.equals(free, that.free)
                && Objects.equals(gpuResourceKey, that.gpuResourceKey)
                && Objects.equals(lastObserved, that.lastObserved)
                && Objects.equals(nodeName, that.nodeName)
                && Objects.equals(productName, that.productName)
                && Objects.equals(schedulable, that.schedulable)
                && Objects.equals(taints, that.taints)
                && Objects.equals(vendor, that.vendor)
                && Objects.equals(vramPerDevice, that.vramPerDevice)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allocatable,
                allocated,
                capacity,
                consumers,
                free,
                gpuResourceKey,
                lastObserved,
                nodeName,
                productName,
                schedulable,
                taints,
                vendor,
                vramPerDevice,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "GpuNodeView{"
                + "allocatable="
                + allocatable
                + ", allocated="
                + allocated
                + ", capacity="
                + capacity
                + ", consumers="
                + consumers
                + ", free="
                + free
                + ", gpuResourceKey="
                + gpuResourceKey
                + ", lastObserved="
                + lastObserved
                + ", nodeName="
                + nodeName
                + ", productName="
                + productName
                + ", schedulable="
                + schedulable
                + ", taints="
                + taints
                + ", vendor="
                + vendor
                + ", vramPerDevice="
                + vramPerDevice
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GpuNodeView}. */
    public static final class Builder {
        private Integer allocatable;
        private Integer allocated;
        private Integer capacity;
        private List<GpuConsumerView> consumers;
        private Integer free;
        private String gpuResourceKey;
        private JsonField<String> lastObserved = JsonField.missing();
        private String nodeName;
        private JsonField<String> productName = JsonField.missing();
        private Boolean schedulable;
        private List<String> taints;
        private JsonField<String> vendor = JsonField.missing();
        private JsonField<String> vramPerDevice = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Allocatable GPUs (<code>Node.status.allocatable[key]</code>).
         *
         * @param allocatable the value
         * @return this builder
         */
        public Builder allocatable(Integer allocatable) {
            this.allocatable = allocatable;
            return this;
        }

        /**
         * GPUs claimed by scheduled workloads on this node.
         *
         * @param allocated the value
         * @return this builder
         */
        public Builder allocated(Integer allocated) {
            this.allocated = allocated;
            return this;
        }

        /**
         * Total GPUs on the node (<code>Node.status.capacity[key]</code>).
         *
         * @param capacity the value
         * @return this builder
         */
        public Builder capacity(Integer capacity) {
            this.capacity = capacity;
            return this;
        }

        /**
         * Workloads consuming GPUs on this node, tenancy-redacted (see [<code>GpuConsumerView
         * </code>]).
         *
         * @param consumers the value
         * @return this builder
         */
        public Builder consumers(List<GpuConsumerView> consumers) {
            this.consumers = Utils.mutableList(consumers);
            return this;
        }

        /**
         * Adds an item to {@code consumers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConsumersItem(GpuConsumerView item) {
            if (this.consumers == null) {
                this.consumers = new ArrayList<>();
            }
            this.consumers.add(item);
            return this;
        }

        /**
         * Free GPUs (<code>allocatable − allocated</code>).
         *
         * @param free the value
         * @return this builder
         */
        public Builder free(Integer free) {
            this.free = free;
            return this;
        }

        /**
         * GPU extended-resource key, e.g. "amd.com/gpu".
         *
         * @param gpuResourceKey the value
         * @return this builder
         */
        public Builder gpuResourceKey(String gpuResourceKey) {
            this.gpuResourceKey = gpuResourceKey;
            return this;
        }

        /**
         * When the operator last observed this node (RFC3339).
         *
         * @param lastObserved the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastObserved(String lastObserved) {
            this.lastObserved = JsonField.ofNullable(lastObserved);
            return this;
        }

        /**
         * Node name (== <code>GpuNode</code> CR name).
         *
         * @param nodeName the value
         * @return this builder
         */
        public Builder nodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }

        /**
         * GPU product model (from the <code>*.product-name</code> label).
         *
         * @param productName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder productName(String productName) {
            this.productName = JsonField.ofNullable(productName);
            return this;
        }

        /**
         * Node Ready &amp; not cordoned / NoSchedule-tainted.
         *
         * @param schedulable the value
         * @return this builder
         */
        public Builder schedulable(Boolean schedulable) {
            this.schedulable = schedulable;
            return this;
        }

        /**
         * Node taints, e.g. ["chimera-hdi=true:NoSchedule"].
         *
         * @param taints the value
         * @return this builder
         */
        public Builder taints(List<String> taints) {
            this.taints = Utils.mutableList(taints);
            return this;
        }

        /**
         * Adds an item to {@code taints}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTaintsItem(String item) {
            if (this.taints == null) {
                this.taints = new ArrayList<>();
            }
            this.taints.add(item);
            return this;
        }

        /**
         * Vendor: "amd" | "nvidia".
         *
         * @param vendor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder vendor(String vendor) {
            this.vendor = JsonField.ofNullable(vendor);
            return this;
        }

        /**
         * Per-device VRAM (from the <code>*.vram</code> label).
         *
         * @param vramPerDevice the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder vramPerDevice(String vramPerDevice) {
            this.vramPerDevice = JsonField.ofNullable(vramPerDevice);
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
         * The {@code GpuNodeView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GpuNodeView build() {
            Utils.checkRequired(allocatable, "allocatable");
            Utils.checkRequired(allocated, "allocated");
            Utils.checkRequired(capacity, "capacity");
            Utils.checkRequired(consumers, "consumers");
            Utils.checkRequired(free, "free");
            Utils.checkRequired(gpuResourceKey, "gpu_resource_key");
            Utils.checkRequired(nodeName, "node_name");
            Utils.checkRequired(schedulable, "schedulable");
            Utils.checkRequired(taints, "taints");
            return new GpuNodeView(this);
        }
    }

    /**
     * Parse {@code json} as {@code GpuNodeView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GpuNodeView fromJson(String json) {
        return Utils.parse(json, GpuNodeView.class);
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
