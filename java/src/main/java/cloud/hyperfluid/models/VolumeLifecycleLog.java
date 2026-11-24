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
 * Audit payload for a volume lifecycle change made through the console. The virtual machine fields
 * are set for <code>attached</code> and <code>detached</code> only, the sizes for <code>created
 * </code> (<code>size_gib</code>) and <code>resized</code> (both).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumeLifecycleLog {
    @JsonProperty("action")
    private VolumeLifecycleAction action;

    @JsonProperty("actor")
    private String actor;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("previous_size_gib")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> previousSizeGib = JsonField.missing();

    @JsonProperty("size_gib")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> sizeGib = JsonField.missing();

    @JsonProperty("virtual_machine_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> virtualMachineId = JsonField.missing();

    @JsonProperty("virtual_machine_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> virtualMachineName = JsonField.missing();

    @JsonProperty("volume_id")
    private UUID volumeId;

    @JsonProperty("volume_name")
    private String volumeName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeLifecycleLog() {}

    private VolumeLifecycleLog(Builder builder) {
        this.action = builder.action;
        this.actor = builder.actor;
        this.harborId = builder.harborId;
        this.organizationId = builder.organizationId;
        this.previousSizeGib = builder.previousSizeGib;
        this.sizeGib = builder.sizeGib;
        this.virtualMachineId = builder.virtualMachineId;
        this.virtualMachineName = builder.virtualMachineName;
        this.volumeId = builder.volumeId;
        this.volumeName = builder.volumeName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeLifecycleLog}.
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
        builder.harborId = harborId;
        builder.organizationId = organizationId;
        builder.previousSizeGib = previousSizeGib;
        builder.sizeGib = sizeGib;
        builder.virtualMachineId = virtualMachineId;
        builder.virtualMachineName = virtualMachineName;
        builder.volumeId = volumeId;
        builder.volumeName = volumeName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public VolumeLifecycleAction action() {
        return Utils.required(action, "action");
    }

    /**
     * The principal behind the change as <code>&lt;kind&gt;:&lt;console id&gt;</code> (<code>
     * user:&lt;uuid&gt;</code>, <code>service_account:&lt;uuid&gt;</code>), the way a service link
     * names its creator.
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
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
     * The {@code previous_size_gib} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> previousSizeGib() {
        return previousSizeGib.asOptional();
    }

    /**
     * The {@code size_gib} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> sizeGib() {
        return sizeGib.asOptional();
    }

    /**
     * The {@code virtual_machine_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> virtualMachineId() {
        return virtualMachineId.asOptional();
    }

    /**
     * The {@code virtual_machine_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> virtualMachineName() {
        return virtualMachineName.asOptional();
    }

    /**
     * The {@code volume_id} property.
     *
     * @return the value, never null
     */
    public UUID volumeId() {
        return Utils.required(volumeId, "volume_id");
    }

    /**
     * The {@code volume_name} property.
     *
     * @return the value, never null
     */
    public String volumeName() {
        return Utils.required(volumeName, "volume_name");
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
        VolumeLifecycleLog that = (VolumeLifecycleLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(actor, that.actor)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(previousSizeGib, that.previousSizeGib)
                && Objects.equals(sizeGib, that.sizeGib)
                && Objects.equals(virtualMachineId, that.virtualMachineId)
                && Objects.equals(virtualMachineName, that.virtualMachineName)
                && Objects.equals(volumeId, that.volumeId)
                && Objects.equals(volumeName, that.volumeName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                actor,
                harborId,
                organizationId,
                previousSizeGib,
                sizeGib,
                virtualMachineId,
                virtualMachineName,
                volumeId,
                volumeName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeLifecycleLog{"
                + "action="
                + action
                + ", actor="
                + actor
                + ", harborId="
                + harborId
                + ", organizationId="
                + organizationId
                + ", previousSizeGib="
                + previousSizeGib
                + ", sizeGib="
                + sizeGib
                + ", virtualMachineId="
                + virtualMachineId
                + ", virtualMachineName="
                + virtualMachineName
                + ", volumeId="
                + volumeId
                + ", volumeName="
                + volumeName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeLifecycleLog}. */
    public static final class Builder {
        private VolumeLifecycleAction action;
        private String actor;
        private UUID harborId;
        private UUID organizationId;
        private JsonField<Integer> previousSizeGib = JsonField.missing();
        private JsonField<Integer> sizeGib = JsonField.missing();
        private JsonField<UUID> virtualMachineId = JsonField.missing();
        private JsonField<String> virtualMachineName = JsonField.missing();
        private UUID volumeId;
        private String volumeName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(VolumeLifecycleAction action) {
            this.action = action;
            return this;
        }

        /**
         * The principal behind the change as <code>&lt;kind&gt;:&lt;console id&gt;</code> (<code>
         * user:&lt;uuid&gt;</code>, <code>service_account:&lt;uuid&gt;</code>), the way a service
         * link names its creator.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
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
         * The {@code previous_size_gib} property.
         *
         * @param previousSizeGib the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previousSizeGib(Integer previousSizeGib) {
            this.previousSizeGib = JsonField.ofNullable(previousSizeGib);
            return this;
        }

        /**
         * The {@code size_gib} property.
         *
         * @param sizeGib the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sizeGib(Integer sizeGib) {
            this.sizeGib = JsonField.ofNullable(sizeGib);
            return this;
        }

        /**
         * The {@code virtual_machine_id} property.
         *
         * @param virtualMachineId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder virtualMachineId(UUID virtualMachineId) {
            this.virtualMachineId = JsonField.ofNullable(virtualMachineId);
            return this;
        }

        /**
         * The {@code virtual_machine_name} property.
         *
         * @param virtualMachineName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder virtualMachineName(String virtualMachineName) {
            this.virtualMachineName = JsonField.ofNullable(virtualMachineName);
            return this;
        }

        /**
         * The {@code volume_id} property.
         *
         * @param volumeId the value
         * @return this builder
         */
        public Builder volumeId(UUID volumeId) {
            this.volumeId = volumeId;
            return this;
        }

        /**
         * The {@code volume_name} property.
         *
         * @param volumeName the value
         * @return this builder
         */
        public Builder volumeName(String volumeName) {
            this.volumeName = volumeName;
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
         * The {@code VolumeLifecycleLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeLifecycleLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(volumeId, "volume_id");
            Utils.checkRequired(volumeName, "volume_name");
            return new VolumeLifecycleLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeLifecycleLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeLifecycleLog fromJson(String json) {
        return Utils.parse(json, VolumeLifecycleLog.class);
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
