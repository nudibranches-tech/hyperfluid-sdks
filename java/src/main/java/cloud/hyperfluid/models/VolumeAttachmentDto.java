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
 * The virtual machine that holds a volume.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumeAttachmentDto {
    @JsonProperty("state")
    private HfVolumeAttachmentState state;

    @JsonProperty("virtual_machine_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> virtualMachineId = JsonField.missing();

    @JsonProperty("virtual_machine_name")
    private String virtualMachineName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeAttachmentDto() {}

    private VolumeAttachmentDto(Builder builder) {
        this.state = builder.state;
        this.virtualMachineId = builder.virtualMachineId;
        this.virtualMachineName = builder.virtualMachineName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeAttachmentDto}.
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
        builder.state = state;
        builder.virtualMachineId = virtualMachineId;
        builder.virtualMachineName = virtualMachineName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public HfVolumeAttachmentState state() {
        return Utils.required(state, "state");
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
     * @return the value, never null
     */
    public String virtualMachineName() {
        return Utils.required(virtualMachineName, "virtual_machine_name");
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
        VolumeAttachmentDto that = (VolumeAttachmentDto) o;
        return Objects.equals(state, that.state)
                && Objects.equals(virtualMachineId, that.virtualMachineId)
                && Objects.equals(virtualMachineName, that.virtualMachineName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(state, virtualMachineId, virtualMachineName, additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeAttachmentDto{"
                + "state="
                + state
                + ", virtualMachineId="
                + virtualMachineId
                + ", virtualMachineName="
                + virtualMachineName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeAttachmentDto}. */
    public static final class Builder {
        private HfVolumeAttachmentState state;
        private JsonField<UUID> virtualMachineId = JsonField.missing();
        private String virtualMachineName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(HfVolumeAttachmentState state) {
            this.state = state;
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
         * @param virtualMachineName the value
         * @return this builder
         */
        public Builder virtualMachineName(String virtualMachineName) {
            this.virtualMachineName = virtualMachineName;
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
         * The {@code VolumeAttachmentDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeAttachmentDto build() {
            Utils.checkRequired(state, "state");
            Utils.checkRequired(virtualMachineName, "virtual_machine_name");
            return new VolumeAttachmentDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeAttachmentDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeAttachmentDto fromJson(String json) {
        return Utils.parse(json, VolumeAttachmentDto.class);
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
