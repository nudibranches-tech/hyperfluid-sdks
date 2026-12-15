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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Who must act: a person, a team, a role (with the team that holds it), or the AI on behalf of a
 * person.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Assignee {
    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> id = JsonField.missing();

    @JsonProperty("kind")
    private AssigneeKind kind;

    @JsonProperty("on_behalf_of")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> onBehalfOf = JsonField.missing();

    @JsonProperty("role")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ProductRole> role = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Assignee() {}

    private Assignee(Builder builder) {
        this.id = builder.id;
        this.kind = builder.kind;
        this.onBehalfOf = builder.onBehalfOf;
        this.role = builder.role;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Assignee}.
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
        builder.id = id;
        builder.kind = kind;
        builder.onBehalfOf = onBehalfOf;
        builder.role = role;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The user or the group.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> id() {
        return id.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public AssigneeKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The person the AI works for.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> onBehalfOf() {
        return onBehalfOf.asOptional();
    }

    /**
     * The {@code role} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ProductRole> role() {
        return role.asOptional();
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
        Assignee that = (Assignee) o;
        return Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(onBehalfOf, that.onBehalfOf)
                && Objects.equals(role, that.role)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, kind, onBehalfOf, role, additionalProperties);
    }

    @Override
    public String toString() {
        return "Assignee{"
                + "id="
                + id
                + ", kind="
                + kind
                + ", onBehalfOf="
                + onBehalfOf
                + ", role="
                + role
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Assignee}. */
    public static final class Builder {
        private JsonField<UUID> id = JsonField.missing();
        private AssigneeKind kind;
        private JsonField<UUID> onBehalfOf = JsonField.missing();
        private JsonField<ProductRole> role = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The user or the group.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(AssigneeKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The person the AI works for.
         *
         * @param onBehalfOf the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder onBehalfOf(UUID onBehalfOf) {
            this.onBehalfOf = JsonField.ofNullable(onBehalfOf);
            return this;
        }

        /**
         * The {@code role} property.
         *
         * @param role the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder role(ProductRole role) {
            this.role = JsonField.ofNullable(role);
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
         * The {@code Assignee}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Assignee build() {
            Utils.checkRequired(kind, "kind");
            return new Assignee(this);
        }
    }

    /**
     * Parse {@code json} as {@code Assignee}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Assignee fromJson(String json) {
        return Utils.parse(json, Assignee.class);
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
