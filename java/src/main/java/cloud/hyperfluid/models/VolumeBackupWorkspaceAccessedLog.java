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
 * Audit payload for a use of <code>volume_backup:manage_workspaces</code>. The actor is the
 * enclosing request's <code>oauth_id</code>; the owners are the workstation owners whose points
 * were reached.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumeBackupWorkspaceAccessedLog {
    @JsonProperty("action")
    private String action;

    @JsonProperty("backups")
    private List<String> backups;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("owner_user_ids")
    private List<UUID> ownerUserIds;

    @JsonProperty("workstations")
    private List<String> workstations;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeBackupWorkspaceAccessedLog() {}

    private VolumeBackupWorkspaceAccessedLog(Builder builder) {
        this.action = builder.action;
        this.backups = Utils.copyList(builder.backups);
        this.harborId = builder.harborId;
        this.ownerUserIds = Utils.copyList(builder.ownerUserIds);
        this.workstations = Utils.copyList(builder.workstations);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeBackupWorkspaceAccessedLog}.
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
        builder.action = action;
        builder.backups = Utils.mutableList(backups);
        builder.harborId = harborId;
        builder.ownerUserIds = Utils.mutableList(ownerUserIds);
        builder.workstations = Utils.mutableList(workstations);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>list</code>, <code>read</code> or <code>create</code>.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * The restore points read or created, when the request named them.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> backups() {
        return Optional.ofNullable(backups);
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code owner_user_ids} property.
     *
     * @return the value, never null
     */
    public List<UUID> ownerUserIds() {
        return Utils.required(ownerUserIds, "owner_user_ids");
    }

    /**
     * The workstations whose points were reached.
     *
     * @return the value, never null
     */
    public List<String> workstations() {
        return Utils.required(workstations, "workstations");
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
        VolumeBackupWorkspaceAccessedLog that = (VolumeBackupWorkspaceAccessedLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(backups, that.backups)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(ownerUserIds, that.ownerUserIds)
                && Objects.equals(workstations, that.workstations)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action, backups, harborId, ownerUserIds, workstations, additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeBackupWorkspaceAccessedLog{"
                + "action="
                + action
                + ", backups="
                + backups
                + ", harborId="
                + harborId
                + ", ownerUserIds="
                + ownerUserIds
                + ", workstations="
                + workstations
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeBackupWorkspaceAccessedLog}. */
    public static final class Builder {
        private String action;
        private List<String> backups;
        private UUID harborId;
        private List<UUID> ownerUserIds;
        private List<String> workstations;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>list</code>, <code>read</code> or <code>create</code>.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * The restore points read or created, when the request named them.
         *
         * @param backups the value
         * @return this builder
         */
        public Builder backups(List<String> backups) {
            this.backups = Utils.mutableList(backups);
            return this;
        }

        /**
         * Adds an item to {@code backups}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBackupsItem(String item) {
            if (this.backups == null) {
                this.backups = new ArrayList<>();
            }
            this.backups.add(item);
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code owner_user_ids} property.
         *
         * @param ownerUserIds the value
         * @return this builder
         */
        public Builder ownerUserIds(List<UUID> ownerUserIds) {
            this.ownerUserIds = Utils.mutableList(ownerUserIds);
            return this;
        }

        /**
         * Adds an item to {@code owner_user_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOwnerUserIdsItem(UUID item) {
            if (this.ownerUserIds == null) {
                this.ownerUserIds = new ArrayList<>();
            }
            this.ownerUserIds.add(item);
            return this;
        }

        /**
         * The workstations whose points were reached.
         *
         * @param workstations the value
         * @return this builder
         */
        public Builder workstations(List<String> workstations) {
            this.workstations = Utils.mutableList(workstations);
            return this;
        }

        /**
         * Adds an item to {@code workstations}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWorkstationsItem(String item) {
            if (this.workstations == null) {
                this.workstations = new ArrayList<>();
            }
            this.workstations.add(item);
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
         * The {@code VolumeBackupWorkspaceAccessedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeBackupWorkspaceAccessedLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(ownerUserIds, "owner_user_ids");
            Utils.checkRequired(workstations, "workstations");
            return new VolumeBackupWorkspaceAccessedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeBackupWorkspaceAccessedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeBackupWorkspaceAccessedLog fromJson(String json) {
        return Utils.parse(json, VolumeBackupWorkspaceAccessedLog.class);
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
