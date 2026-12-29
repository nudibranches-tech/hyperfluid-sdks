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
public final class HfBucketView {
    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> createdAt = JsonField.missing();

    @JsonProperty("deleting")
    private Boolean deleting;

    @JsonProperty("harbor_name")
    private String harborName;

    @JsonProperty("name")
    private String name;

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("object_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> objectCount = JsonField.missing();

    @JsonProperty("quota_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> quotaGb = JsonField.missing();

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

    private HfBucketView() {}

    private HfBucketView(Builder builder) {
        this.createdAt = builder.createdAt;
        this.deleting = builder.deleting;
        this.harborName = builder.harborName;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.objectCount = builder.objectCount;
        this.quotaGb = builder.quotaGb;
        this.readOnly = builder.readOnly;
        this.readOnlyReason = builder.readOnlyReason;
        this.readOnlyReasonCode = builder.readOnlyReasonCode;
        this.ready = builder.ready;
        this.readyReason = builder.readyReason;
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
     * A builder of {@code HfBucketView}.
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
        builder.createdAt = createdAt;
        builder.deleting = deleting;
        builder.harborName = harborName;
        builder.name = name;
        builder.namespace = namespace;
        builder.objectCount = objectCount;
        builder.quotaGb = quotaGb;
        builder.readOnly = readOnly;
        builder.readOnlyReason = readOnlyReason;
        builder.readOnlyReasonCode = readOnlyReasonCode;
        builder.ready = ready;
        builder.readyReason = readyReason;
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
     * RFC 3339 timestamp of when the bucket was created.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> createdAt() {
        return createdAt.asOptional();
    }

    /**
     * True once the bucket is being deleted and is not gone yet: whatever <code>ready</code> says,
     * the bucket is on its way out.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> deleting() {
        return Optional.ofNullable(deleting);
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
     * The {@code namespace} property.
     *
     * @return the value, never null
     */
    public String namespace() {
        return Utils.required(namespace, "namespace");
    }

    /**
     * Object count from the same reading. Absent likewise.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> objectCount() {
        return objectCount.asOptional();
    }

    /**
     * The quota applied to the bucket, in GB: its own, otherwise its storage zone's default, capped
     * by the organization's grant on that zone. Absent when there is none, or when the zone's
     * default could not be read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> quotaGb() {
        return quotaGb.asOptional();
    }

    /**
     * True when the bucket's grant on its backend is gone: the bucket is kept and readable, but
     * writes are refused and nothing new is created on it.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> readOnly() {
        return Optional.ofNullable(readOnly);
    }

    /**
     * Why the bucket is read-only, in the platform's words. For a message shown to users, use
     * <code>read_only_reason_code</code> instead.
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
     * </code> (the platform's <code>GrantRefusal</code> reasons), or <code>GrantRevoked</code> when
     * it gave none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> readOnlyReasonCode() {
        return readOnlyReasonCode.asOptional();
    }

    /**
     * True when the platform has marked the bucket as Ready in <code>.status</code>.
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
     * Bytes the bucket holds on its backend, unfinished multipart uploads and noncurrent versions
     * included, as the platform's usage sweep last read it (every 15 minutes). Absent until the
     * bucket has a reading less than an hour old.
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
     * @return the value, empty when unset
     */
    public Optional<BucketTagsView> tags() {
        return Optional.ofNullable(tags);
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
     * granted (and so absent from the zone list). Absent when no backend serves the zone any more.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> zoneName() {
        return zoneName.asOptional();
    }

    /**
     * The zone backend's free-form tier label (<code>spec.tier</code>), from the same catalogue;
     * absent when it has none or no backend serves the zone.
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
        HfBucketView that = (HfBucketView) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(deleting, that.deleting)
                && Objects.equals(harborName, that.harborName)
                && Objects.equals(name, that.name)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(objectCount, that.objectCount)
                && Objects.equals(quotaGb, that.quotaGb)
                && Objects.equals(readOnly, that.readOnly)
                && Objects.equals(readOnlyReason, that.readOnlyReason)
                && Objects.equals(readOnlyReasonCode, that.readOnlyReasonCode)
                && Objects.equals(ready, that.ready)
                && Objects.equals(readyReason, that.readyReason)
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
                createdAt,
                deleting,
                harborName,
                name,
                namespace,
                objectCount,
                quotaGb,
                readOnly,
                readOnlyReason,
                readOnlyReasonCode,
                ready,
                readyReason,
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
        return "HfBucketView{"
                + "createdAt="
                + createdAt
                + ", deleting="
                + deleting
                + ", harborName="
                + harborName
                + ", name="
                + name
                + ", namespace="
                + namespace
                + ", objectCount="
                + objectCount
                + ", quotaGb="
                + quotaGb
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

    /** Builds {@link HfBucketView}. */
    public static final class Builder {
        private JsonField<String> createdAt = JsonField.missing();
        private Boolean deleting;
        private String harborName;
        private String name;
        private String namespace;
        private JsonField<Long> objectCount = JsonField.missing();
        private JsonField<Integer> quotaGb = JsonField.missing();
        private Boolean readOnly;
        private JsonField<String> readOnlyReason = JsonField.missing();
        private JsonField<String> readOnlyReasonCode = JsonField.missing();
        private Boolean ready;
        private JsonField<String> readyReason = JsonField.missing();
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
         * RFC 3339 timestamp of when the bucket was created.
         *
         * @param createdAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = JsonField.ofNullable(createdAt);
            return this;
        }

        /**
         * True once the bucket is being deleted and is not gone yet: whatever <code>ready</code>
         * says, the bucket is on its way out.
         *
         * @param deleting the value
         * @return this builder
         */
        public Builder deleting(Boolean deleting) {
            this.deleting = deleting;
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
         * Object count from the same reading. Absent likewise.
         *
         * @param objectCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectCount(Long objectCount) {
            this.objectCount = JsonField.ofNullable(objectCount);
            return this;
        }

        /**
         * The quota applied to the bucket, in GB: its own, otherwise its storage zone's default,
         * capped by the organization's grant on that zone. Absent when there is none, or when the
         * zone's default could not be read.
         *
         * @param quotaGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quotaGb(Integer quotaGb) {
            this.quotaGb = JsonField.ofNullable(quotaGb);
            return this;
        }

        /**
         * True when the bucket's grant on its backend is gone: the bucket is kept and readable, but
         * writes are refused and nothing new is created on it.
         *
         * @param readOnly the value
         * @return this builder
         */
        public Builder readOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }

        /**
         * Why the bucket is read-only, in the platform's words. For a message shown to users, use
         * <code>read_only_reason_code</code> instead.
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
         * SharedIsolationNotAccepted</code> (the platform's <code>GrantRefusal</code> reasons), or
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
         * True when the platform has marked the bucket as Ready in <code>.status</code>.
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
         * Bytes the bucket holds on its backend, unfinished multipart uploads and noncurrent
         * versions included, as the platform's usage sweep last read it (every 15 minutes). Absent
         * until the bucket has a reading less than an hour old.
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
         * granted (and so absent from the zone list). Absent when no backend serves the zone any
         * more.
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
         * catalogue; absent when it has none or no backend serves the zone.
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
         * The {@code HfBucketView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HfBucketView build() {
            Utils.checkRequired(harborName, "harbor_name");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(namespace, "namespace");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(zoneId, "zone_id");
            return new HfBucketView(this);
        }
    }

    /**
     * Parse {@code json} as {@code HfBucketView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HfBucketView fromJson(String json) {
        return Utils.parse(json, HfBucketView.class);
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
