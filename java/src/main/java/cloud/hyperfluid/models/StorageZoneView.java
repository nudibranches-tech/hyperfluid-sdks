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
 * A <code>cephZones</code> catalog entry joined with whether the org has enabled it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StorageZoneView {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("external_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalEndpoint = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("primary")
    private Boolean primary;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("s3_gateway_enabled")
    private Boolean s3GatewayEnabled;

    @JsonProperty("zone_id")
    private String zoneId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StorageZoneView() {}

    private StorageZoneView(Builder builder) {
        this.description = builder.description;
        this.enabled = builder.enabled;
        this.externalEndpoint = builder.externalEndpoint;
        this.name = builder.name;
        this.primary = builder.primary;
        this.ready = builder.ready;
        this.s3GatewayEnabled = builder.s3GatewayEnabled;
        this.zoneId = builder.zoneId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StorageZoneView}.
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
        builder.description = description;
        builder.enabled = enabled;
        builder.externalEndpoint = externalEndpoint;
        builder.name = name;
        builder.primary = primary;
        builder.ready = ready;
        builder.s3GatewayEnabled = s3GatewayEnabled;
        builder.zoneId = zoneId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Whether an OrgStorage exists for this org in this zone.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * External S3 endpoint of the zone's OrgStorage, once provisioned.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalEndpoint() {
        return externalEndpoint.asOptional();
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
     * The primary zone every org has; always enabled and never removable.
     *
     * @return the value, never null
     */
    public Boolean primary() {
        return Utils.required(primary, "primary");
    }

    /**
     * Whether the zone's OrgStorage is Ready (only meaningful when enabled).
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * Whether this zone runs an S3 gateway (<code>spec.s3Gateway.enabled</code>, else the cluster
     * default). The console uses it to hide gateway affordances rather than offer one that can only
     * 409.
     *
     * @return the value, never null
     */
    public Boolean s3GatewayEnabled() {
        return Utils.required(s3GatewayEnabled, "s3_gateway_enabled");
    }

    /**
     * The {@code zone_id} property.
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
        StorageZoneView that = (StorageZoneView) o;
        return Objects.equals(description, that.description)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(externalEndpoint, that.externalEndpoint)
                && Objects.equals(name, that.name)
                && Objects.equals(primary, that.primary)
                && Objects.equals(ready, that.ready)
                && Objects.equals(s3GatewayEnabled, that.s3GatewayEnabled)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description,
                enabled,
                externalEndpoint,
                name,
                primary,
                ready,
                s3GatewayEnabled,
                zoneId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "StorageZoneView{"
                + "description="
                + description
                + ", enabled="
                + enabled
                + ", externalEndpoint="
                + externalEndpoint
                + ", name="
                + name
                + ", primary="
                + primary
                + ", ready="
                + ready
                + ", s3GatewayEnabled="
                + s3GatewayEnabled
                + ", zoneId="
                + zoneId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StorageZoneView}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private Boolean enabled;
        private JsonField<String> externalEndpoint = JsonField.missing();
        private String name;
        private Boolean primary;
        private Boolean ready;
        private Boolean s3GatewayEnabled;
        private String zoneId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Whether an OrgStorage exists for this org in this zone.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * External S3 endpoint of the zone's OrgStorage, once provisioned.
         *
         * @param externalEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalEndpoint(String externalEndpoint) {
            this.externalEndpoint = JsonField.ofNullable(externalEndpoint);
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
         * The primary zone every org has; always enabled and never removable.
         *
         * @param primary the value
         * @return this builder
         */
        public Builder primary(Boolean primary) {
            this.primary = primary;
            return this;
        }

        /**
         * Whether the zone's OrgStorage is Ready (only meaningful when enabled).
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * Whether this zone runs an S3 gateway (<code>spec.s3Gateway.enabled</code>, else the
         * cluster default). The console uses it to hide gateway affordances rather than offer one
         * that can only 409.
         *
         * @param s3GatewayEnabled the value
         * @return this builder
         */
        public Builder s3GatewayEnabled(Boolean s3GatewayEnabled) {
            this.s3GatewayEnabled = s3GatewayEnabled;
            return this;
        }

        /**
         * The {@code zone_id} property.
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
         * The {@code StorageZoneView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StorageZoneView build() {
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(primary, "primary");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(s3GatewayEnabled, "s3_gateway_enabled");
            Utils.checkRequired(zoneId, "zone_id");
            return new StorageZoneView(this);
        }
    }

    /**
     * Parse {@code json} as {@code StorageZoneView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StorageZoneView fromJson(String json) {
        return Utils.parse(json, StorageZoneView.class);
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
