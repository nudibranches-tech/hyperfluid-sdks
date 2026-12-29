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
public final class PatchVirtualMachineCrdRequestBody {
    @JsonProperty("boot_disk")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VirtualMachineBootDiskPatch> bootDisk = JsonField.missing();

    @JsonProperty("boot_order")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> bootOrder = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("media")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<VirtualMachineMediaDto>> media = JsonField.missing();

    @JsonProperty("network_ports")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<VirtualMachinePortDto>> networkPorts = JsonField.missing();

    @JsonProperty("placement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PlacementEditDto> placement = JsonField.missing();

    @JsonProperty("port_forward")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> portForward = JsonField.missing();

    @JsonProperty("remove_install_media")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> removeInstallMedia = JsonField.missing();

    @JsonProperty("resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VirtualMachineResourcesPatch> resources = JsonField.missing();

    @JsonProperty("running")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> running = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tags = JsonField.missing();

    @JsonProperty("volume_backup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchVirtualMachineCrdRequestBody() {}

    private PatchVirtualMachineCrdRequestBody(Builder builder) {
        this.bootDisk = builder.bootDisk;
        this.bootOrder = builder.bootOrder.map(Utils::copyList);
        this.description = builder.description;
        this.egress = builder.egress;
        this.media = builder.media.map(Utils::copyList);
        this.networkPorts = builder.networkPorts.map(Utils::copyList);
        this.placement = builder.placement;
        this.portForward = builder.portForward;
        this.removeInstallMedia = builder.removeInstallMedia;
        this.resources = builder.resources;
        this.running = builder.running;
        this.tags = builder.tags.map(Utils::copyList);
        this.volumeBackup = builder.volumeBackup;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchVirtualMachineCrdRequestBody}.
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
        builder.bootDisk = bootDisk;
        builder.bootOrder = bootOrder.map(Utils::mutableList);
        builder.description = description;
        builder.egress = egress;
        builder.media = media.map(Utils::mutableList);
        builder.networkPorts = networkPorts.map(Utils::mutableList);
        builder.placement = placement;
        builder.portForward = portForward;
        builder.removeInstallMedia = removeInstallMedia;
        builder.resources = resources;
        builder.running = running;
        builder.tags = tags.map(Utils::mutableList);
        builder.volumeBackup = volumeBackup;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code boot_disk} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VirtualMachineBootDiskPatch> bootDisk() {
        return bootDisk.asOptional();
    }

    /**
     * The boot order, replacing the spec's: <code>rootDisk</code>, <code>bootDisk</code>, <code>
     * installer</code> or <code>media:&lt;name&gt;</code>, at most 5, distinct. It sets the boot
     * precedence: boot-layout devices it leaves out still boot after it, in the built-in order.
     * Staged. <code>[]</code> returns to the built-in order; absent leaves it untouched.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> bootOrder() {
        return bootOrder.asOptional();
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
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * The ISO images attached as CD-ROMs (at most 2), replacing the spec's. Staged: applied at the
     * next restart or start, each imported as soon as it is staged. <code>[]</code> removes them
     * all; absent leaves them untouched. Images come from the media catalogue (<code>
     * GET …/virtual-machines/{instance_id}/media-catalog</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<VirtualMachineMediaDto>> media() {
        return media.asOptional();
    }

    /**
     * The ports the guest serves, replacing the declared ones. Only declared ports are reachable
     * from the rest of the environment. Absent leaves the declaration untouched; an empty list
     * closes every port. Takes effect within seconds, without a restart.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<VirtualMachinePortDto>> networkPorts() {
        return networkPorts.asOptional();
    }

    /**
     * The {@code placement} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PlacementEditDto> placement() {
        return placement.asOptional();
    }

    /**
     * Turn port forwarding on (<code>true</code>) or off (<code>false</code>) for this VM. Absent
     * leaves it untouched. <code>true</code> is refused with 403 <code>PORT_FORWARD_DISABLED</code>
     * while the platform keeps port forwarding off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> portForward() {
        return portForward.asOptional();
    }

    /**
     * Set to <code>true</code> to detach the installation media of a VM installed from an installer
     * image. Takes effect at the next restart.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> removeInstallMedia() {
        return removeInstallMedia.asOptional();
    }

    /**
     * The {@code resources} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VirtualMachineResourcesPatch> resources() {
        return resources.asOptional();
    }

    /**
     * Set to <code>true</code> to start the VM, <code>false</code> to stop it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> running() {
        return running.asOptional();
    }

    /**
     * User-defined tags.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tags() {
        return tags.asOptional();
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
        PatchVirtualMachineCrdRequestBody that = (PatchVirtualMachineCrdRequestBody) o;
        return Objects.equals(bootDisk, that.bootDisk)
                && Objects.equals(bootOrder, that.bootOrder)
                && Objects.equals(description, that.description)
                && Objects.equals(egress, that.egress)
                && Objects.equals(media, that.media)
                && Objects.equals(networkPorts, that.networkPorts)
                && Objects.equals(placement, that.placement)
                && Objects.equals(portForward, that.portForward)
                && Objects.equals(removeInstallMedia, that.removeInstallMedia)
                && Objects.equals(resources, that.resources)
                && Objects.equals(running, that.running)
                && Objects.equals(tags, that.tags)
                && Objects.equals(volumeBackup, that.volumeBackup)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bootDisk,
                bootOrder,
                description,
                egress,
                media,
                networkPorts,
                placement,
                portForward,
                removeInstallMedia,
                resources,
                running,
                tags,
                volumeBackup,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchVirtualMachineCrdRequestBody{"
                + "bootDisk="
                + bootDisk
                + ", bootOrder="
                + bootOrder
                + ", description="
                + description
                + ", egress="
                + egress
                + ", media="
                + media
                + ", networkPorts="
                + networkPorts
                + ", placement="
                + placement
                + ", portForward="
                + portForward
                + ", removeInstallMedia="
                + removeInstallMedia
                + ", resources="
                + resources
                + ", running="
                + running
                + ", tags="
                + tags
                + ", volumeBackup="
                + volumeBackup
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchVirtualMachineCrdRequestBody}. */
    public static final class Builder {
        private JsonField<VirtualMachineBootDiskPatch> bootDisk = JsonField.missing();
        private JsonField<List<String>> bootOrder = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<List<VirtualMachineMediaDto>> media = JsonField.missing();
        private JsonField<List<VirtualMachinePortDto>> networkPorts = JsonField.missing();
        private JsonField<PlacementEditDto> placement = JsonField.missing();
        private JsonField<Boolean> portForward = JsonField.missing();
        private JsonField<Boolean> removeInstallMedia = JsonField.missing();
        private JsonField<VirtualMachineResourcesPatch> resources = JsonField.missing();
        private JsonField<Boolean> running = JsonField.missing();
        private JsonField<List<String>> tags = JsonField.missing();
        private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code boot_disk} property.
         *
         * @param bootDisk the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bootDisk(VirtualMachineBootDiskPatch bootDisk) {
            this.bootDisk = JsonField.ofNullable(bootDisk);
            return this;
        }

        /**
         * The boot order, replacing the spec's: <code>rootDisk</code>, <code>bootDisk</code>,
         * <code>installer</code> or <code>media:&lt;name&gt;</code>, at most 5, distinct. It sets
         * the boot precedence: boot-layout devices it leaves out still boot after it, in the
         * built-in order. Staged. <code>[]</code> returns to the built-in order; absent leaves it
         * untouched.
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
         * The ISO images attached as CD-ROMs (at most 2), replacing the spec's. Staged: applied at
         * the next restart or start, each imported as soon as it is staged. <code>[]</code> removes
         * them all; absent leaves them untouched. Images come from the media catalogue (<code>
         * GET …/virtual-machines/{instance_id}/media-catalog</code>).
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
         * The ports the guest serves, replacing the declared ones. Only declared ports are
         * reachable from the rest of the environment. Absent leaves the declaration untouched; an
         * empty list closes every port. Takes effect within seconds, without a restart.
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
         * The {@code placement} property.
         *
         * @param placement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder placement(PlacementEditDto placement) {
            this.placement = JsonField.ofNullable(placement);
            return this;
        }

        /**
         * Turn port forwarding on (<code>true</code>) or off (<code>false</code>) for this VM.
         * Absent leaves it untouched. <code>true</code> is refused with 403 <code>
         * PORT_FORWARD_DISABLED</code> while the platform keeps port forwarding off.
         *
         * @param portForward the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder portForward(Boolean portForward) {
            this.portForward = JsonField.ofNullable(portForward);
            return this;
        }

        /**
         * Set to <code>true</code> to detach the installation media of a VM installed from an
         * installer image. Takes effect at the next restart.
         *
         * @param removeInstallMedia the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder removeInstallMedia(Boolean removeInstallMedia) {
            this.removeInstallMedia = JsonField.ofNullable(removeInstallMedia);
            return this;
        }

        /**
         * The {@code resources} property.
         *
         * @param resources the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resources(VirtualMachineResourcesPatch resources) {
            this.resources = JsonField.ofNullable(resources);
            return this;
        }

        /**
         * Set to <code>true</code> to start the VM, <code>false</code> to stop it.
         *
         * @param running the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder running(Boolean running) {
            this.running = JsonField.ofNullable(running);
            return this;
        }

        /**
         * User-defined tags.
         *
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = JsonField.ofNullable(Utils.mutableList(tags));
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            List<String> items = this.tags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tags = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code PatchVirtualMachineCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchVirtualMachineCrdRequestBody build() {
            return new PatchVirtualMachineCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchVirtualMachineCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchVirtualMachineCrdRequestBody fromJson(String json) {
        return Utils.parse(json, PatchVirtualMachineCrdRequestBody.class);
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
