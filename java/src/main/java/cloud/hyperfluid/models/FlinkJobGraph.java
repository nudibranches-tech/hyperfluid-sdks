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
public final class FlinkJobGraph {
    @JsonProperty("edges")
    private List<FlinkJobGraphEdge> edges;

    @JsonProperty("vertices")
    private List<FlinkJobGraphVertex> vertices;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkJobGraph() {}

    private FlinkJobGraph(Builder builder) {
        this.edges = Utils.copyList(builder.edges);
        this.vertices = Utils.copyList(builder.vertices);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkJobGraph}.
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
        builder.edges = Utils.mutableList(edges);
        builder.vertices = Utils.mutableList(vertices);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code edges} property.
     *
     * @return the value, never null
     */
    public List<FlinkJobGraphEdge> edges() {
        return Utils.required(edges, "edges");
    }

    /**
     * The {@code vertices} property.
     *
     * @return the value, never null
     */
    public List<FlinkJobGraphVertex> vertices() {
        return Utils.required(vertices, "vertices");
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
        FlinkJobGraph that = (FlinkJobGraph) o;
        return Objects.equals(edges, that.edges)
                && Objects.equals(vertices, that.vertices)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(edges, vertices, additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkJobGraph{"
                + "edges="
                + edges
                + ", vertices="
                + vertices
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkJobGraph}. */
    public static final class Builder {
        private List<FlinkJobGraphEdge> edges;
        private List<FlinkJobGraphVertex> vertices;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code edges} property.
         *
         * @param edges the value
         * @return this builder
         */
        public Builder edges(List<FlinkJobGraphEdge> edges) {
            this.edges = Utils.mutableList(edges);
            return this;
        }

        /**
         * Adds an item to {@code edges}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEdgesItem(FlinkJobGraphEdge item) {
            if (this.edges == null) {
                this.edges = new ArrayList<>();
            }
            this.edges.add(item);
            return this;
        }

        /**
         * The {@code vertices} property.
         *
         * @param vertices the value
         * @return this builder
         */
        public Builder vertices(List<FlinkJobGraphVertex> vertices) {
            this.vertices = Utils.mutableList(vertices);
            return this;
        }

        /**
         * Adds an item to {@code vertices}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVerticesItem(FlinkJobGraphVertex item) {
            if (this.vertices == null) {
                this.vertices = new ArrayList<>();
            }
            this.vertices.add(item);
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
         * The {@code FlinkJobGraph}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkJobGraph build() {
            Utils.checkRequired(edges, "edges");
            Utils.checkRequired(vertices, "vertices");
            return new FlinkJobGraph(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkJobGraph}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkJobGraph fromJson(String json) {
        return Utils.parse(json, FlinkJobGraph.class);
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
