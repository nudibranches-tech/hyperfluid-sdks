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
 * One storage zone whose exposure the change moves.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpZoneExposureChange {
    @JsonProperty("previous_exposure")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SftpExposureSetting> previousExposure = JsonField.missing();

    @JsonProperty("zone_id")
    private String zoneId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpZoneExposureChange() {}

    private SftpZoneExposureChange(Builder builder) {
        this.previousExposure = builder.previousExposure;
        this.zoneId = builder.zoneId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpZoneExposureChange}.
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
        builder.previousExposure = previousExposure;
        builder.zoneId = zoneId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code previous_exposure} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SftpExposureSetting> previousExposure() {
        return previousExposure.asOptional();
    }

    /**
     * Catalog id of the storage zone (<code>default</code> for the primary).
     *
     * @return the value, never null
     */
    public String zoneId() {
        return Utils.required(zoneId, "zone_id");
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
        SftpZoneExposureChange that = (SftpZoneExposureChange) o;
        return Objects.equals(previousExposure, that.previousExposure)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(previousExposure, zoneId, additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpZoneExposureChange{"
                + "previousExposure="
                + previousExposure
                + ", zoneId="
                + zoneId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SftpZoneExposureChange}. */
    public static final class Builder {
        private JsonField<SftpExposureSetting> previousExposure = JsonField.missing();
        private String zoneId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code previous_exposure} property.
         *
         * @param previousExposure the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previousExposure(SftpExposureSetting previousExposure) {
            this.previousExposure = JsonField.ofNullable(previousExposure);
            return this;
        }

        /**
         * Catalog id of the storage zone (<code>default</code> for the primary).
         *
         * @param zoneId the value
         * @return this builder
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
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
         * The {@code SftpZoneExposureChange}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpZoneExposureChange build() {
            Utils.checkRequired(zoneId, "zone_id");
            return new SftpZoneExposureChange(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpZoneExposureChange}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpZoneExposureChange fromJson(String json) {
        return Utils.parse(json, SftpZoneExposureChange.class);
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
