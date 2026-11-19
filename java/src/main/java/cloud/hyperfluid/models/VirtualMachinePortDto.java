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

/**
 * One port a virtual machine serves.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualMachinePortDto {
    @JsonProperty("container_port")
    private Integer containerPort;

    @JsonProperty("name")
    private String name;

    @JsonProperty("protocol")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VirtualMachinePortProtocol> protocol = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachinePortDto() {}

    private VirtualMachinePortDto(Builder builder) {
        this.containerPort = builder.containerPort;
        this.name = builder.name;
        this.protocol = builder.protocol;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachinePortDto}.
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
        builder.containerPort = containerPort;
        builder.name = name;
        builder.protocol = protocol;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Port the guest listens on.
     *
     * @return the value, never null
     */
    public Integer containerPort() {
        return Utils.required(containerPort, "container_port");
    }

    /**
     * Name of the port, unique within the VM, e.g. <code>ssh</code>.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code protocol} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VirtualMachinePortProtocol> protocol() {
        return protocol.asOptional();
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
        VirtualMachinePortDto that = (VirtualMachinePortDto) o;
        return Objects.equals(containerPort, that.containerPort)
                && Objects.equals(name, that.name)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(containerPort, name, protocol, additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachinePortDto{"
                + "containerPort="
                + containerPort
                + ", name="
                + name
                + ", protocol="
                + protocol
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachinePortDto}. */
    public static final class Builder {
        private Integer containerPort;
        private String name;
        private JsonField<VirtualMachinePortProtocol> protocol = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Port the guest listens on.
         *
         * @param containerPort the value
         * @return this builder
         */
        public Builder containerPort(Integer containerPort) {
            this.containerPort = containerPort;
            return this;
        }

        /**
         * Name of the port, unique within the VM, e.g. <code>ssh</code>.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code protocol} property.
         *
         * @param protocol the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder protocol(VirtualMachinePortProtocol protocol) {
            this.protocol = JsonField.ofNullable(protocol);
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
         * The {@code VirtualMachinePortDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachinePortDto build() {
            Utils.checkRequired(containerPort, "container_port");
            Utils.checkRequired(name, "name");
            return new VirtualMachinePortDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachinePortDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachinePortDto fromJson(String json) {
        return Utils.parse(json, VirtualMachinePortDto.class);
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
