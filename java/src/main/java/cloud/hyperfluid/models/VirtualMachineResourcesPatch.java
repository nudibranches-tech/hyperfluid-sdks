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
 * The hardware a PATCH changes; an absent field keeps the spec's value.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualMachineResourcesPatch {
    @JsonProperty("cpu")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpu = JsonField.missing();

    @JsonProperty("disk")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> disk = JsonField.missing();

    @JsonProperty("memory")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memory = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachineResourcesPatch() {}

    private VirtualMachineResourcesPatch(Builder builder) {
        this.cpu = builder.cpu;
        this.disk = builder.disk;
        this.memory = builder.memory;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachineResourcesPatch}.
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
        builder.disk = disk;
        builder.memory = memory;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whole vCPUs, e.g. <code>"4"</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpu() {
        return cpu.asOptional();
    }

    /**
     * Root disk size, e.g. <code>"80Gi"</code>; never below the size the guest booted with.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> disk() {
        return disk.asOptional();
    }

    /**
     * Guest memory, e.g. <code>"8Gi"</code> (<code>Ki</code>, <code>Mi</code>, <code>Gi</code>,
     * <code>Ti</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memory() {
        return memory.asOptional();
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
        VirtualMachineResourcesPatch that = (VirtualMachineResourcesPatch) o;
        return Objects.equals(cpu, that.cpu)
                && Objects.equals(disk, that.disk)
                && Objects.equals(memory, that.memory)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpu, disk, memory, additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachineResourcesPatch{"
                + "cpu="
                + cpu
                + ", disk="
                + disk
                + ", memory="
                + memory
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachineResourcesPatch}. */
    public static final class Builder {
        private JsonField<String> cpu = JsonField.missing();
        private JsonField<String> disk = JsonField.missing();
        private JsonField<String> memory = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whole vCPUs, e.g. <code>"4"</code>.
         *
         * @param cpu the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpu(String cpu) {
            this.cpu = JsonField.ofNullable(cpu);
            return this;
        }

        /**
         * Root disk size, e.g. <code>"80Gi"</code>; never below the size the guest booted with.
         *
         * @param disk the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder disk(String disk) {
            this.disk = JsonField.ofNullable(disk);
            return this;
        }

        /**
         * Guest memory, e.g. <code>"8Gi"</code> (<code>Ki</code>, <code>Mi</code>, <code>Gi</code>,
         * <code>Ti</code>).
         *
         * @param memory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memory(String memory) {
            this.memory = JsonField.ofNullable(memory);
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
         * The {@code VirtualMachineResourcesPatch}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachineResourcesPatch build() {
            return new VirtualMachineResourcesPatch(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachineResourcesPatch}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachineResourcesPatch fromJson(String json) {
        return Utils.parse(json, VirtualMachineResourcesPatch.class);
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
