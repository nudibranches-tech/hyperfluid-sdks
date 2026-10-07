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
public final class ComputeDockCrdPartition {
    @JsonProperty("cpu")
    private String cpu;

    @JsonProperty("default")
    private Boolean default_;

    @JsonProperty("gpu")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> gpu = JsonField.missing();

    @JsonProperty("memory")
    private String memory;

    @JsonProperty("name")
    private String name;

    @JsonProperty("node_max")
    private Integer nodeMax;

    @JsonProperty("node_min")
    private Integer nodeMin;

    @JsonProperty("walltime_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> walltimeMax = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ComputeDockCrdPartition() {}

    private ComputeDockCrdPartition(Builder builder) {
        this.cpu = builder.cpu;
        this.default_ = builder.default_;
        this.gpu = builder.gpu;
        this.memory = builder.memory;
        this.name = builder.name;
        this.nodeMax = builder.nodeMax;
        this.nodeMin = builder.nodeMin;
        this.walltimeMax = builder.walltimeMax;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ComputeDockCrdPartition}.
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
        builder.default_ = default_;
        builder.gpu = gpu;
        builder.memory = memory;
        builder.name = name;
        builder.nodeMax = nodeMax;
        builder.nodeMin = nodeMin;
        builder.walltimeMax = walltimeMax;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code default} property.
     *
     * @return the value, never null
     */
    public Boolean default_() {
        return Utils.required(default_, "default");
    }

    /**
     * The {@code gpu} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> gpu() {
        return gpu.asOptional();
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code node_max} property.
     *
     * @return the value, never null
     */
    public Integer nodeMax() {
        return Utils.required(nodeMax, "node_max");
    }

    /**
     * The {@code node_min} property.
     *
     * @return the value, never null
     */
    public Integer nodeMin() {
        return Utils.required(nodeMin, "node_min");
    }

    /**
     * The {@code walltime_max} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> walltimeMax() {
        return walltimeMax.asOptional();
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
        ComputeDockCrdPartition that = (ComputeDockCrdPartition) o;
        return Objects.equals(cpu, that.cpu)
                && Objects.equals(default_, that.default_)
                && Objects.equals(gpu, that.gpu)
                && Objects.equals(memory, that.memory)
                && Objects.equals(name, that.name)
                && Objects.equals(nodeMax, that.nodeMax)
                && Objects.equals(nodeMin, that.nodeMin)
                && Objects.equals(walltimeMax, that.walltimeMax)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cpu,
                default_,
                gpu,
                memory,
                name,
                nodeMax,
                nodeMin,
                walltimeMax,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ComputeDockCrdPartition{"
                + "cpu="
                + cpu
                + ", default_="
                + default_
                + ", gpu="
                + gpu
                + ", memory="
                + memory
                + ", name="
                + name
                + ", nodeMax="
                + nodeMax
                + ", nodeMin="
                + nodeMin
                + ", walltimeMax="
                + walltimeMax
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ComputeDockCrdPartition}. */
    public static final class Builder {
        private String cpu;
        private Boolean default_;
        private JsonField<Integer> gpu = JsonField.missing();
        private String memory;
        private String name;
        private Integer nodeMax;
        private Integer nodeMin;
        private JsonField<String> walltimeMax = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code default} property.
         *
         * @param default_ the value
         * @return this builder
         */
        public Builder default_(Boolean default_) {
            this.default_ = default_;
            return this;
        }

        /**
         * The {@code gpu} property.
         *
         * @param gpu the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder gpu(Integer gpu) {
            this.gpu = JsonField.ofNullable(gpu);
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
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code node_max} property.
         *
         * @param nodeMax the value
         * @return this builder
         */
        public Builder nodeMax(Integer nodeMax) {
            this.nodeMax = nodeMax;
            return this;
        }

        /**
         * The {@code node_min} property.
         *
         * @param nodeMin the value
         * @return this builder
         */
        public Builder nodeMin(Integer nodeMin) {
            this.nodeMin = nodeMin;
            return this;
        }

        /**
         * The {@code walltime_max} property.
         *
         * @param walltimeMax the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder walltimeMax(String walltimeMax) {
            this.walltimeMax = JsonField.ofNullable(walltimeMax);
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
         * The {@code ComputeDockCrdPartition}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ComputeDockCrdPartition build() {
            Utils.checkRequired(cpu, "cpu");
            Utils.checkRequired(default_, "default");
            Utils.checkRequired(memory, "memory");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(nodeMax, "node_max");
            Utils.checkRequired(nodeMin, "node_min");
            return new ComputeDockCrdPartition(this);
        }
    }

    /**
     * Parse {@code json} as {@code ComputeDockCrdPartition}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ComputeDockCrdPartition fromJson(String json) {
        return Utils.parse(json, ComputeDockCrdPartition.class);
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
