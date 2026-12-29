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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ManagedPostgresqlCrdSpecResponse {
    @JsonProperty("backup_retention")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backupRetention = JsonField.missing();

    @JsonProperty("backup_schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backupSchedule = JsonField.missing();

    @JsonProperty("cpu_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuLimit = JsonField.missing();

    @JsonProperty("cpu_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuRequest = JsonField.missing();

    @JsonProperty("effective_volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("egress_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();

    @JsonProperty("enable_superuser_access")
    private Boolean enableSuperuserAccess;

    @JsonProperty("engine")
    private String engine;

    @JsonProperty("expose_to_internet")
    private Boolean exposeToInternet;

    @JsonProperty("has_backup")
    private Boolean hasBackup;

    @JsonProperty("has_backup_target")
    private Boolean hasBackupTarget;

    @JsonProperty("has_pooler")
    private Boolean hasPooler;

    @JsonProperty("instances")
    private Integer instances;

    @JsonProperty("memory_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryLimit = JsonField.missing();

    @JsonProperty("memory_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryRequest = JsonField.missing();

    @JsonProperty("placement_group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> placementGroup = JsonField.missing();

    @JsonProperty("platform_placed")
    private Boolean platformPlaced;

    @JsonProperty("port_forward")
    private Boolean portForward;

    @JsonProperty("port_forward_allowed")
    private Boolean portForwardAllowed;

    @JsonProperty("storage_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> storageClass = JsonField.missing();

    @JsonProperty("storage_size")
    private String storageSize;

    @JsonProperty("version")
    private String version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlCrdSpecResponse() {}

    private ManagedPostgresqlCrdSpecResponse(Builder builder) {
        this.backupRetention = builder.backupRetention;
        this.backupSchedule = builder.backupSchedule;
        this.cpuLimit = builder.cpuLimit;
        this.cpuRequest = builder.cpuRequest;
        this.effectiveVolumeBackend = builder.effectiveVolumeBackend;
        this.egress = builder.egress;
        this.egressStatus = builder.egressStatus;
        this.enableSuperuserAccess = builder.enableSuperuserAccess;
        this.engine = builder.engine;
        this.exposeToInternet = builder.exposeToInternet;
        this.hasBackup = builder.hasBackup;
        this.hasBackupTarget = builder.hasBackupTarget;
        this.hasPooler = builder.hasPooler;
        this.instances = builder.instances;
        this.memoryLimit = builder.memoryLimit;
        this.memoryRequest = builder.memoryRequest;
        this.placementGroup = builder.placementGroup;
        this.platformPlaced = builder.platformPlaced;
        this.portForward = builder.portForward;
        this.portForwardAllowed = builder.portForwardAllowed;
        this.storageClass = builder.storageClass;
        this.storageSize = builder.storageSize;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlCrdSpecResponse}.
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
        builder.backupRetention = backupRetention;
        builder.backupSchedule = backupSchedule;
        builder.cpuLimit = cpuLimit;
        builder.cpuRequest = cpuRequest;
        builder.effectiveVolumeBackend = effectiveVolumeBackend;
        builder.egress = egress;
        builder.egressStatus = egressStatus;
        builder.enableSuperuserAccess = enableSuperuserAccess;
        builder.engine = engine;
        builder.exposeToInternet = exposeToInternet;
        builder.hasBackup = hasBackup;
        builder.hasBackupTarget = hasBackupTarget;
        builder.hasPooler = hasPooler;
        builder.instances = instances;
        builder.memoryLimit = memoryLimit;
        builder.memoryRequest = memoryRequest;
        builder.placementGroup = placementGroup;
        builder.platformPlaced = platformPlaced;
        builder.portForward = portForward;
        builder.portForwardAllowed = portForwardAllowed;
        builder.storageClass = storageClass;
        builder.storageSize = storageSize;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code backup_retention} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backupRetention() {
        return backupRetention.asOptional();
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
     * The {@code cpu_limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpuLimit() {
        return cpuLimit.asOptional();
    }

    /**
     * The {@code cpu_request} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpuRequest() {
        return cpuRequest.asOptional();
    }

    /**
     * The {@code effective_volume_backend} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EffectiveVolumeBackend> effectiveVolumeBackend() {
        return effectiveVolumeBackend.asOptional();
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
     * The {@code egress_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgressStatus> egressStatus() {
        return egressStatus.asOptional();
    }

    /**
     * The {@code enable_superuser_access} property.
     *
     * @return the value, never null
     */
    public Boolean enableSuperuserAccess() {
        return Utils.required(enableSuperuserAccess, "enable_superuser_access");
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
     * The {@code expose_to_internet} property.
     *
     * @return the value, never null
     */
    public Boolean exposeToInternet() {
        return Utils.required(exposeToInternet, "expose_to_internet");
    }

    /**
     * The {@code has_backup} property.
     *
     * @return the value, never null
     */
    public Boolean hasBackup() {
        return Utils.required(hasBackup, "has_backup");
    }

    /**
     * Whether the database archives somewhere: its <code>spec.backupTarget</code>, or the target
     * the platform placed it on. Without one, no backup can run.
     *
     * @return the value, never null
     */
    public Boolean hasBackupTarget() {
        return Utils.required(hasBackupTarget, "has_backup_target");
    }

    /**
     * The {@code has_pooler} property.
     *
     * @return the value, never null
     */
    public Boolean hasPooler() {
        return Utils.required(hasPooler, "has_pooler");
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
     * The {@code memory_limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memoryLimit() {
        return memoryLimit.asOptional();
    }

    /**
     * The {@code memory_request} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memoryRequest() {
        return memoryRequest.asOptional();
    }

    /**
     * The placement group the owner chose, <code>spec.placementGroup</code>. Absent: the database
     * takes the defaults (where it runs is in the instance's <code>placement</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> placementGroup() {
        return placementGroup.asOptional();
    }

    /**
     * The platform chooses its backup target (<code>spec.backupPlacement:
     * platform</code>), whether or not it has placed it on one yet.
     *
     * @return the value, never null
     */
    public Boolean platformPlaced() {
        return Utils.required(platformPlaced, "platform_placed");
    }

    /**
     * <code>spec.portForward</code> is on, so principals holding <code>
     * managed_postgresql:port_forward</code> on this database may open <code>hfctl port-forward
     * </code> tunnels to its PostgreSQL port. <code>false</code> when the owner never set it.
     * Absent (an older console) reads as off.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> portForward() {
        return Optional.ofNullable(portForward);
    }

    /**
     * Whether the effective <code>managed_postgresql_port_forward</code> security rule lets the
     * flag take effect for this organization (it folds in the platform-wide <code>port_forward
     * </code> rule and the availability). Off means port forwarding is disabled by the platform
     * administrator, whatever <code>port_forward</code> says. Read-only, never accepted as input.
     * An older console does not send it.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> portForwardAllowed() {
        return Optional.ofNullable(portForwardAllowed);
    }

    /**
     * The {@code storage_class} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> storageClass() {
        return storageClass.asOptional();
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
     * The {@code version} property.
     *
     * @return the value, never null
     */
    public String version() {
        return Utils.required(version, "version");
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
        ManagedPostgresqlCrdSpecResponse that = (ManagedPostgresqlCrdSpecResponse) o;
        return Objects.equals(backupRetention, that.backupRetention)
                && Objects.equals(backupSchedule, that.backupSchedule)
                && Objects.equals(cpuLimit, that.cpuLimit)
                && Objects.equals(cpuRequest, that.cpuRequest)
                && Objects.equals(effectiveVolumeBackend, that.effectiveVolumeBackend)
                && Objects.equals(egress, that.egress)
                && Objects.equals(egressStatus, that.egressStatus)
                && Objects.equals(enableSuperuserAccess, that.enableSuperuserAccess)
                && Objects.equals(engine, that.engine)
                && Objects.equals(exposeToInternet, that.exposeToInternet)
                && Objects.equals(hasBackup, that.hasBackup)
                && Objects.equals(hasBackupTarget, that.hasBackupTarget)
                && Objects.equals(hasPooler, that.hasPooler)
                && Objects.equals(instances, that.instances)
                && Objects.equals(memoryLimit, that.memoryLimit)
                && Objects.equals(memoryRequest, that.memoryRequest)
                && Objects.equals(placementGroup, that.placementGroup)
                && Objects.equals(platformPlaced, that.platformPlaced)
                && Objects.equals(portForward, that.portForward)
                && Objects.equals(portForwardAllowed, that.portForwardAllowed)
                && Objects.equals(storageClass, that.storageClass)
                && Objects.equals(storageSize, that.storageSize)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backupRetention,
                backupSchedule,
                cpuLimit,
                cpuRequest,
                effectiveVolumeBackend,
                egress,
                egressStatus,
                enableSuperuserAccess,
                engine,
                exposeToInternet,
                hasBackup,
                hasBackupTarget,
                hasPooler,
                instances,
                memoryLimit,
                memoryRequest,
                placementGroup,
                platformPlaced,
                portForward,
                portForwardAllowed,
                storageClass,
                storageSize,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlCrdSpecResponse{"
                + "backupRetention="
                + backupRetention
                + ", backupSchedule="
                + backupSchedule
                + ", cpuLimit="
                + cpuLimit
                + ", cpuRequest="
                + cpuRequest
                + ", effectiveVolumeBackend="
                + effectiveVolumeBackend
                + ", egress="
                + egress
                + ", egressStatus="
                + egressStatus
                + ", enableSuperuserAccess="
                + enableSuperuserAccess
                + ", engine="
                + engine
                + ", exposeToInternet="
                + exposeToInternet
                + ", hasBackup="
                + hasBackup
                + ", hasBackupTarget="
                + hasBackupTarget
                + ", hasPooler="
                + hasPooler
                + ", instances="
                + instances
                + ", memoryLimit="
                + memoryLimit
                + ", memoryRequest="
                + memoryRequest
                + ", placementGroup="
                + placementGroup
                + ", platformPlaced="
                + platformPlaced
                + ", portForward="
                + portForward
                + ", portForwardAllowed="
                + portForwardAllowed
                + ", storageClass="
                + storageClass
                + ", storageSize="
                + storageSize
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedPostgresqlCrdSpecResponse}. */
    public static final class Builder {
        private JsonField<String> backupRetention = JsonField.missing();
        private JsonField<String> backupSchedule = JsonField.missing();
        private JsonField<String> cpuLimit = JsonField.missing();
        private JsonField<String> cpuRequest = JsonField.missing();
        private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();
        private Boolean enableSuperuserAccess;
        private String engine;
        private Boolean exposeToInternet;
        private Boolean hasBackup;
        private Boolean hasBackupTarget;
        private Boolean hasPooler;
        private Integer instances;
        private JsonField<String> memoryLimit = JsonField.missing();
        private JsonField<String> memoryRequest = JsonField.missing();
        private JsonField<String> placementGroup = JsonField.missing();
        private Boolean platformPlaced;
        private Boolean portForward;
        private Boolean portForwardAllowed;
        private JsonField<String> storageClass = JsonField.missing();
        private String storageSize;
        private String version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code backup_retention} property.
         *
         * @param backupRetention the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupRetention(String backupRetention) {
            this.backupRetention = JsonField.ofNullable(backupRetention);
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
         * The {@code cpu_limit} property.
         *
         * @param cpuLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuLimit(String cpuLimit) {
            this.cpuLimit = JsonField.ofNullable(cpuLimit);
            return this;
        }

        /**
         * The {@code cpu_request} property.
         *
         * @param cpuRequest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuRequest(String cpuRequest) {
            this.cpuRequest = JsonField.ofNullable(cpuRequest);
            return this;
        }

        /**
         * The {@code effective_volume_backend} property.
         *
         * @param effectiveVolumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveVolumeBackend(EffectiveVolumeBackend effectiveVolumeBackend) {
            this.effectiveVolumeBackend = JsonField.ofNullable(effectiveVolumeBackend);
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
         * The {@code egress_status} property.
         *
         * @param egressStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egressStatus(WorkloadEgressStatus egressStatus) {
            this.egressStatus = JsonField.ofNullable(egressStatus);
            return this;
        }

        /**
         * The {@code enable_superuser_access} property.
         *
         * @param enableSuperuserAccess the value
         * @return this builder
         */
        public Builder enableSuperuserAccess(Boolean enableSuperuserAccess) {
            this.enableSuperuserAccess = enableSuperuserAccess;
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
         * The {@code expose_to_internet} property.
         *
         * @param exposeToInternet the value
         * @return this builder
         */
        public Builder exposeToInternet(Boolean exposeToInternet) {
            this.exposeToInternet = exposeToInternet;
            return this;
        }

        /**
         * The {@code has_backup} property.
         *
         * @param hasBackup the value
         * @return this builder
         */
        public Builder hasBackup(Boolean hasBackup) {
            this.hasBackup = hasBackup;
            return this;
        }

        /**
         * Whether the database archives somewhere: its <code>spec.backupTarget</code>, or the
         * target the platform placed it on. Without one, no backup can run.
         *
         * @param hasBackupTarget the value
         * @return this builder
         */
        public Builder hasBackupTarget(Boolean hasBackupTarget) {
            this.hasBackupTarget = hasBackupTarget;
            return this;
        }

        /**
         * The {@code has_pooler} property.
         *
         * @param hasPooler the value
         * @return this builder
         */
        public Builder hasPooler(Boolean hasPooler) {
            this.hasPooler = hasPooler;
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
         * The {@code memory_limit} property.
         *
         * @param memoryLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryLimit(String memoryLimit) {
            this.memoryLimit = JsonField.ofNullable(memoryLimit);
            return this;
        }

        /**
         * The {@code memory_request} property.
         *
         * @param memoryRequest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryRequest(String memoryRequest) {
            this.memoryRequest = JsonField.ofNullable(memoryRequest);
            return this;
        }

        /**
         * The placement group the owner chose, <code>spec.placementGroup</code>. Absent: the
         * database takes the defaults (where it runs is in the instance's <code>placement</code>).
         *
         * @param placementGroup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder placementGroup(String placementGroup) {
            this.placementGroup = JsonField.ofNullable(placementGroup);
            return this;
        }

        /**
         * The platform chooses its backup target (<code>spec.backupPlacement:
         * platform</code>), whether or not it has placed it on one yet.
         *
         * @param platformPlaced the value
         * @return this builder
         */
        public Builder platformPlaced(Boolean platformPlaced) {
            this.platformPlaced = platformPlaced;
            return this;
        }

        /**
         * <code>spec.portForward</code> is on, so principals holding <code>
         * managed_postgresql:port_forward</code> on this database may open <code>hfctl port-forward
         * </code> tunnels to its PostgreSQL port. <code>false</code> when the owner never set it.
         * Absent (an older console) reads as off.
         *
         * @param portForward the value
         * @return this builder
         */
        public Builder portForward(Boolean portForward) {
            this.portForward = portForward;
            return this;
        }

        /**
         * Whether the effective <code>managed_postgresql_port_forward</code> security rule lets the
         * flag take effect for this organization (it folds in the platform-wide <code>port_forward
         * </code> rule and the availability). Off means port forwarding is disabled by the platform
         * administrator, whatever <code>port_forward</code> says. Read-only, never accepted as
         * input. An older console does not send it.
         *
         * @param portForwardAllowed the value
         * @return this builder
         */
        public Builder portForwardAllowed(Boolean portForwardAllowed) {
            this.portForwardAllowed = portForwardAllowed;
            return this;
        }

        /**
         * The {@code storage_class} property.
         *
         * @param storageClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageClass(String storageClass) {
            this.storageClass = JsonField.ofNullable(storageClass);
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
         * The {@code ManagedPostgresqlCrdSpecResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlCrdSpecResponse build() {
            Utils.checkRequired(enableSuperuserAccess, "enable_superuser_access");
            Utils.checkRequired(engine, "engine");
            Utils.checkRequired(exposeToInternet, "expose_to_internet");
            Utils.checkRequired(hasBackup, "has_backup");
            Utils.checkRequired(hasBackupTarget, "has_backup_target");
            Utils.checkRequired(hasPooler, "has_pooler");
            Utils.checkRequired(instances, "instances");
            Utils.checkRequired(platformPlaced, "platform_placed");
            Utils.checkRequired(storageSize, "storage_size");
            Utils.checkRequired(version, "version");
            return new ManagedPostgresqlCrdSpecResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlCrdSpecResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlCrdSpecResponse fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlCrdSpecResponse.class);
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
