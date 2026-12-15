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
 * One thing an invariant found.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvariantFinding {
    @JsonProperty("message")
    private String message;

    @JsonProperty("node")
    private String node;

    @JsonProperty("refs")
    private List<String> refs;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvariantFinding() {}

    private InvariantFinding(Builder builder) {
        this.message = builder.message;
        this.node = builder.node;
        this.refs = Utils.copyList(builder.refs);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvariantFinding}.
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
        builder.message = message;
        builder.node = node;
        builder.refs = Utils.mutableList(refs);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code message} property.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
    }

    /**
     * The node path it concerns.
     *
     * @return the value, never null
     */
    public String node() {
        return Utils.required(node, "node");
    }

    /**
     * Item keys it is about.
     *
     * @return the value, never null
     */
    public List<String> refs() {
        return Utils.required(refs, "refs");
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
        InvariantFinding that = (InvariantFinding) o;
        return Objects.equals(message, that.message)
                && Objects.equals(node, that.node)
                && Objects.equals(refs, that.refs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(message, node, refs, additionalProperties);
    }

    @Override
    public String toString() {
        return "InvariantFinding{"
                + "message="
                + message
                + ", node="
                + node
                + ", refs="
                + refs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvariantFinding}. */
    public static final class Builder {
        private String message;
        private String node;
        private List<String> refs;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code message} property.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * The node path it concerns.
         *
         * @param node the value
         * @return this builder
         */
        public Builder node(String node) {
            this.node = node;
            return this;
        }

        /**
         * Item keys it is about.
         *
         * @param refs the value
         * @return this builder
         */
        public Builder refs(List<String> refs) {
            this.refs = Utils.mutableList(refs);
            return this;
        }

        /**
         * Adds an item to {@code refs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRefsItem(String item) {
            if (this.refs == null) {
                this.refs = new ArrayList<>();
            }
            this.refs.add(item);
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
         * The {@code InvariantFinding}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvariantFinding build() {
            Utils.checkRequired(message, "message");
            Utils.checkRequired(node, "node");
            Utils.checkRequired(refs, "refs");
            return new InvariantFinding(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvariantFinding}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InvariantFinding fromJson(String json) {
        return Utils.parse(json, InvariantFinding.class);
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
