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
import java.util.UUID;

/**
 * What an invitation gives, as the client writes it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvitationAccessRequest {
    @JsonProperty("allow_empty")
    private Boolean allowEmpty;

    @JsonProperty("assignments")
    private List<InvitationRoleAssignment> assignments;

    @JsonProperty("group_ids")
    private List<UUID> groupIds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvitationAccessRequest() {}

    private InvitationAccessRequest(Builder builder) {
        this.allowEmpty = builder.allowEmpty;
        this.assignments = Utils.copyList(builder.assignments);
        this.groupIds = Utils.copyList(builder.groupIds);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvitationAccessRequest}.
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
        builder.allowEmpty = allowEmpty;
        builder.assignments = Utils.mutableList(assignments);
        builder.groupIds = Utils.mutableList(groupIds);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Must be true to send no role and no group: an invitation that gives nothing is a member with
     * no access.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> allowEmpty() {
        return Optional.ofNullable(allowEmpty);
    }

    /**
     * At most 20; a role appears at most once.
     *
     * @return the value, empty when unset
     */
    public Optional<List<InvitationRoleAssignment>> assignments() {
        return Optional.ofNullable(assignments);
    }

    /**
     * At most 20 groups of the organization.
     *
     * @return the value, empty when unset
     */
    public Optional<List<UUID>> groupIds() {
        return Optional.ofNullable(groupIds);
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
        InvitationAccessRequest that = (InvitationAccessRequest) o;
        return Objects.equals(allowEmpty, that.allowEmpty)
                && Objects.equals(assignments, that.assignments)
                && Objects.equals(groupIds, that.groupIds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowEmpty, assignments, groupIds, additionalProperties);
    }

    @Override
    public String toString() {
        return "InvitationAccessRequest{"
                + "allowEmpty="
                + allowEmpty
                + ", assignments="
                + assignments
                + ", groupIds="
                + groupIds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvitationAccessRequest}. */
    public static final class Builder {
        private Boolean allowEmpty;
        private List<InvitationRoleAssignment> assignments;
        private List<UUID> groupIds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Must be true to send no role and no group: an invitation that gives nothing is a member
         * with no access.
         *
         * @param allowEmpty the value
         * @return this builder
         */
        public Builder allowEmpty(Boolean allowEmpty) {
            this.allowEmpty = allowEmpty;
            return this;
        }

        /**
         * At most 20; a role appears at most once.
         *
         * @param assignments the value
         * @return this builder
         */
        public Builder assignments(List<InvitationRoleAssignment> assignments) {
            this.assignments = Utils.mutableList(assignments);
            return this;
        }

        /**
         * Adds an item to {@code assignments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAssignmentsItem(InvitationRoleAssignment item) {
            if (this.assignments == null) {
                this.assignments = new ArrayList<>();
            }
            this.assignments.add(item);
            return this;
        }

        /**
         * At most 20 groups of the organization.
         *
         * @param groupIds the value
         * @return this builder
         */
        public Builder groupIds(List<UUID> groupIds) {
            this.groupIds = Utils.mutableList(groupIds);
            return this;
        }

        /**
         * Adds an item to {@code group_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGroupIdsItem(UUID item) {
            if (this.groupIds == null) {
                this.groupIds = new ArrayList<>();
            }
            this.groupIds.add(item);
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
         * The {@code InvitationAccessRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvitationAccessRequest build() {
            return new InvitationAccessRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvitationAccessRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InvitationAccessRequest fromJson(String json) {
        return Utils.parse(json, InvitationAccessRequest.class);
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
