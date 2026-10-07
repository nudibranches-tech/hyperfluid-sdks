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
 * Replace a role's whole permission bundle in one request. The role editor stages adds/removes
 * locally and saves the final set here, so a save is one round-trip + one projection refresh
 * instead of one per toggle.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetRolePermissionsRequestBody {
    @JsonProperty("permission_ids")
    private List<UUID> permissionIds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetRolePermissionsRequestBody() {}

    private SetRolePermissionsRequestBody(Builder builder) {
        this.permissionIds = Utils.copyList(builder.permissionIds);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetRolePermissionsRequestBody}.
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
        builder.permissionIds = Utils.mutableList(permissionIds);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The complete set of permission ids the role should hold after the save.
     *
     * @return the value, never null
     */
    public List<UUID> permissionIds() {
        return Utils.required(permissionIds, "permission_ids");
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
        SetRolePermissionsRequestBody that = (SetRolePermissionsRequestBody) o;
        return Objects.equals(permissionIds, that.permissionIds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(permissionIds, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetRolePermissionsRequestBody{"
                + "permissionIds="
                + permissionIds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetRolePermissionsRequestBody}. */
    public static final class Builder {
        private List<UUID> permissionIds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The complete set of permission ids the role should hold after the save.
         *
         * @param permissionIds the value
         * @return this builder
         */
        public Builder permissionIds(List<UUID> permissionIds) {
            this.permissionIds = Utils.mutableList(permissionIds);
            return this;
        }

        /**
         * Adds an item to {@code permission_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPermissionIdsItem(UUID item) {
            if (this.permissionIds == null) {
                this.permissionIds = new ArrayList<>();
            }
            this.permissionIds.add(item);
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
         * The {@code SetRolePermissionsRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetRolePermissionsRequestBody build() {
            Utils.checkRequired(permissionIds, "permission_ids");
            return new SetRolePermissionsRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetRolePermissionsRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetRolePermissionsRequestBody fromJson(String json) {
        return Utils.parse(json, SetRolePermissionsRequestBody.class);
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
