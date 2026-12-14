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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Where the code enforces a rule: on create, update or a transition of an entity.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftEventHookVariant {
    @JsonProperty("capability")
    private String capability;

    @JsonProperty("entity")
    private String entity;

    @JsonProperty("id")
    private String id;

    @JsonProperty("on")
    private String on;

    @JsonProperty("op")
    private EditOp op;

    @JsonProperty("rule")
    private String rule;

    @JsonProperty("type")
    private String type = "hook";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftEventHookVariant() {}

    private DraftEventHookVariant(Builder builder) {
        this.capability = builder.capability;
        this.entity = builder.entity;
        this.id = builder.id;
        this.on = builder.on;
        this.op = builder.op;
        this.rule = builder.rule;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftEventHookVariant}.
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
        builder.capability = capability;
        builder.entity = entity;
        builder.id = id;
        builder.on = on;
        builder.op = op;
        builder.rule = rule;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code capability} property.
     *
     * @return the value, never null
     */
    public String capability() {
        return Utils.required(capability, "capability");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code on} property.
     *
     * @return the value, never null
     */
    public String on() {
        return Utils.required(on, "on");
    }

    /**
     * The {@code op} property.
     *
     * @return the value, never null
     */
    public EditOp op() {
        return Utils.required(op, "op");
    }

    /**
     * The {@code rule} property.
     *
     * @return the value, never null
     */
    public String rule() {
        return Utils.required(rule, "rule");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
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
        DraftEventHookVariant that = (DraftEventHookVariant) o;
        return Objects.equals(capability, that.capability)
                && Objects.equals(entity, that.entity)
                && Objects.equals(id, that.id)
                && Objects.equals(on, that.on)
                && Objects.equals(op, that.op)
                && Objects.equals(rule, that.rule)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(capability, entity, id, on, op, rule, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftEventHookVariant{"
                + "capability="
                + capability
                + ", entity="
                + entity
                + ", id="
                + id
                + ", on="
                + on
                + ", op="
                + op
                + ", rule="
                + rule
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftEventHookVariant}. */
    public static final class Builder {
        private String capability;
        private String entity;
        private String id;
        private String on;
        private EditOp op;
        private String rule;
        private String type = "hook";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code capability} property.
         *
         * @param capability the value
         * @return this builder
         */
        public Builder capability(String capability) {
            this.capability = capability;
            return this;
        }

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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code on} property.
         *
         * @param on the value
         * @return this builder
         */
        public Builder on(String on) {
            this.on = on;
            return this;
        }

        /**
         * The {@code op} property.
         *
         * @param op the value
         * @return this builder
         */
        public Builder op(EditOp op) {
            this.op = op;
            return this;
        }

        /**
         * The {@code rule} property.
         *
         * @param rule the value
         * @return this builder
         */
        public Builder rule(String rule) {
            this.rule = rule;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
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
         * The {@code DraftEventHookVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftEventHookVariant build() {
            Utils.checkRequired(capability, "capability");
            Utils.checkRequired(entity, "entity");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(on, "on");
            Utils.checkRequired(op, "op");
            Utils.checkRequired(rule, "rule");
            Utils.checkRequired(type, "type");
            return new DraftEventHookVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftEventHookVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftEventHookVariant fromJson(String json) {
        return Utils.parse(json, DraftEventHookVariant.class);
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
