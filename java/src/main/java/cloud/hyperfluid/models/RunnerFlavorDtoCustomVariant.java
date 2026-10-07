// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * Quantities of your own, inside the platform bounds. Kubernetes quantity strings: CPU as cores (
 * <code>"2"</code>) or millicores (<code>"1500m"</code>), memory and disk with a binary suffix (
 * <code>"6Gi"</code>). Rejected with a 400 naming the bound when outside <code>custom_bounds</code>
 * .
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunnerFlavorDtoCustomVariant {
    @JsonProperty("cpu")
    private String cpu;

    @JsonProperty("disk")
    private String disk;

    @JsonProperty("kind")
    private String kind = "custom";

    @JsonProperty("memory")
    private String memory;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunnerFlavorDtoCustomVariant() {}

    private RunnerFlavorDtoCustomVariant(Builder builder) {
        this.cpu = builder.cpu;
        this.disk = builder.disk;
        this.kind = builder.kind;
        this.memory = builder.memory;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunnerFlavorDtoCustomVariant}.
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
        builder.kind = kind;
        builder.memory = memory;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Runner container CPU; the Docker sidecar gets half.
     *
     * @return the value, never null
     */
    public String cpu() {
        return Utils.required(cpu, "cpu");
    }

    /**
     * Docker data root size (image layers, build cache).
     *
     * @return the value, never null
     */
    public String disk() {
        return Utils.required(disk, "disk");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * Runner container memory; the Docker sidecar gets the same, so the pod costs twice this.
     *
     * @return the value, never null
     */
    public String memory() {
        return Utils.required(memory, "memory");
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
        RunnerFlavorDtoCustomVariant that = (RunnerFlavorDtoCustomVariant) o;
        return Objects.equals(cpu, that.cpu)
                && Objects.equals(disk, that.disk)
                && Objects.equals(kind, that.kind)
                && Objects.equals(memory, that.memory)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpu, disk, kind, memory, additionalProperties);
    }

    @Override
    public String toString() {
        return "RunnerFlavorDtoCustomVariant{"
                + "cpu="
                + cpu
                + ", disk="
                + disk
                + ", kind="
                + kind
                + ", memory="
                + memory
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunnerFlavorDtoCustomVariant}. */
    public static final class Builder {
        private String cpu;
        private String disk;
        private String kind = "custom";
        private String memory;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Runner container CPU; the Docker sidecar gets half.
         *
         * @param cpu the value
         * @return this builder
         */
        public Builder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        /**
         * Docker data root size (image layers, build cache).
         *
         * @param disk the value
         * @return this builder
         */
        public Builder disk(String disk) {
            this.disk = disk;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Runner container memory; the Docker sidecar gets the same, so the pod costs twice this.
         *
         * @param memory the value
         * @return this builder
         */
        public Builder memory(String memory) {
            this.memory = memory;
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
         * The {@code RunnerFlavorDtoCustomVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunnerFlavorDtoCustomVariant build() {
            Utils.checkRequired(cpu, "cpu");
            Utils.checkRequired(disk, "disk");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(memory, "memory");
            return new RunnerFlavorDtoCustomVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunnerFlavorDtoCustomVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunnerFlavorDtoCustomVariant fromJson(String json) {
        return Utils.parse(json, RunnerFlavorDtoCustomVariant.class);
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
