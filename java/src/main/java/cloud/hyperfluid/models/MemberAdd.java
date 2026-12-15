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
public final class MemberAdd {
    @JsonProperty("roles")
    private List<String> roles;

    @JsonProperty("user_id")
    private String userId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MemberAdd() {}

    private MemberAdd(Builder builder) {
        this.roles = Utils.copyList(builder.roles);
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MemberAdd}.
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
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code roles} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> roles() {
        return Optional.ofNullable(roles);
    }

    /**
     * The {@code user_id} property.
     *
     * @return the value, never null
     */
    public String userId() {
        return Utils.required(userId, "user_id");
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
        MemberAdd that = (MemberAdd) o;
        return Objects.equals(roles, that.roles)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roles, userId, additionalProperties);
    }

    @Override
    public String toString() {
        return "MemberAdd{"
                + "roles="
                + roles
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MemberAdd}. */
    public static final class Builder {
        private List<String> roles;
        private String userId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code roles} property.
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
         * The {@code user_id} property.
         *
         * @param userId the value
         * @return this builder
         */
        public Builder userId(String userId) {
            this.userId = userId;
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
         * The {@code MemberAdd}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MemberAdd build() {
            Utils.checkRequired(userId, "user_id");
            return new MemberAdd(this);
        }
    }

    /**
     * Parse {@code json} as {@code MemberAdd}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MemberAdd fromJson(String json) {
        return Utils.parse(json, MemberAdd.class);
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
