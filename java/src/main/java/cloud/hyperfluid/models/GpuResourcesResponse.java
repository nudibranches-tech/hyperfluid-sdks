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
 * Cluster GPU inventory + allocation for the AI Gateway Resources tab.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GpuResourcesResponse {
    @JsonProperty("nodes")
    private List<GpuNodeView> nodes;

    @JsonProperty("summary")
    private GpuFleetSummary summary;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GpuResourcesResponse() {}

    private GpuResourcesResponse(Builder builder) {
        this.nodes = Utils.copyList(builder.nodes);
        this.summary = builder.summary;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GpuResourcesResponse}.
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
        builder.nodes = Utils.mutableList(nodes);
        builder.summary = summary;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Per-node inventory + allocation, one entry per <code>GpuNode</code> CR.
     *
     * @return the value, never null
     */
    public List<GpuNodeView> nodes() {
        return Utils.required(nodes, "nodes");
    }

    /**
     * The {@code summary} property.
     *
     * @return the value, never null
     */
    public GpuFleetSummary summary() {
        return Utils.required(summary, "summary");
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
        GpuResourcesResponse that = (GpuResourcesResponse) o;
        return Objects.equals(nodes, that.nodes)
                && Objects.equals(summary, that.summary)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nodes, summary, additionalProperties);
    }

    @Override
    public String toString() {
        return "GpuResourcesResponse{"
                + "nodes="
                + nodes
                + ", summary="
                + summary
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GpuResourcesResponse}. */
    public static final class Builder {
        private List<GpuNodeView> nodes;
        private GpuFleetSummary summary;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Per-node inventory + allocation, one entry per <code>GpuNode</code> CR.
         *
         * @param nodes the value
         * @return this builder
         */
        public Builder nodes(List<GpuNodeView> nodes) {
            this.nodes = Utils.mutableList(nodes);
            return this;
        }

        /**
         * Adds an item to {@code nodes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNodesItem(GpuNodeView item) {
            if (this.nodes == null) {
                this.nodes = new ArrayList<>();
            }
            this.nodes.add(item);
            return this;
        }

        /**
         * The {@code summary} property.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(GpuFleetSummary summary) {
            this.summary = summary;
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
         * The {@code GpuResourcesResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GpuResourcesResponse build() {
            Utils.checkRequired(nodes, "nodes");
            Utils.checkRequired(summary, "summary");
            return new GpuResourcesResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code GpuResourcesResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GpuResourcesResponse fromJson(String json) {
        return Utils.parse(json, GpuResourcesResponse.class);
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
