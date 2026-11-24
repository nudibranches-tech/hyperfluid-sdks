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
 * One volume attached to a virtual machine.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualMachineDiskDto {
    @JsonProperty("guest_path")
    private String guestPath;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("serial")
    private String serial;

    @JsonProperty("state")
    private VirtualMachineDiskState state;

    @JsonProperty("volume_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> volumeId = JsonField.missing();

    @JsonProperty("volume_name")
    private String volumeName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachineDiskDto() {}

    private VirtualMachineDiskDto(Builder builder) {
        this.guestPath = builder.guestPath;
        this.message = builder.message;
        this.reason = builder.reason;
        this.serial = builder.serial;
        this.state = builder.state;
        this.volumeId = builder.volumeId;
        this.volumeName = builder.volumeName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachineDiskDto}.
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
        builder.guestPath = guestPath;
        builder.message = message;
        builder.reason = reason;
        builder.serial = serial;
        builder.state = state;
        builder.volumeId = volumeId;
        builder.volumeName = volumeName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Where the disk shows in the guest, <code>/dev/disk/by-id/virtio-&lt;serial&gt;</code>.
     *
     * @return the value, never null
     */
    public String guestPath() {
        return Utils.required(guestPath, "guest_path");
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Why the attachment is in this state, when it has a reason.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The serial the attachment carries: the guest sees the disk under it.
     *
     * @return the value, never null
     */
    public String serial() {
        return Utils.required(serial, "serial");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public VirtualMachineDiskState state() {
        return Utils.required(state, "state");
    }

    /**
     * The volume's console id, once the operator has registered it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> volumeId() {
        return volumeId.asOptional();
    }

    /**
     * Name of the volume, unique within the environment.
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
        VirtualMachineDiskDto that = (VirtualMachineDiskDto) o;
        return Objects.equals(guestPath, that.guestPath)
                && Objects.equals(message, that.message)
                && Objects.equals(reason, that.reason)
                && Objects.equals(serial, that.serial)
                && Objects.equals(state, that.state)
                && Objects.equals(volumeId, that.volumeId)
                && Objects.equals(volumeName, that.volumeName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                guestPath,
                message,
                reason,
                serial,
                state,
                volumeId,
                volumeName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachineDiskDto{"
                + "guestPath="
                + guestPath
                + ", message="
                + message
                + ", reason="
                + reason
                + ", serial="
                + serial
                + ", state="
                + state
                + ", volumeId="
                + volumeId
                + ", volumeName="
                + volumeName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachineDiskDto}. */
    public static final class Builder {
        private String guestPath;
        private JsonField<String> message = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private String serial;
        private VirtualMachineDiskState state;
        private JsonField<UUID> volumeId = JsonField.missing();
        private String volumeName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Where the disk shows in the guest, <code>/dev/disk/by-id/virtio-&lt;serial&gt;</code>.
         *
         * @param guestPath the value
         * @return this builder
         */
        public Builder guestPath(String guestPath) {
            this.guestPath = guestPath;
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Why the attachment is in this state, when it has a reason.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The serial the attachment carries: the guest sees the disk under it.
         *
         * @param serial the value
         * @return this builder
         */
        public Builder serial(String serial) {
            this.serial = serial;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(VirtualMachineDiskState state) {
            this.state = state;
            return this;
        }

        /**
         * The volume's console id, once the operator has registered it.
         *
         * @param volumeId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeId(UUID volumeId) {
            this.volumeId = JsonField.ofNullable(volumeId);
            return this;
        }

        /**
         * Name of the volume, unique within the environment.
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
         * The {@code VirtualMachineDiskDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachineDiskDto build() {
            Utils.checkRequired(guestPath, "guest_path");
            Utils.checkRequired(serial, "serial");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(volumeName, "volume_name");
            return new VirtualMachineDiskDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachineDiskDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachineDiskDto fromJson(String json) {
        return Utils.parse(json, VirtualMachineDiskDto.class);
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
