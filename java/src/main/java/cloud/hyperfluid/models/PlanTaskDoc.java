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
import java.util.Optional;

/**
 * One step of the Plan. Executors and statuses are not here: they change without editing the Plan.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlanTaskDoc {
    @JsonProperty("depends_on")
    private List<String> dependsOn;

    @JsonProperty("items")
    private List<String> items;

    @JsonProperty("key")
    private String key;

    @JsonProperty("kind")
    private TaskKind kind;

    @JsonProperty("node")
    private String node;

    @JsonProperty("paths")
    private List<String> paths;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlanTaskDoc() {}

    private PlanTaskDoc(Builder builder) {
        this.dependsOn = Utils.copyList(builder.dependsOn);
        this.items = Utils.copyList(builder.items);
        this.key = builder.key;
        this.kind = builder.kind;
        this.node = builder.node;
        this.paths = Utils.copyList(builder.paths);
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlanTaskDoc}.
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
        builder.dependsOn = Utils.mutableList(dependsOn);
        builder.items = Utils.mutableList(items);
        builder.key = key;
        builder.kind = kind;
        builder.node = node;
        builder.paths = Utils.mutableList(paths);
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Task keys that must finish first: providers before consumers.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> dependsOn() {
        return Optional.ofNullable(dependsOn);
    }

    /**
     * Item keys the Task is about.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> items() {
        return Optional.ofNullable(items);
    }

    /**
     * <code>t1</code>, <code>t2</code>…, stable for the life of the Plan.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public TaskKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The node path (<code>shop/api</code>) the Task works on.
     *
     * @return the value, never null
     */
    public String node() {
        return Utils.required(node, "node");
    }

    /**
     * Where the code lives, as globs from the repository root.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> paths() {
        return Optional.ofNullable(paths);
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        PlanTaskDoc that = (PlanTaskDoc) o;
        return Objects.equals(dependsOn, that.dependsOn)
                && Objects.equals(items, that.items)
                && Objects.equals(key, that.key)
                && Objects.equals(kind, that.kind)
                && Objects.equals(node, that.node)
                && Objects.equals(paths, that.paths)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dependsOn, items, key, kind, node, paths, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "PlanTaskDoc{"
                + "dependsOn="
                + dependsOn
                + ", items="
                + items
                + ", key="
                + key
                + ", kind="
                + kind
                + ", node="
                + node
                + ", paths="
                + paths
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlanTaskDoc}. */
    public static final class Builder {
        private List<String> dependsOn;
        private List<String> items;
        private String key;
        private TaskKind kind;
        private String node;
        private List<String> paths;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Task keys that must finish first: providers before consumers.
         *
         * @param dependsOn the value
         * @return this builder
         */
        public Builder dependsOn(List<String> dependsOn) {
            this.dependsOn = Utils.mutableList(dependsOn);
            return this;
        }

        /**
         * Adds an item to {@code depends_on}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDependsOnItem(String item) {
            if (this.dependsOn == null) {
                this.dependsOn = new ArrayList<>();
            }
            this.dependsOn.add(item);
            return this;
        }

        /**
         * Item keys the Task is about.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<String> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(String item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * <code>t1</code>, <code>t2</code>…, stable for the life of the Plan.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(TaskKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The node path (<code>shop/api</code>) the Task works on.
         *
         * @param node the value
         * @return this builder
         */
        public Builder node(String node) {
            this.node = node;
            return this;
        }

        /**
         * Where the code lives, as globs from the repository root.
         *
         * @param paths the value
         * @return this builder
         */
        public Builder paths(List<String> paths) {
            this.paths = Utils.mutableList(paths);
            return this;
        }

        /**
         * Adds an item to {@code paths}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPathsItem(String item) {
            if (this.paths == null) {
                this.paths = new ArrayList<>();
            }
            this.paths.add(item);
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code PlanTaskDoc}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlanTaskDoc build() {
            Utils.checkRequired(key, "key");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(node, "node");
            Utils.checkRequired(title, "title");
            return new PlanTaskDoc(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlanTaskDoc}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlanTaskDoc fromJson(String json) {
        return Utils.parse(json, PlanTaskDoc.class);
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
