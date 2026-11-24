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
public final class Execution {
    @JsonProperty("attacker_perspective")
    private String attackerPerspective;

    @JsonProperty("instructions")
    private List<String> instructions;

    @JsonProperty("observed_result")
    private String observedResult;

    @JsonProperty("payloads")
    private List<String> payloads;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Execution() {}

    private Execution(Builder builder) {
        this.attackerPerspective = builder.attackerPerspective;
        this.instructions = Utils.copyList(builder.instructions);
        this.observedResult = builder.observedResult;
        this.payloads = Utils.copyList(builder.payloads);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Execution}.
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
        builder.attackerPerspective = attackerPerspective;
        builder.instructions = Utils.mutableList(instructions);
        builder.observedResult = observedResult;
        builder.payloads = Utils.mutableList(payloads);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code attacker_perspective} property.
     *
     * @return the value, never null
     */
    public String attackerPerspective() {
        return Utils.required(attackerPerspective, "attacker_perspective");
    }

    /**
     * The {@code instructions} property.
     *
     * @return the value, never null
     */
    public List<String> instructions() {
        return Utils.required(instructions, "instructions");
    }

    /**
     * The {@code observed_result} property.
     *
     * @return the value, never null
     */
    public String observedResult() {
        return Utils.required(observedResult, "observed_result");
    }

    /**
     * The {@code payloads} property.
     *
     * @return the value, never null
     */
    public List<String> payloads() {
        return Utils.required(payloads, "payloads");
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
        Execution that = (Execution) o;
        return Objects.equals(attackerPerspective, that.attackerPerspective)
                && Objects.equals(instructions, that.instructions)
                && Objects.equals(observedResult, that.observedResult)
                && Objects.equals(payloads, that.payloads)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attackerPerspective, instructions, observedResult, payloads, additionalProperties);
    }

    @Override
    public String toString() {
        return "Execution{"
                + "attackerPerspective="
                + attackerPerspective
                + ", instructions="
                + instructions
                + ", observedResult="
                + observedResult
                + ", payloads="
                + payloads
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Execution}. */
    public static final class Builder {
        private String attackerPerspective;
        private List<String> instructions;
        private String observedResult;
        private List<String> payloads;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code attacker_perspective} property.
         *
         * @param attackerPerspective the value
         * @return this builder
         */
        public Builder attackerPerspective(String attackerPerspective) {
            this.attackerPerspective = attackerPerspective;
            return this;
        }

        /**
         * The {@code instructions} property.
         *
         * @param instructions the value
         * @return this builder
         */
        public Builder instructions(List<String> instructions) {
            this.instructions = Utils.mutableList(instructions);
            return this;
        }

        /**
         * Adds an item to {@code instructions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInstructionsItem(String item) {
            if (this.instructions == null) {
                this.instructions = new ArrayList<>();
            }
            this.instructions.add(item);
            return this;
        }

        /**
         * The {@code observed_result} property.
         *
         * @param observedResult the value
         * @return this builder
         */
        public Builder observedResult(String observedResult) {
            this.observedResult = observedResult;
            return this;
        }

        /**
         * The {@code payloads} property.
         *
         * @param payloads the value
         * @return this builder
         */
        public Builder payloads(List<String> payloads) {
            this.payloads = Utils.mutableList(payloads);
            return this;
        }

        /**
         * Adds an item to {@code payloads}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPayloadsItem(String item) {
            if (this.payloads == null) {
                this.payloads = new ArrayList<>();
            }
            this.payloads.add(item);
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
         * The {@code Execution}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Execution build() {
            Utils.checkRequired(attackerPerspective, "attacker_perspective");
            Utils.checkRequired(instructions, "instructions");
            Utils.checkRequired(observedResult, "observed_result");
            Utils.checkRequired(payloads, "payloads");
            return new Execution(this);
        }
    }

    /**
     * Parse {@code json} as {@code Execution}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Execution fromJson(String json) {
        return Utils.parse(json, Execution.class);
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
