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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrgStorageView {
    @JsonProperty("checks")
    private List<StorageCheck> checks;

    @JsonProperty("default_per_bucket_quota_gb")
    private Integer defaultPerBucketQuotaGb;

    @JsonProperty("freeze_writes")
    private Boolean freezeWrites;

    @JsonProperty("name")
    private String name;

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("organization_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> organizationId = JsonField.missing();

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("rgw_instances")
    private Integer rgwInstances;

    @JsonProperty("s3_gateway_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> s3GatewayEndpoint = JsonField.missing();

    @JsonProperty("storage_quota_gb")
    private Integer storageQuotaGb;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrgStorageView() {}

    private OrgStorageView(Builder builder) {
        this.checks = Utils.copyList(builder.checks);
        this.defaultPerBucketQuotaGb = builder.defaultPerBucketQuotaGb;
        this.freezeWrites = builder.freezeWrites;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.organizationId = builder.organizationId;
        this.ready = builder.ready;
        this.rgwInstances = builder.rgwInstances;
        this.s3GatewayEndpoint = builder.s3GatewayEndpoint;
        this.storageQuotaGb = builder.storageQuotaGb;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrgStorageView}.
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
        builder.checks = Utils.mutableList(checks);
        builder.defaultPerBucketQuotaGb = defaultPerBucketQuotaGb;
        builder.freezeWrites = freezeWrites;
        builder.name = name;
        builder.namespace = namespace;
        builder.organizationId = organizationId;
        builder.ready = ready;
        builder.rgwInstances = rgwInstances;
        builder.s3GatewayEndpoint = s3GatewayEndpoint;
        builder.storageQuotaGb = storageQuotaGb;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The parts of the storage and whether each works; <code>ready</code> with a failing check is
     * degraded storage.
     *
     * @return the value, empty when unset
     */
    public Optional<List<StorageCheck>> checks() {
        return Optional.ofNullable(checks);
    }

    /**
     * The {@code default_per_bucket_quota_gb} property.
     *
     * @return the value, never null
     */
    public Integer defaultPerBucketQuotaGb() {
        return Utils.required(defaultPerBucketQuotaGb, "default_per_bucket_quota_gb");
    }

    /**
     * The {@code freeze_writes} property.
     *
     * @return the value, never null
     */
    public Boolean freezeWrites() {
        return Utils.required(freezeWrites, "freeze_writes");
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
     * The {@code namespace} property.
     *
     * @return the value, never null
     */
    public String namespace() {
        return Utils.required(namespace, "namespace");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> organizationId() {
        return organizationId.asOptional();
    }

    /**
     * The {@code ready} property.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The {@code rgw_instances} property.
     *
     * @return the value, never null
     */
    public Integer rgwInstances() {
        return Utils.required(rgwInstances, "rgw_instances");
    }

    /**
     * External HTTPS endpoint of the per-org s0 gateway — the org's only path to object storage
     * (ADR-0048 Amendment 1: s0 is mandatory). <code>None</code> until the operator's first
     * reconcile publishes it. Replaces the RGW endpoint this field used to carry (<code>
     * hfctl storage get</code>'s data source; decommission PR 5e).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> s3GatewayEndpoint() {
        return s3GatewayEndpoint.asOptional();
    }

    /**
     * The {@code storage_quota_gb} property.
     *
     * @return the value, never null
     */
    public Integer storageQuotaGb() {
        return Utils.required(storageQuotaGb, "storage_quota_gb");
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
        OrgStorageView that = (OrgStorageView) o;
        return Objects.equals(checks, that.checks)
                && Objects.equals(defaultPerBucketQuotaGb, that.defaultPerBucketQuotaGb)
                && Objects.equals(freezeWrites, that.freezeWrites)
                && Objects.equals(name, that.name)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(ready, that.ready)
                && Objects.equals(rgwInstances, that.rgwInstances)
                && Objects.equals(s3GatewayEndpoint, that.s3GatewayEndpoint)
                && Objects.equals(storageQuotaGb, that.storageQuotaGb)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                checks,
                defaultPerBucketQuotaGb,
                freezeWrites,
                name,
                namespace,
                organizationId,
                ready,
                rgwInstances,
                s3GatewayEndpoint,
                storageQuotaGb,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OrgStorageView{"
                + "checks="
                + checks
                + ", defaultPerBucketQuotaGb="
                + defaultPerBucketQuotaGb
                + ", freezeWrites="
                + freezeWrites
                + ", name="
                + name
                + ", namespace="
                + namespace
                + ", organizationId="
                + organizationId
                + ", ready="
                + ready
                + ", rgwInstances="
                + rgwInstances
                + ", s3GatewayEndpoint="
                + s3GatewayEndpoint
                + ", storageQuotaGb="
                + storageQuotaGb
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrgStorageView}. */
    public static final class Builder {
        private List<StorageCheck> checks;
        private Integer defaultPerBucketQuotaGb;
        private Boolean freezeWrites;
        private String name;
        private String namespace;
        private JsonField<UUID> organizationId = JsonField.missing();
        private Boolean ready;
        private Integer rgwInstances;
        private JsonField<String> s3GatewayEndpoint = JsonField.missing();
        private Integer storageQuotaGb;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The parts of the storage and whether each works; <code>ready</code> with a failing check
         * is degraded storage.
         *
         * @param checks the value
         * @return this builder
         */
        public Builder checks(List<StorageCheck> checks) {
            this.checks = Utils.mutableList(checks);
            return this;
        }

        /**
         * Adds an item to {@code checks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChecksItem(StorageCheck item) {
            if (this.checks == null) {
                this.checks = new ArrayList<>();
            }
            this.checks.add(item);
            return this;
        }

        /**
         * The {@code default_per_bucket_quota_gb} property.
         *
         * @param defaultPerBucketQuotaGb the value
         * @return this builder
         */
        public Builder defaultPerBucketQuotaGb(Integer defaultPerBucketQuotaGb) {
            this.defaultPerBucketQuotaGb = defaultPerBucketQuotaGb;
            return this;
        }

        /**
         * The {@code freeze_writes} property.
         *
         * @param freezeWrites the value
         * @return this builder
         */
        public Builder freezeWrites(Boolean freezeWrites) {
            this.freezeWrites = freezeWrites;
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
         * The {@code namespace} property.
         *
         * @param namespace the value
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = JsonField.ofNullable(organizationId);
            return this;
        }

        /**
         * The {@code ready} property.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The {@code rgw_instances} property.
         *
         * @param rgwInstances the value
         * @return this builder
         */
        public Builder rgwInstances(Integer rgwInstances) {
            this.rgwInstances = rgwInstances;
            return this;
        }

        /**
         * External HTTPS endpoint of the per-org s0 gateway — the org's only path to object storage
         * (ADR-0048 Amendment 1: s0 is mandatory). <code>None</code> until the operator's first
         * reconcile publishes it. Replaces the RGW endpoint this field used to carry (<code>
         * hfctl storage get</code>'s data source; decommission PR 5e).
         *
         * @param s3GatewayEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder s3GatewayEndpoint(String s3GatewayEndpoint) {
            this.s3GatewayEndpoint = JsonField.ofNullable(s3GatewayEndpoint);
            return this;
        }

        /**
         * The {@code storage_quota_gb} property.
         *
         * @param storageQuotaGb the value
         * @return this builder
         */
        public Builder storageQuotaGb(Integer storageQuotaGb) {
            this.storageQuotaGb = storageQuotaGb;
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
         * The {@code OrgStorageView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrgStorageView build() {
            Utils.checkRequired(defaultPerBucketQuotaGb, "default_per_bucket_quota_gb");
            Utils.checkRequired(freezeWrites, "freeze_writes");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(namespace, "namespace");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(rgwInstances, "rgw_instances");
            Utils.checkRequired(storageQuotaGb, "storage_quota_gb");
            return new OrgStorageView(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrgStorageView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrgStorageView fromJson(String json) {
        return Utils.parse(json, OrgStorageView.class);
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
