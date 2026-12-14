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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A link from a part: it provides an Interface, uses one, or stores data in a Resource.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Edge {
    @JsonProperty("from")
    private String from;

    @JsonProperty("product")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> product = JsonField.missing();

    @JsonProperty("range")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> range = JsonField.missing();

    @JsonProperty("to")
    private String to;

    @JsonProperty("type")
    private EdgeType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Edge() {}

    private Edge(Builder builder) {
        this.from = builder.from;
        this.product = builder.product;
        this.range = builder.range;
        this.to = builder.to;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Edge}.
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
        builder.from = from;
        builder.product = product;
        builder.range = range;
        builder.to = to;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The node path of the part the edge starts from (<code>shop/web</code>).
     *
     * @return the value, never null
     */
    public String from() {
        return Utils.required(from, "from");
    }

    /**
     * <code>uses</code> only: the product that provides the Interface, when it is another one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> product() {
        return product.asOptional();
    }

    /**
     * <code>uses</code> only: the versions of the Interface the part accepts (a semver
     * requirement).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> range() {
        return range.asOptional();
    }

    /**
     * An interface key (<code>batches/v1</code>) or a resource id.
     *
     * @return the value, never null
     */
    public String to() {
        return Utils.required(to, "to");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public EdgeType type() {
        return Utils.required(type, "type");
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
        Edge that = (Edge) o;
        return Objects.equals(from, that.from)
                && Objects.equals(product, that.product)
                && Objects.equals(range, that.range)
                && Objects.equals(to, that.to)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, product, range, to, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "Edge{"
                + "from="
                + from
                + ", product="
                + product
                + ", range="
                + range
                + ", to="
                + to
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Edge}. */
    public static final class Builder {
        private String from;
        private JsonField<String> product = JsonField.missing();
        private JsonField<String> range = JsonField.missing();
        private String to;
        private EdgeType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The node path of the part the edge starts from (<code>shop/web</code>).
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * <code>uses</code> only: the product that provides the Interface, when it is another one.
         *
         * @param product the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder product(String product) {
            this.product = JsonField.ofNullable(product);
            return this;
        }

        /**
         * <code>uses</code> only: the versions of the Interface the part accepts (a semver
         * requirement).
         *
         * @param range the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder range(String range) {
            this.range = JsonField.ofNullable(range);
            return this;
        }

        /**
         * An interface key (<code>batches/v1</code>) or a resource id.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(String to) {
            this.to = to;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(EdgeType type) {
            this.type = type;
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
         * The {@code Edge}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Edge build() {
            Utils.checkRequired(from, "from");
            Utils.checkRequired(to, "to");
            Utils.checkRequired(type, "type");
            return new Edge(this);
        }
    }

    /**
     * Parse {@code json} as {@code Edge}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Edge fromJson(String json) {
        return Utils.parse(json, Edge.class);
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
