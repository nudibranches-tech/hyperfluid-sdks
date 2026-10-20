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
public final class InstanceUsageDto {
    @JsonProperty("cpu_millicores")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> cpuMillicores = JsonField.missing();

    @JsonProperty("memory_mib")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> memoryMib = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("restarts")
    private Long restarts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InstanceUsageDto() {}

    private InstanceUsageDto(Builder builder) {
        this.cpuMillicores = builder.cpuMillicores;
        this.memoryMib = builder.memoryMib;
        this.name = builder.name;
        this.restarts = builder.restarts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InstanceUsageDto}.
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
        builder.cpuMillicores = cpuMillicores;
        builder.memoryMib = memoryMib;
        builder.name = name;
        builder.restarts = restarts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cpu_millicores} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> cpuMillicores() {
        return cpuMillicores.asOptional();
    }

    /**
     * The {@code memory_mib} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> memoryMib() {
        return memoryMib.asOptional();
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
     * Container restarts of this instance over the range.
     *
     * @return the value, never null
     */
    public Long restarts() {
        return Utils.required(restarts, "restarts");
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
        InstanceUsageDto that = (InstanceUsageDto) o;
        return Objects.equals(cpuMillicores, that.cpuMillicores)
                && Objects.equals(memoryMib, that.memoryMib)
                && Objects.equals(name, that.name)
                && Objects.equals(restarts, that.restarts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpuMillicores, memoryMib, name, restarts, additionalProperties);
    }

    @Override
    public String toString() {
        return "InstanceUsageDto{"
                + "cpuMillicores="
                + cpuMillicores
                + ", memoryMib="
                + memoryMib
                + ", name="
                + name
                + ", restarts="
                + restarts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InstanceUsageDto}. */
    public static final class Builder {
        private JsonField<Double> cpuMillicores = JsonField.missing();
        private JsonField<Double> memoryMib = JsonField.missing();
        private String name;
        private Long restarts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cpu_millicores} property.
         *
         * @param cpuMillicores the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuMillicores(Double cpuMillicores) {
            this.cpuMillicores = JsonField.ofNullable(cpuMillicores);
            return this;
        }

        /**
         * The {@code memory_mib} property.
         *
         * @param memoryMib the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryMib(Double memoryMib) {
            this.memoryMib = JsonField.ofNullable(memoryMib);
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
         * Container restarts of this instance over the range.
         *
         * @param restarts the value
         * @return this builder
         */
        public Builder restarts(Long restarts) {
            this.restarts = restarts;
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
         * The {@code InstanceUsageDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InstanceUsageDto build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(restarts, "restarts");
            return new InstanceUsageDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code InstanceUsageDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InstanceUsageDto fromJson(String json) {
        return Utils.parse(json, InstanceUsageDto.class);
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
