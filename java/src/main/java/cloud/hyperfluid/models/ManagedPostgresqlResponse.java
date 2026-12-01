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

import java.time.OffsetDateTime;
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
public final class ManagedPostgresqlResponse {
    @JsonProperty("archive_interval_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> archiveIntervalSeconds = JsonField.missing();

    @JsonProperty("backup_policy")
    private String backupPolicy;

    @JsonProperty("backup_schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backupSchedule = JsonField.missing();

    @JsonProperty("backup_schedule_suspend")
    private Boolean backupScheduleSuspend;

    @JsonProperty("backup_schedule_target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backupScheduleTarget = JsonField.missing();

    @JsonProperty("conditions")
    private Object conditions;

    @JsonProperty("configuration")
    private String configuration;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("current_primary")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> currentPrimary = JsonField.missing();

    @JsonProperty("database_name")
    private String databaseName;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("earlier_recovery_windows")
    private List<EarlierRecoveryWindow> earlierRecoveryWindows;

    @JsonProperty("engine")
    private String engine;

    @JsonProperty("external_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalEndpoint = JsonField.missing();

    @JsonProperty("first_recoverability_point")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> firstRecoverabilityPoint = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("instances")
    private Integer instances;

    @JsonProperty("last_failed_backup_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastFailedBackupTime = JsonField.missing();

    @JsonProperty("last_successful_backup_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastSuccessfulBackupTime = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("node_tier")
    private String nodeTier;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("placement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadPlacementView> placement = JsonField.missing();

    @JsonProperty("read_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> readEndpoint = JsonField.missing();

    @JsonProperty("ready_instances")
    private Integer readyInstances;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceOrigin> source = JsonField.missing();

    @JsonProperty("storage_size")
    private String storageSize;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("version")
    private String version;

    @JsonProperty("write_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> writeEndpoint = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlResponse() {}

    private ManagedPostgresqlResponse(Builder builder) {
        this.archiveIntervalSeconds = builder.archiveIntervalSeconds;
        this.backupPolicy = builder.backupPolicy;
        this.backupSchedule = builder.backupSchedule;
        this.backupScheduleSuspend = builder.backupScheduleSuspend;
        this.backupScheduleTarget = builder.backupScheduleTarget;
        this.conditions = builder.conditions;
        this.configuration = builder.configuration;
        this.createdAt = builder.createdAt;
        this.currentPrimary = builder.currentPrimary;
        this.databaseName = builder.databaseName;
        this.description = builder.description;
        this.earlierRecoveryWindows = Utils.copyList(builder.earlierRecoveryWindows);
        this.engine = builder.engine;
        this.externalEndpoint = builder.externalEndpoint;
        this.firstRecoverabilityPoint = builder.firstRecoverabilityPoint;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.instances = builder.instances;
        this.lastFailedBackupTime = builder.lastFailedBackupTime;
        this.lastSuccessfulBackupTime = builder.lastSuccessfulBackupTime;
        this.name = builder.name;
        this.nodeTier = builder.nodeTier;
        this.organizationId = builder.organizationId;
        this.phase = builder.phase;
        this.placement = builder.placement;
        this.readEndpoint = builder.readEndpoint;
        this.readyInstances = builder.readyInstances;
        this.slug = builder.slug;
        this.source = builder.source;
        this.storageSize = builder.storageSize;
        this.tags = Utils.copyList(builder.tags);
        this.updatedAt = builder.updatedAt;
        this.version = builder.version;
        this.writeEndpoint = builder.writeEndpoint;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlResponse}.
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
        builder.archiveIntervalSeconds = archiveIntervalSeconds;
        builder.backupPolicy = backupPolicy;
        builder.backupSchedule = backupSchedule;
        builder.backupScheduleSuspend = backupScheduleSuspend;
        builder.backupScheduleTarget = backupScheduleTarget;
        builder.conditions = conditions;
        builder.configuration = configuration;
        builder.createdAt = createdAt;
        builder.currentPrimary = currentPrimary;
        builder.databaseName = databaseName;
        builder.description = description;
        builder.earlierRecoveryWindows = Utils.mutableList(earlierRecoveryWindows);
        builder.engine = engine;
        builder.externalEndpoint = externalEndpoint;
        builder.firstRecoverabilityPoint = firstRecoverabilityPoint;
        builder.harborId = harborId;
        builder.id = id;
        builder.instances = instances;
        builder.lastFailedBackupTime = lastFailedBackupTime;
        builder.lastSuccessfulBackupTime = lastSuccessfulBackupTime;
        builder.name = name;
        builder.nodeTier = nodeTier;
        builder.organizationId = organizationId;
        builder.phase = phase;
        builder.placement = placement;
        builder.readEndpoint = readEndpoint;
        builder.readyInstances = readyInstances;
        builder.slug = slug;
        builder.source = source;
        builder.storageSize = storageSize;
        builder.tags = Utils.mutableList(tags);
        builder.updatedAt = updatedAt;
        builder.version = version;
        builder.writeEndpoint = writeEndpoint;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How long this database may go without shipping a WAL segment, in seconds — its worst-case
     * recovery point objective while idle.
     *
     * <p>This is the value the running cluster is configured with, not the one its spec asks for,
     * so it bounds a point-in-time restore picker on a fact rather than on an assumption. <code>0
     * </code> means no forced segment switch, so nothing bounds the lag on an idle database; <code>
     * null</code> means the platform has nothing to say — the database archives nowhere, or the
     * operator has not reported on it yet.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> archiveIntervalSeconds() {
        return archiveIntervalSeconds.asOptional();
    }

    /**
     * The {@code backup_policy} property.
     *
     * @return the value, never null
     */
    public String backupPolicy() {
        return Utils.required(backupPolicy, "backup_policy");
    }

    /**
     * The {@code backup_schedule} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backupSchedule() {
        return backupSchedule.asOptional();
    }

    /**
     * The {@code backup_schedule_suspend} property.
     *
     * @return the value, never null
     */
    public Boolean backupScheduleSuspend() {
        return Utils.required(backupScheduleSuspend, "backup_schedule_suspend");
    }

    /**
     * The {@code backup_schedule_target} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backupScheduleTarget() {
        return backupScheduleTarget.asOptional();
    }

    /**
     * The {@code conditions} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> conditions() {
        return Optional.ofNullable(conditions);
    }

    /**
     * The {@code configuration} property.
     *
     * @return the value, never null
     */
    public String configuration() {
        return Utils.required(configuration, "configuration");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code current_primary} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currentPrimary() {
        return currentPrimary.asOptional();
    }

    /**
     * The {@code database_name} property.
     *
     * @return the value, never null
     */
    public String databaseName() {
        return Utils.required(databaseName, "database_name");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Archives this database wrote before it moved to another backup target, each restorable to a
     * point inside its span until <code>expires_at</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<EarlierRecoveryWindow>> earlierRecoveryWindows() {
        return Optional.ofNullable(earlierRecoveryWindows);
    }

    /**
     * The {@code engine} property.
     *
     * @return the value, never null
     */
    public String engine() {
        return Utils.required(engine, "engine");
    }

    /**
     * The {@code external_endpoint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalEndpoint() {
        return externalEndpoint.asOptional();
    }

    /**
     * What barman says can actually be restored. All three are <code>null</code> on a database that
     * archives nowhere; <code>first_recoverability_point</code> and <code>
     * last_successful_backup_time</code> are both <code>null</code> on one that archives WAL and
     * has never had a base backup — which is not restorable, however healthy its archiver looks.
     * Right after a move to another target, the last backup is the earlier archive's until the new
     * one has its own.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> firstRecoverabilityPoint() {
        return firstRecoverabilityPoint.asOptional();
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code instances} property.
     *
     * @return the value, never null
     */
    public Integer instances() {
        return Utils.required(instances, "instances");
    }

    /**
     * The {@code last_failed_backup_time} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastFailedBackupTime() {
        return lastFailedBackupTime.asOptional();
    }

    /**
     * The {@code last_successful_backup_time} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastSuccessfulBackupTime() {
        return lastSuccessfulBackupTime.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code node_tier} property.
     *
     * @return the value, never null
     */
    public String nodeTier() {
        return Utils.required(nodeTier, "node_tier");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> phase() {
        return phase.asOptional();
    }

    /**
     * The {@code placement} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadPlacementView> placement() {
        return placement.asOptional();
    }

    /**
     * The {@code read_endpoint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> readEndpoint() {
        return readEndpoint.asOptional();
    }

    /**
     * The {@code ready_instances} property.
     *
     * @return the value, never null
     */
    public Integer readyInstances() {
        return Utils.required(readyInstances, "ready_instances");
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceOrigin> source() {
        return source.asOptional();
    }

    /**
     * The {@code storage_size} property.
     *
     * @return the value, never null
     */
    public String storageSize() {
        return Utils.required(storageSize, "storage_size");
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, never null
     */
    public List<String> tags() {
        return Utils.required(tags, "tags");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * The {@code version} property.
     *
     * @return the value, never null
     */
    public String version() {
        return Utils.required(version, "version");
    }

    /**
     * The {@code write_endpoint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> writeEndpoint() {
        return writeEndpoint.asOptional();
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
        ManagedPostgresqlResponse that = (ManagedPostgresqlResponse) o;
        return Objects.equals(archiveIntervalSeconds, that.archiveIntervalSeconds)
                && Objects.equals(backupPolicy, that.backupPolicy)
                && Objects.equals(backupSchedule, that.backupSchedule)
                && Objects.equals(backupScheduleSuspend, that.backupScheduleSuspend)
                && Objects.equals(backupScheduleTarget, that.backupScheduleTarget)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(configuration, that.configuration)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(currentPrimary, that.currentPrimary)
                && Objects.equals(databaseName, that.databaseName)
                && Objects.equals(description, that.description)
                && Objects.equals(earlierRecoveryWindows, that.earlierRecoveryWindows)
                && Objects.equals(engine, that.engine)
                && Objects.equals(externalEndpoint, that.externalEndpoint)
                && Objects.equals(firstRecoverabilityPoint, that.firstRecoverabilityPoint)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(instances, that.instances)
                && Objects.equals(lastFailedBackupTime, that.lastFailedBackupTime)
                && Objects.equals(lastSuccessfulBackupTime, that.lastSuccessfulBackupTime)
                && Objects.equals(name, that.name)
                && Objects.equals(nodeTier, that.nodeTier)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(phase, that.phase)
                && Objects.equals(placement, that.placement)
                && Objects.equals(readEndpoint, that.readEndpoint)
                && Objects.equals(readyInstances, that.readyInstances)
                && Objects.equals(slug, that.slug)
                && Objects.equals(source, that.source)
                && Objects.equals(storageSize, that.storageSize)
                && Objects.equals(tags, that.tags)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(version, that.version)
                && Objects.equals(writeEndpoint, that.writeEndpoint)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                archiveIntervalSeconds,
                backupPolicy,
                backupSchedule,
                backupScheduleSuspend,
                backupScheduleTarget,
                conditions,
                configuration,
                createdAt,
                currentPrimary,
                databaseName,
                description,
                earlierRecoveryWindows,
                engine,
                externalEndpoint,
                firstRecoverabilityPoint,
                harborId,
                id,
                instances,
                lastFailedBackupTime,
                lastSuccessfulBackupTime,
                name,
                nodeTier,
                organizationId,
                phase,
                placement,
                readEndpoint,
                readyInstances,
                slug,
                source,
                storageSize,
                tags,
                updatedAt,
                version,
                writeEndpoint,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlResponse{"
                + "archiveIntervalSeconds="
                + archiveIntervalSeconds
                + ", backupPolicy="
                + backupPolicy
                + ", backupSchedule="
                + backupSchedule
                + ", backupScheduleSuspend="
                + backupScheduleSuspend
                + ", backupScheduleTarget="
                + backupScheduleTarget
                + ", conditions="
                + conditions
                + ", configuration="
                + configuration
                + ", createdAt="
                + createdAt
                + ", currentPrimary="
                + currentPrimary
                + ", databaseName="
                + databaseName
                + ", description="
                + description
                + ", earlierRecoveryWindows="
                + earlierRecoveryWindows
                + ", engine="
                + engine
                + ", externalEndpoint="
                + externalEndpoint
                + ", firstRecoverabilityPoint="
                + firstRecoverabilityPoint
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", instances="
                + instances
                + ", lastFailedBackupTime="
                + lastFailedBackupTime
                + ", lastSuccessfulBackupTime="
                + lastSuccessfulBackupTime
                + ", name="
                + name
                + ", nodeTier="
                + nodeTier
                + ", organizationId="
                + organizationId
                + ", phase="
                + phase
                + ", placement="
                + placement
                + ", readEndpoint="
                + readEndpoint
                + ", readyInstances="
                + readyInstances
                + ", slug="
                + slug
                + ", source="
                + source
                + ", storageSize="
                + storageSize
                + ", tags="
                + tags
                + ", updatedAt="
                + updatedAt
                + ", version="
                + version
                + ", writeEndpoint="
                + writeEndpoint
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedPostgresqlResponse}. */
    public static final class Builder {
        private JsonField<Integer> archiveIntervalSeconds = JsonField.missing();
        private String backupPolicy;
        private JsonField<String> backupSchedule = JsonField.missing();
        private Boolean backupScheduleSuspend;
        private JsonField<String> backupScheduleTarget = JsonField.missing();
        private Object conditions;
        private String configuration;
        private OffsetDateTime createdAt;
        private JsonField<String> currentPrimary = JsonField.missing();
        private String databaseName;
        private JsonField<String> description = JsonField.missing();
        private List<EarlierRecoveryWindow> earlierRecoveryWindows;
        private String engine;
        private JsonField<String> externalEndpoint = JsonField.missing();
        private JsonField<OffsetDateTime> firstRecoverabilityPoint = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private Integer instances;
        private JsonField<OffsetDateTime> lastFailedBackupTime = JsonField.missing();
        private JsonField<OffsetDateTime> lastSuccessfulBackupTime = JsonField.missing();
        private String name;
        private String nodeTier;
        private UUID organizationId;
        private JsonField<String> phase = JsonField.missing();
        private JsonField<WorkloadPlacementView> placement = JsonField.missing();
        private JsonField<String> readEndpoint = JsonField.missing();
        private Integer readyInstances;
        private String slug;
        private JsonField<ResourceOrigin> source = JsonField.missing();
        private String storageSize;
        private List<String> tags;
        private OffsetDateTime updatedAt;
        private String version;
        private JsonField<String> writeEndpoint = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How long this database may go without shipping a WAL segment, in seconds — its worst-case
         * recovery point objective while idle.
         *
         * <p>This is the value the running cluster is configured with, not the one its spec asks
         * for, so it bounds a point-in-time restore picker on a fact rather than on an assumption.
         * <code>0</code> means no forced segment switch, so nothing bounds the lag on an idle
         * database; <code>null</code> means the platform has nothing to say — the database archives
         * nowhere, or the operator has not reported on it yet.
         *
         * @param archiveIntervalSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder archiveIntervalSeconds(Integer archiveIntervalSeconds) {
            this.archiveIntervalSeconds = JsonField.ofNullable(archiveIntervalSeconds);
            return this;
        }

        /**
         * The {@code backup_policy} property.
         *
         * @param backupPolicy the value
         * @return this builder
         */
        public Builder backupPolicy(String backupPolicy) {
            this.backupPolicy = backupPolicy;
            return this;
        }

        /**
         * The {@code backup_schedule} property.
         *
         * @param backupSchedule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupSchedule(String backupSchedule) {
            this.backupSchedule = JsonField.ofNullable(backupSchedule);
            return this;
        }

        /**
         * The {@code backup_schedule_suspend} property.
         *
         * @param backupScheduleSuspend the value
         * @return this builder
         */
        public Builder backupScheduleSuspend(Boolean backupScheduleSuspend) {
            this.backupScheduleSuspend = backupScheduleSuspend;
            return this;
        }

        /**
         * The {@code backup_schedule_target} property.
         *
         * @param backupScheduleTarget the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupScheduleTarget(String backupScheduleTarget) {
            this.backupScheduleTarget = JsonField.ofNullable(backupScheduleTarget);
            return this;
        }

        /**
         * The {@code conditions} property.
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(Object conditions) {
            this.conditions = conditions;
            return this;
        }

        /**
         * The {@code configuration} property.
         *
         * @param configuration the value
         * @return this builder
         */
        public Builder configuration(String configuration) {
            this.configuration = configuration;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code current_primary} property.
         *
         * @param currentPrimary the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currentPrimary(String currentPrimary) {
            this.currentPrimary = JsonField.ofNullable(currentPrimary);
            return this;
        }

        /**
         * The {@code database_name} property.
         *
         * @param databaseName the value
         * @return this builder
         */
        public Builder databaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Archives this database wrote before it moved to another backup target, each restorable to
         * a point inside its span until <code>expires_at</code>.
         *
         * @param earlierRecoveryWindows the value
         * @return this builder
         */
        public Builder earlierRecoveryWindows(List<EarlierRecoveryWindow> earlierRecoveryWindows) {
            this.earlierRecoveryWindows = Utils.mutableList(earlierRecoveryWindows);
            return this;
        }

        /**
         * Adds an item to {@code earlier_recovery_windows}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEarlierRecoveryWindowsItem(EarlierRecoveryWindow item) {
            if (this.earlierRecoveryWindows == null) {
                this.earlierRecoveryWindows = new ArrayList<>();
            }
            this.earlierRecoveryWindows.add(item);
            return this;
        }

        /**
         * The {@code engine} property.
         *
         * @param engine the value
         * @return this builder
         */
        public Builder engine(String engine) {
            this.engine = engine;
            return this;
        }

        /**
         * The {@code external_endpoint} property.
         *
         * @param externalEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalEndpoint(String externalEndpoint) {
            this.externalEndpoint = JsonField.ofNullable(externalEndpoint);
            return this;
        }

        /**
         * What barman says can actually be restored. All three are <code>null</code> on a database
         * that archives nowhere; <code>first_recoverability_point</code> and <code>
         * last_successful_backup_time</code> are both <code>null</code> on one that archives WAL
         * and has never had a base backup — which is not restorable, however healthy its archiver
         * looks. Right after a move to another target, the last backup is the earlier archive's
         * until the new one has its own.
         *
         * @param firstRecoverabilityPoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder firstRecoverabilityPoint(OffsetDateTime firstRecoverabilityPoint) {
            this.firstRecoverabilityPoint = JsonField.ofNullable(firstRecoverabilityPoint);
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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code instances} property.
         *
         * @param instances the value
         * @return this builder
         */
        public Builder instances(Integer instances) {
            this.instances = instances;
            return this;
        }

        /**
         * The {@code last_failed_backup_time} property.
         *
         * @param lastFailedBackupTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastFailedBackupTime(OffsetDateTime lastFailedBackupTime) {
            this.lastFailedBackupTime = JsonField.ofNullable(lastFailedBackupTime);
            return this;
        }

        /**
         * The {@code last_successful_backup_time} property.
         *
         * @param lastSuccessfulBackupTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSuccessfulBackupTime(OffsetDateTime lastSuccessfulBackupTime) {
            this.lastSuccessfulBackupTime = JsonField.ofNullable(lastSuccessfulBackupTime);
            return this;
        }

        /**
         * The {@code name} property.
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
        public Builder nodeTier(String nodeTier) {
            this.nodeTier = nodeTier;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * The {@code placement} property.
         *
         * @param placement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder placement(WorkloadPlacementView placement) {
            this.placement = JsonField.ofNullable(placement);
            return this;
        }

        /**
         * The {@code read_endpoint} property.
         *
         * @param readEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder readEndpoint(String readEndpoint) {
            this.readEndpoint = JsonField.ofNullable(readEndpoint);
            return this;
        }

        /**
         * The {@code ready_instances} property.
         *
         * @param readyInstances the value
         * @return this builder
         */
        public Builder readyInstances(Integer readyInstances) {
            this.readyInstances = readyInstances;
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder source(ResourceOrigin source) {
            this.source = JsonField.ofNullable(source);
            return this;
        }

        /**
         * The {@code storage_size} property.
         *
         * @param storageSize the value
         * @return this builder
         */
        public Builder storageSize(String storageSize) {
            this.storageSize = storageSize;
            return this;
        }

        /**
         * The {@code tags} property.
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
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * The {@code version} property.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        /**
         * The {@code write_endpoint} property.
         *
         * @param writeEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder writeEndpoint(String writeEndpoint) {
            this.writeEndpoint = JsonField.ofNullable(writeEndpoint);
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
         * The {@code ManagedPostgresqlResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlResponse build() {
            Utils.checkRequired(backupPolicy, "backup_policy");
            Utils.checkRequired(backupScheduleSuspend, "backup_schedule_suspend");
            Utils.checkRequired(configuration, "configuration");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(databaseName, "database_name");
            Utils.checkRequired(engine, "engine");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(instances, "instances");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(nodeTier, "node_tier");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(readyInstances, "ready_instances");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(storageSize, "storage_size");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(version, "version");
            return new ManagedPostgresqlResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlResponse fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlResponse.class);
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
