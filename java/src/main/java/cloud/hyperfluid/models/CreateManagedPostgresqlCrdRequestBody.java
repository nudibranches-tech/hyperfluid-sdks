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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateManagedPostgresqlCrdRequestBody {
    @JsonProperty("backup_placement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BackupPlacement> backupPlacement = JsonField.missing();

    @JsonProperty("backup_policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BackupPolicy> backupPolicy = JsonField.missing();

    @JsonProperty("backup_target_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> backupTargetId = JsonField.missing();

    @JsonProperty("configuration")
    private Configuration configuration;

    @JsonProperty("database_name")
    private String databaseName;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("engine")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Engine> engine = JsonField.missing();

    @JsonProperty("expose_to_internet")
    private Boolean exposeToInternet;

    @JsonProperty("extensions")
    private List<String> extensions;

    @JsonProperty("name")
    private String name;

    @JsonProperty("node_tier")
    private NodeTier nodeTier;

    @JsonProperty("pitr")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PitrRequest> pitr = JsonField.missing();

    @JsonProperty("placement_group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> placementGroup = JsonField.missing();

    @JsonProperty("port_forward")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> portForward = JsonField.missing();

    @JsonProperty("restore")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RestoreFromBackup> restore = JsonField.missing();

    @JsonProperty("storage_capacity")
    private Integer storageCapacity;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("version")
    private String version;

    @JsonProperty("volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackend = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateManagedPostgresqlCrdRequestBody() {}

    private CreateManagedPostgresqlCrdRequestBody(Builder builder) {
        this.backupPlacement = builder.backupPlacement;
        this.backupPolicy = builder.backupPolicy;
        this.backupTargetId = builder.backupTargetId;
        this.configuration = builder.configuration;
        this.databaseName = builder.databaseName;
        this.description = builder.description;
        this.egress = builder.egress;
        this.engine = builder.engine;
        this.exposeToInternet = builder.exposeToInternet;
        this.extensions = Utils.copyList(builder.extensions);
        this.name = builder.name;
        this.nodeTier = builder.nodeTier;
        this.pitr = builder.pitr;
        this.placementGroup = builder.placementGroup;
        this.portForward = builder.portForward;
        this.restore = builder.restore;
        this.storageCapacity = builder.storageCapacity;
        this.tags = Utils.copyList(builder.tags);
        this.version = builder.version;
        this.volumeBackend = builder.volumeBackend;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateManagedPostgresqlCrdRequestBody}.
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
        builder.backupPlacement = backupPlacement;
        builder.backupPolicy = backupPolicy;
        builder.backupTargetId = backupTargetId;
        builder.configuration = configuration;
        builder.databaseName = databaseName;
        builder.description = description;
        builder.egress = egress;
        builder.engine = engine;
        builder.exposeToInternet = exposeToInternet;
        builder.extensions = Utils.mutableList(extensions);
        builder.name = name;
        builder.nodeTier = nodeTier;
        builder.pitr = pitr;
        builder.placementGroup = placementGroup;
        builder.portForward = portForward;
        builder.restore = restore;
        builder.storageCapacity = storageCapacity;
        builder.tags = Utils.mutableList(tags);
        builder.version = version;
        builder.volumeBackend = volumeBackend;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code backup_placement} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BackupPlacement> backupPlacement() {
        return backupPlacement.asOptional();
    }

    /**
     * The {@code backup_policy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BackupPolicy> backupPolicy() {
        return backupPolicy.asOptional();
    }

    /**
     * BackupTarget to use for on-demand and scheduled backups. Required when <code>backup_policy
     * </code> is <code>automated</code>. Optional for <code>manual</code>, where it enables
     * on-demand backups (target only, no schedule).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> backupTargetId() {
        return backupTargetId.asOptional();
    }

    /**
     * The {@code configuration} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Configuration> configuration() {
        return Optional.ofNullable(configuration);
    }

    /**
     * Name of the application database to create inside the PostgreSQL cluster. Must be a valid
     * PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a
     * letter or underscore.
     *
     * @return the value, never null
     */
    public String databaseName() {
        return Utils.required(databaseName, "database_name");
    }

    /**
     * Optional description for this database instance
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * The {@code engine} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Engine> engine() {
        return engine.asOptional();
    }

    /**
     * When true, the instance gets an external endpoint, published in its status. Defaults to false
     * — clusters are private (in-cluster only) unless explicitly opted in.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> exposeToInternet() {
        return Optional.ofNullable(exposeToInternet);
    }

    /**
     * Extensions to enable from the platform catalog, by name. Each must be offered for the
     * database's <code>engine</code>, which follows them when absent (PostGIS extensions need the
     * <code>postgis</code> engine). Absent or empty enables none.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> extensions() {
        return Optional.ofNullable(extensions);
    }

    /**
     * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a
     * hyphen.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code node_tier} property.
     *
     * @return the value, empty when unset
     */
    public Optional<NodeTier> nodeTier() {
        return Optional.ofNullable(nodeTier);
    }

    /**
     * The {@code pitr} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PitrRequest> pitr() {
        return pitr.asOptional();
    }

    /**
     * The placement group to run in, <code>shared-pool</code> included: id from <code>
     * GET .../placement-groups?product=ManagedPostgreSQL</code>. Absent takes the defaults,
     * resolved by the platform when the database is created and never written into it. The
     * instances and the connection pooler run there; import and backup jobs run where the scheduler
     * puts them. A group that does not exist or that the organization may not use is refused with
     * 422 <code>PLACEMENT_GROUP_NOT_USABLE</code>; a data volume that would land on storage not
     * serving the group with 422 <code>STORAGE_NOT_SERVING</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> placementGroup() {
        return placementGroup.asOptional();
    }

    /**
     * Lets principals holding <code>managed_postgresql:port_forward</code> on this database open
     * <code>hfctl port-forward</code> tunnels to its PostgreSQL port. Absent is off, and the field
     * stays absent in the resource: it is never defaulted. <code>true</code> is refused with 403
     * <code>PORT_FORWARD_DISABLED</code> while the platform administrator keeps the <code>
     * managed_postgresql_port_forward</code> security rule off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> portForward() {
        return portForward.asOptional();
    }

    /**
     * The {@code restore} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RestoreFromBackup> restore() {
        return restore.asOptional();
    }

    /**
     * Storage capacity in GB (1-30)
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> storageCapacity() {
        return Optional.ofNullable(storageCapacity);
    }

    /**
     * User-defined tags
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
    }

    /**
     * PostgreSQL major version, 14 or newer (e.g. "17"); PostgreSQL 13 is end of life.
     *
     * @return the value, empty when unset
     */
    public Optional<String> version() {
        return Optional.ofNullable(version);
    }

    /**
     * Volume backend (a <code>VolumeBackend</code> id, from <code>GET
     * /organizations/{id}/volume-backends?product=ManagedPostgreSQL</code>) to place the database
     * volume on, WAL included. Absent, the platform applies the default of the environment, else of
     * the organization, else its own. A restore does not take the source's backend. <code>403
     * </code> when the backend is not granted to the environment, <code>422</code> when it is not
     * ready.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeBackend() {
        return volumeBackend.asOptional();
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
        CreateManagedPostgresqlCrdRequestBody that = (CreateManagedPostgresqlCrdRequestBody) o;
        return Objects.equals(backupPlacement, that.backupPlacement)
                && Objects.equals(backupPolicy, that.backupPolicy)
                && Objects.equals(backupTargetId, that.backupTargetId)
                && Objects.equals(configuration, that.configuration)
                && Objects.equals(databaseName, that.databaseName)
                && Objects.equals(description, that.description)
                && Objects.equals(egress, that.egress)
                && Objects.equals(engine, that.engine)
                && Objects.equals(exposeToInternet, that.exposeToInternet)
                && Objects.equals(extensions, that.extensions)
                && Objects.equals(name, that.name)
                && Objects.equals(nodeTier, that.nodeTier)
                && Objects.equals(pitr, that.pitr)
                && Objects.equals(placementGroup, that.placementGroup)
                && Objects.equals(portForward, that.portForward)
                && Objects.equals(restore, that.restore)
                && Objects.equals(storageCapacity, that.storageCapacity)
                && Objects.equals(tags, that.tags)
                && Objects.equals(version, that.version)
                && Objects.equals(volumeBackend, that.volumeBackend)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backupPlacement,
                backupPolicy,
                backupTargetId,
                configuration,
                databaseName,
                description,
                egress,
                engine,
                exposeToInternet,
                extensions,
                name,
                nodeTier,
                pitr,
                placementGroup,
                portForward,
                restore,
                storageCapacity,
                tags,
                version,
                volumeBackend,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateManagedPostgresqlCrdRequestBody{"
                + "backupPlacement="
                + backupPlacement
                + ", backupPolicy="
                + backupPolicy
                + ", backupTargetId="
                + backupTargetId
                + ", configuration="
                + configuration
                + ", databaseName="
                + databaseName
                + ", description="
                + description
                + ", egress="
                + egress
                + ", engine="
                + engine
                + ", exposeToInternet="
                + exposeToInternet
                + ", extensions="
                + extensions
                + ", name="
                + name
                + ", nodeTier="
                + nodeTier
                + ", pitr="
                + pitr
                + ", placementGroup="
                + placementGroup
                + ", portForward="
                + portForward
                + ", restore="
                + restore
                + ", storageCapacity="
                + storageCapacity
                + ", tags="
                + tags
                + ", version="
                + version
                + ", volumeBackend="
                + volumeBackend
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateManagedPostgresqlCrdRequestBody}. */
    public static final class Builder {
        private JsonField<BackupPlacement> backupPlacement = JsonField.missing();
        private JsonField<BackupPolicy> backupPolicy = JsonField.missing();
        private JsonField<UUID> backupTargetId = JsonField.missing();
        private Configuration configuration;
        private String databaseName;
        private JsonField<String> description = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<Engine> engine = JsonField.missing();
        private Boolean exposeToInternet;
        private List<String> extensions;
        private String name;
        private NodeTier nodeTier;
        private JsonField<PitrRequest> pitr = JsonField.missing();
        private JsonField<String> placementGroup = JsonField.missing();
        private JsonField<Boolean> portForward = JsonField.missing();
        private JsonField<RestoreFromBackup> restore = JsonField.missing();
        private Integer storageCapacity;
        private List<String> tags;
        private String version;
        private JsonField<String> volumeBackend = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code backup_placement} property.
         *
         * @param backupPlacement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupPlacement(BackupPlacement backupPlacement) {
            this.backupPlacement = JsonField.ofNullable(backupPlacement);
            return this;
        }

        /**
         * The {@code backup_policy} property.
         *
         * @param backupPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupPolicy(BackupPolicy backupPolicy) {
            this.backupPolicy = JsonField.ofNullable(backupPolicy);
            return this;
        }

        /**
         * BackupTarget to use for on-demand and scheduled backups. Required when <code>
         * backup_policy</code> is <code>automated</code>. Optional for <code>manual</code>, where
         * it enables on-demand backups (target only, no schedule).
         *
         * @param backupTargetId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupTargetId(UUID backupTargetId) {
            this.backupTargetId = JsonField.ofNullable(backupTargetId);
            return this;
        }

        /**
         * The {@code configuration} property.
         *
         * @param configuration the value
         * @return this builder
         */
        public Builder configuration(Configuration configuration) {
            this.configuration = configuration;
            return this;
        }

        /**
         * Name of the application database to create inside the PostgreSQL cluster. Must be a valid
         * PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a
         * letter or underscore.
         *
         * @param databaseName the value
         * @return this builder
         */
        public Builder databaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }

        /**
         * Optional description for this database instance
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The {@code engine} property.
         *
         * @param engine the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder engine(Engine engine) {
            this.engine = JsonField.ofNullable(engine);
            return this;
        }

        /**
         * When true, the instance gets an external endpoint, published in its status. Defaults to
         * false — clusters are private (in-cluster only) unless explicitly opted in.
         *
         * @param exposeToInternet the value
         * @return this builder
         */
        public Builder exposeToInternet(Boolean exposeToInternet) {
            this.exposeToInternet = exposeToInternet;
            return this;
        }

        /**
         * Extensions to enable from the platform catalog, by name. Each must be offered for the
         * database's <code>engine</code>, which follows them when absent (PostGIS extensions need
         * the <code>postgis</code> engine). Absent or empty enables none.
         *
         * @param extensions the value
         * @return this builder
         */
        public Builder extensions(List<String> extensions) {
            this.extensions = Utils.mutableList(extensions);
            return this;
        }

        /**
         * Adds an item to {@code extensions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtensionsItem(String item) {
            if (this.extensions == null) {
                this.extensions = new ArrayList<>();
            }
            this.extensions.add(item);
            return this;
        }

        /**
         * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end
         * with a hyphen.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code node_tier} property.
         *
         * @param nodeTier the value
         * @return this builder
         */
        public Builder nodeTier(NodeTier nodeTier) {
            this.nodeTier = nodeTier;
            return this;
        }

        /**
         * The {@code pitr} property.
         *
         * @param pitr the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pitr(PitrRequest pitr) {
            this.pitr = JsonField.ofNullable(pitr);
            return this;
        }

        /**
         * The placement group to run in, <code>shared-pool</code> included: id from <code>
         * GET .../placement-groups?product=ManagedPostgreSQL</code>. Absent takes the defaults,
         * resolved by the platform when the database is created and never written into it. The
         * instances and the connection pooler run there; import and backup jobs run where the
         * scheduler puts them. A group that does not exist or that the organization may not use is
         * refused with 422 <code>PLACEMENT_GROUP_NOT_USABLE</code>; a data volume that would land
         * on storage not serving the group with 422 <code>STORAGE_NOT_SERVING</code>.
         *
         * @param placementGroup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder placementGroup(String placementGroup) {
            this.placementGroup = JsonField.ofNullable(placementGroup);
            return this;
        }

        /**
         * Lets principals holding <code>managed_postgresql:port_forward</code> on this database
         * open <code>hfctl port-forward</code> tunnels to its PostgreSQL port. Absent is off, and
         * the field stays absent in the resource: it is never defaulted. <code>true</code> is
         * refused with 403 <code>PORT_FORWARD_DISABLED</code> while the platform administrator
         * keeps the <code>managed_postgresql_port_forward</code> security rule off.
         *
         * @param portForward the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder portForward(Boolean portForward) {
            this.portForward = JsonField.ofNullable(portForward);
            return this;
        }

        /**
         * The {@code restore} property.
         *
         * @param restore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder restore(RestoreFromBackup restore) {
            this.restore = JsonField.ofNullable(restore);
            return this;
        }

        /**
         * Storage capacity in GB (1-30)
         *
         * @param storageCapacity the value
         * @return this builder
         */
        public Builder storageCapacity(Integer storageCapacity) {
            this.storageCapacity = storageCapacity;
            return this;
        }

        /**
         * User-defined tags
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
            return this;
        }

        /**
         * PostgreSQL major version, 14 or newer (e.g. "17"); PostgreSQL 13 is end of life.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        /**
         * Volume backend (a <code>VolumeBackend</code> id, from <code>GET
         * /organizations/{id}/volume-backends?product=ManagedPostgreSQL</code>) to place the
         * database volume on, WAL included. Absent, the platform applies the default of the
         * environment, else of the organization, else its own. A restore does not take the source's
         * backend. <code>403</code> when the backend is not granted to the environment, <code>422
         * </code> when it is not ready.
         *
         * @param volumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackend(String volumeBackend) {
            this.volumeBackend = JsonField.ofNullable(volumeBackend);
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
         * The {@code CreateManagedPostgresqlCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateManagedPostgresqlCrdRequestBody build() {
            Utils.checkRequired(databaseName, "database_name");
            Utils.checkRequired(name, "name");
            return new CreateManagedPostgresqlCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateManagedPostgresqlCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateManagedPostgresqlCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateManagedPostgresqlCrdRequestBody.class);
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
