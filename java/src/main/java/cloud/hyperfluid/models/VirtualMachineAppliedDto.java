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

/**
 * The configuration the guest booted with (ADR-0079 §C8), as the operator mirrors it in the CR's
 * <code>status.applied</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualMachineAppliedDto {
    @JsonProperty("boot_disk")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bootDisk = JsonField.missing();

    @JsonProperty("boot_order")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> bootOrder = JsonField.missing();

    @JsonProperty("cpu")
    private String cpu;

    @JsonProperty("disk")
    private String disk;

    @JsonProperty("disks")
    private List<VirtualMachineAppliedDiskDto> disks;

    @JsonProperty("installer_attached")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> installerAttached = JsonField.missing();

    @JsonProperty("media")
    private List<VirtualMachineMediaDto> media;

    @JsonProperty("memory")
    private String memory;

    @JsonProperty("root_disk_released")
    private Boolean rootDiskReleased;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachineAppliedDto() {}

    private VirtualMachineAppliedDto(Builder builder) {
        this.bootDisk = builder.bootDisk;
        this.bootOrder = builder.bootOrder.map(Utils::copyList);
        this.cpu = builder.cpu;
        this.disk = builder.disk;
        this.disks = Utils.copyList(builder.disks);
        this.installerAttached = builder.installerAttached;
        this.media = Utils.copyList(builder.media);
        this.memory = builder.memory;
        this.rootDiskReleased = builder.rootDiskReleased;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachineAppliedDto}.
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
        builder.cpu = cpu;
        builder.disk = disk;
        builder.disks = Utils.mutableList(disks);
        builder.installerAttached = installerAttached;
        builder.media = Utils.mutableList(media);
        builder.memory = memory;
        builder.rootDiskReleased = rootDiskReleased;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The volume the guest booted from instead of its root disk.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bootDisk() {
        return bootDisk.asOptional();
    }

    /**
     * The {@code boot_order} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> bootOrder() {
        return bootOrder.asOptional();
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
     * The {@code disk} property.
     *
     * @return the value, never null
     */
    public String disk() {
        return Utils.required(disk, "disk");
    }

    /**
     * The {@code disks} property.
     *
     * @return the value, never null
     */
    public List<VirtualMachineAppliedDiskDto> disks() {
        return Utils.required(disks, "disks");
    }

    /**
     * Installer images only: whether the installation media is still attached to the running guest.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> installerAttached() {
        return installerAttached.asOptional();
    }

    /**
     * The {@code media} property.
     *
     * @return the value, never null
     */
    public List<VirtualMachineMediaDto> media() {
        return Utils.required(media, "media");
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
     * The {@code root_disk_released} property.
     *
     * @return the value, never null
     */
    public Boolean rootDiskReleased() {
        return Utils.required(rootDiskReleased, "root_disk_released");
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
        VirtualMachineAppliedDto that = (VirtualMachineAppliedDto) o;
        return Objects.equals(bootDisk, that.bootDisk)
                && Objects.equals(bootOrder, that.bootOrder)
                && Objects.equals(cpu, that.cpu)
                && Objects.equals(disk, that.disk)
                && Objects.equals(disks, that.disks)
                && Objects.equals(installerAttached, that.installerAttached)
                && Objects.equals(media, that.media)
                && Objects.equals(memory, that.memory)
                && Objects.equals(rootDiskReleased, that.rootDiskReleased)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bootDisk,
                bootOrder,
                cpu,
                disk,
                disks,
                installerAttached,
                media,
                memory,
                rootDiskReleased,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachineAppliedDto{"
                + "bootDisk="
                + bootDisk
                + ", bootOrder="
                + bootOrder
                + ", cpu="
                + cpu
                + ", disk="
                + disk
                + ", disks="
                + disks
                + ", installerAttached="
                + installerAttached
                + ", media="
                + media
                + ", memory="
                + memory
                + ", rootDiskReleased="
                + rootDiskReleased
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachineAppliedDto}. */
    public static final class Builder {
        private JsonField<String> bootDisk = JsonField.missing();
        private JsonField<List<String>> bootOrder = JsonField.missing();
        private String cpu;
        private String disk;
        private List<VirtualMachineAppliedDiskDto> disks;
        private JsonField<Boolean> installerAttached = JsonField.missing();
        private List<VirtualMachineMediaDto> media;
        private String memory;
        private Boolean rootDiskReleased;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The volume the guest booted from instead of its root disk.
         *
         * @param bootDisk the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bootDisk(String bootDisk) {
            this.bootDisk = JsonField.ofNullable(bootDisk);
            return this;
        }

        /**
         * The {@code boot_order} property.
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
         * The {@code disks} property.
         *
         * @param disks the value
         * @return this builder
         */
        public Builder disks(List<VirtualMachineAppliedDiskDto> disks) {
            this.disks = Utils.mutableList(disks);
            return this;
        }

        /**
         * Adds an item to {@code disks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDisksItem(VirtualMachineAppliedDiskDto item) {
            if (this.disks == null) {
                this.disks = new ArrayList<>();
            }
            this.disks.add(item);
            return this;
        }

        /**
         * Installer images only: whether the installation media is still attached to the running
         * guest.
         *
         * @param installerAttached the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder installerAttached(Boolean installerAttached) {
            this.installerAttached = JsonField.ofNullable(installerAttached);
            return this;
        }

        /**
         * The {@code media} property.
         *
         * @param media the value
         * @return this builder
         */
        public Builder media(List<VirtualMachineMediaDto> media) {
            this.media = Utils.mutableList(media);
            return this;
        }

        /**
         * Adds an item to {@code media}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMediaItem(VirtualMachineMediaDto item) {
            if (this.media == null) {
                this.media = new ArrayList<>();
            }
            this.media.add(item);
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
         * The {@code root_disk_released} property.
         *
         * @param rootDiskReleased the value
         * @return this builder
         */
        public Builder rootDiskReleased(Boolean rootDiskReleased) {
            this.rootDiskReleased = rootDiskReleased;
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
         * The {@code VirtualMachineAppliedDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachineAppliedDto build() {
            Utils.checkRequired(cpu, "cpu");
            Utils.checkRequired(disk, "disk");
            Utils.checkRequired(disks, "disks");
            Utils.checkRequired(media, "media");
            Utils.checkRequired(memory, "memory");
            Utils.checkRequired(rootDiskReleased, "root_disk_released");
            return new VirtualMachineAppliedDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachineAppliedDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachineAppliedDto fromJson(String json) {
        return Utils.parse(json, VirtualMachineAppliedDto.class);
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
