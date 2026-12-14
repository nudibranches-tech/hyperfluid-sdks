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
 * A page of the product with its states (<code>s&lt;n&gt;</code>, shown S-n). The fields after
 * <code>actions</code> came with ADR-0060 D14: each is skipped when empty, so a v1 Screen keeps its
 * hash and its approvals.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Screen {
    @JsonProperty("actions")
    private List<String> actions;

    @JsonProperty("entity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> entity = JsonField.missing();

    @JsonProperty("fields")
    private List<String> fields;

    @JsonProperty("id")
    private String id;

    @JsonProperty("look")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> look = JsonField.missing();

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("purpose")
    private String purpose;

    @JsonProperty("roles")
    private List<String> roles;

    @JsonProperty("serves")
    private List<String> serves;

    @JsonProperty("states")
    private List<ScreenState> states;

    @JsonProperty("title")
    private String title;

    @JsonProperty("widths")
    private List<Integer> widths;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Screen() {}

    private Screen(Builder builder) {
        this.actions = Utils.copyList(builder.actions);
        this.entity = builder.entity;
        this.fields = Utils.copyList(builder.fields);
        this.id = builder.id;
        this.look = builder.look;
        this.path = builder.path;
        this.purpose = builder.purpose;
        this.roles = Utils.copyList(builder.roles);
        this.serves = Utils.copyList(builder.serves);
        this.states = Utils.copyList(builder.states);
        this.title = builder.title;
        this.widths = Utils.copyList(builder.widths);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Screen}.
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
        builder.fields = Utils.mutableList(fields);
        builder.id = id;
        builder.look = look;
        builder.path = path;
        builder.purpose = purpose;
        builder.roles = Utils.mutableList(roles);
        builder.serves = Utils.mutableList(serves);
        builder.states = Utils.mutableList(states);
        builder.title = title;
        builder.widths = Utils.mutableList(widths);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>create</code>, <code>update</code> or a transition of the entity.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> actions() {
        return Optional.ofNullable(actions);
    }

    /**
     * The entity it shows, when it shows one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> entity() {
        return entity.asOptional();
    }

    /**
     * Field ids of the entity.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> fields() {
        return Optional.ofNullable(fields);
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
     * What is where, the emphasis, the density: at most 500 characters.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> look() {
        return look.asOptional();
    }

    /**
     * Where it is in the app (<code>/batches/{id}</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * The {@code purpose} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> purpose() {
        return Optional.ofNullable(purpose);
    }

    /**
     * The Role ids it is for.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> roles() {
        return Optional.ofNullable(roles);
    }

    /**
     * The Need, Example, Access and Rule ids it serves.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> serves() {
        return Optional.ofNullable(serves);
    }

    /**
     * The {@code states} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<ScreenState>> states() {
        return Optional.ofNullable(states);
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * The widths it is rendered at; none written reads from its Roles' devices.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Integer>> widths() {
        return Optional.ofNullable(widths);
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
        Screen that = (Screen) o;
        return Objects.equals(actions, that.actions)
                && Objects.equals(entity, that.entity)
                && Objects.equals(fields, that.fields)
                && Objects.equals(id, that.id)
                && Objects.equals(look, that.look)
                && Objects.equals(path, that.path)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(roles, that.roles)
                && Objects.equals(serves, that.serves)
                && Objects.equals(states, that.states)
                && Objects.equals(title, that.title)
                && Objects.equals(widths, that.widths)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actions,
                entity,
                fields,
                id,
                look,
                path,
                purpose,
                roles,
                serves,
                states,
                title,
                widths,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Screen{"
                + "actions="
                + actions
                + ", entity="
                + entity
                + ", fields="
                + fields
                + ", id="
                + id
                + ", look="
                + look
                + ", path="
                + path
                + ", purpose="
                + purpose
                + ", roles="
                + roles
                + ", serves="
                + serves
                + ", states="
                + states
                + ", title="
                + title
                + ", widths="
                + widths
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Screen}. */
    public static final class Builder {
        private List<String> actions;
        private JsonField<String> entity = JsonField.missing();
        private List<String> fields;
        private String id;
        private JsonField<String> look = JsonField.missing();
        private JsonField<String> path = JsonField.missing();
        private String purpose;
        private List<String> roles;
        private List<String> serves;
        private List<ScreenState> states;
        private String title;
        private List<Integer> widths;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>create</code>, <code>update</code> or a transition of the entity.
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
         * The entity it shows, when it shows one.
         *
         * @param entity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entity(String entity) {
            this.entity = JsonField.ofNullable(entity);
            return this;
        }

        /**
         * Field ids of the entity.
         *
         * @param fields the value
         * @return this builder
         */
        public Builder fields(List<String> fields) {
            this.fields = Utils.mutableList(fields);
            return this;
        }

        /**
         * Adds an item to {@code fields}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFieldsItem(String item) {
            if (this.fields == null) {
                this.fields = new ArrayList<>();
            }
            this.fields.add(item);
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
         * What is where, the emphasis, the density: at most 500 characters.
         *
         * @param look the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder look(String look) {
            this.look = JsonField.ofNullable(look);
            return this;
        }

        /**
         * Where it is in the app (<code>/batches/{id}</code>).
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
            return this;
        }

        /**
         * The {@code purpose} property.
         *
         * @param purpose the value
         * @return this builder
         */
        public Builder purpose(String purpose) {
            this.purpose = purpose;
            return this;
        }

        /**
         * The Role ids it is for.
         *
         * @param roles the value
         * @return this builder
         */
        public Builder roles(List<String> roles) {
            this.roles = Utils.mutableList(roles);
            return this;
        }

        /**
         * Adds an item to {@code roles}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRolesItem(String item) {
            if (this.roles == null) {
                this.roles = new ArrayList<>();
            }
            this.roles.add(item);
            return this;
        }

        /**
         * The Need, Example, Access and Rule ids it serves.
         *
         * @param serves the value
         * @return this builder
         */
        public Builder serves(List<String> serves) {
            this.serves = Utils.mutableList(serves);
            return this;
        }

        /**
         * Adds an item to {@code serves}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addServesItem(String item) {
            if (this.serves == null) {
                this.serves = new ArrayList<>();
            }
            this.serves.add(item);
            return this;
        }

        /**
         * The {@code states} property.
         *
         * @param states the value
         * @return this builder
         */
        public Builder states(List<ScreenState> states) {
            this.states = Utils.mutableList(states);
            return this;
        }

        /**
         * Adds an item to {@code states}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStatesItem(ScreenState item) {
            if (this.states == null) {
                this.states = new ArrayList<>();
            }
            this.states.add(item);
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The widths it is rendered at; none written reads from its Roles' devices.
         *
         * @param widths the value
         * @return this builder
         */
        public Builder widths(List<Integer> widths) {
            this.widths = Utils.mutableList(widths);
            return this;
        }

        /**
         * Adds an item to {@code widths}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWidthsItem(Integer item) {
            if (this.widths == null) {
                this.widths = new ArrayList<>();
            }
            this.widths.add(item);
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
         * The {@code Screen}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Screen build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(title, "title");
            return new Screen(this);
        }
    }

    /**
     * Parse {@code json} as {@code Screen}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Screen fromJson(String json) {
        return Utils.parse(json, Screen.class);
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
