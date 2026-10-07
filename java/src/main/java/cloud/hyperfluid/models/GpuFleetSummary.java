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

/**
 * Fleet-wide GPU aggregates — always visible to any authenticated org member (shared physical
 * infra, ADR-0023 §5).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GpuFleetSummary {
    @JsonProperty("allocated")
    private Integer allocated;

    @JsonProperty("free")
    private Integer free;

    @JsonProperty("node_count")
    private Integer nodeCount;

    @JsonProperty("product_models")
    private List<String> productModels;

    @JsonProperty("schedulable_count")
    private Integer schedulableCount;

    @JsonProperty("total")
    private Integer total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GpuFleetSummary() {}

    private GpuFleetSummary(Builder builder) {
        this.allocated = builder.allocated;
        this.free = builder.free;
        this.nodeCount = builder.nodeCount;
        this.productModels = Utils.copyList(builder.productModels);
        this.schedulableCount = builder.schedulableCount;
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GpuFleetSummary}.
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
        builder.allocated = allocated;
        builder.free = free;
        builder.nodeCount = nodeCount;
        builder.productModels = Utils.mutableList(productModels);
        builder.schedulableCount = schedulableCount;
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * GPUs currently claimed by scheduled workloads (Σ per-node <code>allocated</code>).
     *
     * @return the value, never null
     */
    public Integer allocated() {
        return Utils.required(allocated, "allocated");
    }

    /**
     * GPUs free right now (Σ per-node <code>free</code>).
     *
     * @return the value, never null
     */
    public Integer free() {
        return Utils.required(free, "free");
    }

    /**
     * Number of GPU nodes in the fleet.
     *
     * @return the value, never null
     */
    public Integer nodeCount() {
        return Utils.required(nodeCount, "node_count");
    }

    /**
     * Distinct GPU product models present (e.g. "AMD_Radeon_AI_PRO_R9700"), sorted, deduplicated.
     *
     * @return the value, never null
     */
    public List<String> productModels() {
        return Utils.required(productModels, "product_models");
    }

    /**
     * Number of nodes currently schedulable (Ready &amp; not cordoned/tainted).
     *
     * @return the value, never null
     */
    public Integer schedulableCount() {
        return Utils.required(schedulableCount, "schedulable_count");
    }

    /**
     * Total schedulable GPUs across the fleet (Σ per-node <code>allocatable</code>).
     *
     * @return the value, never null
     */
    public Integer total() {
        return Utils.required(total, "total");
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
        GpuFleetSummary that = (GpuFleetSummary) o;
        return Objects.equals(allocated, that.allocated)
                && Objects.equals(free, that.free)
                && Objects.equals(nodeCount, that.nodeCount)
                && Objects.equals(productModels, that.productModels)
                && Objects.equals(schedulableCount, that.schedulableCount)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allocated,
                free,
                nodeCount,
                productModels,
                schedulableCount,
                total,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "GpuFleetSummary{"
                + "allocated="
                + allocated
                + ", free="
                + free
                + ", nodeCount="
                + nodeCount
                + ", productModels="
                + productModels
                + ", schedulableCount="
                + schedulableCount
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GpuFleetSummary}. */
    public static final class Builder {
        private Integer allocated;
        private Integer free;
        private Integer nodeCount;
        private List<String> productModels;
        private Integer schedulableCount;
        private Integer total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * GPUs currently claimed by scheduled workloads (Σ per-node <code>allocated</code>).
         *
         * @param allocated the value
         * @return this builder
         */
        public Builder allocated(Integer allocated) {
            this.allocated = allocated;
            return this;
        }

        /**
         * GPUs free right now (Σ per-node <code>free</code>).
         *
         * @param free the value
         * @return this builder
         */
        public Builder free(Integer free) {
            this.free = free;
            return this;
        }

        /**
         * Number of GPU nodes in the fleet.
         *
         * @param nodeCount the value
         * @return this builder
         */
        public Builder nodeCount(Integer nodeCount) {
            this.nodeCount = nodeCount;
            return this;
        }

        /**
         * Distinct GPU product models present (e.g. "AMD_Radeon_AI_PRO_R9700"), sorted,
         * deduplicated.
         *
         * @param productModels the value
         * @return this builder
         */
        public Builder productModels(List<String> productModels) {
            this.productModels = Utils.mutableList(productModels);
            return this;
        }

        /**
         * Adds an item to {@code product_models}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProductModelsItem(String item) {
            if (this.productModels == null) {
                this.productModels = new ArrayList<>();
            }
            this.productModels.add(item);
            return this;
        }

        /**
         * Number of nodes currently schedulable (Ready &amp; not cordoned/tainted).
         *
         * @param schedulableCount the value
         * @return this builder
         */
        public Builder schedulableCount(Integer schedulableCount) {
            this.schedulableCount = schedulableCount;
            return this;
        }

        /**
         * Total schedulable GPUs across the fleet (Σ per-node <code>allocatable</code>).
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Integer total) {
            this.total = total;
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
         * The {@code GpuFleetSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GpuFleetSummary build() {
            Utils.checkRequired(allocated, "allocated");
            Utils.checkRequired(free, "free");
            Utils.checkRequired(nodeCount, "node_count");
            Utils.checkRequired(productModels, "product_models");
            Utils.checkRequired(schedulableCount, "schedulable_count");
            Utils.checkRequired(total, "total");
            return new GpuFleetSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code GpuFleetSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GpuFleetSummary fromJson(String json) {
        return Utils.parse(json, GpuFleetSummary.class);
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
