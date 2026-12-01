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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Audit payload for an organization admin's SFTP exposure change. Recorded once per request that
 * moves at least one zone, before any zone is written; a request that moves none records nothing.
 *
 * <p>Zones can disagree before the change (one written by an earlier request, another not reached
 * by the feature sync yet), so the previous exposure is recorded per zone rather than as one value.
 * Zones already at the requested exposure are left out: they did not change.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpExposureChangedLog {
    @JsonProperty("actor")
    private UUID actor;

    @JsonProperty("exposure")
    private SftpExposureSetting exposure;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("zones")
    private List<SftpZoneExposureChange> zones;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpExposureChangedLog() {}

    private SftpExposureChangedLog(Builder builder) {
        this.actor = builder.actor;
        this.exposure = builder.exposure;
        this.organizationId = builder.organizationId;
        this.zones = Utils.copyList(builder.zones);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpExposureChangedLog}.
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
        builder.actor = actor;
        builder.exposure = exposure;
        builder.organizationId = organizationId;
        builder.zones = Utils.mutableList(zones);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The caller's validated Keycloak subject, the same value as the entry's <code>oauth_id</code>.
     *
     * @return the value, never null
     */
    public UUID actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The {@code exposure} property.
     *
     * @return the value, never null
     */
    public SftpExposureSetting exposure() {
        return Utils.required(exposure, "exposure");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The zones the change moves, primary zone first.
     *
     * @return the value, never null
     */
    public List<SftpZoneExposureChange> zones() {
        return Utils.required(zones, "zones");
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
        SftpExposureChangedLog that = (SftpExposureChangedLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(exposure, that.exposure)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(zones, that.zones)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actor, exposure, organizationId, zones, additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpExposureChangedLog{"
                + "actor="
                + actor
                + ", exposure="
                + exposure
                + ", organizationId="
                + organizationId
                + ", zones="
                + zones
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SftpExposureChangedLog}. */
    public static final class Builder {
        private UUID actor;
        private SftpExposureSetting exposure;
        private UUID organizationId;
        private List<SftpZoneExposureChange> zones;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The caller's validated Keycloak subject, the same value as the entry's <code>oauth_id
         * </code>.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(UUID actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The {@code exposure} property.
         *
         * @param exposure the value
         * @return this builder
         */
        public Builder exposure(SftpExposureSetting exposure) {
            this.exposure = exposure;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The zones the change moves, primary zone first.
         *
         * @param zones the value
         * @return this builder
         */
        public Builder zones(List<SftpZoneExposureChange> zones) {
            this.zones = Utils.mutableList(zones);
            return this;
        }

        /**
         * Adds an item to {@code zones}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addZonesItem(SftpZoneExposureChange item) {
            if (this.zones == null) {
                this.zones = new ArrayList<>();
            }
            this.zones.add(item);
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
         * The {@code SftpExposureChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpExposureChangedLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(exposure, "exposure");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(zones, "zones");
            return new SftpExposureChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpExposureChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpExposureChangedLog fromJson(String json) {
        return Utils.parse(json, SftpExposureChangedLog.class);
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
