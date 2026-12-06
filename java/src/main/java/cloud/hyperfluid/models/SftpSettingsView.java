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

/**
 * The organization's SFTP settings, one entry per storage zone.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpSettingsView {
    @JsonProperty("public_exposure_available")
    private Boolean publicExposureAvailable;

    @JsonProperty("zones")
    private List<SftpZoneView> zones;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpSettingsView() {}

    private SftpSettingsView(Builder builder) {
        this.publicExposureAvailable = builder.publicExposureAvailable;
        this.zones = Utils.copyList(builder.zones);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpSettingsView}.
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
        builder.publicExposureAvailable = publicExposureAvailable;
        builder.zones = Utils.mutableList(zones);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether this platform has a public Gateway for SFTP (ADR-0067 D9). While false, endpoints are
     * reachable from inside the platform only and a move to <code>tcp_route</code> is refused; a
     * zone already on <code>tcp_route</code> keeps it, unpublished. It says the Gateway is
     * configured, not that it works: the zone's <code>SftpExposed</code> condition says that.
     *
     * @return the value, never null
     */
    public Boolean publicExposureAvailable() {
        return Utils.required(publicExposureAvailable, "public_exposure_available");
    }

    /**
     * The {@code zones} property.
     *
     * @return the value, never null
     */
    public List<SftpZoneView> zones() {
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
        SftpSettingsView that = (SftpSettingsView) o;
        return Objects.equals(publicExposureAvailable, that.publicExposureAvailable)
                && Objects.equals(zones, that.zones)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(publicExposureAvailable, zones, additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpSettingsView{"
                + "publicExposureAvailable="
                + publicExposureAvailable
                + ", zones="
                + zones
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SftpSettingsView}. */
    public static final class Builder {
        private Boolean publicExposureAvailable;
        private List<SftpZoneView> zones;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether this platform has a public Gateway for SFTP (ADR-0067 D9). While false, endpoints
         * are reachable from inside the platform only and a move to <code>tcp_route</code> is
         * refused; a zone already on <code>tcp_route</code> keeps it, unpublished. It says the
         * Gateway is configured, not that it works: the zone's <code>SftpExposed</code> condition
         * says that.
         *
         * @param publicExposureAvailable the value
         * @return this builder
         */
        public Builder publicExposureAvailable(Boolean publicExposureAvailable) {
            this.publicExposureAvailable = publicExposureAvailable;
            return this;
        }

        /**
         * The {@code zones} property.
         *
         * @param zones the value
         * @return this builder
         */
        public Builder zones(List<SftpZoneView> zones) {
            this.zones = Utils.mutableList(zones);
            return this;
        }

        /**
         * Adds an item to {@code zones}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addZonesItem(SftpZoneView item) {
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
         * The {@code SftpSettingsView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpSettingsView build() {
            Utils.checkRequired(publicExposureAvailable, "public_exposure_available");
            Utils.checkRequired(zones, "zones");
            return new SftpSettingsView(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpSettingsView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpSettingsView fromJson(String json) {
        return Utils.parse(json, SftpSettingsView.class);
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
