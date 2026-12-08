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
public final class AttachVirtualMachineDiskRequestBody {
    @JsonProperty("apply")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DiskApplyMode> apply = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("serial")
    private String serial;

    @JsonProperty("volume_name")
    private String volumeName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AttachVirtualMachineDiskRequestBody() {}

    private AttachVirtualMachineDiskRequestBody(Builder builder) {
        this.apply = builder.apply;
        this.reason = builder.reason;
        this.serial = builder.serial;
        this.volumeName = builder.volumeName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AttachVirtualMachineDiskRequestBody}.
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
        builder.apply = apply;
        builder.reason = reason;
        builder.serial = serial;
        builder.volumeName = volumeName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code apply} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DiskApplyMode> apply() {
        return apply.asOptional();
    }

    /**
     * Why the disk of a desktop that is not yours is changed (1 to 500 characters). Required when
     * the virtual machine is a desktop and the caller is not its owner, where the change is
     * break-glass (ADR-0078, C-BG-1) and is audited with it; ignored otherwise.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * What the guest finds the disk by, <code>/dev/disk/by-id/virtio-&lt;serial&gt;</code>: 1 to 20
     * characters of letters, digits, <code>_</code>, <code>.</code>, <code>+</code> and <code>-
     * </code>, unique on the virtual machine. It belongs to the attachment, not to the volume.
     *
     * @return the value, never null
     */
    public String serial() {
        return Utils.required(serial, "serial");
    }

    /**
     * Name of a volume of the virtual machine's environment.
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
        AttachVirtualMachineDiskRequestBody that = (AttachVirtualMachineDiskRequestBody) o;
        return Objects.equals(apply, that.apply)
                && Objects.equals(reason, that.reason)
                && Objects.equals(serial, that.serial)
                && Objects.equals(volumeName, that.volumeName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apply, reason, serial, volumeName, additionalProperties);
    }

    @Override
    public String toString() {
        return "AttachVirtualMachineDiskRequestBody{"
                + "apply="
                + apply
                + ", reason="
                + reason
                + ", serial="
                + serial
                + ", volumeName="
                + volumeName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AttachVirtualMachineDiskRequestBody}. */
    public static final class Builder {
        private JsonField<DiskApplyMode> apply = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private String serial;
        private String volumeName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code apply} property.
         *
         * @param apply the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder apply(DiskApplyMode apply) {
            this.apply = JsonField.ofNullable(apply);
            return this;
        }

        /**
         * Why the disk of a desktop that is not yours is changed (1 to 500 characters). Required
         * when the virtual machine is a desktop and the caller is not its owner, where the change
         * is break-glass (ADR-0078, C-BG-1) and is audited with it; ignored otherwise.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * What the guest finds the disk by, <code>/dev/disk/by-id/virtio-&lt;serial&gt;</code>: 1
         * to 20 characters of letters, digits, <code>_</code>, <code>.</code>, <code>+</code> and
         * <code>-</code>, unique on the virtual machine. It belongs to the attachment, not to the
         * volume.
         *
         * @param serial the value
         * @return this builder
         */
        public Builder serial(String serial) {
            this.serial = serial;
            return this;
        }

        /**
         * Name of a volume of the virtual machine's environment.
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
         * The {@code AttachVirtualMachineDiskRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AttachVirtualMachineDiskRequestBody build() {
            Utils.checkRequired(serial, "serial");
            Utils.checkRequired(volumeName, "volume_name");
            return new AttachVirtualMachineDiskRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code AttachVirtualMachineDiskRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AttachVirtualMachineDiskRequestBody fromJson(String json) {
        return Utils.parse(json, AttachVirtualMachineDiskRequestBody.class);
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
