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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StateMachine {
    @JsonProperty("entity")
    private String entity;

    @JsonProperty("id")
    private String id;

    @JsonProperty("initial")
    private String initial;

    @JsonProperty("states")
    private List<String> states;

    @JsonProperty("transitions")
    private List<Transition> transitions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StateMachine() {}

    private StateMachine(Builder builder) {
        this.entity = builder.entity;
        this.id = builder.id;
        this.initial = builder.initial;
        this.states = Utils.copyList(builder.states);
        this.transitions = Utils.copyList(builder.transitions);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StateMachine}.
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
        builder.id = id;
        builder.initial = initial;
        builder.states = Utils.mutableList(states);
        builder.transitions = Utils.mutableList(transitions);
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
        StateMachine that = (StateMachine) o;
        return Objects.equals(entity, that.entity)
                && Objects.equals(id, that.id)
                && Objects.equals(initial, that.initial)
                && Objects.equals(states, that.states)
                && Objects.equals(transitions, that.transitions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entity, id, initial, states, transitions, additionalProperties);
    }

    @Override
    public String toString() {
        return "StateMachine{"
                + "entity="
                + entity
                + ", id="
                + id
                + ", initial="
                + initial
                + ", states="
                + states
                + ", transitions="
                + transitions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StateMachine}. */
    public static final class Builder {
        private String entity;
        private String id;
        private String initial;
        private List<String> states;
        private List<Transition> transitions;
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
         * The {@code StateMachine}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StateMachine build() {
            Utils.checkRequired(entity, "entity");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(initial, "initial");
            Utils.checkRequired(states, "states");
            Utils.checkRequired(transitions, "transitions");
            return new StateMachine(this);
        }
    }

    /**
     * Parse {@code json} as {@code StateMachine}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StateMachine fromJson(String json) {
        return Utils.parse(json, StateMachine.class);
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
