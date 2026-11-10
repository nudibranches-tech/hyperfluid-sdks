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
 * Decision-specific serving options. Every field is an explicit override: absent means "the
 * platform resolves it at reconcile".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DecisionServingConfig {
    @JsonProperty("runner")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DecisionRunner> runner = JsonField.missing();

    @JsonProperty("surfaces")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<DecisionSurface>> surfaces = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DecisionServingConfig() {}

    private DecisionServingConfig(Builder builder) {
        this.runner = builder.runner;
        this.surfaces = builder.surfaces.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DecisionServingConfig}.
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
        builder.runner = runner;
        builder.surfaces = surfaces.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code runner} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DecisionRunner> runner() {
        return runner.asOptional();
    }

    /**
     * Pins the surfaces this serving exposes (e.g. <code>[chat-logprobs]</code> for a guard model);
     * absent means derived from the runtime and runner.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<DecisionSurface>> surfaces() {
        return surfaces.asOptional();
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
        DecisionServingConfig that = (DecisionServingConfig) o;
        return Objects.equals(runner, that.runner)
                && Objects.equals(surfaces, that.surfaces)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(runner, surfaces, additionalProperties);
    }

    @Override
    public String toString() {
        return "DecisionServingConfig{"
                + "runner="
                + runner
                + ", surfaces="
                + surfaces
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DecisionServingConfig}. */
    public static final class Builder {
        private JsonField<DecisionRunner> runner = JsonField.missing();
        private JsonField<List<DecisionSurface>> surfaces = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code runner} property.
         *
         * @param runner the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runner(DecisionRunner runner) {
            this.runner = JsonField.ofNullable(runner);
            return this;
        }

        /**
         * Pins the surfaces this serving exposes (e.g. <code>[chat-logprobs]</code> for a guard
         * model); absent means derived from the runtime and runner.
         *
         * @param surfaces the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder surfaces(List<DecisionSurface> surfaces) {
            this.surfaces = JsonField.ofNullable(Utils.mutableList(surfaces));
            return this;
        }

        /**
         * Adds an item to {@code surfaces}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSurfacesItem(DecisionSurface item) {
            List<DecisionSurface> items = this.surfaces.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.surfaces = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code DecisionServingConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DecisionServingConfig build() {
            return new DecisionServingConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code DecisionServingConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DecisionServingConfig fromJson(String json) {
        return Utils.parse(json, DecisionServingConfig.class);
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
