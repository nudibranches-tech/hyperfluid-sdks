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
 * The states the records of an entity go through.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftEventStateMachineVariant {
    @JsonProperty("capability")
    private String capability;

    @JsonProperty("entity")
    private String entity;

    @JsonProperty("id")
    private String id;

    @JsonProperty("initial")
    private String initial;

    @JsonProperty("op")
    private EditOp op;

    @JsonProperty("states")
    private List<String> states;

    @JsonProperty("transitions")
    private List<Transition> transitions;

    @JsonProperty("type")
    private String type = "state_machine";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftEventStateMachineVariant() {}

    private DraftEventStateMachineVariant(Builder builder) {
        this.capability = builder.capability;
        this.entity = builder.entity;
        this.id = builder.id;
        this.initial = builder.initial;
        this.op = builder.op;
        this.states = Utils.copyList(builder.states);
        this.transitions = Utils.copyList(builder.transitions);
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftEventStateMachineVariant}.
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
        builder.initial = initial;
        builder.op = op;
        builder.states = Utils.mutableList(states);
        builder.transitions = Utils.mutableList(transitions);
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
     * The {@code initial} property.
     *
     * @return the value, never null
     */
    public String initial() {
        return Utils.required(initial, "initial");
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
     * The {@code states} property.
     *
     * @return the value, never null
     */
    public List<String> states() {
        return Utils.required(states, "states");
    }

    /**
     * The {@code transitions} property.
     *
     * @return the value, never null
     */
    public List<Transition> transitions() {
        return Utils.required(transitions, "transitions");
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
        DraftEventStateMachineVariant that = (DraftEventStateMachineVariant) o;
        return Objects.equals(capability, that.capability)
                && Objects.equals(entity, that.entity)
                && Objects.equals(id, that.id)
                && Objects.equals(initial, that.initial)
                && Objects.equals(op, that.op)
                && Objects.equals(states, that.states)
                && Objects.equals(transitions, that.transitions)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                capability,
                entity,
                id,
                initial,
                op,
                states,
                transitions,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftEventStateMachineVariant{"
                + "capability="
                + capability
                + ", entity="
                + entity
                + ", id="
                + id
                + ", initial="
                + initial
                + ", op="
                + op
                + ", states="
                + states
                + ", transitions="
                + transitions
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftEventStateMachineVariant}. */
    public static final class Builder {
        private String capability;
        private String entity;
        private String id;
        private String initial;
        private EditOp op;
        private List<String> states;
        private List<Transition> transitions;
        private String type = "state_machine";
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
         * The {@code initial} property.
         *
         * @param initial the value
         * @return this builder
         */
        public Builder initial(String initial) {
            this.initial = initial;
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
         * The {@code states} property.
         *
         * @param states the value
         * @return this builder
         */
        public Builder states(List<String> states) {
            this.states = Utils.mutableList(states);
            return this;
        }

        /**
         * Adds an item to {@code states}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStatesItem(String item) {
            if (this.states == null) {
                this.states = new ArrayList<>();
            }
            this.states.add(item);
            return this;
        }

        /**
         * The {@code transitions} property.
         *
         * @param transitions the value
         * @return this builder
         */
        public Builder transitions(List<Transition> transitions) {
            this.transitions = Utils.mutableList(transitions);
            return this;
        }

        /**
         * Adds an item to {@code transitions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTransitionsItem(Transition item) {
            if (this.transitions == null) {
                this.transitions = new ArrayList<>();
            }
            this.transitions.add(item);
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
         * The {@code DraftEventStateMachineVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftEventStateMachineVariant build() {
            Utils.checkRequired(capability, "capability");
            Utils.checkRequired(entity, "entity");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(initial, "initial");
            Utils.checkRequired(op, "op");
            Utils.checkRequired(states, "states");
            Utils.checkRequired(transitions, "transitions");
            Utils.checkRequired(type, "type");
            return new DraftEventStateMachineVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftEventStateMachineVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftEventStateMachineVariant fromJson(String json) {
        return Utils.parse(json, DraftEventStateMachineVariant.class);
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
