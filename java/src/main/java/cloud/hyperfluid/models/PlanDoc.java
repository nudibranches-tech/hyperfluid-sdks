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
 * The hashed Plan.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlanDoc {
    @JsonProperty("change_slug")
    private String changeSlug;

    @JsonProperty("data")
    private List<DataChange> data;

    @JsonProperty("edges")
    private List<PlanEdge> edges;

    @JsonProperty("tasks")
    private List<PlanTaskDoc> tasks;

    @JsonProperty("touched")
    private List<Touched> touched;

    @JsonProperty("v")
    private Integer v;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlanDoc() {}

    private PlanDoc(Builder builder) {
        this.changeSlug = builder.changeSlug;
        this.data = Utils.copyList(builder.data);
        this.edges = Utils.copyList(builder.edges);
        this.tasks = Utils.copyList(builder.tasks);
        this.touched = Utils.copyList(builder.touched);
        this.v = builder.v;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlanDoc}.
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
        builder.changeSlug = changeSlug;
        builder.data = Utils.mutableList(data);
        builder.edges = Utils.mutableList(edges);
        builder.tasks = Utils.mutableList(tasks);
        builder.touched = Utils.mutableList(touched);
        builder.v = v;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code change_slug} property.
     *
     * @return the value, never null
     */
    public String changeSlug() {
        return Utils.required(changeSlug, "change_slug");
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<DataChange> data() {
        return Utils.required(data, "data");
    }

    /**
     * The {@code edges} property.
     *
     * @return the value, never null
     */
    public List<PlanEdge> edges() {
        return Utils.required(edges, "edges");
    }

    /**
     * The {@code tasks} property.
     *
     * @return the value, never null
     */
    public List<PlanTaskDoc> tasks() {
        return Utils.required(tasks, "tasks");
    }

    /**
     * The {@code touched} property.
     *
     * @return the value, never null
     */
    public List<Touched> touched() {
        return Utils.required(touched, "touched");
    }

    /**
     * The {@code v} property.
     *
     * @return the value, never null
     */
    public Integer v() {
        return Utils.required(v, "v");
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
        PlanDoc that = (PlanDoc) o;
        return Objects.equals(changeSlug, that.changeSlug)
                && Objects.equals(data, that.data)
                && Objects.equals(edges, that.edges)
                && Objects.equals(tasks, that.tasks)
                && Objects.equals(touched, that.touched)
                && Objects.equals(v, that.v)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(changeSlug, data, edges, tasks, touched, v, additionalProperties);
    }

    @Override
    public String toString() {
        return "PlanDoc{"
                + "changeSlug="
                + changeSlug
                + ", data="
                + data
                + ", edges="
                + edges
                + ", tasks="
                + tasks
                + ", touched="
                + touched
                + ", v="
                + v
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlanDoc}. */
    public static final class Builder {
        private String changeSlug;
        private List<DataChange> data;
        private List<PlanEdge> edges;
        private List<PlanTaskDoc> tasks;
        private List<Touched> touched;
        private Integer v;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code change_slug} property.
         *
         * @param changeSlug the value
         * @return this builder
         */
        public Builder changeSlug(String changeSlug) {
            this.changeSlug = changeSlug;
            return this;
        }

        /**
         * The {@code data} property.
         *
         * @param data the value
         * @return this builder
         */
        public Builder data(List<DataChange> data) {
            this.data = Utils.mutableList(data);
            return this;
        }

        /**
         * Adds an item to {@code data}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataItem(DataChange item) {
            if (this.data == null) {
                this.data = new ArrayList<>();
            }
            this.data.add(item);
            return this;
        }

        /**
         * The {@code edges} property.
         *
         * @param edges the value
         * @return this builder
         */
        public Builder edges(List<PlanEdge> edges) {
            this.edges = Utils.mutableList(edges);
            return this;
        }

        /**
         * Adds an item to {@code edges}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEdgesItem(PlanEdge item) {
            if (this.edges == null) {
                this.edges = new ArrayList<>();
            }
            this.edges.add(item);
            return this;
        }

        /**
         * The {@code tasks} property.
         *
         * @param tasks the value
         * @return this builder
         */
        public Builder tasks(List<PlanTaskDoc> tasks) {
            this.tasks = Utils.mutableList(tasks);
            return this;
        }

        /**
         * Adds an item to {@code tasks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTasksItem(PlanTaskDoc item) {
            if (this.tasks == null) {
                this.tasks = new ArrayList<>();
            }
            this.tasks.add(item);
            return this;
        }

        /**
         * The {@code touched} property.
         *
         * @param touched the value
         * @return this builder
         */
        public Builder touched(List<Touched> touched) {
            this.touched = Utils.mutableList(touched);
            return this;
        }

        /**
         * Adds an item to {@code touched}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTouchedItem(Touched item) {
            if (this.touched == null) {
                this.touched = new ArrayList<>();
            }
            this.touched.add(item);
            return this;
        }

        /**
         * The {@code v} property.
         *
         * @param v the value
         * @return this builder
         */
        public Builder v(Integer v) {
            this.v = v;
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
         * The {@code PlanDoc}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlanDoc build() {
            Utils.checkRequired(changeSlug, "change_slug");
            Utils.checkRequired(data, "data");
            Utils.checkRequired(edges, "edges");
            Utils.checkRequired(tasks, "tasks");
            Utils.checkRequired(touched, "touched");
            Utils.checkRequired(v, "v");
            return new PlanDoc(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlanDoc}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlanDoc fromJson(String json) {
        return Utils.parse(json, PlanDoc.class);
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
