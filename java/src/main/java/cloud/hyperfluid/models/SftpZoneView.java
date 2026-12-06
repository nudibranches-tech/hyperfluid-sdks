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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A storage zone's SFTP front.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpZoneView {
    @JsonProperty("client_address")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SftpClientAddress> clientAddress = JsonField.missing();

    @JsonProperty("conditions")
    private List<SftpConditionView> conditions;

    @JsonProperty("downloads_need_small_reads")
    private Boolean downloadsNeedSmallReads;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpoint = JsonField.missing();

    @JsonProperty("exposure")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SftpExposure> exposure = JsonField.missing();

    @JsonProperty("host_key_fingerprints")
    private List<String> hostKeyFingerprints;

    @JsonProperty("host_keys_scannable")
    private Boolean hostKeysScannable;

    @JsonProperty("internal_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> internalEndpoint = JsonField.missing();

    @JsonProperty("public_port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> publicPort = JsonField.missing();

    @JsonProperty("source_restrictions_enforceable")
    private Boolean sourceRestrictionsEnforceable;

    @JsonProperty("zone_id")
    private String zoneId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpZoneView() {}

    private SftpZoneView(Builder builder) {
        this.clientAddress = builder.clientAddress;
        this.conditions = Utils.copyList(builder.conditions);
        this.downloadsNeedSmallReads = builder.downloadsNeedSmallReads;
        this.enabled = builder.enabled;
        this.endpoint = builder.endpoint;
        this.exposure = builder.exposure;
        this.hostKeyFingerprints = Utils.copyList(builder.hostKeyFingerprints);
        this.hostKeysScannable = builder.hostKeysScannable;
        this.internalEndpoint = builder.internalEndpoint;
        this.publicPort = builder.publicPort;
        this.sourceRestrictionsEnforceable = builder.sourceRestrictionsEnforceable;
        this.zoneId = builder.zoneId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpZoneView}.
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
        builder.clientAddress = clientAddress;
        builder.conditions = Utils.mutableList(conditions);
        builder.downloadsNeedSmallReads = downloadsNeedSmallReads;
        builder.enabled = enabled;
        builder.endpoint = endpoint;
        builder.exposure = exposure;
        builder.hostKeyFingerprints = Utils.mutableList(hostKeyFingerprints);
        builder.hostKeysScannable = hostKeysScannable;
        builder.internalEndpoint = internalEndpoint;
        builder.publicPort = publicPort;
        builder.sourceRestrictionsEnforceable = sourceRestrictionsEnforceable;
        builder.zoneId = zoneId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code client_address} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SftpClientAddress> clientAddress() {
        return clientAddress.asOptional();
    }

    /**
     * <code>SftpReady</code> and <code>SftpExposed</code>, when the operator has set them.
     *
     * @return the value, never null
     */
    public List<SftpConditionView> conditions() {
        return Utils.required(conditions, "conditions");
    }

    /**
     * Whether the partner's client must pin 32 KiB reads (<code>sftp -B 32768</code>): an SFTP s0
     * below 0.8.0 stalls a download past about 25 MB at OpenSSH's default read size. True while the
     * operator has not stamped the zone's SFTP release (<code>status.sftpRelease</code>), since the
     * console cannot tell.
     *
     * @return the value, never null
     */
    public Boolean downloadsNeedSmallReads() {
        return Utils.required(downloadsNeedSmallReads, "downloads_need_small_reads");
    }

    /**
     * Whether SFTP is on for this zone. Follows the organization's feature; <code>false</code>
     * until the console's feature sync has reached the zone.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * Public <code>sftp://host:port</code>, once the front is published.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpoint() {
        return endpoint.asOptional();
    }

    /**
     * The {@code exposure} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SftpExposure> exposure() {
        return exposure.asOptional();
    }

    /**
     * <code>SHA256:…</code> host-key fingerprints, for partners to pin.
     *
     * @return the value, never null
     */
    public List<String> hostKeyFingerprints() {
        return Utils.required(hostKeyFingerprints, "host_key_fingerprints");
    }

    /**
     * Whether <code>ssh-keyscan</code> reads this zone's host keys: an SFTP s0 below 0.8.0 closes
     * its connection before sending one. False while the release is not stamped.
     *
     * @return the value, never null
     */
    public Boolean hostKeysScannable() {
        return Utils.required(hostKeysScannable, "host_keys_scannable");
    }

    /**
     * In-cluster <code>host:port</code>, while SFTP is on.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> internalEndpoint() {
        return internalEndpoint.asOptional();
    }

    /**
     * The port allocated on the SFTP gateway, while the exposure exists.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> publicPort() {
        return publicPort.asOptional();
    }

    /**
     * Whether an account of this zone may carry a source restriction: only when the published mode
     * is <code>preserved</code> or <code>proxy_protocol</code>.
     *
     * @return the value, never null
     */
    public Boolean sourceRestrictionsEnforceable() {
        return Utils.required(sourceRestrictionsEnforceable, "source_restrictions_enforceable");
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
        SftpZoneView that = (SftpZoneView) o;
        return Objects.equals(clientAddress, that.clientAddress)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(downloadsNeedSmallReads, that.downloadsNeedSmallReads)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(exposure, that.exposure)
                && Objects.equals(hostKeyFingerprints, that.hostKeyFingerprints)
                && Objects.equals(hostKeysScannable, that.hostKeysScannable)
                && Objects.equals(internalEndpoint, that.internalEndpoint)
                && Objects.equals(publicPort, that.publicPort)
                && Objects.equals(sourceRestrictionsEnforceable, that.sourceRestrictionsEnforceable)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clientAddress,
                conditions,
                downloadsNeedSmallReads,
                enabled,
                endpoint,
                exposure,
                hostKeyFingerprints,
                hostKeysScannable,
                internalEndpoint,
                publicPort,
                sourceRestrictionsEnforceable,
                zoneId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpZoneView{"
                + "clientAddress="
                + clientAddress
                + ", conditions="
                + conditions
                + ", downloadsNeedSmallReads="
                + downloadsNeedSmallReads
                + ", enabled="
                + enabled
                + ", endpoint="
                + endpoint
                + ", exposure="
                + exposure
                + ", hostKeyFingerprints="
                + hostKeyFingerprints
                + ", hostKeysScannable="
                + hostKeysScannable
                + ", internalEndpoint="
                + internalEndpoint
                + ", publicPort="
                + publicPort
                + ", sourceRestrictionsEnforceable="
                + sourceRestrictionsEnforceable
                + ", zoneId="
                + zoneId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SftpZoneView}. */
    public static final class Builder {
        private JsonField<SftpClientAddress> clientAddress = JsonField.missing();
        private List<SftpConditionView> conditions;
        private Boolean downloadsNeedSmallReads;
        private Boolean enabled;
        private JsonField<String> endpoint = JsonField.missing();
        private JsonField<SftpExposure> exposure = JsonField.missing();
        private List<String> hostKeyFingerprints;
        private Boolean hostKeysScannable;
        private JsonField<String> internalEndpoint = JsonField.missing();
        private JsonField<Integer> publicPort = JsonField.missing();
        private Boolean sourceRestrictionsEnforceable;
        private String zoneId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code client_address} property.
         *
         * @param clientAddress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientAddress(SftpClientAddress clientAddress) {
            this.clientAddress = JsonField.ofNullable(clientAddress);
            return this;
        }

        /**
         * <code>SftpReady</code> and <code>SftpExposed</code>, when the operator has set them.
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(List<SftpConditionView> conditions) {
            this.conditions = Utils.mutableList(conditions);
            return this;
        }

        /**
         * Adds an item to {@code conditions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConditionsItem(SftpConditionView item) {
            if (this.conditions == null) {
                this.conditions = new ArrayList<>();
            }
            this.conditions.add(item);
            return this;
        }

        /**
         * Whether the partner's client must pin 32 KiB reads (<code>sftp -B 32768</code>): an SFTP
         * s0 below 0.8.0 stalls a download past about 25 MB at OpenSSH's default read size. True
         * while the operator has not stamped the zone's SFTP release (<code>status.sftpRelease
         * </code>), since the console cannot tell.
         *
         * @param downloadsNeedSmallReads the value
         * @return this builder
         */
        public Builder downloadsNeedSmallReads(Boolean downloadsNeedSmallReads) {
            this.downloadsNeedSmallReads = downloadsNeedSmallReads;
            return this;
        }

        /**
         * Whether SFTP is on for this zone. Follows the organization's feature; <code>false</code>
         * until the console's feature sync has reached the zone.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * Public <code>sftp://host:port</code>, once the front is published.
         *
         * @param endpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = JsonField.ofNullable(endpoint);
            return this;
        }

        /**
         * The {@code exposure} property.
         *
         * @param exposure the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exposure(SftpExposure exposure) {
            this.exposure = JsonField.ofNullable(exposure);
            return this;
        }

        /**
         * <code>SHA256:…</code> host-key fingerprints, for partners to pin.
         *
         * @param hostKeyFingerprints the value
         * @return this builder
         */
        public Builder hostKeyFingerprints(List<String> hostKeyFingerprints) {
            this.hostKeyFingerprints = Utils.mutableList(hostKeyFingerprints);
            return this;
        }

        /**
         * Adds an item to {@code host_key_fingerprints}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHostKeyFingerprintsItem(String item) {
            if (this.hostKeyFingerprints == null) {
                this.hostKeyFingerprints = new ArrayList<>();
            }
            this.hostKeyFingerprints.add(item);
            return this;
        }

        /**
         * Whether <code>ssh-keyscan</code> reads this zone's host keys: an SFTP s0 below 0.8.0
         * closes its connection before sending one. False while the release is not stamped.
         *
         * @param hostKeysScannable the value
         * @return this builder
         */
        public Builder hostKeysScannable(Boolean hostKeysScannable) {
            this.hostKeysScannable = hostKeysScannable;
            return this;
        }

        /**
         * In-cluster <code>host:port</code>, while SFTP is on.
         *
         * @param internalEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder internalEndpoint(String internalEndpoint) {
            this.internalEndpoint = JsonField.ofNullable(internalEndpoint);
            return this;
        }

        /**
         * The port allocated on the SFTP gateway, while the exposure exists.
         *
         * @param publicPort the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder publicPort(Integer publicPort) {
            this.publicPort = JsonField.ofNullable(publicPort);
            return this;
        }

        /**
         * Whether an account of this zone may carry a source restriction: only when the published
         * mode is <code>preserved</code> or <code>proxy_protocol</code>.
         *
         * @param sourceRestrictionsEnforceable the value
         * @return this builder
         */
        public Builder sourceRestrictionsEnforceable(Boolean sourceRestrictionsEnforceable) {
            this.sourceRestrictionsEnforceable = sourceRestrictionsEnforceable;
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
         * The {@code SftpZoneView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpZoneView build() {
            Utils.checkRequired(conditions, "conditions");
            Utils.checkRequired(downloadsNeedSmallReads, "downloads_need_small_reads");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(hostKeyFingerprints, "host_key_fingerprints");
            Utils.checkRequired(hostKeysScannable, "host_keys_scannable");
            Utils.checkRequired(sourceRestrictionsEnforceable, "source_restrictions_enforceable");
            Utils.checkRequired(zoneId, "zone_id");
            return new SftpZoneView(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpZoneView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpZoneView fromJson(String json) {
        return Utils.parse(json, SftpZoneView.class);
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
