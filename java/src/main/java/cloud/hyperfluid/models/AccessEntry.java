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
public final class AccessEntry {
    @JsonProperty("actions")
    private List<String> actions;

    @JsonProperty("entity")
    private String entity;

    @JsonProperty("id")
    private String id;

    @JsonProperty("role")
    private String role;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessEntry() {}

    private AccessEntry(Builder builder) {
        this.actions = Utils.copyList(builder.actions);
        this.entity = builder.entity;
        this.id = builder.id;
        this.role = builder.role;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessEntry}.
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
        builder.actions = Utils.mutableList(actions);
        builder.entity = entity;
        builder.id = id;
        builder.role = role;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>read</code>, <code>create</code>, <code>update</code> or a transition of the entity.
     *
     * @return the value, never null
     */
    public List<String> actions() {
        return Utils.required(actions, "actions");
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
     * The {@code role} property.
     *
     * @return the value, never null
     */
    public String role() {
        return Utils.required(role, "role");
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
        AccessEntry that = (AccessEntry) o;
        return Objects.equals(actions, that.actions)
                && Objects.equals(entity, that.entity)
                && Objects.equals(id, that.id)
                && Objects.equals(role, that.role)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actions, entity, id, role, additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessEntry{"
                + "actions="
                + actions
                + ", entity="
                + entity
                + ", id="
                + id
                + ", role="
                + role
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessEntry}. */
    public static final class Builder {
        private List<String> actions;
        private String entity;
        private String id;
        private String role;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>read</code>, <code>create</code>, <code>update</code> or a transition of the
         * entity.
         *
         * @param actions the value
         * @return this builder
         */
        public Builder actions(List<String> actions) {
            this.actions = Utils.mutableList(actions);
            return this;
        }

        /**
         * Adds an item to {@code actions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addActionsItem(String item) {
            if (this.actions == null) {
                this.actions = new ArrayList<>();
            }
            this.actions.add(item);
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
         * The {@code role} property.
         *
         * @param role the value
         * @return this builder
         */
        public Builder role(String role) {
            this.role = role;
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
         * The {@code AccessEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessEntry build() {
            Utils.checkRequired(actions, "actions");
            Utils.checkRequired(entity, "entity");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(role, "role");
            return new AccessEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessEntry fromJson(String json) {
        return Utils.parse(json, AccessEntry.class);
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
