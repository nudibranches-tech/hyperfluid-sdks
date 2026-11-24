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
public final class BackupTargetVolumePointsResponse {
    @JsonProperty("restorable_points")
    private Integer restorablePoints;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BackupTargetVolumePointsResponse() {}

    private BackupTargetVolumePointsResponse(Builder builder) {
        this.restorablePoints = builder.restorablePoints;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BackupTargetVolumePointsResponse}.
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
        builder.restorablePoints = restorablePoints;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Completed volume restore points kept on this target, of every app and workstation of the
     * environment. Deleting the target makes them unrestorable from Hyperfluid; they stay in the
     * bucket.
     *
     * @return the value, never null
     */
    public Integer restorablePoints() {
        return Utils.required(restorablePoints, "restorable_points");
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
        BackupTargetVolumePointsResponse that = (BackupTargetVolumePointsResponse) o;
        return Objects.equals(restorablePoints, that.restorablePoints)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(restorablePoints, additionalProperties);
    }

    @Override
    public String toString() {
        return "BackupTargetVolumePointsResponse{"
                + "restorablePoints="
                + restorablePoints
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BackupTargetVolumePointsResponse}. */
    public static final class Builder {
        private Integer restorablePoints;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Completed volume restore points kept on this target, of every app and workstation of the
         * environment. Deleting the target makes them unrestorable from Hyperfluid; they stay in
         * the bucket.
         *
         * @param restorablePoints the value
         * @return this builder
         */
        public Builder restorablePoints(Integer restorablePoints) {
            this.restorablePoints = restorablePoints;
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
         * The {@code BackupTargetVolumePointsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BackupTargetVolumePointsResponse build() {
            Utils.checkRequired(restorablePoints, "restorable_points");
            return new BackupTargetVolumePointsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BackupTargetVolumePointsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BackupTargetVolumePointsResponse fromJson(String json) {
        return Utils.parse(json, BackupTargetVolumePointsResponse.class);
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
