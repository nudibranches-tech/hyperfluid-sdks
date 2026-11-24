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
 * Audit payload of a bucket creation: who created it, where, and with what. Tag keys are recorded,
 * never their values.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BucketCreatedLog {
    @JsonProperty("actor")
    private String actor;

    @JsonProperty("bucket")
    private String bucket;

    @JsonProperty("harbor")
    private String harbor;

    @JsonProperty("lifecycle_rule_ids")
    private List<String> lifecycleRuleIds;

    @JsonProperty("object_lock")
    private Boolean objectLock;

    @JsonProperty("object_lock_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> objectLockMode = JsonField.missing();

    @JsonProperty("object_lock_retention_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> objectLockRetentionDays = JsonField.missing();

    @JsonProperty("object_lock_retention_years")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> objectLockRetentionYears = JsonField.missing();

    @JsonProperty("origin")
    private String origin;

    @JsonProperty("quota_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> quotaGb = JsonField.missing();

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("sensitivity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sensitivity = JsonField.missing();

    @JsonProperty("tag_keys")
    private List<String> tagKeys;

    @JsonProperty("versioning_enabled")
    private Boolean versioningEnabled;

    @JsonProperty("zone_id")
    private String zoneId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketCreatedLog() {}

    private BucketCreatedLog(Builder builder) {
        this.actor = builder.actor;
        this.bucket = builder.bucket;
        this.harbor = builder.harbor;
        this.lifecycleRuleIds = Utils.copyList(builder.lifecycleRuleIds);
        this.objectLock = builder.objectLock;
        this.objectLockMode = builder.objectLockMode;
        this.objectLockRetentionDays = builder.objectLockRetentionDays;
        this.objectLockRetentionYears = builder.objectLockRetentionYears;
        this.origin = builder.origin;
        this.quotaGb = builder.quotaGb;
        this.resourceId = builder.resourceId;
        this.sensitivity = builder.sensitivity;
        this.tagKeys = Utils.copyList(builder.tagKeys);
        this.versioningEnabled = builder.versioningEnabled;
        this.zoneId = builder.zoneId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketCreatedLog}.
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
        builder.bucket = bucket;
        builder.harbor = harbor;
        builder.lifecycleRuleIds = Utils.mutableList(lifecycleRuleIds);
        builder.objectLock = objectLock;
        builder.objectLockMode = objectLockMode;
        builder.objectLockRetentionDays = objectLockRetentionDays;
        builder.objectLockRetentionYears = objectLockRetentionYears;
        builder.origin = origin;
        builder.quotaGb = quotaGb;
        builder.resourceId = resourceId;
        builder.sensitivity = sensitivity;
        builder.tagKeys = Utils.mutableList(tagKeys);
        builder.versioningEnabled = versioningEnabled;
        builder.zoneId = zoneId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>user:&lt;user id&gt;</code> or <code>sa:&lt;client id&gt;</code>.
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The {@code bucket} property.
     *
     * @return the value, never null
     */
    public String bucket() {
        return Utils.required(bucket, "bucket");
    }

    /**
     * The {@code harbor} property.
     *
     * @return the value, never null
     */
    public String harbor() {
        return Utils.required(harbor, "harbor");
    }

    /**
     * The {@code lifecycle_rule_ids} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> lifecycleRuleIds() {
        return Optional.ofNullable(lifecycleRuleIds);
    }

    /**
     * The {@code object_lock} property.
     *
     * @return the value, never null
     */
    public Boolean objectLock() {
        return Utils.required(objectLock, "object_lock");
    }

    /**
     * <code>GOVERNANCE</code> or <code>COMPLIANCE</code>, when a default retention was set.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> objectLockMode() {
        return objectLockMode.asOptional();
    }

    /**
     * The {@code object_lock_retention_days} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> objectLockRetentionDays() {
        return objectLockRetentionDays.asOptional();
    }

    /**
     * The {@code object_lock_retention_years} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> objectLockRetentionYears() {
        return objectLockRetentionYears.asOptional();
    }

    /**
     * <code>console</code> (REST) or <code>s3</code> (s0's delegated <code>CreateBucket</code>).
     *
     * @return the value, never null
     */
    public String origin() {
        return Utils.required(origin, "origin");
    }

    /**
     * The {@code quota_gb} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> quotaGb() {
        return quotaGb.asOptional();
    }

    /**
     * What every grant on the bucket names: <code>&lt;environment slug&gt;/&lt;object
     * name&gt;</code>; named <code>resource_id</code> so the audit-log API's filter reaches it.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The {@code sensitivity} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sensitivity() {
        return sensitivity.asOptional();
    }

    /**
     * The {@code tag_keys} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tagKeys() {
        return Optional.ofNullable(tagKeys);
    }

    /**
     * The {@code versioning_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean versioningEnabled() {
        return Utils.required(versioningEnabled, "versioning_enabled");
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
        BucketCreatedLog that = (BucketCreatedLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(bucket, that.bucket)
                && Objects.equals(harbor, that.harbor)
                && Objects.equals(lifecycleRuleIds, that.lifecycleRuleIds)
                && Objects.equals(objectLock, that.objectLock)
                && Objects.equals(objectLockMode, that.objectLockMode)
                && Objects.equals(objectLockRetentionDays, that.objectLockRetentionDays)
                && Objects.equals(objectLockRetentionYears, that.objectLockRetentionYears)
                && Objects.equals(origin, that.origin)
                && Objects.equals(quotaGb, that.quotaGb)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(sensitivity, that.sensitivity)
                && Objects.equals(tagKeys, that.tagKeys)
                && Objects.equals(versioningEnabled, that.versioningEnabled)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                bucket,
                harbor,
                lifecycleRuleIds,
                objectLock,
                objectLockMode,
                objectLockRetentionDays,
                objectLockRetentionYears,
                origin,
                quotaGb,
                resourceId,
                sensitivity,
                tagKeys,
                versioningEnabled,
                zoneId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketCreatedLog{"
                + "actor="
                + actor
                + ", bucket="
                + bucket
                + ", harbor="
                + harbor
                + ", lifecycleRuleIds="
                + lifecycleRuleIds
                + ", objectLock="
                + objectLock
                + ", objectLockMode="
                + objectLockMode
                + ", objectLockRetentionDays="
                + objectLockRetentionDays
                + ", objectLockRetentionYears="
                + objectLockRetentionYears
                + ", origin="
                + origin
                + ", quotaGb="
                + quotaGb
                + ", resourceId="
                + resourceId
                + ", sensitivity="
                + sensitivity
                + ", tagKeys="
                + tagKeys
                + ", versioningEnabled="
                + versioningEnabled
                + ", zoneId="
                + zoneId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketCreatedLog}. */
    public static final class Builder {
        private String actor;
        private String bucket;
        private String harbor;
        private List<String> lifecycleRuleIds;
        private Boolean objectLock;
        private JsonField<String> objectLockMode = JsonField.missing();
        private JsonField<Integer> objectLockRetentionDays = JsonField.missing();
        private JsonField<Integer> objectLockRetentionYears = JsonField.missing();
        private String origin;
        private JsonField<Integer> quotaGb = JsonField.missing();
        private String resourceId;
        private JsonField<String> sensitivity = JsonField.missing();
        private List<String> tagKeys;
        private Boolean versioningEnabled;
        private String zoneId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>user:&lt;user id&gt;</code> or <code>sa:&lt;client id&gt;</code>.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The {@code bucket} property.
         *
         * @param bucket the value
         * @return this builder
         */
        public Builder bucket(String bucket) {
            this.bucket = bucket;
            return this;
        }

        /**
         * The {@code harbor} property.
         *
         * @param harbor the value
         * @return this builder
         */
        public Builder harbor(String harbor) {
            this.harbor = harbor;
            return this;
        }

        /**
         * The {@code lifecycle_rule_ids} property.
         *
         * @param lifecycleRuleIds the value
         * @return this builder
         */
        public Builder lifecycleRuleIds(List<String> lifecycleRuleIds) {
            this.lifecycleRuleIds = Utils.mutableList(lifecycleRuleIds);
            return this;
        }

        /**
         * Adds an item to {@code lifecycle_rule_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLifecycleRuleIdsItem(String item) {
            if (this.lifecycleRuleIds == null) {
                this.lifecycleRuleIds = new ArrayList<>();
            }
            this.lifecycleRuleIds.add(item);
            return this;
        }

        /**
         * The {@code object_lock} property.
         *
         * @param objectLock the value
         * @return this builder
         */
        public Builder objectLock(Boolean objectLock) {
            this.objectLock = objectLock;
            return this;
        }

        /**
         * <code>GOVERNANCE</code> or <code>COMPLIANCE</code>, when a default retention was set.
         *
         * @param objectLockMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectLockMode(String objectLockMode) {
            this.objectLockMode = JsonField.ofNullable(objectLockMode);
            return this;
        }

        /**
         * The {@code object_lock_retention_days} property.
         *
         * @param objectLockRetentionDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectLockRetentionDays(Integer objectLockRetentionDays) {
            this.objectLockRetentionDays = JsonField.ofNullable(objectLockRetentionDays);
            return this;
        }

        /**
         * The {@code object_lock_retention_years} property.
         *
         * @param objectLockRetentionYears the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectLockRetentionYears(Integer objectLockRetentionYears) {
            this.objectLockRetentionYears = JsonField.ofNullable(objectLockRetentionYears);
            return this;
        }

        /**
         * <code>console</code> (REST) or <code>s3</code> (s0's delegated <code>CreateBucket</code>
         * ).
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(String origin) {
            this.origin = origin;
            return this;
        }

        /**
         * The {@code quota_gb} property.
         *
         * @param quotaGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quotaGb(Integer quotaGb) {
            this.quotaGb = JsonField.ofNullable(quotaGb);
            return this;
        }

        /**
         * What every grant on the bucket names: <code>&lt;environment slug&gt;/&lt;object
         * name&gt;</code>; named <code>resource_id</code> so the audit-log API's filter reaches it.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The {@code sensitivity} property.
         *
         * @param sensitivity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sensitivity(String sensitivity) {
            this.sensitivity = JsonField.ofNullable(sensitivity);
            return this;
        }

        /**
         * The {@code tag_keys} property.
         *
         * @param tagKeys the value
         * @return this builder
         */
        public Builder tagKeys(List<String> tagKeys) {
            this.tagKeys = Utils.mutableList(tagKeys);
            return this;
        }

        /**
         * Adds an item to {@code tag_keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagKeysItem(String item) {
            if (this.tagKeys == null) {
                this.tagKeys = new ArrayList<>();
            }
            this.tagKeys.add(item);
            return this;
        }

        /**
         * The {@code versioning_enabled} property.
         *
         * @param versioningEnabled the value
         * @return this builder
         */
        public Builder versioningEnabled(Boolean versioningEnabled) {
            this.versioningEnabled = versioningEnabled;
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
         * The {@code BucketCreatedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketCreatedLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(bucket, "bucket");
            Utils.checkRequired(harbor, "harbor");
            Utils.checkRequired(objectLock, "object_lock");
            Utils.checkRequired(origin, "origin");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(versioningEnabled, "versioning_enabled");
            Utils.checkRequired(zoneId, "zone_id");
            return new BucketCreatedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketCreatedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketCreatedLog fromJson(String json) {
        return Utils.parse(json, BucketCreatedLog.class);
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
