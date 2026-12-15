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
    @JsonProperty("always_enabled")
    private Boolean alwaysEnabled;

    @JsonProperty("bucket_options")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ZoneBucketOptions> bucketOptions = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("driver")
    private BackendDriver driver;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpoint = JsonField.missing();

    @JsonProperty("external_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalEndpoint = JsonField.missing();

    @JsonProperty("grant_primary")
    private Boolean grantPrimary;

    @JsonProperty("granted")
    private Boolean granted;

    @JsonProperty("name")
    private String name;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("s3_gateway_enabled")
    private Boolean s3GatewayEnabled;

    @JsonProperty("s3_name_prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> s3NamePrefix = JsonField.missing();

    @JsonProperty("tier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tier = JsonField.missing();

    @JsonProperty("zone_id")
    private String zoneId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StorageZoneView() {}

    private StorageZoneView(Builder builder) {
        this.alwaysEnabled = builder.alwaysEnabled;
        this.bucketOptions = builder.bucketOptions;
        this.description = builder.description;
        this.driver = builder.driver;
        this.enabled = builder.enabled;
        this.endpoint = builder.endpoint;
        this.externalEndpoint = builder.externalEndpoint;
        this.grantPrimary = builder.grantPrimary;
        this.granted = builder.granted;
        this.name = builder.name;
        this.ready = builder.ready;
        this.s3GatewayEnabled = builder.s3GatewayEnabled;
        this.s3NamePrefix = builder.s3NamePrefix;
        this.tier = builder.tier;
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
        builder.alwaysEnabled = alwaysEnabled;
        builder.bucketOptions = bucketOptions;
        builder.description = description;
        builder.driver = driver;
        builder.enabled = enabled;
        builder.endpoint = endpoint;
        builder.externalEndpoint = externalEndpoint;
        builder.grantPrimary = grantPrimary;
        builder.granted = granted;
        builder.name = name;
        builder.ready = ready;
        builder.s3GatewayEnabled = s3GatewayEnabled;
        builder.s3NamePrefix = s3NamePrefix;
        builder.tier = tier;
        builder.zoneId = zoneId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The platform's <code>default</code> zone: enabled for every organization and every
     * environment, so it can be neither enabled nor narrowed.
     *
     * @return the value, never null
     */
    public Boolean alwaysEnabled() {
        return Utils.required(alwaysEnabled, "always_enabled");
    }

    /**
     * The {@code bucket_options} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ZoneBucketOptions> bucketOptions() {
        return bucketOptions.asOptional();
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
     * The {@code driver} property.
     *
     * @return the value, never null
     */
    public BackendDriver driver() {
        return Utils.required(driver, "driver");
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
     * The backend's own declared endpoint, present only for an <code>s3</code>-driver backend (its
     * <code>spec.s3.endpoint</code>) — known even before the organization enables it. A <code>
     * cephRgw</code> backend has no endpoint of its own; once enabled its per-organization endpoint
     * is <code>external_endpoint</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpoint() {
        return endpoint.asOptional();
    }

    /**
     * External S3 endpoint of the zone's OrgStorage, once provisioned. s0's own external endpoint
     * (ADR-0048 Amendment 1 / decommission PR 7, decision 7, 2026-09-30: RGW no longer has one at
     * all).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalEndpoint() {
        return externalEndpoint.asOptional();
    }

    /**
     * The organization's <code>ObjectStorageGrant</code> on this zone marks it <code>spec.primary
     * </code>, set from the cockpit: its default zone for new buckets, which the bucket-creation
     * picker preselects.
     *
     * @return the value, never null
     */
    public Boolean grantPrimary() {
        return Utils.required(grantPrimary, "grant_primary");
    }

    /**
     * Always <code>true</code>: this listing already excludes every zone the organization's grant
     * does not cover (ADR-0048 D4). Kept explicit so a client never has to infer "granted" from
     * list membership alone.
     *
     * @return the value, never null
     */
    public Boolean granted() {
        return Utils.required(granted, "granted");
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
     * The fixed prefix every bucket's S3 name gets on this zone, present only when its driver is
     * <code>s3</code> (ADR-0048 D6): the console always prepends it, so the create form shows it as
     * a non-editable part of the name instead of letting the tenant type a name the backend would
     * refuse.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> s3NamePrefix() {
        return s3NamePrefix.asOptional();
    }

    /**
     * The backend's free-form tier label (<code>standard</code>, <code>archive</code>, <code>
     * nvme-hot</code>, ...), presentation only (ADR-0048 decision 43). Absent when the backend
     * declares none: no default is resolved, and no tier is shown.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tier() {
        return tier.asOptional();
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
        return Objects.equals(alwaysEnabled, that.alwaysEnabled)
                && Objects.equals(bucketOptions, that.bucketOptions)
                && Objects.equals(description, that.description)
                && Objects.equals(driver, that.driver)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(externalEndpoint, that.externalEndpoint)
                && Objects.equals(grantPrimary, that.grantPrimary)
                && Objects.equals(granted, that.granted)
                && Objects.equals(name, that.name)
                && Objects.equals(ready, that.ready)
                && Objects.equals(s3GatewayEnabled, that.s3GatewayEnabled)
                && Objects.equals(s3NamePrefix, that.s3NamePrefix)
                && Objects.equals(tier, that.tier)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alwaysEnabled,
                bucketOptions,
                description,
                driver,
                enabled,
                endpoint,
                externalEndpoint,
                grantPrimary,
                granted,
                name,
                ready,
                s3GatewayEnabled,
                s3NamePrefix,
                tier,
                zoneId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "StorageZoneView{"
                + "alwaysEnabled="
                + alwaysEnabled
                + ", bucketOptions="
                + bucketOptions
                + ", description="
                + description
                + ", driver="
                + driver
                + ", enabled="
                + enabled
                + ", endpoint="
                + endpoint
                + ", externalEndpoint="
                + externalEndpoint
                + ", grantPrimary="
                + grantPrimary
                + ", granted="
                + granted
                + ", name="
                + name
                + ", ready="
                + ready
                + ", s3GatewayEnabled="
                + s3GatewayEnabled
                + ", s3NamePrefix="
                + s3NamePrefix
                + ", tier="
                + tier
                + ", zoneId="
                + zoneId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StorageZoneView}. */
    public static final class Builder {
        private Boolean alwaysEnabled;
        private JsonField<ZoneBucketOptions> bucketOptions = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private BackendDriver driver;
        private Boolean enabled;
        private JsonField<String> endpoint = JsonField.missing();
        private JsonField<String> externalEndpoint = JsonField.missing();
        private Boolean grantPrimary;
        private Boolean granted;
        private String name;
        private Boolean ready;
        private Boolean s3GatewayEnabled;
        private JsonField<String> s3NamePrefix = JsonField.missing();
        private JsonField<String> tier = JsonField.missing();
        private String zoneId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The platform's <code>default</code> zone: enabled for every organization and every
         * environment, so it can be neither enabled nor narrowed.
         *
         * @param alwaysEnabled the value
         * @return this builder
         */
        public Builder alwaysEnabled(Boolean alwaysEnabled) {
            this.alwaysEnabled = alwaysEnabled;
            return this;
        }

        /**
         * The {@code bucket_options} property.
         *
         * @param bucketOptions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucketOptions(ZoneBucketOptions bucketOptions) {
            this.bucketOptions = JsonField.ofNullable(bucketOptions);
            return this;
        }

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
         * The {@code driver} property.
         *
         * @param driver the value
         * @return this builder
         */
        public Builder driver(BackendDriver driver) {
            this.driver = driver;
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
         * The backend's own declared endpoint, present only for an <code>s3</code>-driver backend
         * (its <code>spec.s3.endpoint</code>) — known even before the organization enables it. A
         * <code>cephRgw</code> backend has no endpoint of its own; once enabled its
         * per-organization endpoint is <code>external_endpoint</code>.
         *
         * @param endpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = JsonField.ofNullable(endpoint);
            return this;
        }

        /**
         * External S3 endpoint of the zone's OrgStorage, once provisioned. s0's own external
         * endpoint (ADR-0048 Amendment 1 / decommission PR 7, decision 7, 2026-09-30: RGW no longer
         * has one at all).
         *
         * @param externalEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalEndpoint(String externalEndpoint) {
            this.externalEndpoint = JsonField.ofNullable(externalEndpoint);
            return this;
        }

        /**
         * The organization's <code>ObjectStorageGrant</code> on this zone marks it <code>
         * spec.primary</code>, set from the cockpit: its default zone for new buckets, which the
         * bucket-creation picker preselects.
         *
         * @param grantPrimary the value
         * @return this builder
         */
        public Builder grantPrimary(Boolean grantPrimary) {
            this.grantPrimary = grantPrimary;
            return this;
        }

        /**
         * Always <code>true</code>: this listing already excludes every zone the organization's
         * grant does not cover (ADR-0048 D4). Kept explicit so a client never has to infer
         * "granted" from list membership alone.
         *
         * @param granted the value
         * @return this builder
         */
        public Builder granted(Boolean granted) {
            this.granted = granted;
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
         * The fixed prefix every bucket's S3 name gets on this zone, present only when its driver
         * is <code>s3</code> (ADR-0048 D6): the console always prepends it, so the create form
         * shows it as a non-editable part of the name instead of letting the tenant type a name the
         * backend would refuse.
         *
         * @param s3NamePrefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder s3NamePrefix(String s3NamePrefix) {
            this.s3NamePrefix = JsonField.ofNullable(s3NamePrefix);
            return this;
        }

        /**
         * The backend's free-form tier label (<code>standard</code>, <code>archive</code>, <code>
         * nvme-hot</code>, ...), presentation only (ADR-0048 decision 43). Absent when the backend
         * declares none: no default is resolved, and no tier is shown.
         *
         * @param tier the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tier(String tier) {
            this.tier = JsonField.ofNullable(tier);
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
            Utils.checkRequired(alwaysEnabled, "always_enabled");
            Utils.checkRequired(driver, "driver");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(grantPrimary, "grant_primary");
            Utils.checkRequired(granted, "granted");
            Utils.checkRequired(name, "name");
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
