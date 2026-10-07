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
 * The envelope a <code>custom</code> flavor must fit in, as quantity strings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomFlavorBoundsDto {
    @JsonProperty("cpu_max")
    private String cpuMax;

    @JsonProperty("cpu_min")
    private String cpuMin;

    @JsonProperty("disk_max")
    private String diskMax;

    @JsonProperty("disk_min")
    private String diskMin;

    @JsonProperty("memory_max")
    private String memoryMax;

    @JsonProperty("memory_min")
    private String memoryMin;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomFlavorBoundsDto() {}

    private CustomFlavorBoundsDto(Builder builder) {
        this.cpuMax = builder.cpuMax;
        this.cpuMin = builder.cpuMin;
        this.diskMax = builder.diskMax;
        this.diskMin = builder.diskMin;
        this.memoryMax = builder.memoryMax;
        this.memoryMin = builder.memoryMin;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomFlavorBoundsDto}.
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
        builder.cpuMax = cpuMax;
        builder.cpuMin = cpuMin;
        builder.diskMax = diskMax;
        builder.diskMin = diskMin;
        builder.memoryMax = memoryMax;
        builder.memoryMin = memoryMin;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cpu_max} property.
     *
     * @return the value, never null
     */
    public String cpuMax() {
        return Utils.required(cpuMax, "cpu_max");
    }

    /**
     * The {@code cpu_min} property.
     *
     * @return the value, never null
     */
    public String cpuMin() {
        return Utils.required(cpuMin, "cpu_min");
    }

    /**
     * The {@code disk_max} property.
     *
     * @return the value, never null
     */
    public String diskMax() {
        return Utils.required(diskMax, "disk_max");
    }

    /**
     * The {@code disk_min} property.
     *
     * @return the value, never null
     */
    public String diskMin() {
        return Utils.required(diskMin, "disk_min");
    }

    /**
     * The {@code memory_max} property.
     *
     * @return the value, never null
     */
    public String memoryMax() {
        return Utils.required(memoryMax, "memory_max");
    }

    /**
     * The {@code memory_min} property.
     *
     * @return the value, never null
     */
    public String memoryMin() {
        return Utils.required(memoryMin, "memory_min");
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
        CustomFlavorBoundsDto that = (CustomFlavorBoundsDto) o;
        return Objects.equals(cpuMax, that.cpuMax)
                && Objects.equals(cpuMin, that.cpuMin)
                && Objects.equals(diskMax, that.diskMax)
                && Objects.equals(diskMin, that.diskMin)
                && Objects.equals(memoryMax, that.memoryMax)
                && Objects.equals(memoryMin, that.memoryMin)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cpuMax, cpuMin, diskMax, diskMin, memoryMax, memoryMin, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomFlavorBoundsDto{"
                + "cpuMax="
                + cpuMax
                + ", cpuMin="
                + cpuMin
                + ", diskMax="
                + diskMax
                + ", diskMin="
                + diskMin
                + ", memoryMax="
                + memoryMax
                + ", memoryMin="
                + memoryMin
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomFlavorBoundsDto}. */
    public static final class Builder {
        private String cpuMax;
        private String cpuMin;
        private String diskMax;
        private String diskMin;
        private String memoryMax;
        private String memoryMin;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cpu_max} property.
         *
         * @param cpuMax the value
         * @return this builder
         */
        public Builder cpuMax(String cpuMax) {
            this.cpuMax = cpuMax;
            return this;
        }

        /**
         * The {@code cpu_min} property.
         *
         * @param cpuMin the value
         * @return this builder
         */
        public Builder cpuMin(String cpuMin) {
            this.cpuMin = cpuMin;
            return this;
        }

        /**
         * The {@code disk_max} property.
         *
         * @param diskMax the value
         * @return this builder
         */
        public Builder diskMax(String diskMax) {
            this.diskMax = diskMax;
            return this;
        }

        /**
         * The {@code disk_min} property.
         *
         * @param diskMin the value
         * @return this builder
         */
        public Builder diskMin(String diskMin) {
            this.diskMin = diskMin;
            return this;
        }

        /**
         * The {@code memory_max} property.
         *
         * @param memoryMax the value
         * @return this builder
         */
        public Builder memoryMax(String memoryMax) {
            this.memoryMax = memoryMax;
            return this;
        }

        /**
         * The {@code memory_min} property.
         *
         * @param memoryMin the value
         * @return this builder
         */
        public Builder memoryMin(String memoryMin) {
            this.memoryMin = memoryMin;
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
         * The {@code CustomFlavorBoundsDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomFlavorBoundsDto build() {
            Utils.checkRequired(cpuMax, "cpu_max");
            Utils.checkRequired(cpuMin, "cpu_min");
            Utils.checkRequired(diskMax, "disk_max");
            Utils.checkRequired(diskMin, "disk_min");
            Utils.checkRequired(memoryMax, "memory_max");
            Utils.checkRequired(memoryMin, "memory_min");
            return new CustomFlavorBoundsDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomFlavorBoundsDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CustomFlavorBoundsDto fromJson(String json) {
        return Utils.parse(json, CustomFlavorBoundsDto.class);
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
