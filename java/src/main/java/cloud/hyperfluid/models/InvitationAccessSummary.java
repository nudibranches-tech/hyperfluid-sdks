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

/**
 * What an invitation will give, for the list and the public preview.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvitationAccessSummary {
    @JsonProperty("group_count")
    private Integer groupCount;

    @JsonProperty("group_names")
    private List<String> groupNames;

    @JsonProperty("mode")
    private AccessMode mode;

    @JsonProperty("roles")
    private List<SummaryRole> roles;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvitationAccessSummary() {}

    private InvitationAccessSummary(Builder builder) {
        this.groupCount = builder.groupCount;
        this.groupNames = Utils.copyList(builder.groupNames);
        this.mode = builder.mode;
        this.roles = Utils.copyList(builder.roles);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvitationAccessSummary}.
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
        builder.groupCount = groupCount;
        builder.groupNames = Utils.mutableList(groupNames);
        builder.mode = mode;
        builder.roles = Utils.mutableList(roles);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code group_count} property.
     *
     * @return the value, never null
     */
    public Integer groupCount() {
        return Utils.required(groupCount, "group_count");
    }

    /**
     * Every group, by name: at most <code>MAX_GROUPS</code>. Empty on the public preview.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> groupNames() {
        return Optional.ofNullable(groupNames);
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public AccessMode mode() {
        return Utils.required(mode, "mode");
    }

    /**
     * The {@code roles} property.
     *
     * @return the value, never null
     */
    public List<SummaryRole> roles() {
        return Utils.required(roles, "roles");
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
        InvitationAccessSummary that = (InvitationAccessSummary) o;
        return Objects.equals(groupCount, that.groupCount)
                && Objects.equals(groupNames, that.groupNames)
                && Objects.equals(mode, that.mode)
                && Objects.equals(roles, that.roles)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupCount, groupNames, mode, roles, additionalProperties);
    }

    @Override
    public String toString() {
        return "InvitationAccessSummary{"
                + "groupCount="
                + groupCount
                + ", groupNames="
                + groupNames
                + ", mode="
                + mode
                + ", roles="
                + roles
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvitationAccessSummary}. */
    public static final class Builder {
        private Integer groupCount;
        private List<String> groupNames;
        private AccessMode mode;
        private List<SummaryRole> roles;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code group_count} property.
         *
         * @param groupCount the value
         * @return this builder
         */
        public Builder groupCount(Integer groupCount) {
            this.groupCount = groupCount;
            return this;
        }

        /**
         * Every group, by name: at most <code>MAX_GROUPS</code>. Empty on the public preview.
         *
         * @param groupNames the value
         * @return this builder
         */
        public Builder groupNames(List<String> groupNames) {
            this.groupNames = Utils.mutableList(groupNames);
            return this;
        }

        /**
         * Adds an item to {@code group_names}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGroupNamesItem(String item) {
            if (this.groupNames == null) {
                this.groupNames = new ArrayList<>();
            }
            this.groupNames.add(item);
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(AccessMode mode) {
            this.mode = mode;
            return this;
        }

        /**
         * The {@code roles} property.
         *
         * @param roles the value
         * @return this builder
         */
        public Builder roles(List<SummaryRole> roles) {
            this.roles = Utils.mutableList(roles);
            return this;
        }

        /**
         * Adds an item to {@code roles}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRolesItem(SummaryRole item) {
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
         * The {@code InvitationAccessSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvitationAccessSummary build() {
            Utils.checkRequired(groupCount, "group_count");
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(roles, "roles");
            return new InvitationAccessSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvitationAccessSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InvitationAccessSummary fromJson(String json) {
        return Utils.parse(json, InvitationAccessSummary.class);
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
