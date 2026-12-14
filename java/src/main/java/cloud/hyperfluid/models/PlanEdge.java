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
 * An edge the Change adds, removes or modifies.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlanEdge {
    @JsonProperty("from")
    private String from;

    @JsonProperty("op")
    private DeltaOp op;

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

    private PlanEdge() {}

    private PlanEdge(Builder builder) {
        this.from = builder.from;
        this.op = builder.op;
        this.product = builder.product;
        this.range = builder.range;
        this.to = builder.to;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlanEdge}.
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
        builder.op = op;
        builder.product = product;
        builder.range = range;
        builder.to = to;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code from} property.
     *
     * @return the value, never null
     */
    public String from() {
        return Utils.required(from, "from");
    }

    /**
     * The {@code op} property.
     *
     * @return the value, never null
     */
    public DeltaOp op() {
        return Utils.required(op, "op");
    }

    /**
     * The {@code product} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> product() {
        return product.asOptional();
    }

    /**
     * The {@code range} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> range() {
        return range.asOptional();
    }

    /**
     * The {@code to} property.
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
        PlanEdge that = (PlanEdge) o;
        return Objects.equals(from, that.from)
                && Objects.equals(op, that.op)
                && Objects.equals(product, that.product)
                && Objects.equals(range, that.range)
                && Objects.equals(to, that.to)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, op, product, range, to, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "PlanEdge{"
                + "from="
                + from
                + ", op="
                + op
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

    /** Builds {@link PlanEdge}. */
    public static final class Builder {
        private String from;
        private DeltaOp op;
        private JsonField<String> product = JsonField.missing();
        private JsonField<String> range = JsonField.missing();
        private String to;
        private EdgeType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code from} property.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * The {@code op} property.
         *
         * @param op the value
         * @return this builder
         */
        public Builder op(DeltaOp op) {
            this.op = op;
            return this;
        }

        /**
         * The {@code product} property.
         *
         * @param product the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder product(String product) {
            this.product = JsonField.ofNullable(product);
            return this;
        }

        /**
         * The {@code range} property.
         *
         * @param range the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder range(String range) {
            this.range = JsonField.ofNullable(range);
            return this;
        }

        /**
         * The {@code to} property.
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
         * The {@code PlanEdge}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlanEdge build() {
            Utils.checkRequired(from, "from");
            Utils.checkRequired(op, "op");
            Utils.checkRequired(to, "to");
            Utils.checkRequired(type, "type");
            return new PlanEdge(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlanEdge}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlanEdge fromJson(String json) {
        return Utils.parse(json, PlanEdge.class);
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
