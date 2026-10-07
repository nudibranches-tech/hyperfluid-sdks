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
 * Live node counts for one partition, mirrored from the CRD status by the operator. Deliberately
 * typed rather than passed through as raw JSON: this is the only per-partition readiness signal the
 * console and <code>hfctl</code> have.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ComputeDockPartitionStatus {
    @JsonProperty("name")
    private String name;

    @JsonProperty("ready_nodes")
    private Integer readyNodes;

    @JsonProperty("total_nodes")
    private Integer totalNodes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ComputeDockPartitionStatus() {}

    private ComputeDockPartitionStatus(Builder builder) {
        this.name = builder.name;
        this.readyNodes = builder.readyNodes;
        this.totalNodes = builder.totalNodes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ComputeDockPartitionStatus}.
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
        builder.name = name;
        builder.readyNodes = readyNodes;
        builder.totalNodes = totalNodes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Partition name, matching the dock's CRD spec.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Compute nodes currently <code>Ready</code>.
     *
     * <p>The alias is load-bearing: the operator serialises the CRD's <code>PartitionStatus</code>
     * into the jsonb column, and that type is camelCase. No <code>serde(default)</code> on purpose
     * — a shape this can no longer read must surface as "no counts yet", never as a confident
     * <code>0</code>.
     *
     * @return the value, never null
     */
    public Integer readyNodes() {
        return Utils.required(readyNodes, "ready_nodes");
    }

    /**
     * Desired replicas for this partition.
     *
     * @return the value, never null
     */
    public Integer totalNodes() {
        return Utils.required(totalNodes, "total_nodes");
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
        ComputeDockPartitionStatus that = (ComputeDockPartitionStatus) o;
        return Objects.equals(name, that.name)
                && Objects.equals(readyNodes, that.readyNodes)
                && Objects.equals(totalNodes, that.totalNodes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, readyNodes, totalNodes, additionalProperties);
    }

    @Override
    public String toString() {
        return "ComputeDockPartitionStatus{"
                + "name="
                + name
                + ", readyNodes="
                + readyNodes
                + ", totalNodes="
                + totalNodes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ComputeDockPartitionStatus}. */
    public static final class Builder {
        private String name;
        private Integer readyNodes;
        private Integer totalNodes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Partition name, matching the dock's CRD spec.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Compute nodes currently <code>Ready</code>.
         *
         * <p>The alias is load-bearing: the operator serialises the CRD's <code>PartitionStatus
         * </code> into the jsonb column, and that type is camelCase. No <code>serde(default)</code>
         * on purpose — a shape this can no longer read must surface as "no counts yet", never as a
         * confident <code>0</code>.
         *
         * @param readyNodes the value
         * @return this builder
         */
        public Builder readyNodes(Integer readyNodes) {
            this.readyNodes = readyNodes;
            return this;
        }

        /**
         * Desired replicas for this partition.
         *
         * @param totalNodes the value
         * @return this builder
         */
        public Builder totalNodes(Integer totalNodes) {
            this.totalNodes = totalNodes;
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
         * The {@code ComputeDockPartitionStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ComputeDockPartitionStatus build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(readyNodes, "ready_nodes");
            Utils.checkRequired(totalNodes, "total_nodes");
            return new ComputeDockPartitionStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code ComputeDockPartitionStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ComputeDockPartitionStatus fromJson(String json) {
        return Utils.parse(json, ComputeDockPartitionStatus.class);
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
