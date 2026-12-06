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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The sandbox's live usage against the limits of its size. A field is <code>null</code> when it
 * could not be measured (no metrics-server, a failed exec, no limit set); a CPU of 0 is an idle
 * sandbox.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeSessionResources {
    @JsonProperty("cpu_limit_millicores")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> cpuLimitMillicores = JsonField.missing();

    @JsonProperty("cpu_millicores")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> cpuMillicores = JsonField.missing();

    @JsonProperty("disk_total_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> diskTotalBytes = JsonField.missing();

    @JsonProperty("disk_used_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> diskUsedBytes = JsonField.missing();

    @JsonProperty("measured_at")
    private OffsetDateTime measuredAt;

    @JsonProperty("memory_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> memoryBytes = JsonField.missing();

    @JsonProperty("memory_limit_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> memoryLimitBytes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeSessionResources() {}

    private CodeSessionResources(Builder builder) {
        this.cpuLimitMillicores = builder.cpuLimitMillicores;
        this.cpuMillicores = builder.cpuMillicores;
        this.diskTotalBytes = builder.diskTotalBytes;
        this.diskUsedBytes = builder.diskUsedBytes;
        this.measuredAt = builder.measuredAt;
        this.memoryBytes = builder.memoryBytes;
        this.memoryLimitBytes = builder.memoryLimitBytes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeSessionResources}.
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
        builder.cpuLimitMillicores = cpuLimitMillicores;
        builder.cpuMillicores = cpuMillicores;
        builder.diskTotalBytes = diskTotalBytes;
        builder.diskUsedBytes = diskUsedBytes;
        builder.measuredAt = measuredAt;
        builder.memoryBytes = memoryBytes;
        builder.memoryLimitBytes = memoryLimitBytes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cpu_limit_millicores} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> cpuLimitMillicores() {
        return cpuLimitMillicores.asOptional();
    }

    /**
     * CPU used, summed over the pod's containers.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> cpuMillicores() {
        return cpuMillicores.asOptional();
    }

    /**
     * The {@code disk_total_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> diskTotalBytes() {
        return diskTotalBytes.asOptional();
    }

    /**
     * Used and total size of the workspace volume.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> diskUsedBytes() {
        return diskUsedBytes.asOptional();
    }

    /**
     * When the sandbox was measured; readings are shared for a few seconds.
     *
     * @return the value, never null
     */
    public OffsetDateTime measuredAt() {
        return Utils.required(measuredAt, "measured_at");
    }

    /**
     * Memory used, summed over the pod's containers.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> memoryBytes() {
        return memoryBytes.asOptional();
    }

    /**
     * The {@code memory_limit_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> memoryLimitBytes() {
        return memoryLimitBytes.asOptional();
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
        CodeSessionResources that = (CodeSessionResources) o;
        return Objects.equals(cpuLimitMillicores, that.cpuLimitMillicores)
                && Objects.equals(cpuMillicores, that.cpuMillicores)
                && Objects.equals(diskTotalBytes, that.diskTotalBytes)
                && Objects.equals(diskUsedBytes, that.diskUsedBytes)
                && Objects.equals(measuredAt, that.measuredAt)
                && Objects.equals(memoryBytes, that.memoryBytes)
                && Objects.equals(memoryLimitBytes, that.memoryLimitBytes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cpuLimitMillicores,
                cpuMillicores,
                diskTotalBytes,
                diskUsedBytes,
                measuredAt,
                memoryBytes,
                memoryLimitBytes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeSessionResources{"
                + "cpuLimitMillicores="
                + cpuLimitMillicores
                + ", cpuMillicores="
                + cpuMillicores
                + ", diskTotalBytes="
                + diskTotalBytes
                + ", diskUsedBytes="
                + diskUsedBytes
                + ", measuredAt="
                + measuredAt
                + ", memoryBytes="
                + memoryBytes
                + ", memoryLimitBytes="
                + memoryLimitBytes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeSessionResources}. */
    public static final class Builder {
        private JsonField<Long> cpuLimitMillicores = JsonField.missing();
        private JsonField<Long> cpuMillicores = JsonField.missing();
        private JsonField<Long> diskTotalBytes = JsonField.missing();
        private JsonField<Long> diskUsedBytes = JsonField.missing();
        private OffsetDateTime measuredAt;
        private JsonField<Long> memoryBytes = JsonField.missing();
        private JsonField<Long> memoryLimitBytes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cpu_limit_millicores} property.
         *
         * @param cpuLimitMillicores the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuLimitMillicores(Long cpuLimitMillicores) {
            this.cpuLimitMillicores = JsonField.ofNullable(cpuLimitMillicores);
            return this;
        }

        /**
         * CPU used, summed over the pod's containers.
         *
         * @param cpuMillicores the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuMillicores(Long cpuMillicores) {
            this.cpuMillicores = JsonField.ofNullable(cpuMillicores);
            return this;
        }

        /**
         * The {@code disk_total_bytes} property.
         *
         * @param diskTotalBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder diskTotalBytes(Long diskTotalBytes) {
            this.diskTotalBytes = JsonField.ofNullable(diskTotalBytes);
            return this;
        }

        /**
         * Used and total size of the workspace volume.
         *
         * @param diskUsedBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder diskUsedBytes(Long diskUsedBytes) {
            this.diskUsedBytes = JsonField.ofNullable(diskUsedBytes);
            return this;
        }

        /**
         * When the sandbox was measured; readings are shared for a few seconds.
         *
         * @param measuredAt the value
         * @return this builder
         */
        public Builder measuredAt(OffsetDateTime measuredAt) {
            this.measuredAt = measuredAt;
            return this;
        }

        /**
         * Memory used, summed over the pod's containers.
         *
         * @param memoryBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryBytes(Long memoryBytes) {
            this.memoryBytes = JsonField.ofNullable(memoryBytes);
            return this;
        }

        /**
         * The {@code memory_limit_bytes} property.
         *
         * @param memoryLimitBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryLimitBytes(Long memoryLimitBytes) {
            this.memoryLimitBytes = JsonField.ofNullable(memoryLimitBytes);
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
         * The {@code CodeSessionResources}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeSessionResources build() {
            Utils.checkRequired(measuredAt, "measured_at");
            return new CodeSessionResources(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeSessionResources}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeSessionResources fromJson(String json) {
        return Utils.parse(json, CodeSessionResources.class);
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
