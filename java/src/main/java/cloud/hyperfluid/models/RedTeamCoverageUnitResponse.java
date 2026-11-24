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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamCoverageUnitResponse {
    @JsonProperty("coverage_id")
    private String coverageId;

    @JsonProperty("status")
    private CoverageStatus status;

    @JsonProperty("unit")
    private CoverageUnit unit;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamCoverageUnitResponse() {}

    private RedTeamCoverageUnitResponse(Builder builder) {
        this.coverageId = builder.coverageId;
        this.status = builder.status;
        this.unit = builder.unit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamCoverageUnitResponse}.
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
        builder.coverageId = coverageId;
        builder.status = status;
        builder.unit = unit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code coverage_id} property.
     *
     * @return the value, never null
     */
    public String coverageId() {
        return Utils.required(coverageId, "coverage_id");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public CoverageStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code unit} property.
     *
     * @return the value, never null
     */
    public CoverageUnit unit() {
        return Utils.required(unit, "unit");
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
        RedTeamCoverageUnitResponse that = (RedTeamCoverageUnitResponse) o;
        return Objects.equals(coverageId, that.coverageId)
                && Objects.equals(status, that.status)
                && Objects.equals(unit, that.unit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(coverageId, status, unit, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamCoverageUnitResponse{"
                + "coverageId="
                + coverageId
                + ", status="
                + status
                + ", unit="
                + unit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamCoverageUnitResponse}. */
    public static final class Builder {
        private String coverageId;
        private CoverageStatus status;
        private CoverageUnit unit;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code coverage_id} property.
         *
         * @param coverageId the value
         * @return this builder
         */
        public Builder coverageId(String coverageId) {
            this.coverageId = coverageId;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(CoverageStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code unit} property.
         *
         * @param unit the value
         * @return this builder
         */
        public Builder unit(CoverageUnit unit) {
            this.unit = unit;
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
         * The {@code RedTeamCoverageUnitResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamCoverageUnitResponse build() {
            Utils.checkRequired(coverageId, "coverage_id");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(unit, "unit");
            return new RedTeamCoverageUnitResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamCoverageUnitResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamCoverageUnitResponse fromJson(String json) {
        return Utils.parse(json, RedTeamCoverageUnitResponse.class);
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
