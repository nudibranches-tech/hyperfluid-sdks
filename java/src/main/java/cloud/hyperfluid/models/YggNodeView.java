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
 * A node with who owns it and where it sits.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class YggNodeView {
    @JsonProperty("children")
    private List<Node> children;

    @JsonProperty("needs_owner")
    private Boolean needsOwner;

    @JsonProperty("needs_steward")
    private Boolean needsSteward;

    @JsonProperty("node")
    private Node node;

    @JsonProperty("owner")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Team> owner = JsonField.missing();

    @JsonProperty("path")
    private List<Node> path;

    @JsonProperty("steward")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Team> steward = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private YggNodeView() {}

    private YggNodeView(Builder builder) {
        this.children = Utils.copyList(builder.children);
        this.needsOwner = builder.needsOwner;
        this.needsSteward = builder.needsSteward;
        this.node = builder.node;
        this.owner = builder.owner;
        this.path = Utils.copyList(builder.path);
        this.steward = builder.steward;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code YggNodeView}.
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
        builder.children = Utils.mutableList(children);
        builder.needsOwner = needsOwner;
        builder.needsSteward = needsSteward;
        builder.node = node;
        builder.owner = owner;
        builder.path = Utils.mutableList(path);
        builder.steward = steward;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code children} property.
     *
     * @return the value, never null
     */
    public List<Node> children() {
        return Utils.required(children, "children");
    }

    /**
     * The owner group is gone: approve, merge, release and pin refuse.
     *
     * @return the value, never null
     */
    public Boolean needsOwner() {
        return Utils.required(needsOwner, "needs_owner");
    }

    /**
     * A steward was required and its group is gone.
     *
     * @return the value, never null
     */
    public Boolean needsSteward() {
        return Utils.required(needsSteward, "needs_steward");
    }

    /**
     * The {@code node} property.
     *
     * @return the value, never null
     */
    public Node node() {
        return Utils.required(node, "node");
    }

    /**
     * The {@code owner} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Team> owner() {
        return owner.asOptional();
    }

    /**
     * The ancestors, the root first.
     *
     * @return the value, never null
     */
    public List<Node> path() {
        return Utils.required(path, "path");
    }

    /**
     * The {@code steward} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Team> steward() {
        return steward.asOptional();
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
        YggNodeView that = (YggNodeView) o;
        return Objects.equals(children, that.children)
                && Objects.equals(needsOwner, that.needsOwner)
                && Objects.equals(needsSteward, that.needsSteward)
                && Objects.equals(node, that.node)
                && Objects.equals(owner, that.owner)
                && Objects.equals(path, that.path)
                && Objects.equals(steward, that.steward)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                children,
                needsOwner,
                needsSteward,
                node,
                owner,
                path,
                steward,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "YggNodeView{"
                + "children="
                + children
                + ", needsOwner="
                + needsOwner
                + ", needsSteward="
                + needsSteward
                + ", node="
                + node
                + ", owner="
                + owner
                + ", path="
                + path
                + ", steward="
                + steward
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link YggNodeView}. */
    public static final class Builder {
        private List<Node> children;
        private Boolean needsOwner;
        private Boolean needsSteward;
        private Node node;
        private JsonField<Team> owner = JsonField.missing();
        private List<Node> path;
        private JsonField<Team> steward = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code children} property.
         *
         * @param children the value
         * @return this builder
         */
        public Builder children(List<Node> children) {
            this.children = Utils.mutableList(children);
            return this;
        }

        /**
         * Adds an item to {@code children}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChildrenItem(Node item) {
            if (this.children == null) {
                this.children = new ArrayList<>();
            }
            this.children.add(item);
            return this;
        }

        /**
         * The owner group is gone: approve, merge, release and pin refuse.
         *
         * @param needsOwner the value
         * @return this builder
         */
        public Builder needsOwner(Boolean needsOwner) {
            this.needsOwner = needsOwner;
            return this;
        }

        /**
         * A steward was required and its group is gone.
         *
         * @param needsSteward the value
         * @return this builder
         */
        public Builder needsSteward(Boolean needsSteward) {
            this.needsSteward = needsSteward;
            return this;
        }

        /**
         * The {@code node} property.
         *
         * @param node the value
         * @return this builder
         */
        public Builder node(Node node) {
            this.node = node;
            return this;
        }

        /**
         * The {@code owner} property.
         *
         * @param owner the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder owner(Team owner) {
            this.owner = JsonField.ofNullable(owner);
            return this;
        }

        /**
         * The ancestors, the root first.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(List<Node> path) {
            this.path = Utils.mutableList(path);
            return this;
        }

        /**
         * Adds an item to {@code path}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPathItem(Node item) {
            if (this.path == null) {
                this.path = new ArrayList<>();
            }
            this.path.add(item);
            return this;
        }

        /**
         * The {@code steward} property.
         *
         * @param steward the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder steward(Team steward) {
            this.steward = JsonField.ofNullable(steward);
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
         * The {@code YggNodeView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public YggNodeView build() {
            Utils.checkRequired(children, "children");
            Utils.checkRequired(needsOwner, "needs_owner");
            Utils.checkRequired(needsSteward, "needs_steward");
            Utils.checkRequired(node, "node");
            Utils.checkRequired(path, "path");
            return new YggNodeView(this);
        }
    }

    /**
     * Parse {@code json} as {@code YggNodeView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static YggNodeView fromJson(String json) {
        return Utils.parse(json, YggNodeView.class);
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
