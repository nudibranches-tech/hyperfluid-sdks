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
 * What <code>GET …/yggdrasil/readiness</code> returns: what the environment still needs, empty when
 * an app can go from a need to a running build.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetupReadiness {
    @JsonProperty("items")
    private List<ReadinessItem> items;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ModelCheck> model = JsonField.missing();

    @JsonProperty("ready")
    private Boolean ready;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetupReadiness() {}

    private SetupReadiness(Builder builder) {
        this.items = Utils.copyList(builder.items);
        this.model = builder.model;
        this.ready = builder.ready;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetupReadiness}.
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
        builder.items = Utils.mutableList(items);
        builder.model = model;
        builder.ready = ready;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code items} property.
     *
     * @return the value, never null
     */
    public List<ReadinessItem> items() {
        return Utils.required(items, "items");
    }

    /**
     * The {@code model} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ModelCheck> model() {
        return model.asOptional();
    }

    /**
     * Nothing blocks: Start is offered.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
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
        SetupReadiness that = (SetupReadiness) o;
        return Objects.equals(items, that.items)
                && Objects.equals(model, that.model)
                && Objects.equals(ready, that.ready)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items, model, ready, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetupReadiness{"
                + "items="
                + items
                + ", model="
                + model
                + ", ready="
                + ready
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetupReadiness}. */
    public static final class Builder {
        private List<ReadinessItem> items;
        private JsonField<ModelCheck> model = JsonField.missing();
        private Boolean ready;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code items} property.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<ReadinessItem> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(ReadinessItem item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(ModelCheck model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * Nothing blocks: Start is offered.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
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
         * The {@code SetupReadiness}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetupReadiness build() {
            Utils.checkRequired(items, "items");
            Utils.checkRequired(ready, "ready");
            return new SetupReadiness(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetupReadiness}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetupReadiness fromJson(String json) {
        return Utils.parse(json, SetupReadiness.class);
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
