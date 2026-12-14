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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TechnicalSpec {
    @JsonProperty("decisions")
    private List<Decision> decisions;

    @JsonProperty("entities")
    private List<Entity> entities;

    @JsonProperty("hooks")
    private List<Hook> hooks;

    @JsonProperty("interfaces")
    private List<Interface> interfaces;

    @JsonProperty("state_machines")
    private List<StateMachine> stateMachines;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TechnicalSpec() {}

    private TechnicalSpec(Builder builder) {
        this.decisions = Utils.copyList(builder.decisions);
        this.entities = Utils.copyList(builder.entities);
        this.hooks = Utils.copyList(builder.hooks);
        this.interfaces = Utils.copyList(builder.interfaces);
        this.stateMachines = Utils.copyList(builder.stateMachines);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TechnicalSpec}.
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
        builder.decisions = Utils.mutableList(decisions);
        builder.entities = Utils.mutableList(entities);
        builder.hooks = Utils.mutableList(hooks);
        builder.interfaces = Utils.mutableList(interfaces);
        builder.stateMachines = Utils.mutableList(stateMachines);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code decisions} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Decision>> decisions() {
        return Optional.ofNullable(decisions);
    }

    /**
     * The {@code entities} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Entity>> entities() {
        return Optional.ofNullable(entities);
    }

    /**
     * The {@code hooks} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Hook>> hooks() {
        return Optional.ofNullable(hooks);
    }

    /**
     * The {@code interfaces} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Interface>> interfaces() {
        return Optional.ofNullable(interfaces);
    }

    /**
     * The {@code state_machines} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<StateMachine>> stateMachines() {
        return Optional.ofNullable(stateMachines);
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
        TechnicalSpec that = (TechnicalSpec) o;
        return Objects.equals(decisions, that.decisions)
                && Objects.equals(entities, that.entities)
                && Objects.equals(hooks, that.hooks)
                && Objects.equals(interfaces, that.interfaces)
                && Objects.equals(stateMachines, that.stateMachines)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                decisions, entities, hooks, interfaces, stateMachines, additionalProperties);
    }

    @Override
    public String toString() {
        return "TechnicalSpec{"
                + "decisions="
                + decisions
                + ", entities="
                + entities
                + ", hooks="
                + hooks
                + ", interfaces="
                + interfaces
                + ", stateMachines="
                + stateMachines
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TechnicalSpec}. */
    public static final class Builder {
        private List<Decision> decisions;
        private List<Entity> entities;
        private List<Hook> hooks;
        private List<Interface> interfaces;
        private List<StateMachine> stateMachines;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code decisions} property.
         *
         * @param decisions the value
         * @return this builder
         */
        public Builder decisions(List<Decision> decisions) {
            this.decisions = Utils.mutableList(decisions);
            return this;
        }

        /**
         * Adds an item to {@code decisions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDecisionsItem(Decision item) {
            if (this.decisions == null) {
                this.decisions = new ArrayList<>();
            }
            this.decisions.add(item);
            return this;
        }

        /**
         * The {@code entities} property.
         *
         * @param entities the value
         * @return this builder
         */
        public Builder entities(List<Entity> entities) {
            this.entities = Utils.mutableList(entities);
            return this;
        }

        /**
         * Adds an item to {@code entities}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitiesItem(Entity item) {
            if (this.entities == null) {
                this.entities = new ArrayList<>();
            }
            this.entities.add(item);
            return this;
        }

        /**
         * The {@code hooks} property.
         *
         * @param hooks the value
         * @return this builder
         */
        public Builder hooks(List<Hook> hooks) {
            this.hooks = Utils.mutableList(hooks);
            return this;
        }

        /**
         * Adds an item to {@code hooks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHooksItem(Hook item) {
            if (this.hooks == null) {
                this.hooks = new ArrayList<>();
            }
            this.hooks.add(item);
            return this;
        }

        /**
         * The {@code interfaces} property.
         *
         * @param interfaces the value
         * @return this builder
         */
        public Builder interfaces(List<Interface> interfaces) {
            this.interfaces = Utils.mutableList(interfaces);
            return this;
        }

        /**
         * Adds an item to {@code interfaces}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInterfacesItem(Interface item) {
            if (this.interfaces == null) {
                this.interfaces = new ArrayList<>();
            }
            this.interfaces.add(item);
            return this;
        }

        /**
         * The {@code state_machines} property.
         *
         * @param stateMachines the value
         * @return this builder
         */
        public Builder stateMachines(List<StateMachine> stateMachines) {
            this.stateMachines = Utils.mutableList(stateMachines);
            return this;
        }

        /**
         * Adds an item to {@code state_machines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStateMachinesItem(StateMachine item) {
            if (this.stateMachines == null) {
                this.stateMachines = new ArrayList<>();
            }
            this.stateMachines.add(item);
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
         * The {@code TechnicalSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TechnicalSpec build() {
            return new TechnicalSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code TechnicalSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TechnicalSpec fromJson(String json) {
        return Utils.parse(json, TechnicalSpec.class);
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
