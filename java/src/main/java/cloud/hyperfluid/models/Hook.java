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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Hook {
    @JsonProperty("entity")
    private String entity;

    @JsonProperty("id")
    private String id;

    @JsonProperty("on")
    private String on;

    @JsonProperty("rule")
    private String rule;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Hook() {}

    private Hook(Builder builder) {
        this.entity = builder.entity;
        this.id = builder.id;
        this.on = builder.on;
        this.rule = builder.rule;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Hook}.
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
        builder.on = on;
        builder.rule = rule;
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
     * <code>create</code>, <code>update</code> or <code>transition:&lt;id&gt;</code>.
     *
     * @return the value, never null
     */
    public String on() {
        return Utils.required(on, "on");
    }

    /**
     * The rule it enforces.
     *
     * @return the value, never null
     */
    public String rule() {
        return Utils.required(rule, "rule");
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
        Hook that = (Hook) o;
        return Objects.equals(entity, that.entity)
                && Objects.equals(id, that.id)
                && Objects.equals(on, that.on)
                && Objects.equals(rule, that.rule)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entity, id, on, rule, additionalProperties);
    }

    @Override
    public String toString() {
        return "Hook{"
                + "entity="
                + entity
                + ", id="
                + id
                + ", on="
                + on
                + ", rule="
                + rule
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Hook}. */
    public static final class Builder {
        private String entity;
        private String id;
        private String on;
        private String rule;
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
         * <code>create</code>, <code>update</code> or <code>transition:&lt;id&gt;</code>.
         *
         * @param on the value
         * @return this builder
         */
        public Builder on(String on) {
            this.on = on;
            return this;
        }

        /**
         * The rule it enforces.
         *
         * @param rule the value
         * @return this builder
         */
        public Builder rule(String rule) {
            this.rule = rule;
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
         * The {@code Hook}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Hook build() {
            Utils.checkRequired(entity, "entity");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(on, "on");
            Utils.checkRequired(rule, "rule");
            return new Hook(this);
        }
    }

    /**
     * Parse {@code json} as {@code Hook}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Hook fromJson(String json) {
        return Utils.parse(json, Hook.class);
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
