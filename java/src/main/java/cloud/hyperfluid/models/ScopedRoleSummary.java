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
 * A role a member holds on environments, for the members lists: the role, how many environments it
 * applies to and the first few by name.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ScopedRoleSummary {
    @JsonProperty("environment_count")
    private Integer environmentCount;

    @JsonProperty("environment_names")
    private List<String> environmentNames;

    @JsonProperty("role_id")
    private UUID roleId;

    @JsonProperty("role_name")
    private String roleName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScopedRoleSummary() {}

    private ScopedRoleSummary(Builder builder) {
        this.environmentCount = builder.environmentCount;
        this.environmentNames = Utils.copyList(builder.environmentNames);
        this.roleId = builder.roleId;
        this.roleName = builder.roleName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScopedRoleSummary}.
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
        builder.environmentCount = environmentCount;
        builder.environmentNames = Utils.mutableList(environmentNames);
        builder.roleId = roleId;
        builder.roleName = roleName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code environment_count} property.
     *
     * @return the value, never null
     */
    public Integer environmentCount() {
        return Utils.required(environmentCount, "environment_count");
    }

    /**
     * The first three, by name.
     *
     * @return the value, never null
     */
    public List<String> environmentNames() {
        return Utils.required(environmentNames, "environment_names");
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
     * The {@code role_name} property.
     *
     * @return the value, never null
     */
    public String roleName() {
        return Utils.required(roleName, "role_name");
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
        ScopedRoleSummary that = (ScopedRoleSummary) o;
        return Objects.equals(environmentCount, that.environmentCount)
                && Objects.equals(environmentNames, that.environmentNames)
                && Objects.equals(roleId, that.roleId)
                && Objects.equals(roleName, that.roleName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                environmentCount, environmentNames, roleId, roleName, additionalProperties);
    }

    @Override
    public String toString() {
        return "ScopedRoleSummary{"
                + "environmentCount="
                + environmentCount
                + ", environmentNames="
                + environmentNames
                + ", roleId="
                + roleId
                + ", roleName="
                + roleName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScopedRoleSummary}. */
    public static final class Builder {
        private Integer environmentCount;
        private List<String> environmentNames;
        private UUID roleId;
        private String roleName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code environment_count} property.
         *
         * @param environmentCount the value
         * @return this builder
         */
        public Builder environmentCount(Integer environmentCount) {
            this.environmentCount = environmentCount;
            return this;
        }

        /**
         * The first three, by name.
         *
         * @param environmentNames the value
         * @return this builder
         */
        public Builder environmentNames(List<String> environmentNames) {
            this.environmentNames = Utils.mutableList(environmentNames);
            return this;
        }

        /**
         * Adds an item to {@code environment_names}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEnvironmentNamesItem(String item) {
            if (this.environmentNames == null) {
                this.environmentNames = new ArrayList<>();
            }
            this.environmentNames.add(item);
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
         * The {@code role_name} property.
         *
         * @param roleName the value
         * @return this builder
         */
        public Builder roleName(String roleName) {
            this.roleName = roleName;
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
         * The {@code ScopedRoleSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScopedRoleSummary build() {
            Utils.checkRequired(environmentCount, "environment_count");
            Utils.checkRequired(environmentNames, "environment_names");
            Utils.checkRequired(roleId, "role_id");
            Utils.checkRequired(roleName, "role_name");
            return new ScopedRoleSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScopedRoleSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScopedRoleSummary fromJson(String json) {
        return Utils.parse(json, ScopedRoleSummary.class);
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
