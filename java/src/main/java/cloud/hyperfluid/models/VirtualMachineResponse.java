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
public final class VirtualMachineResponse {
    @JsonProperty("applied")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VirtualMachineAppliedDto> applied = JsonField.missing();

    @JsonProperty("boot_disk")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bootDisk = JsonField.missing();

    @JsonProperty("boot_order")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> bootOrder = JsonField.missing();

    @JsonProperty("capabilities")
    private Object capabilities;

    @JsonProperty("conditions")
    private Object conditions;

    @JsonProperty("cpu")
    private String cpu;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("desktop")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VirtualMachineDesktopResponse> desktop = JsonField.missing();

    @JsonProperty("disk")
    private String disk;

    @JsonProperty("disks")
    private List<VirtualMachineDiskDto> disks;

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("egress_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("image_key")
    private String imageKey;

    @JsonProperty("image_source_ref")
    private String imageSourceRef;

    @JsonProperty("import_progress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> importProgress = JsonField.missing();

    @JsonProperty("install_media")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InstallMedia> installMedia = JsonField.missing();

    @JsonProperty("ip_address")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ipAddress = JsonField.missing();

    @JsonProperty("media")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<VirtualMachineMediaDto>> media = JsonField.missing();

    @JsonProperty("memory")
    private String memory;

    @JsonProperty("name")
    private String name;

    @JsonProperty("network")
    private VirtualMachineNetworkResponse network;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("pending_restart")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> pendingRestart = JsonField.missing();

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("placement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadPlacementView> placement = JsonField.missing();

    @JsonProperty("port_forward")
    private Boolean portForward;

    @JsonProperty("port_forward_allowed")
    private Boolean portForwardAllowed;

    @JsonProperty("root_disk_released")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> rootDiskReleased = JsonField.missing();

    @JsonProperty("running")
    private Boolean running;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("user_data_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> userDataSecretName = JsonField.missing();

    @JsonProperty("vmi_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> vmiName = JsonField.missing();

    @JsonProperty("volume_backup_enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> volumeBackupEnabled = JsonField.missing();

    @JsonProperty("volume_backup_target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackupTarget = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachineResponse() {}

    private VirtualMachineResponse(Builder builder) {
        this.applied = builder.applied;
        this.bootDisk = builder.bootDisk;
        this.bootOrder = builder.bootOrder.map(Utils::copyList);
        this.capabilities = builder.capabilities;
        this.conditions = builder.conditions;
        this.cpu = builder.cpu;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.desktop = builder.desktop;
        this.disk = builder.disk;
        this.disks = Utils.copyList(builder.disks);
        this.egress = builder.egress;
        this.egressStatus = builder.egressStatus;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.imageKey = builder.imageKey;
        this.imageSourceRef = builder.imageSourceRef;
        this.importProgress = builder.importProgress;
        this.installMedia = builder.installMedia;
        this.ipAddress = builder.ipAddress;
        this.media = builder.media.map(Utils::copyList);
        this.memory = builder.memory;
        this.name = builder.name;
        this.network = builder.network;
        this.organizationId = builder.organizationId;
        this.pendingRestart = builder.pendingRestart;
        this.phase = builder.phase;
        this.placement = builder.placement;
        this.portForward = builder.portForward;
        this.portForwardAllowed = builder.portForwardAllowed;
        this.rootDiskReleased = builder.rootDiskReleased;
        this.running = builder.running;
        this.slug = builder.slug;
        this.tags = Utils.copyList(builder.tags);
        this.updatedAt = builder.updatedAt;
        this.userDataSecretName = builder.userDataSecretName;
        this.vmiName = builder.vmiName;
        this.volumeBackupEnabled = builder.volumeBackupEnabled;
        this.volumeBackupTarget = builder.volumeBackupTarget;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachineResponse}.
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
        builder.applied = applied;
        builder.bootDisk = bootDisk;
        builder.bootOrder = bootOrder.map(Utils::mutableList);
        builder.capabilities = capabilities;
        builder.conditions = conditions;
        builder.cpu = cpu;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.desktop = desktop;
        builder.disk = disk;
        builder.disks = Utils.mutableList(disks);
        builder.egress = egress;
        builder.egressStatus = egressStatus;
        builder.harborId = harborId;
        builder.id = id;
        builder.imageKey = imageKey;
        builder.imageSourceRef = imageSourceRef;
        builder.importProgress = importProgress;
        builder.installMedia = installMedia;
        builder.ipAddress = ipAddress;
        builder.media = media.map(Utils::mutableList);
        builder.memory = memory;
        builder.name = name;
        builder.network = network;
        builder.organizationId = organizationId;
        builder.pendingRestart = pendingRestart;
        builder.phase = phase;
        builder.placement = placement;
        builder.portForward = portForward;
        builder.portForwardAllowed = portForwardAllowed;
        builder.rootDiskReleased = rootDiskReleased;
        builder.running = running;
        builder.slug = slug;
        builder.tags = Utils.mutableList(tags);
        builder.updatedAt = updatedAt;
        builder.userDataSecretName = userDataSecretName;
        builder.vmiName = vmiName;
        builder.volumeBackupEnabled = volumeBackupEnabled;
        builder.volumeBackupTarget = volumeBackupTarget;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code applied} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VirtualMachineAppliedDto> applied() {
        return applied.asOptional();
    }

    /**
     * The volume the virtual machine asks to boot from instead of its root disk (<code>
     * spec.bootDisk</code>), applied at the next restart. Set by the single-VM read only; absent
     * means the root disk.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bootDisk() {
        return bootDisk.asOptional();
    }

    /**
     * The boot order the virtual machine asks for (<code>spec.bootOrder</code>), applied at the
     * next restart. Set by the single-VM read only; absent means the built-in order.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> bootOrder() {
        return bootOrder.asOptional();
    }

    /**
     * Observed guest capabilities: which consoles are attached, whether the guest agent is
     * connected, and the guest OS when it reports one. Absent until the platform has seen a <code>
     * VirtualMachineInstance</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> capabilities() {
        return Optional.ofNullable(capabilities);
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
     * The {@code cpu} property.
     *
     * @return the value, never null
     */
    public String cpu() {
        return Utils.required(cpu, "cpu");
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
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code desktop} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VirtualMachineDesktopResponse> desktop() {
        return desktop.asOptional();
    }

    /**
     * The {@code disk} property.
     *
     * @return the value, never null
     */
    public String disk() {
        return Utils.required(disk, "disk");
    }

    /**
     * The volumes attached as extra disks, in the order the platform reports them. Always present:
     * a VM with no data disk has an empty list.
     *
     * @return the value, never null
     */
    public List<VirtualMachineDiskDto> disks() {
        return Utils.required(disks, "disks");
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
     * The {@code image_key} property.
     *
     * @return the value, never null
     */
    public String imageKey() {
        return Utils.required(imageKey, "image_key");
    }

    /**
     * The {@code image_source_ref} property.
     *
     * @return the value, never null
     */
    public String imageSourceRef() {
        return Utils.required(imageSourceRef, "image_source_ref");
    }

    /**
     * Percentage of the root disk imported so far; present only while the import runs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> importProgress() {
        return importProgress.asOptional();
    }

    /**
     * The {@code install_media} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InstallMedia> installMedia() {
        return installMedia.asOptional();
    }

    /**
     * The {@code ip_address} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ipAddress() {
        return ipAddress.asOptional();
    }

    /**
     * The ISO images the virtual machine asks for as CD-ROMs (<code>spec.media</code>), applied at
     * the next restart. Set by the single-VM read only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<VirtualMachineMediaDto>> media() {
        return media.asOptional();
    }

    /**
     * The {@code memory} property.
     *
     * @return the value, never null
     */
    public String memory() {
        return Utils.required(memory, "memory");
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
     * The {@code network} property.
     *
     * @return the value, never null
     */
    public VirtualMachineNetworkResponse network() {
        return Utils.required(network, "network");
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
     * Whether the virtual machine has changes only a restart applies (its <code>RestartRequired
     * </code> condition is True; the reason says which kind). Absent from an older console.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> pendingRestart() {
        return pendingRestart.asOptional();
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
     * Whether the owner turned port forwarding on for this VM (<code>spec.portForward</code>), as
     * the platform last reported it. Tunnels open only while the platform's rules allow them too.
     * Absent reads as off.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> portForward() {
        return Optional.ofNullable(portForward);
    }

    /**
     * Whether the platform allows port forwarding for this VM's organization: the effective <code>
     * virtual_machines_port_forward</code> security rule, which folds in the platform-wide <code>
     * port_forward</code> rule and the availability. Off means a platform administrator must allow
     * it before the owner's flag (<code>port_forward</code>) can take effect. Read-only, never
     * accepted as input. An older console does not send it.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> portForwardAllowed() {
        return Optional.ofNullable(portForwardAllowed);
    }

    /**
     * Whether the root disk was handed over to a volume (<code>spec.rootDisk.released</code>). Set
     * by the single-VM read only; absent means the virtual machine still owns its root disk.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> rootDiskReleased() {
        return rootDiskReleased.asOptional();
    }

    /**
     * The {@code running} property.
     *
     * @return the value, never null
     */
    public Boolean running() {
        return Utils.required(running, "running");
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
     * The {@code user_data_secret_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> userDataSecretName() {
        return userDataSecretName.asOptional();
    }

    /**
     * The {@code vmi_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> vmiName() {
        return vmiName.asOptional();
    }

    /**
     * Whether the root disk is backed up (<code>spec.volumeBackup</code>). Set by the single-VM
     * read only; <code>null</code> elsewhere or when the resource could not be read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> volumeBackupEnabled() {
        return volumeBackupEnabled.asOptional();
    }

    /**
     * The backup target (its name) the root disk's points go to, <code>null</code> for the
     * platform's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeBackupTarget() {
        return volumeBackupTarget.asOptional();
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
        VirtualMachineResponse that = (VirtualMachineResponse) o;
        return Objects.equals(applied, that.applied)
                && Objects.equals(bootDisk, that.bootDisk)
                && Objects.equals(bootOrder, that.bootOrder)
                && Objects.equals(capabilities, that.capabilities)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(cpu, that.cpu)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(desktop, that.desktop)
                && Objects.equals(disk, that.disk)
                && Objects.equals(disks, that.disks)
                && Objects.equals(egress, that.egress)
                && Objects.equals(egressStatus, that.egressStatus)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(imageKey, that.imageKey)
                && Objects.equals(imageSourceRef, that.imageSourceRef)
                && Objects.equals(importProgress, that.importProgress)
                && Objects.equals(installMedia, that.installMedia)
                && Objects.equals(ipAddress, that.ipAddress)
                && Objects.equals(media, that.media)
                && Objects.equals(memory, that.memory)
                && Objects.equals(name, that.name)
                && Objects.equals(network, that.network)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(pendingRestart, that.pendingRestart)
                && Objects.equals(phase, that.phase)
                && Objects.equals(placement, that.placement)
                && Objects.equals(portForward, that.portForward)
                && Objects.equals(portForwardAllowed, that.portForwardAllowed)
                && Objects.equals(rootDiskReleased, that.rootDiskReleased)
                && Objects.equals(running, that.running)
                && Objects.equals(slug, that.slug)
                && Objects.equals(tags, that.tags)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(userDataSecretName, that.userDataSecretName)
                && Objects.equals(vmiName, that.vmiName)
                && Objects.equals(volumeBackupEnabled, that.volumeBackupEnabled)
                && Objects.equals(volumeBackupTarget, that.volumeBackupTarget)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                applied,
                bootDisk,
                bootOrder,
                capabilities,
                conditions,
                cpu,
                createdAt,
                description,
                desktop,
                disk,
                disks,
                egress,
                egressStatus,
                harborId,
                id,
                imageKey,
                imageSourceRef,
                importProgress,
                installMedia,
                ipAddress,
                media,
                memory,
                name,
                network,
                organizationId,
                pendingRestart,
                phase,
                placement,
                portForward,
                portForwardAllowed,
                rootDiskReleased,
                running,
                slug,
                tags,
                updatedAt,
                userDataSecretName,
                vmiName,
                volumeBackupEnabled,
                volumeBackupTarget,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachineResponse{"
                + "applied="
                + applied
                + ", bootDisk="
                + bootDisk
                + ", bootOrder="
                + bootOrder
                + ", capabilities="
                + capabilities
                + ", conditions="
                + conditions
                + ", cpu="
                + cpu
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", desktop="
                + desktop
                + ", disk="
                + disk
                + ", disks="
                + disks
                + ", egress="
                + egress
                + ", egressStatus="
                + egressStatus
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", imageKey="
                + imageKey
                + ", imageSourceRef="
                + imageSourceRef
                + ", importProgress="
                + importProgress
                + ", installMedia="
                + installMedia
                + ", ipAddress="
                + ipAddress
                + ", media="
                + media
                + ", memory="
                + memory
                + ", name="
                + name
                + ", network="
                + network
                + ", organizationId="
                + organizationId
                + ", pendingRestart="
                + pendingRestart
                + ", phase="
                + phase
                + ", placement="
                + placement
                + ", portForward="
                + portForward
                + ", portForwardAllowed="
                + portForwardAllowed
                + ", rootDiskReleased="
                + rootDiskReleased
                + ", running="
                + running
                + ", slug="
                + slug
                + ", tags="
                + tags
                + ", updatedAt="
                + updatedAt
                + ", userDataSecretName="
                + userDataSecretName
                + ", vmiName="
                + vmiName
                + ", volumeBackupEnabled="
                + volumeBackupEnabled
                + ", volumeBackupTarget="
                + volumeBackupTarget
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachineResponse}. */
    public static final class Builder {
        private JsonField<VirtualMachineAppliedDto> applied = JsonField.missing();
        private JsonField<String> bootDisk = JsonField.missing();
        private JsonField<List<String>> bootOrder = JsonField.missing();
        private Object capabilities;
        private Object conditions;
        private String cpu;
        private OffsetDateTime createdAt;
        private JsonField<String> description = JsonField.missing();
        private JsonField<VirtualMachineDesktopResponse> desktop = JsonField.missing();
        private String disk;
        private List<VirtualMachineDiskDto> disks;
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private String imageKey;
        private String imageSourceRef;
        private JsonField<Integer> importProgress = JsonField.missing();
        private JsonField<InstallMedia> installMedia = JsonField.missing();
        private JsonField<String> ipAddress = JsonField.missing();
        private JsonField<List<VirtualMachineMediaDto>> media = JsonField.missing();
        private String memory;
        private String name;
        private VirtualMachineNetworkResponse network;
        private UUID organizationId;
        private JsonField<Boolean> pendingRestart = JsonField.missing();
        private JsonField<String> phase = JsonField.missing();
        private JsonField<WorkloadPlacementView> placement = JsonField.missing();
        private Boolean portForward;
        private Boolean portForwardAllowed;
        private JsonField<Boolean> rootDiskReleased = JsonField.missing();
        private Boolean running;
        private String slug;
        private List<String> tags;
        private OffsetDateTime updatedAt;
        private JsonField<String> userDataSecretName = JsonField.missing();
        private JsonField<String> vmiName = JsonField.missing();
        private JsonField<Boolean> volumeBackupEnabled = JsonField.missing();
        private JsonField<String> volumeBackupTarget = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code applied} property.
         *
         * @param applied the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder applied(VirtualMachineAppliedDto applied) {
            this.applied = JsonField.ofNullable(applied);
            return this;
        }

        /**
         * The volume the virtual machine asks to boot from instead of its root disk (<code>
         * spec.bootDisk</code>), applied at the next restart. Set by the single-VM read only;
         * absent means the root disk.
         *
         * @param bootDisk the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bootDisk(String bootDisk) {
            this.bootDisk = JsonField.ofNullable(bootDisk);
            return this;
        }

        /**
         * The boot order the virtual machine asks for (<code>spec.bootOrder</code>), applied at the
         * next restart. Set by the single-VM read only; absent means the built-in order.
         *
         * @param bootOrder the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bootOrder(List<String> bootOrder) {
            this.bootOrder = JsonField.ofNullable(Utils.mutableList(bootOrder));
            return this;
        }

        /**
         * Adds an item to {@code boot_order}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBootOrderItem(String item) {
            List<String> items = this.bootOrder.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.bootOrder = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Observed guest capabilities: which consoles are attached, whether the guest agent is
         * connected, and the guest OS when it reports one. Absent until the platform has seen a
         * <code>VirtualMachineInstance</code>.
         *
         * @param capabilities the value
         * @return this builder
         */
        public Builder capabilities(Object capabilities) {
            this.capabilities = capabilities;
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
         * The {@code cpu} property.
         *
         * @param cpu the value
         * @return this builder
         */
        public Builder cpu(String cpu) {
            this.cpu = cpu;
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
         * The {@code desktop} property.
         *
         * @param desktop the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder desktop(VirtualMachineDesktopResponse desktop) {
            this.desktop = JsonField.ofNullable(desktop);
            return this;
        }

        /**
         * The {@code disk} property.
         *
         * @param disk the value
         * @return this builder
         */
        public Builder disk(String disk) {
            this.disk = disk;
            return this;
        }

        /**
         * The volumes attached as extra disks, in the order the platform reports them. Always
         * present: a VM with no data disk has an empty list.
         *
         * @param disks the value
         * @return this builder
         */
        public Builder disks(List<VirtualMachineDiskDto> disks) {
            this.disks = Utils.mutableList(disks);
            return this;
        }

        /**
         * Adds an item to {@code disks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDisksItem(VirtualMachineDiskDto item) {
            if (this.disks == null) {
                this.disks = new ArrayList<>();
            }
            this.disks.add(item);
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
         * The {@code image_key} property.
         *
         * @param imageKey the value
         * @return this builder
         */
        public Builder imageKey(String imageKey) {
            this.imageKey = imageKey;
            return this;
        }

        /**
         * The {@code image_source_ref} property.
         *
         * @param imageSourceRef the value
         * @return this builder
         */
        public Builder imageSourceRef(String imageSourceRef) {
            this.imageSourceRef = imageSourceRef;
            return this;
        }

        /**
         * Percentage of the root disk imported so far; present only while the import runs.
         *
         * @param importProgress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder importProgress(Integer importProgress) {
            this.importProgress = JsonField.ofNullable(importProgress);
            return this;
        }

        /**
         * The {@code install_media} property.
         *
         * @param installMedia the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder installMedia(InstallMedia installMedia) {
            this.installMedia = JsonField.ofNullable(installMedia);
            return this;
        }

        /**
         * The {@code ip_address} property.
         *
         * @param ipAddress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ipAddress(String ipAddress) {
            this.ipAddress = JsonField.ofNullable(ipAddress);
            return this;
        }

        /**
         * The ISO images the virtual machine asks for as CD-ROMs (<code>spec.media</code>), applied
         * at the next restart. Set by the single-VM read only.
         *
         * @param media the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder media(List<VirtualMachineMediaDto> media) {
            this.media = JsonField.ofNullable(Utils.mutableList(media));
            return this;
        }

        /**
         * Adds an item to {@code media}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMediaItem(VirtualMachineMediaDto item) {
            List<VirtualMachineMediaDto> items = this.media.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.media = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code memory} property.
         *
         * @param memory the value
         * @return this builder
         */
        public Builder memory(String memory) {
            this.memory = memory;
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
         * The {@code network} property.
         *
         * @param network the value
         * @return this builder
         */
        public Builder network(VirtualMachineNetworkResponse network) {
            this.network = network;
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
         * Whether the virtual machine has changes only a restart applies (its <code>RestartRequired
         * </code> condition is True; the reason says which kind). Absent from an older console.
         *
         * @param pendingRestart the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pendingRestart(Boolean pendingRestart) {
            this.pendingRestart = JsonField.ofNullable(pendingRestart);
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
         * Whether the owner turned port forwarding on for this VM (<code>spec.portForward</code>),
         * as the platform last reported it. Tunnels open only while the platform's rules allow them
         * too. Absent reads as off.
         *
         * @param portForward the value
         * @return this builder
         */
        public Builder portForward(Boolean portForward) {
            this.portForward = portForward;
            return this;
        }

        /**
         * Whether the platform allows port forwarding for this VM's organization: the effective
         * <code>virtual_machines_port_forward</code> security rule, which folds in the
         * platform-wide <code>port_forward</code> rule and the availability. Off means a platform
         * administrator must allow it before the owner's flag (<code>port_forward</code>) can take
         * effect. Read-only, never accepted as input. An older console does not send it.
         *
         * @param portForwardAllowed the value
         * @return this builder
         */
        public Builder portForwardAllowed(Boolean portForwardAllowed) {
            this.portForwardAllowed = portForwardAllowed;
            return this;
        }

        /**
         * Whether the root disk was handed over to a volume (<code>spec.rootDisk.released</code>).
         * Set by the single-VM read only; absent means the virtual machine still owns its root
         * disk.
         *
         * @param rootDiskReleased the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rootDiskReleased(Boolean rootDiskReleased) {
            this.rootDiskReleased = JsonField.ofNullable(rootDiskReleased);
            return this;
        }

        /**
         * The {@code running} property.
         *
         * @param running the value
         * @return this builder
         */
        public Builder running(Boolean running) {
            this.running = running;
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
         * The {@code user_data_secret_name} property.
         *
         * @param userDataSecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userDataSecretName(String userDataSecretName) {
            this.userDataSecretName = JsonField.ofNullable(userDataSecretName);
            return this;
        }

        /**
         * The {@code vmi_name} property.
         *
         * @param vmiName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder vmiName(String vmiName) {
            this.vmiName = JsonField.ofNullable(vmiName);
            return this;
        }

        /**
         * Whether the root disk is backed up (<code>spec.volumeBackup</code>). Set by the single-VM
         * read only; <code>null</code> elsewhere or when the resource could not be read.
         *
         * @param volumeBackupEnabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackupEnabled(Boolean volumeBackupEnabled) {
            this.volumeBackupEnabled = JsonField.ofNullable(volumeBackupEnabled);
            return this;
        }

        /**
         * The backup target (its name) the root disk's points go to, <code>null</code> for the
         * platform's.
         *
         * @param volumeBackupTarget the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackupTarget(String volumeBackupTarget) {
            this.volumeBackupTarget = JsonField.ofNullable(volumeBackupTarget);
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
         * The {@code VirtualMachineResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachineResponse build() {
            Utils.checkRequired(cpu, "cpu");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(disk, "disk");
            Utils.checkRequired(disks, "disks");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(imageKey, "image_key");
            Utils.checkRequired(imageSourceRef, "image_source_ref");
            Utils.checkRequired(memory, "memory");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(network, "network");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(running, "running");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(updatedAt, "updated_at");
            return new VirtualMachineResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachineResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachineResponse fromJson(String json) {
        return Utils.parse(json, VirtualMachineResponse.class);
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
