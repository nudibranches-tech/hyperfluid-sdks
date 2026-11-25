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

import java.time.OffsetDateTime;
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
public final class NetworkMapResponse {
    @JsonProperty("collector")
    private CollectorStatus collector;

    @JsonProperty("edges")
    private List<NetworkEdge> edges;

    @JsonProperty("nodes")
    private List<NetworkNode> nodes;

    @JsonProperty("since")
    private OffsetDateTime since;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NetworkMapResponse() {}

    private NetworkMapResponse(Builder builder) {
        this.collector = builder.collector;
        this.edges = Utils.copyList(builder.edges);
        this.nodes = Utils.copyList(builder.nodes);
        this.since = builder.since;
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NetworkMapResponse}.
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
        builder.collector = collector;
        builder.edges = Utils.mutableList(edges);
        builder.nodes = Utils.mutableList(nodes);
        builder.since = since;
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code collector} property.
     *
     * @return the value, never null
     */
    public CollectorStatus collector() {
        return Utils.required(collector, "collector");
    }

    /**
     * The {@code edges} property.
     *
     * @return the value, never null
     */
    public List<NetworkEdge> edges() {
        return Utils.required(edges, "edges");
    }

    /**
     * The {@code nodes} property.
     *
     * @return the value, never null
     */
    public List<NetworkNode> nodes() {
        return Utils.required(nodes, "nodes");
    }

    /**
     * Edges last seen at or after this instant.
     *
     * @return the value, never null
     */
    public OffsetDateTime since() {
        return Utils.required(since, "since");
    }

    /**
     * More edges matched than the response carries; narrow the filters.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return Utils.required(truncated, "truncated");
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
        NetworkMapResponse that = (NetworkMapResponse) o;
        return Objects.equals(collector, that.collector)
                && Objects.equals(edges, that.edges)
                && Objects.equals(nodes, that.nodes)
                && Objects.equals(since, that.since)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(collector, edges, nodes, since, truncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "NetworkMapResponse{"
                + "collector="
                + collector
                + ", edges="
                + edges
                + ", nodes="
                + nodes
                + ", since="
                + since
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NetworkMapResponse}. */
    public static final class Builder {
        private CollectorStatus collector;
        private List<NetworkEdge> edges;
        private List<NetworkNode> nodes;
        private OffsetDateTime since;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code collector} property.
         *
         * @param collector the value
         * @return this builder
         */
        public Builder collector(CollectorStatus collector) {
            this.collector = collector;
            return this;
        }

        /**
         * The {@code edges} property.
         *
         * @param edges the value
         * @return this builder
         */
        public Builder edges(List<NetworkEdge> edges) {
            this.edges = Utils.mutableList(edges);
            return this;
        }

        /**
         * Adds an item to {@code edges}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEdgesItem(NetworkEdge item) {
            if (this.edges == null) {
                this.edges = new ArrayList<>();
            }
            this.edges.add(item);
            return this;
        }

        /**
         * The {@code nodes} property.
         *
         * @param nodes the value
         * @return this builder
         */
        public Builder nodes(List<NetworkNode> nodes) {
            this.nodes = Utils.mutableList(nodes);
            return this;
        }

        /**
         * Adds an item to {@code nodes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNodesItem(NetworkNode item) {
            if (this.nodes == null) {
                this.nodes = new ArrayList<>();
            }
            this.nodes.add(item);
            return this;
        }

        /**
         * Edges last seen at or after this instant.
         *
         * @param since the value
         * @return this builder
         */
        public Builder since(OffsetDateTime since) {
            this.since = since;
            return this;
        }

        /**
         * More edges matched than the response carries; narrow the filters.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code NetworkMapResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NetworkMapResponse build() {
            Utils.checkRequired(collector, "collector");
            Utils.checkRequired(edges, "edges");
            Utils.checkRequired(nodes, "nodes");
            Utils.checkRequired(since, "since");
            Utils.checkRequired(truncated, "truncated");
            return new NetworkMapResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code NetworkMapResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NetworkMapResponse fromJson(String json) {
        return Utils.parse(json, NetworkMapResponse.class);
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
