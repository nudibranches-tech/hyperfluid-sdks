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
public final class PatchComputeDockCrdResponse {
    @JsonProperty("orphaned_partitions")
    private List<String> orphanedPartitions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchComputeDockCrdResponse() {}

    private PatchComputeDockCrdResponse(Builder builder) {
        this.orphanedPartitions = Utils.copyList(builder.orphanedPartitions);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchComputeDockCrdResponse}.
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
        builder.orphanedPartitions = Utils.mutableList(orphanedPartitions);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Partition names this patch dropped from <code>spec.slurm.partitions</code> that are STILL
     * RUNNING nodes (and still billing): a <code>partitions</code> full replace only stops the
     * operator from referencing a name going forward, it does not delete the NodeSet. The operator
     * prunes the orphaned NodeSet on its own reconcile schedule; a name here stops appearing once
     * that teardown lands (a subsequent <code>GET</code> also drops it from the live <code>
     * partitions</code> status). Always empty when this patch left <code>partitions</code>
     * untouched.
     *
     * @return the value, never null
     */
    public List<String> orphanedPartitions() {
        return Utils.required(orphanedPartitions, "orphaned_partitions");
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
        PatchComputeDockCrdResponse that = (PatchComputeDockCrdResponse) o;
        return Objects.equals(orphanedPartitions, that.orphanedPartitions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orphanedPartitions, additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchComputeDockCrdResponse{"
                + "orphanedPartitions="
                + orphanedPartitions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchComputeDockCrdResponse}. */
    public static final class Builder {
        private List<String> orphanedPartitions;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Partition names this patch dropped from <code>spec.slurm.partitions</code> that are STILL
         * RUNNING nodes (and still billing): a <code>partitions</code> full replace only stops the
         * operator from referencing a name going forward, it does not delete the NodeSet. The
         * operator prunes the orphaned NodeSet on its own reconcile schedule; a name here stops
         * appearing once that teardown lands (a subsequent <code>GET</code> also drops it from the
         * live <code>partitions</code> status). Always empty when this patch left <code>partitions
         * </code> untouched.
         *
         * @param orphanedPartitions the value
         * @return this builder
         */
        public Builder orphanedPartitions(List<String> orphanedPartitions) {
            this.orphanedPartitions = Utils.mutableList(orphanedPartitions);
            return this;
        }

        /**
         * Adds an item to {@code orphaned_partitions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOrphanedPartitionsItem(String item) {
            if (this.orphanedPartitions == null) {
                this.orphanedPartitions = new ArrayList<>();
            }
            this.orphanedPartitions.add(item);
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
         * The {@code PatchComputeDockCrdResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchComputeDockCrdResponse build() {
            Utils.checkRequired(orphanedPartitions, "orphaned_partitions");
            return new PatchComputeDockCrdResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchComputeDockCrdResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchComputeDockCrdResponse fromJson(String json) {
        return Utils.parse(json, PatchComputeDockCrdResponse.class);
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
