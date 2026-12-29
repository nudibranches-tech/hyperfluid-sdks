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
import java.util.UUID;

/**
 * A change of a VM's configuration made through the console.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualMachineChangeLog {
    @JsonProperty("action")
    private VirtualMachineChangeAction action;

    @JsonProperty("actor")
    private String actor;

    @JsonProperty("after")
    private Object after;

    @JsonProperty("before")
    private Object before;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("virtual_machine_id")
    private UUID virtualMachineId;

    @JsonProperty("virtual_machine_name")
    private String virtualMachineName;

    @JsonProperty("volume_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeName = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachineChangeLog() {}

    private VirtualMachineChangeLog(Builder builder) {
        this.action = builder.action;
        this.actor = builder.actor;
        this.after = builder.after;
        this.before = builder.before;
        this.harborId = builder.harborId;
        this.organizationId = builder.organizationId;
        this.virtualMachineId = builder.virtualMachineId;
        this.virtualMachineName = builder.virtualMachineName;
        this.volumeName = builder.volumeName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachineChangeLog}.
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
        builder.actor = actor;
        builder.after = after;
        builder.before = before;
        builder.harborId = harborId;
        builder.organizationId = organizationId;
        builder.virtualMachineId = virtualMachineId;
        builder.virtualMachineName = virtualMachineName;
        builder.volumeName = volumeName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public VirtualMachineChangeAction action() {
        return Utils.required(action, "action");
    }

    /**
     * <code>&lt;kind&gt;:&lt;console id&gt;</code>, as <code>VolumeLifecycleLog.actor</code>.
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The {@code after} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> after() {
        return Optional.ofNullable(after);
    }

    /**
     * The changed fields before the write (<code>{cpu, memory, disk}</code>, <code>
     * {media, bootOrder, bootDisk}</code>, <code>{clipboard, fileTransfer}</code> with <code>null
     * </code> for a flag that was absent).
     *
     * @return the value, empty when unset
     */
    public Optional<Object> before() {
        return Optional.ofNullable(before);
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code virtual_machine_id} property.
     *
     * @return the value, never null
     */
    public UUID virtualMachineId() {
        return Utils.required(virtualMachineId, "virtual_machine_id");
    }

    /**
     * The {@code virtual_machine_name} property.
     *
     * @return the value, never null
     */
    public String virtualMachineName() {
        return Utils.required(virtualMachineName, "virtual_machine_name");
    }

    /**
     * The adopting volume of <code>root_disk_released</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeName() {
        return volumeName.asOptional();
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
        VirtualMachineChangeLog that = (VirtualMachineChangeLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(actor, that.actor)
                && Objects.equals(after, that.after)
                && Objects.equals(before, that.before)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(virtualMachineId, that.virtualMachineId)
                && Objects.equals(virtualMachineName, that.virtualMachineName)
                && Objects.equals(volumeName, that.volumeName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                actor,
                after,
                before,
                harborId,
                organizationId,
                virtualMachineId,
                virtualMachineName,
                volumeName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachineChangeLog{"
                + "action="
                + action
                + ", actor="
                + actor
                + ", after="
                + after
                + ", before="
                + before
                + ", harborId="
                + harborId
                + ", organizationId="
                + organizationId
                + ", virtualMachineId="
                + virtualMachineId
                + ", virtualMachineName="
                + virtualMachineName
                + ", volumeName="
                + volumeName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachineChangeLog}. */
    public static final class Builder {
        private VirtualMachineChangeAction action;
        private String actor;
        private Object after;
        private Object before;
        private UUID harborId;
        private UUID organizationId;
        private UUID virtualMachineId;
        private String virtualMachineName;
        private JsonField<String> volumeName = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(VirtualMachineChangeAction action) {
            this.action = action;
            return this;
        }

        /**
         * <code>&lt;kind&gt;:&lt;console id&gt;</code>, as <code>VolumeLifecycleLog.actor</code>.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The {@code after} property.
         *
         * @param after the value
         * @return this builder
         */
        public Builder after(Object after) {
            this.after = after;
            return this;
        }

        /**
         * The changed fields before the write (<code>{cpu, memory, disk}</code>, <code>
         * {media, bootOrder, bootDisk}</code>, <code>{clipboard, fileTransfer}</code> with <code>
         * null</code> for a flag that was absent).
         *
         * @param before the value
         * @return this builder
         */
        public Builder before(Object before) {
            this.before = before;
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
         * The {@code virtual_machine_id} property.
         *
         * @param virtualMachineId the value
         * @return this builder
         */
        public Builder virtualMachineId(UUID virtualMachineId) {
            this.virtualMachineId = virtualMachineId;
            return this;
        }

        /**
         * The {@code virtual_machine_name} property.
         *
         * @param virtualMachineName the value
         * @return this builder
         */
        public Builder virtualMachineName(String virtualMachineName) {
            this.virtualMachineName = virtualMachineName;
            return this;
        }

        /**
         * The adopting volume of <code>root_disk_released</code>.
         *
         * @param volumeName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeName(String volumeName) {
            this.volumeName = JsonField.ofNullable(volumeName);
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
         * The {@code VirtualMachineChangeLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachineChangeLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(virtualMachineId, "virtual_machine_id");
            Utils.checkRequired(virtualMachineName, "virtual_machine_name");
            return new VirtualMachineChangeLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachineChangeLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachineChangeLog fromJson(String json) {
        return Utils.parse(json, VirtualMachineChangeLog.class);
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
