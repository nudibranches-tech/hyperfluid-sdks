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
 * A change to the data a node stores.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DataChange {
    @JsonProperty("entity")
    private String entity;

    @JsonProperty("field")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> field = JsonField.missing();

    @JsonProperty("node")
    private String node;

    @JsonProperty("op")
    private DataOp op;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataChange() {}

    private DataChange(Builder builder) {
        this.entity = builder.entity;
        this.field = builder.field;
        this.node = builder.node;
        this.op = builder.op;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataChange}.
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
        builder.entity = entity;
        builder.field = field;
        builder.node = node;
        builder.op = op;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code entity} property.
     *
     * @return the value, never null
     */
    public String entity() {
        return Utils.required(entity, "entity");
    }

    /**
     * The {@code field} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> field() {
        return field.asOptional();
    }

    /**
     * The {@code node} property.
     *
     * @return the value, never null
     */
    public String node() {
        return Utils.required(node, "node");
    }

    /**
     * The {@code op} property.
     *
     * @return the value, never null
     */
    public DataOp op() {
        return Utils.required(op, "op");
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
        DataChange that = (DataChange) o;
        return Objects.equals(entity, that.entity)
                && Objects.equals(field, that.field)
                && Objects.equals(node, that.node)
                && Objects.equals(op, that.op)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entity, field, node, op, additionalProperties);
    }

    @Override
    public String toString() {
        return "DataChange{"
                + "entity="
                + entity
                + ", field="
                + field
                + ", node="
                + node
                + ", op="
                + op
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataChange}. */
    public static final class Builder {
        private String entity;
        private JsonField<String> field = JsonField.missing();
        private String node;
        private DataOp op;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code entity} property.
         *
         * @param entity the value
         * @return this builder
         */
        public Builder entity(String entity) {
            this.entity = entity;
            return this;
        }

        /**
         * The {@code field} property.
         *
         * @param field the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder field(String field) {
            this.field = JsonField.ofNullable(field);
            return this;
        }

        /**
         * The {@code node} property.
         *
         * @param node the value
         * @return this builder
         */
        public Builder node(String node) {
            this.node = node;
            return this;
        }

        /**
         * The {@code op} property.
         *
         * @param op the value
         * @return this builder
         */
        public Builder op(DataOp op) {
            this.op = op;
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
         * The {@code DataChange}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataChange build() {
            Utils.checkRequired(entity, "entity");
            Utils.checkRequired(node, "node");
            Utils.checkRequired(op, "op");
            return new DataChange(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataChange}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataChange fromJson(String json) {
        return Utils.parse(json, DataChange.class);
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
