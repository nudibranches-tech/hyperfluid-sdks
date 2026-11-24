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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HfBucketDetail {
    @JsonProperty("backup_lock_metadata_not_preserved")
    private Boolean backupLockMetadataNotPreserved;

    @JsonProperty("bucket_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucketName = JsonField.missing();

    @JsonProperty("config_applied")
    private ConfigAppliedView configApplied;

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("deleting")
    private Boolean deleting;

    @JsonProperty("endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpoint = JsonField.missing();

    @JsonProperty("freeze_writes")
    private Boolean freezeWrites;

    @JsonProperty("harbor_name")
    private String harborName;

    @JsonProperty("name")
    private String name;

    @JsonProperty("object_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> objectCount = JsonField.missing();

    @JsonProperty("quota_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> quotaGb = JsonField.missing();

    @JsonProperty("quota_is_default")
    private Boolean quotaIsDefault;

    @JsonProperty("read_only")
    private Boolean readOnly;

    @JsonProperty("read_only_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> readOnlyReason = JsonField.missing();

    @JsonProperty("read_only_reason_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> readOnlyReasonCode = JsonField.missing();

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("ready_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> readyReason = JsonField.missing();

    @JsonProperty("region")
    private String region;

    @JsonProperty("s3_gateway_enabled")
    private Boolean s3GatewayEnabled;

    @JsonProperty("size_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> sizeBytes = JsonField.missing();

    @JsonProperty("source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceOrigin> source = JsonField.missing();

    @JsonProperty("status_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> statusMessage = JsonField.missing();

    @JsonProperty("tags")
    private BucketTagsView tags;

    @JsonProperty("zone_id")
    private String zoneId;

    @JsonProperty("zone_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> zoneName = JsonField.missing();

    @JsonProperty("zone_tier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> zoneTier = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HfBucketDetail() {}

    private HfBucketDetail(Builder builder) {
        this.backupLockMetadataNotPreserved = builder.backupLockMetadataNotPreserved;
        this.bucketName = builder.bucketName;
        this.configApplied = builder.configApplied;
        this.createdAt = builder.createdAt;
        this.deleting = builder.deleting;
        this.endpoint = builder.endpoint;
        this.freezeWrites = builder.freezeWrites;
        this.harborName = builder.harborName;
        this.name = builder.name;
        this.objectCount = builder.objectCount;
        this.quotaGb = builder.quotaGb;
        this.quotaIsDefault = builder.quotaIsDefault;
        this.readOnly = builder.readOnly;
        this.readOnlyReason = builder.readOnlyReason;
        this.readOnlyReasonCode = builder.readOnlyReasonCode;
        this.ready = builder.ready;
        this.readyReason = builder.readyReason;
        this.region = builder.region;
        this.s3GatewayEnabled = builder.s3GatewayEnabled;
        this.sizeBytes = builder.sizeBytes;
        this.source = builder.source;
        this.statusMessage = builder.statusMessage;
        this.tags = builder.tags;
        this.zoneId = builder.zoneId;
        this.zoneName = builder.zoneName;
        this.zoneTier = builder.zoneTier;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HfBucketDetail}.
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
        builder.backupLockMetadataNotPreserved = backupLockMetadataNotPreserved;
        builder.bucketName = bucketName;
        builder.configApplied = configApplied;
        builder.createdAt = createdAt;
        builder.deleting = deleting;
        builder.endpoint = endpoint;
        builder.freezeWrites = freezeWrites;
        builder.harborName = harborName;
        builder.name = name;
        builder.objectCount = objectCount;
        builder.quotaGb = quotaGb;
        builder.quotaIsDefault = quotaIsDefault;
        builder.readOnly = readOnly;
        builder.readOnlyReason = readOnlyReason;
        builder.readOnlyReasonCode = readOnlyReasonCode;
        builder.ready = ready;
        builder.readyReason = readyReason;
        builder.region = region;
        builder.s3GatewayEnabled = s3GatewayEnabled;
        builder.sizeBytes = sizeBytes;
        builder.source = source;
        builder.statusMessage = statusMessage;
        builder.tags = tags;
        builder.zoneId = zoneId;
        builder.zoneName = zoneName;
        builder.zoneTier = zoneTier;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The bucket is under Object Lock and the platform backs up its backend (<code>Managed</code>
     * coverage), but that copy keeps neither the retention, the legal holds nor the previous
     * versions: a restore would not be locked as the bucket is. False for a bucket the platform
     * does not back up.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> backupLockMetadataNotPreserved() {
        return Optional.ofNullable(backupLockMetadataNotPreserved);
    }

    /**
     * Tenant-prefixed bucket name materialized by the operator on RGW (i.e. <code>
     * .status.bucket_name</code>). Equals <code>name</code> for non-prefixed deployments; surfaced
     * separately so the UI can show what the underlying object store actually sees. <code>None
     * </code> while the operator has not yet stamped the status field.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bucketName() {
        return bucketName.asOptional();
    }

    /**
     * The {@code config_applied} property.
     *
     * @return the value, never null
     */
    public ConfigAppliedView configApplied() {
        return Utils.required(configApplied, "config_applied");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public String createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * True once the bucket is being deleted (the HFBucket has a <code>deletionTimestamp</code>) and
     * the operator's finalizer has not let it go yet: whatever <code>ready</code> says, the bucket
     * is on its way out.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> deleting() {
        return Optional.ofNullable(deleting);
    }

    /**
     * External HTTPS S3 endpoint URL clients use to reach this bucket.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpoint() {
        return endpoint.asOptional();
    }

    /**
     * True when writes are administratively frozen on this bucket.
     *
     * @return the value, never null
     */
    public Boolean freezeWrites() {
        return Utils.required(freezeWrites, "freeze_writes");
    }

    /**
     * The {@code harbor_name} property.
     *
     * @return the value, never null
     */
    public String harborName() {
        return Utils.required(harborName, "harbor_name");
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
     * Object count from the same reading. <code>None</code> likewise.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> objectCount() {
        return objectCount.asOptional();
    }

    /**
     * Effective per-bucket quota in GB actually enforced on RGW: an explicit <code>spec.quotaGb
     * </code> override if set, otherwise the org-wide default. <code>None</code> means no quota is
     * enforced (genuinely unlimited).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> quotaGb() {
        return quotaGb.asOptional();
    }

    /**
     * True when <code>quota_gb</code> reflects the org-wide default rather than an explicit
     * per-bucket override (the bucket has no <code>spec.quotaGb</code> and inherits <code>
     * OrgStorage.defaultPerBucketQuotaGb</code>). Lets the UI show the inherited value without
     * pinning it as an override on save.
     *
     * @return the value, never null
     */
    public Boolean quotaIsDefault() {
        return Utils.required(quotaIsDefault, "quota_is_default");
    }

    /**
     * True when the bucket's grant on its backend is gone (ADR-0048 D4, the HFBucket's <code>
     * GrantRevoked</code> condition): the bucket is kept and readable, but writes are refused and
     * nothing new is created on it.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> readOnly() {
        return Optional.ofNullable(readOnly);
    }

    /**
     * Why the bucket is read-only: the <code>GrantRevoked</code> condition's message, in the
     * operator's words (it names CRD fields). Secondary detail: a tenant-facing UI words <code>
     * read_only_reason_code</code> instead.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> readOnlyReason() {
        return readOnlyReason.asOptional();
    }

    /**
     * The <code>GrantRevoked</code> condition's reason, a stable code for why the bucket is
     * read-only: <code>NoGrant</code>, <code>HarborNotGranted</code>, <code>DuplicateGrant</code>,
     * <code>BackendNotFound</code>, <code>PlatformBackend</code>, <code>SharedIsolationNotAccepted
     * </code> (the operator's <code>GrantRefusal</code> reasons), or <code>GrantRevoked</code> when
     * it gave none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> readOnlyReasonCode() {
        return readOnlyReasonCode.asOptional();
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
     * The <code>Ready</code> condition's reason (<code>BucketProvisioned</code>, <code>NotGranted
     * </code>, <code>Conflict</code>, <code>BackendNotReady</code>, ...), so a caller can tell a
     * refused bucket from one still provisioning.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> readyReason() {
        return readyReason.asOptional();
    }

    /**
     * S3-protocol region clients must sign with. This is the RGW zonegroup <code>api_name</code>
     * the backend signs SigV4 against (<code>"default"</code>), **not** a physical location —
     * surfaced so SDKs can be configured correctly.
     *
     * @return the value, never null
     */
    public String region() {
        return Utils.required(region, "region");
    }

    /**
     * True when this bucket's zone runs an S3 gateway, i.e. when a session could actually be minted
     * for it. Resolved with the SAME predicate the session endpoint enforces, so the console cannot
     * offer a credential the server would refuse — nor hide one it would grant.
     *
     * @return the value, never null
     */
    public Boolean s3GatewayEnabled() {
        return Utils.required(s3GatewayEnabled, "s3_gateway_enabled");
    }

    /**
     * Bytes the bucket holds on its backend, unfinished multipart uploads and noncurrent versions
     * included, as the platform's usage sweep last read it (every 15 minutes). <code>None</code>
     * until the bucket has a reading less than an hour old.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> sizeBytes() {
        return sizeBytes.asOptional();
    }

    /**
     * The {@code source} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceOrigin> source() {
        return source.asOptional();
    }

    /**
     * The {@code status_message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> statusMessage() {
        return statusMessage.asOptional();
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, never null
     */
    public BucketTagsView tags() {
        return Utils.required(tags, "tags");
    }

    /**
     * Storage zone the bucket lives in (<code>"default"</code> for the primary).
     *
     * @return the value, never null
     */
    public String zoneId() {
        return Utils.required(zoneId, "zone_id");
    }

    /**
     * The zone's display name, from the backend catalogue — present even while the zone is not
     * granted (and so absent from the zone list). <code>None</code> when no backend serves the zone
     * any more.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> zoneName() {
        return zoneName.asOptional();
    }

    /**
     * The zone backend's free-form tier label (<code>spec.tier</code>), from the same catalogue;
     * <code>None</code> when it has none or no backend serves the zone.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> zoneTier() {
        return zoneTier.asOptional();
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
        HfBucketDetail that = (HfBucketDetail) o;
        return Objects.equals(backupLockMetadataNotPreserved, that.backupLockMetadataNotPreserved)
                && Objects.equals(bucketName, that.bucketName)
                && Objects.equals(configApplied, that.configApplied)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(deleting, that.deleting)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(freezeWrites, that.freezeWrites)
                && Objects.equals(harborName, that.harborName)
                && Objects.equals(name, that.name)
                && Objects.equals(objectCount, that.objectCount)
                && Objects.equals(quotaGb, that.quotaGb)
                && Objects.equals(quotaIsDefault, that.quotaIsDefault)
                && Objects.equals(readOnly, that.readOnly)
                && Objects.equals(readOnlyReason, that.readOnlyReason)
                && Objects.equals(readOnlyReasonCode, that.readOnlyReasonCode)
                && Objects.equals(ready, that.ready)
                && Objects.equals(readyReason, that.readyReason)
                && Objects.equals(region, that.region)
                && Objects.equals(s3GatewayEnabled, that.s3GatewayEnabled)
                && Objects.equals(sizeBytes, that.sizeBytes)
                && Objects.equals(source, that.source)
                && Objects.equals(statusMessage, that.statusMessage)
                && Objects.equals(tags, that.tags)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(zoneName, that.zoneName)
                && Objects.equals(zoneTier, that.zoneTier)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backupLockMetadataNotPreserved,
                bucketName,
                configApplied,
                createdAt,
                deleting,
                endpoint,
                freezeWrites,
                harborName,
                name,
                objectCount,
                quotaGb,
                quotaIsDefault,
                readOnly,
                readOnlyReason,
                readOnlyReasonCode,
                ready,
                readyReason,
                region,
                s3GatewayEnabled,
                sizeBytes,
                source,
                statusMessage,
                tags,
                zoneId,
                zoneName,
                zoneTier,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HfBucketDetail{"
                + "backupLockMetadataNotPreserved="
                + backupLockMetadataNotPreserved
                + ", bucketName="
                + bucketName
                + ", configApplied="
                + configApplied
                + ", createdAt="
                + createdAt
                + ", deleting="
                + deleting
                + ", endpoint="
                + endpoint
                + ", freezeWrites="
                + freezeWrites
                + ", harborName="
                + harborName
                + ", name="
                + name
                + ", objectCount="
                + objectCount
                + ", quotaGb="
                + quotaGb
                + ", quotaIsDefault="
                + quotaIsDefault
                + ", readOnly="
                + readOnly
                + ", readOnlyReason="
                + readOnlyReason
                + ", readOnlyReasonCode="
                + readOnlyReasonCode
                + ", ready="
                + ready
                + ", readyReason="
                + readyReason
                + ", region="
                + region
                + ", s3GatewayEnabled="
                + s3GatewayEnabled
                + ", sizeBytes="
                + sizeBytes
                + ", source="
                + source
                + ", statusMessage="
                + statusMessage
                + ", tags="
                + tags
                + ", zoneId="
                + zoneId
                + ", zoneName="
                + zoneName
                + ", zoneTier="
                + zoneTier
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HfBucketDetail}. */
    public static final class Builder {
        private Boolean backupLockMetadataNotPreserved;
        private JsonField<String> bucketName = JsonField.missing();
        private ConfigAppliedView configApplied;
        private String createdAt;
        private Boolean deleting;
        private JsonField<String> endpoint = JsonField.missing();
        private Boolean freezeWrites;
        private String harborName;
        private String name;
        private JsonField<Long> objectCount = JsonField.missing();
        private JsonField<Integer> quotaGb = JsonField.missing();
        private Boolean quotaIsDefault;
        private Boolean readOnly;
        private JsonField<String> readOnlyReason = JsonField.missing();
        private JsonField<String> readOnlyReasonCode = JsonField.missing();
        private Boolean ready;
        private JsonField<String> readyReason = JsonField.missing();
        private String region;
        private Boolean s3GatewayEnabled;
        private JsonField<Long> sizeBytes = JsonField.missing();
        private JsonField<ResourceOrigin> source = JsonField.missing();
        private JsonField<String> statusMessage = JsonField.missing();
        private BucketTagsView tags;
        private String zoneId;
        private JsonField<String> zoneName = JsonField.missing();
        private JsonField<String> zoneTier = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The bucket is under Object Lock and the platform backs up its backend (<code>Managed
         * </code> coverage), but that copy keeps neither the retention, the legal holds nor the
         * previous versions: a restore would not be locked as the bucket is. False for a bucket the
         * platform does not back up.
         *
         * @param backupLockMetadataNotPreserved the value
         * @return this builder
         */
        public Builder backupLockMetadataNotPreserved(Boolean backupLockMetadataNotPreserved) {
            this.backupLockMetadataNotPreserved = backupLockMetadataNotPreserved;
            return this;
        }

        /**
         * Tenant-prefixed bucket name materialized by the operator on RGW (i.e. <code>
         * .status.bucket_name</code>). Equals <code>name</code> for non-prefixed deployments;
         * surfaced separately so the UI can show what the underlying object store actually sees.
         * <code>None</code> while the operator has not yet stamped the status field.
         *
         * @param bucketName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = JsonField.ofNullable(bucketName);
            return this;
        }

        /**
         * The {@code config_applied} property.
         *
         * @param configApplied the value
         * @return this builder
         */
        public Builder configApplied(ConfigAppliedView configApplied) {
            this.configApplied = configApplied;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * True once the bucket is being deleted (the HFBucket has a <code>deletionTimestamp</code>)
         * and the operator's finalizer has not let it go yet: whatever <code>ready</code> says, the
         * bucket is on its way out.
         *
         * @param deleting the value
         * @return this builder
         */
        public Builder deleting(Boolean deleting) {
            this.deleting = deleting;
            return this;
        }

        /**
         * External HTTPS S3 endpoint URL clients use to reach this bucket.
         *
         * @param endpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = JsonField.ofNullable(endpoint);
            return this;
        }

        /**
         * True when writes are administratively frozen on this bucket.
         *
         * @param freezeWrites the value
         * @return this builder
         */
        public Builder freezeWrites(Boolean freezeWrites) {
            this.freezeWrites = freezeWrites;
            return this;
        }

        /**
         * The {@code harbor_name} property.
         *
         * @param harborName the value
         * @return this builder
         */
        public Builder harborName(String harborName) {
            this.harborName = harborName;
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
         * Object count from the same reading. <code>None</code> likewise.
         *
         * @param objectCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectCount(Long objectCount) {
            this.objectCount = JsonField.ofNullable(objectCount);
            return this;
        }

        /**
         * Effective per-bucket quota in GB actually enforced on RGW: an explicit <code>spec.quotaGb
         * </code> override if set, otherwise the org-wide default. <code>None</code> means no quota
         * is enforced (genuinely unlimited).
         *
         * @param quotaGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quotaGb(Integer quotaGb) {
            this.quotaGb = JsonField.ofNullable(quotaGb);
            return this;
        }

        /**
         * True when <code>quota_gb</code> reflects the org-wide default rather than an explicit
         * per-bucket override (the bucket has no <code>spec.quotaGb</code> and inherits <code>
         * OrgStorage.defaultPerBucketQuotaGb</code>). Lets the UI show the inherited value without
         * pinning it as an override on save.
         *
         * @param quotaIsDefault the value
         * @return this builder
         */
        public Builder quotaIsDefault(Boolean quotaIsDefault) {
            this.quotaIsDefault = quotaIsDefault;
            return this;
        }

        /**
         * True when the bucket's grant on its backend is gone (ADR-0048 D4, the HFBucket's <code>
         * GrantRevoked</code> condition): the bucket is kept and readable, but writes are refused
         * and nothing new is created on it.
         *
         * @param readOnly the value
         * @return this builder
         */
        public Builder readOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }

        /**
         * Why the bucket is read-only: the <code>GrantRevoked</code> condition's message, in the
         * operator's words (it names CRD fields). Secondary detail: a tenant-facing UI words <code>
         * read_only_reason_code</code> instead.
         *
         * @param readOnlyReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder readOnlyReason(String readOnlyReason) {
            this.readOnlyReason = JsonField.ofNullable(readOnlyReason);
            return this;
        }

        /**
         * The <code>GrantRevoked</code> condition's reason, a stable code for why the bucket is
         * read-only: <code>NoGrant</code>, <code>HarborNotGranted</code>, <code>DuplicateGrant
         * </code>, <code>BackendNotFound</code>, <code>PlatformBackend</code>, <code>
         * SharedIsolationNotAccepted</code> (the operator's <code>GrantRefusal</code> reasons), or
         * <code>GrantRevoked</code> when it gave none.
         *
         * @param readOnlyReasonCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder readOnlyReasonCode(String readOnlyReasonCode) {
            this.readOnlyReasonCode = JsonField.ofNullable(readOnlyReasonCode);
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
         * The <code>Ready</code> condition's reason (<code>BucketProvisioned</code>, <code>
         * NotGranted</code>, <code>Conflict</code>, <code>BackendNotReady</code>, ...), so a caller
         * can tell a refused bucket from one still provisioning.
         *
         * @param readyReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder readyReason(String readyReason) {
            this.readyReason = JsonField.ofNullable(readyReason);
            return this;
        }

        /**
         * S3-protocol region clients must sign with. This is the RGW zonegroup <code>api_name
         * </code> the backend signs SigV4 against (<code>"default"</code>), **not** a physical
         * location — surfaced so SDKs can be configured correctly.
         *
         * @param region the value
         * @return this builder
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        /**
         * True when this bucket's zone runs an S3 gateway, i.e. when a session could actually be
         * minted for it. Resolved with the SAME predicate the session endpoint enforces, so the
         * console cannot offer a credential the server would refuse — nor hide one it would grant.
         *
         * @param s3GatewayEnabled the value
         * @return this builder
         */
        public Builder s3GatewayEnabled(Boolean s3GatewayEnabled) {
            this.s3GatewayEnabled = s3GatewayEnabled;
            return this;
        }

        /**
         * Bytes the bucket holds on its backend, unfinished multipart uploads and noncurrent
         * versions included, as the platform's usage sweep last read it (every 15 minutes). <code>
         * None</code> until the bucket has a reading less than an hour old.
         *
         * @param sizeBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sizeBytes(Long sizeBytes) {
            this.sizeBytes = JsonField.ofNullable(sizeBytes);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder source(ResourceOrigin source) {
            this.source = JsonField.ofNullable(source);
            return this;
        }

        /**
         * The {@code status_message} property.
         *
         * @param statusMessage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder statusMessage(String statusMessage) {
            this.statusMessage = JsonField.ofNullable(statusMessage);
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(BucketTagsView tags) {
            this.tags = tags;
            return this;
        }

        /**
         * Storage zone the bucket lives in (<code>"default"</code> for the primary).
         *
         * @param zoneId the value
         * @return this builder
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }

        /**
         * The zone's display name, from the backend catalogue — present even while the zone is not
         * granted (and so absent from the zone list). <code>None</code> when no backend serves the
         * zone any more.
         *
         * @param zoneName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder zoneName(String zoneName) {
            this.zoneName = JsonField.ofNullable(zoneName);
            return this;
        }

        /**
         * The zone backend's free-form tier label (<code>spec.tier</code>), from the same
         * catalogue; <code>None</code> when it has none or no backend serves the zone.
         *
         * @param zoneTier the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder zoneTier(String zoneTier) {
            this.zoneTier = JsonField.ofNullable(zoneTier);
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
         * The {@code HfBucketDetail}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HfBucketDetail build() {
            Utils.checkRequired(configApplied, "config_applied");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(freezeWrites, "freeze_writes");
            Utils.checkRequired(harborName, "harbor_name");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(quotaIsDefault, "quota_is_default");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(region, "region");
            Utils.checkRequired(s3GatewayEnabled, "s3_gateway_enabled");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(zoneId, "zone_id");
            return new HfBucketDetail(this);
        }
    }

    /**
     * Parse {@code json} as {@code HfBucketDetail}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HfBucketDetail fromJson(String json) {
        return Utils.parse(json, HfBucketDetail.class);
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
