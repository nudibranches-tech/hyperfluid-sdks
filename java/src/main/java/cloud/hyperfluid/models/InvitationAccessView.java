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
import java.util.UUID;

/**
 * Everything the editor needs to show and change the access of a pending invitation.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvitationAccessView {
    @JsonProperty("assignments")
    private List<AssignmentView> assignments;

    @JsonProperty("groups")
    private List<GroupView> groups;

    @JsonProperty("legacy_role_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> legacyRoleId = JsonField.missing();

    @JsonProperty("mode")
    private AccessMode mode;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvitationAccessView() {}

    private InvitationAccessView(Builder builder) {
        this.assignments = Utils.copyList(builder.assignments);
        this.groups = Utils.copyList(builder.groups);
        this.legacyRoleId = builder.legacyRoleId;
        this.mode = builder.mode;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvitationAccessView}.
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
        builder.assignments = Utils.mutableList(assignments);
        builder.groups = Utils.mutableList(groups);
        builder.legacyRoleId = legacyRoleId;
        builder.mode = mode;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code assignments} property.
     *
     * @return the value, never null
     */
    public List<AssignmentView> assignments() {
        return Utils.required(assignments, "assignments");
    }

    /**
     * The {@code groups} property.
     *
     * @return the value, never null
     */
    public List<GroupView> groups() {
        return Utils.required(groups, "groups");
    }

    /**
     * The <code>role_id</code> of a legacy invitation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> legacyRoleId() {
        return legacyRoleId.asOptional();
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
        InvitationAccessView that = (InvitationAccessView) o;
        return Objects.equals(assignments, that.assignments)
                && Objects.equals(groups, that.groups)
                && Objects.equals(legacyRoleId, that.legacyRoleId)
                && Objects.equals(mode, that.mode)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assignments, groups, legacyRoleId, mode, additionalProperties);
    }

    @Override
    public String toString() {
        return "InvitationAccessView{"
                + "assignments="
                + assignments
                + ", groups="
                + groups
                + ", legacyRoleId="
                + legacyRoleId
                + ", mode="
                + mode
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvitationAccessView}. */
    public static final class Builder {
        private List<AssignmentView> assignments;
        private List<GroupView> groups;
        private JsonField<UUID> legacyRoleId = JsonField.missing();
        private AccessMode mode;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code assignments} property.
         *
         * @param assignments the value
         * @return this builder
         */
        public Builder assignments(List<AssignmentView> assignments) {
            this.assignments = Utils.mutableList(assignments);
            return this;
        }

        /**
         * Adds an item to {@code assignments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAssignmentsItem(AssignmentView item) {
            if (this.assignments == null) {
                this.assignments = new ArrayList<>();
            }
            this.assignments.add(item);
            return this;
        }

        /**
         * The {@code groups} property.
         *
         * @param groups the value
         * @return this builder
         */
        public Builder groups(List<GroupView> groups) {
            this.groups = Utils.mutableList(groups);
            return this;
        }

        /**
         * Adds an item to {@code groups}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGroupsItem(GroupView item) {
            if (this.groups == null) {
                this.groups = new ArrayList<>();
            }
            this.groups.add(item);
            return this;
        }

        /**
         * The <code>role_id</code> of a legacy invitation.
         *
         * @param legacyRoleId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder legacyRoleId(UUID legacyRoleId) {
            this.legacyRoleId = JsonField.ofNullable(legacyRoleId);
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
         * The {@code InvitationAccessView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvitationAccessView build() {
            Utils.checkRequired(assignments, "assignments");
            Utils.checkRequired(groups, "groups");
            Utils.checkRequired(mode, "mode");
            return new InvitationAccessView(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvitationAccessView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InvitationAccessView fromJson(String json) {
        return Utils.parse(json, InvitationAccessView.class);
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
