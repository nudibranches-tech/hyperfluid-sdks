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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateVirtualMachineCrdRequestBody {
    @JsonProperty("cpu")
    private String cpu;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("desktop")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CreateVirtualMachineDesktopBody> desktop = JsonField.missing();

    @JsonProperty("disk")
    private String disk;

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("image_key")
    private String imageKey;

    @JsonProperty("image_source_ref")
    private String imageSourceRef;

    @JsonProperty("memory")
    private String memory;

    @JsonProperty("name")
    private String name;

    @JsonProperty("network_ports")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<VirtualMachinePortDto>> networkPorts = JsonField.missing();

    @JsonProperty("placement_group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> placementGroup = JsonField.missing();

    @JsonProperty("port_forward")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> portForward = JsonField.missing();

    @JsonProperty("root_disk_volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rootDiskVolumeBackend = JsonField.missing();

    @JsonProperty("running")
    private Boolean running;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("user_data_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> userDataSecretName = JsonField.missing();

    @JsonProperty("volume_backup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateVirtualMachineCrdRequestBody() {}

    private CreateVirtualMachineCrdRequestBody(Builder builder) {
        this.cpu = builder.cpu;
        this.description = builder.description;
        this.desktop = builder.desktop;
        this.disk = builder.disk;
        this.egress = builder.egress;
        this.imageKey = builder.imageKey;
        this.imageSourceRef = builder.imageSourceRef;
        this.memory = builder.memory;
        this.name = builder.name;
        this.networkPorts = builder.networkPorts.map(Utils::copyList);
        this.placementGroup = builder.placementGroup;
        this.portForward = builder.portForward;
        this.rootDiskVolumeBackend = builder.rootDiskVolumeBackend;
        this.running = builder.running;
        this.tags = Utils.copyList(builder.tags);
        this.userDataSecretName = builder.userDataSecretName;
        this.volumeBackup = builder.volumeBackup;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateVirtualMachineCrdRequestBody}.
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
        builder.cpu = cpu;
        builder.description = description;
        builder.desktop = desktop;
        builder.disk = disk;
        builder.egress = egress;
        builder.imageKey = imageKey;
        builder.imageSourceRef = imageSourceRef;
        builder.memory = memory;
        builder.name = name;
        builder.networkPorts = networkPorts.map(Utils::mutableList);
        builder.placementGroup = placementGroup;
        builder.portForward = portForward;
        builder.rootDiskVolumeBackend = rootDiskVolumeBackend;
        builder.running = running;
        builder.tags = Utils.mutableList(tags);
        builder.userDataSecretName = userDataSecretName;
        builder.volumeBackup = volumeBackup;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Number of vCPUs, e.g. "2".
     *
     * @return the value, never null
     */
    public String cpu() {
        return Utils.required(cpu, "cpu");
    }

    /**
     * Optional description.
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
    public Optional<CreateVirtualMachineDesktopBody> desktop() {
        return desktop.asOptional();
    }

    /**
     * Root disk size, e.g. "40Gi".
     *
     * @return the value, never null
     */
    public String disk() {
        return Utils.required(disk, "disk");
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
     * Object key of an enabled image of that source, from the image catalog.
     *
     * @return the value, never null
     */
    public String imageKey() {
        return Utils.required(imageKey, "image_key");
    }

    /**
     * Name of the platform image source, from the image catalog.
     *
     * @return the value, never null
     */
    public String imageSourceRef() {
        return Utils.required(imageSourceRef, "image_source_ref");
    }

    /**
     * Guest memory, e.g. "4Gi".
     *
     * @return the value, never null
     */
    public String memory() {
        return Utils.required(memory, "memory");
    }

    /**
     * VM name, a DNS label of at most 60 characters. With a <code>vm-</code> prefix, it is also the
     * name the VM is reached by inside its environment.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The ports the guest serves. Only declared ports are reachable from the rest of the
     * environment, and the VM gets a stable address (<code>vm-&lt;name&gt;</code>). Absent or empty
     * declares none: the VM is closed to its environment until ports are declared.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<VirtualMachinePortDto>> networkPorts() {
        return networkPorts.asOptional();
    }

    /**
     * The placement group to run in, <code>shared-pool</code> included. Absent takes the defaults,
     * resolved by the platform when the VM is created and never written into the VM. A group that
     * does not exist or that the organization may not use is refused with 422 <code>
     * PLACEMENT_GROUP_NOT_USABLE</code>; a root disk that could only land on storage not serving
     * the group with 422 <code>STORAGE_NOT_SERVING</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> placementGroup() {
        return placementGroup.asOptional();
    }

    /**
     * Turn port forwarding on for this VM. Absent writes nothing into the spec, which reads as off.
     * <code>true</code> is refused with 403 <code>PORT_FORWARD_DISABLED</code> while the platform
     * keeps port forwarding off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> portForward() {
        return portForward.asOptional();
    }

    /**
     * The volume backend of the root disk. Absent lets the platform choose (the environment,
     * organization or platform default, else the cluster's default storage class). Fixed at
     * creation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rootDiskVolumeBackend() {
        return rootDiskVolumeBackend.asOptional();
    }

    /**
     * Whether the VM should be running after creation.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> running() {
        return Optional.ofNullable(running);
    }

    /**
     * User-defined tags.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
    }

    /**
     * Name of a secret-manager entry holding cloud-init user-data. Consumed once at first boot, so
     * it cannot be changed afterwards.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> userDataSecretName() {
        return userDataSecretName.asOptional();
    }

    /**
     * The {@code volume_backup} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackupInput> volumeBackup() {
        return volumeBackup.asOptional();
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
        CreateVirtualMachineCrdRequestBody that = (CreateVirtualMachineCrdRequestBody) o;
        return Objects.equals(cpu, that.cpu)
                && Objects.equals(description, that.description)
                && Objects.equals(desktop, that.desktop)
                && Objects.equals(disk, that.disk)
                && Objects.equals(egress, that.egress)
                && Objects.equals(imageKey, that.imageKey)
                && Objects.equals(imageSourceRef, that.imageSourceRef)
                && Objects.equals(memory, that.memory)
                && Objects.equals(name, that.name)
                && Objects.equals(networkPorts, that.networkPorts)
                && Objects.equals(placementGroup, that.placementGroup)
                && Objects.equals(portForward, that.portForward)
                && Objects.equals(rootDiskVolumeBackend, that.rootDiskVolumeBackend)
                && Objects.equals(running, that.running)
                && Objects.equals(tags, that.tags)
                && Objects.equals(userDataSecretName, that.userDataSecretName)
                && Objects.equals(volumeBackup, that.volumeBackup)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cpu,
                description,
                desktop,
                disk,
                egress,
                imageKey,
                imageSourceRef,
                memory,
                name,
                networkPorts,
                placementGroup,
                portForward,
                rootDiskVolumeBackend,
                running,
                tags,
                userDataSecretName,
                volumeBackup,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateVirtualMachineCrdRequestBody{"
                + "cpu="
                + cpu
                + ", description="
                + description
                + ", desktop="
                + desktop
                + ", disk="
                + disk
                + ", egress="
                + egress
                + ", imageKey="
                + imageKey
                + ", imageSourceRef="
                + imageSourceRef
                + ", memory="
                + memory
                + ", name="
                + name
                + ", networkPorts="
                + networkPorts
                + ", placementGroup="
                + placementGroup
                + ", portForward="
                + portForward
                + ", rootDiskVolumeBackend="
                + rootDiskVolumeBackend
                + ", running="
                + running
                + ", tags="
                + tags
                + ", userDataSecretName="
                + userDataSecretName
                + ", volumeBackup="
                + volumeBackup
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateVirtualMachineCrdRequestBody}. */
    public static final class Builder {
        private String cpu;
        private JsonField<String> description = JsonField.missing();
        private JsonField<CreateVirtualMachineDesktopBody> desktop = JsonField.missing();
        private String disk;
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private String imageKey;
        private String imageSourceRef;
        private String memory;
        private String name;
        private JsonField<List<VirtualMachinePortDto>> networkPorts = JsonField.missing();
        private JsonField<String> placementGroup = JsonField.missing();
        private JsonField<Boolean> portForward = JsonField.missing();
        private JsonField<String> rootDiskVolumeBackend = JsonField.missing();
        private Boolean running;
        private List<String> tags;
        private JsonField<String> userDataSecretName = JsonField.missing();
        private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Number of vCPUs, e.g. "2".
         *
         * @param cpu the value
         * @return this builder
         */
        public Builder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        /**
         * Optional description.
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
        public Builder desktop(CreateVirtualMachineDesktopBody desktop) {
            this.desktop = JsonField.ofNullable(desktop);
            return this;
        }

        /**
         * Root disk size, e.g. "40Gi".
         *
         * @param disk the value
         * @return this builder
         */
        public Builder disk(String disk) {
            this.disk = disk;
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
         * Object key of an enabled image of that source, from the image catalog.
         *
         * @param imageKey the value
         * @return this builder
         */
        public Builder imageKey(String imageKey) {
            this.imageKey = imageKey;
            return this;
        }

        /**
         * Name of the platform image source, from the image catalog.
         *
         * @param imageSourceRef the value
         * @return this builder
         */
        public Builder imageSourceRef(String imageSourceRef) {
            this.imageSourceRef = imageSourceRef;
            return this;
        }

        /**
         * Guest memory, e.g. "4Gi".
         *
         * @param memory the value
         * @return this builder
         */
        public Builder memory(String memory) {
            this.memory = memory;
            return this;
        }

        /**
         * VM name, a DNS label of at most 60 characters. With a <code>vm-</code> prefix, it is also
         * the name the VM is reached by inside its environment.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The ports the guest serves. Only declared ports are reachable from the rest of the
         * environment, and the VM gets a stable address (<code>vm-&lt;name&gt;</code>). Absent or
         * empty declares none: the VM is closed to its environment until ports are declared.
         *
         * @param networkPorts the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder networkPorts(List<VirtualMachinePortDto> networkPorts) {
            this.networkPorts = JsonField.ofNullable(Utils.mutableList(networkPorts));
            return this;
        }

        /**
         * Adds an item to {@code network_ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNetworkPortsItem(VirtualMachinePortDto item) {
            List<VirtualMachinePortDto> items = this.networkPorts.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.networkPorts = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The placement group to run in, <code>shared-pool</code> included. Absent takes the
         * defaults, resolved by the platform when the VM is created and never written into the VM.
         * A group that does not exist or that the organization may not use is refused with 422
         * <code>PLACEMENT_GROUP_NOT_USABLE</code>; a root disk that could only land on storage not
         * serving the group with 422 <code>STORAGE_NOT_SERVING</code>.
         *
         * @param placementGroup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder placementGroup(String placementGroup) {
            this.placementGroup = JsonField.ofNullable(placementGroup);
            return this;
        }

        /**
         * Turn port forwarding on for this VM. Absent writes nothing into the spec, which reads as
         * off. <code>true</code> is refused with 403 <code>PORT_FORWARD_DISABLED</code> while the
         * platform keeps port forwarding off.
         *
         * @param portForward the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder portForward(Boolean portForward) {
            this.portForward = JsonField.ofNullable(portForward);
            return this;
        }

        /**
         * The volume backend of the root disk. Absent lets the platform choose (the environment,
         * organization or platform default, else the cluster's default storage class). Fixed at
         * creation.
         *
         * @param rootDiskVolumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rootDiskVolumeBackend(String rootDiskVolumeBackend) {
            this.rootDiskVolumeBackend = JsonField.ofNullable(rootDiskVolumeBackend);
            return this;
        }

        /**
         * Whether the VM should be running after creation.
         *
         * @param running the value
         * @return this builder
         */
        public Builder running(Boolean running) {
            this.running = running;
            return this;
        }

        /**
         * User-defined tags.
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
         * Name of a secret-manager entry holding cloud-init user-data. Consumed once at first boot,
         * so it cannot be changed afterwards.
         *
         * @param userDataSecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userDataSecretName(String userDataSecretName) {
            this.userDataSecretName = JsonField.ofNullable(userDataSecretName);
            return this;
        }

        /**
         * The {@code volume_backup} property.
         *
         * @param volumeBackup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackup(VolumeBackupInput volumeBackup) {
            this.volumeBackup = JsonField.ofNullable(volumeBackup);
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
         * The {@code CreateVirtualMachineCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateVirtualMachineCrdRequestBody build() {
            Utils.checkRequired(cpu, "cpu");
            Utils.checkRequired(disk, "disk");
            Utils.checkRequired(imageKey, "image_key");
            Utils.checkRequired(imageSourceRef, "image_source_ref");
            Utils.checkRequired(memory, "memory");
            Utils.checkRequired(name, "name");
            return new CreateVirtualMachineCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateVirtualMachineCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateVirtualMachineCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateVirtualMachineCrdRequestBody.class);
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
