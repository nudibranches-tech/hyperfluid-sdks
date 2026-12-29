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
 * Audit payload for an export of the vulnerabilities of an organization's workloads.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkloadVulnerabilitiesExportedLog {
    @JsonProperty("format")
    private String format;

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("vulnerabilities")
    private Integer vulnerabilities;

    @JsonProperty("workloads")
    private Integer workloads;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkloadVulnerabilitiesExportedLog() {}

    private WorkloadVulnerabilitiesExportedLog(Builder builder) {
        this.format = builder.format;
        this.harborId = builder.harborId;
        this.vulnerabilities = builder.vulnerabilities;
        this.workloads = builder.workloads;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkloadVulnerabilitiesExportedLog}.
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
        builder.format = format;
        builder.harborId = harborId;
        builder.vulnerabilities = vulnerabilities;
        builder.workloads = workloads;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>json</code>, <code>csv</code> or <code>markdown</code>.
     *
     * @return the value, never null
     */
    public String format() {
        return Utils.required(format, "format");
    }

    /**
     * The exported environment; absent when the export covers all of them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * How many vulnerabilities it carried.
     *
     * @return the value, never null
     */
    public Integer vulnerabilities() {
        return Utils.required(vulnerabilities, "vulnerabilities");
    }

    /**
     * How many workloads the export covered.
     *
     * @return the value, never null
     */
    public Integer workloads() {
        return Utils.required(workloads, "workloads");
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
        WorkloadVulnerabilitiesExportedLog that = (WorkloadVulnerabilitiesExportedLog) o;
        return Objects.equals(format, that.format)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(vulnerabilities, that.vulnerabilities)
                && Objects.equals(workloads, that.workloads)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(format, harborId, vulnerabilities, workloads, additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkloadVulnerabilitiesExportedLog{"
                + "format="
                + format
                + ", harborId="
                + harborId
                + ", vulnerabilities="
                + vulnerabilities
                + ", workloads="
                + workloads
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkloadVulnerabilitiesExportedLog}. */
    public static final class Builder {
        private String format;
        private JsonField<UUID> harborId = JsonField.missing();
        private Integer vulnerabilities;
        private Integer workloads;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>json</code>, <code>csv</code> or <code>markdown</code>.
         *
         * @param format the value
         * @return this builder
         */
        public Builder format(String format) {
            this.format = format;
            return this;
        }

        /**
         * The exported environment; absent when the export covers all of them.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * How many vulnerabilities it carried.
         *
         * @param vulnerabilities the value
         * @return this builder
         */
        public Builder vulnerabilities(Integer vulnerabilities) {
            this.vulnerabilities = vulnerabilities;
            return this;
        }

        /**
         * How many workloads the export covered.
         *
         * @param workloads the value
         * @return this builder
         */
        public Builder workloads(Integer workloads) {
            this.workloads = workloads;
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
         * The {@code WorkloadVulnerabilitiesExportedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkloadVulnerabilitiesExportedLog build() {
            Utils.checkRequired(format, "format");
            Utils.checkRequired(vulnerabilities, "vulnerabilities");
            Utils.checkRequired(workloads, "workloads");
            return new WorkloadVulnerabilitiesExportedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkloadVulnerabilitiesExportedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkloadVulnerabilitiesExportedLog fromJson(String json) {
        return Utils.parse(json, WorkloadVulnerabilitiesExportedLog.class);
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
