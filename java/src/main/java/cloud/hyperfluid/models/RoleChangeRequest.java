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
import java.util.UUID;

/**
 * Permissions added to a custom role (ADR-0077 cycle 2, D-C2-15). Additions only: a role is live,
 * so the keys reach every holder at the moment of apply.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RoleChangeRequest {
    @JsonProperty("add_permission_keys")
    private List<String> addPermissionKeys;

    @JsonProperty("role_id")
    private UUID roleId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RoleChangeRequest() {}

    private RoleChangeRequest(Builder builder) {
        this.addPermissionKeys = Utils.copyList(builder.addPermissionKeys);
        this.roleId = builder.roleId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RoleChangeRequest}.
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
        builder.addPermissionKeys = Utils.mutableList(addPermissionKeys);
        builder.roleId = roleId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Catalog keys to add, 1 to 50, each once.
     *
     * @return the value, never null
     */
    public List<String> addPermissionKeys() {
        return Utils.required(addPermissionKeys, "add_permission_keys");
    }

    /**
     * The {@code role_id} property.
     *
     * @return the value, never null
     */
    public UUID roleId() {
        return Utils.required(roleId, "role_id");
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
        RoleChangeRequest that = (RoleChangeRequest) o;
        return Objects.equals(addPermissionKeys, that.addPermissionKeys)
                && Objects.equals(roleId, that.roleId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addPermissionKeys, roleId, additionalProperties);
    }

    @Override
    public String toString() {
        return "RoleChangeRequest{"
                + "addPermissionKeys="
                + addPermissionKeys
                + ", roleId="
                + roleId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RoleChangeRequest}. */
    public static final class Builder {
        private List<String> addPermissionKeys;
        private UUID roleId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Catalog keys to add, 1 to 50, each once.
         *
         * @param addPermissionKeys the value
         * @return this builder
         */
        public Builder addPermissionKeys(List<String> addPermissionKeys) {
            this.addPermissionKeys = Utils.mutableList(addPermissionKeys);
            return this;
        }

        /**
         * Adds an item to {@code add_permission_keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddPermissionKeysItem(String item) {
            if (this.addPermissionKeys == null) {
                this.addPermissionKeys = new ArrayList<>();
            }
            this.addPermissionKeys.add(item);
            return this;
        }

        /**
         * The {@code role_id} property.
         *
         * @param roleId the value
         * @return this builder
         */
        public Builder roleId(UUID roleId) {
            this.roleId = roleId;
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
         * The {@code RoleChangeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RoleChangeRequest build() {
            Utils.checkRequired(addPermissionKeys, "add_permission_keys");
            Utils.checkRequired(roleId, "role_id");
            return new RoleChangeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code RoleChangeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RoleChangeRequest fromJson(String json) {
        return Utils.parse(json, RoleChangeRequest.class);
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
