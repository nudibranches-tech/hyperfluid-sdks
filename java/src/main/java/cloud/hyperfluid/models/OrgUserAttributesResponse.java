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

/**
 * Response for organization-wide user attributes (grouped by user).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrgUserAttributesResponse {
    @JsonProperty("users")
    private List<UserAttributesEntry> users;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrgUserAttributesResponse() {}

    private OrgUserAttributesResponse(Builder builder) {
        this.users = Utils.copyList(builder.users);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrgUserAttributesResponse}.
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
        builder.users = Utils.mutableList(users);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Map of user_id to their attributes.
     *
     * @return the value, never null
     */
    public List<UserAttributesEntry> users() {
        return Utils.required(users, "users");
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
        OrgUserAttributesResponse that = (OrgUserAttributesResponse) o;
        return Objects.equals(users, that.users)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(users, additionalProperties);
    }

    @Override
    public String toString() {
        return "OrgUserAttributesResponse{"
                + "users="
                + users
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrgUserAttributesResponse}. */
    public static final class Builder {
        private List<UserAttributesEntry> users;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Map of user_id to their attributes.
         *
         * @param users the value
         * @return this builder
         */
        public Builder users(List<UserAttributesEntry> users) {
            this.users = Utils.mutableList(users);
            return this;
        }

        /**
         * Adds an item to {@code users}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUsersItem(UserAttributesEntry item) {
            if (this.users == null) {
                this.users = new ArrayList<>();
            }
            this.users.add(item);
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
         * The {@code OrgUserAttributesResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrgUserAttributesResponse build() {
            Utils.checkRequired(users, "users");
            return new OrgUserAttributesResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrgUserAttributesResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrgUserAttributesResponse fromJson(String json) {
        return Utils.parse(json, OrgUserAttributesResponse.class);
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
