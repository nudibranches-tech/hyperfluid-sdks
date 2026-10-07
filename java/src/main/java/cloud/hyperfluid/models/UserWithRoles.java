// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Unions;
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
public final class UserWithRoles {
    @JsonProperty("roles")
    private List<Role> roles;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UserWithRoles() {}

    private UserWithRoles(Builder builder) {
        this.roles = Utils.copyList(builder.roles);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UserWithRoles}.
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
        builder.roles = Utils.mutableList(roles);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link User}, which this schema extends.
     *
     * @return the properties of this part
     */
    public User user() {
        return Unions.convert(additionalProperties, User.class);
    }

    /**
     * The {@code roles} property.
     *
     * @return the value, never null
     */
    public List<Role> roles() {
        return Utils.required(roles, "roles");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(user().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        UserWithRoles that = (UserWithRoles) o;
        return Objects.equals(roles, that.roles)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roles, additionalProperties);
    }

    @Override
    public String toString() {
        return "UserWithRoles{"
                + "roles="
                + roles
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UserWithRoles}. */
    public static final class Builder {
        private List<Role> roles;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link User}, which this schema extends.
         *
         * @param user the properties
         * @return this builder
         */
        public Builder user(User user) {
            additionalProperties.putAll(Utils.properties(user));
            return this;
        }

        /**
         * The {@code roles} property.
         *
         * @param roles the value
         * @return this builder
         */
        public Builder roles(List<Role> roles) {
            this.roles = Utils.mutableList(roles);
            return this;
        }

        /**
         * Adds an item to {@code roles}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRolesItem(Role item) {
            if (this.roles == null) {
                this.roles = new ArrayList<>();
            }
            this.roles.add(item);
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
         * The {@code UserWithRoles}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UserWithRoles build() {
            Utils.checkRequired(roles, "roles");
            return new UserWithRoles(this);
        }
    }

    /**
     * Parse {@code json} as {@code UserWithRoles}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UserWithRoles fromJson(String json) {
        return Utils.parse(json, UserWithRoles.class);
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
