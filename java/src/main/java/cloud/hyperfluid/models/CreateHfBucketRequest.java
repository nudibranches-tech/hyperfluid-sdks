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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateHfBucketRequest {
    @JsonProperty("lifecycle")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<LifecycleRuleInput>> lifecycle = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("object_lock")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ObjectLockInput> objectLock = JsonField.missing();

    @JsonProperty("quota_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> quotaGb = JsonField.missing();

    @JsonProperty("sensitivity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sensitivity = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<BucketTagInput>> tags = JsonField.missing();

    @JsonProperty("versioning")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> versioning = JsonField.missing();

    @JsonProperty("zone_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> zoneId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateHfBucketRequest() {}

    private CreateHfBucketRequest(Builder builder) {
        this.lifecycle = builder.lifecycle.map(Utils::copyList);
        this.name = builder.name;
        this.objectLock = builder.objectLock;
        this.quotaGb = builder.quotaGb;
        this.sensitivity = builder.sensitivity;
        this.tags = builder.tags.map(Utils::copyList);
        this.versioning = builder.versioning;
        this.zoneId = builder.zoneId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateHfBucketRequest}.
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
        builder.lifecycle = lifecycle.map(Utils::mutableList);
        builder.name = name;
        builder.objectLock = objectLock;
        builder.quotaGb = quotaGb;
        builder.sensitivity = sensitivity;
        builder.tags = tags.map(Utils::mutableList);
        builder.versioning = versioning;
        builder.zoneId = zoneId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Lifecycle rules. Omitted or empty writes nothing. Needs <code>bucket:update</code>, plus
     * <code>bucket:protection_update</code> for a rule that deletes previous versions or expires
     * anything on a locked bucket.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<LifecycleRuleInput>> lifecycle() {
        return lifecycle.asOptional();
    }

    /**
     * On an <code>s3</code>-driver zone this is the suffix only: the console prepends the
     * organization's prefix (ADR-0048 D6) before anything is created.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code object_lock} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ObjectLockInput> objectLock() {
        return objectLock.asOptional();
    }

    /**
     * Per-bucket quota in GB, at least 1. Omit it to take the organization's default per-bucket
     * quota on the zone. A quota above the ceiling of the organization's grant on the zone's
     * backend is refused (403), never lowered (ADR-0048 D4).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> quotaGb() {
        return quotaGb.asOptional();
    }

    /**
     * Data classification (ADR-0048 D3, decision 13). <code>High</code> is refused when the zone's
     * resolved backend perimeter is <code>Outside</code> the customer's certified perimeter. <code>
     * None</code> means "unset / low default".
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sensitivity() {
        return sensitivity.asOptional();
    }

    /**
     * Bucket tags. Omitted or empty writes nothing. Needs <code>bucket:update</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<BucketTagInput>> tags() {
        return tags.asOptional();
    }

    /**
     * <code>true</code> turns object versioning on from the first write; omitted or <code>false
     * </code> writes nothing. Needs <code>bucket:protection_update</code> on the bucket. Versioning
     * cannot be removed later, only suspended.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> versioning() {
        return versioning.asOptional();
    }

    /**
     * Storage zone the bucket lands in; omit for the primary. A non-default value must be a zone
     * the org has enabled.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> zoneId() {
        return zoneId.asOptional();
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
        CreateHfBucketRequest that = (CreateHfBucketRequest) o;
        return Objects.equals(lifecycle, that.lifecycle)
                && Objects.equals(name, that.name)
                && Objects.equals(objectLock, that.objectLock)
                && Objects.equals(quotaGb, that.quotaGb)
                && Objects.equals(sensitivity, that.sensitivity)
                && Objects.equals(tags, that.tags)
                && Objects.equals(versioning, that.versioning)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                lifecycle,
                name,
                objectLock,
                quotaGb,
                sensitivity,
                tags,
                versioning,
                zoneId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateHfBucketRequest{"
                + "lifecycle="
                + lifecycle
                + ", name="
                + name
                + ", objectLock="
                + objectLock
                + ", quotaGb="
                + quotaGb
                + ", sensitivity="
                + sensitivity
                + ", tags="
                + tags
                + ", versioning="
                + versioning
                + ", zoneId="
                + zoneId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateHfBucketRequest}. */
    public static final class Builder {
        private JsonField<List<LifecycleRuleInput>> lifecycle = JsonField.missing();
        private String name;
        private JsonField<ObjectLockInput> objectLock = JsonField.missing();
        private JsonField<Integer> quotaGb = JsonField.missing();
        private JsonField<String> sensitivity = JsonField.missing();
        private JsonField<List<BucketTagInput>> tags = JsonField.missing();
        private JsonField<Boolean> versioning = JsonField.missing();
        private JsonField<String> zoneId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Lifecycle rules. Omitted or empty writes nothing. Needs <code>bucket:update</code>, plus
         * <code>bucket:protection_update</code> for a rule that deletes previous versions or
         * expires anything on a locked bucket.
         *
         * @param lifecycle the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lifecycle(List<LifecycleRuleInput> lifecycle) {
            this.lifecycle = JsonField.ofNullable(Utils.mutableList(lifecycle));
            return this;
        }

        /**
         * Adds an item to {@code lifecycle}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLifecycleItem(LifecycleRuleInput item) {
            List<LifecycleRuleInput> items = this.lifecycle.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.lifecycle = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * On an <code>s3</code>-driver zone this is the suffix only: the console prepends the
         * organization's prefix (ADR-0048 D6) before anything is created.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code object_lock} property.
         *
         * @param objectLock the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectLock(ObjectLockInput objectLock) {
            this.objectLock = JsonField.ofNullable(objectLock);
            return this;
        }

        /**
         * Per-bucket quota in GB, at least 1. Omit it to take the organization's default per-bucket
         * quota on the zone. A quota above the ceiling of the organization's grant on the zone's
         * backend is refused (403), never lowered (ADR-0048 D4).
         *
         * @param quotaGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quotaGb(Integer quotaGb) {
            this.quotaGb = JsonField.ofNullable(quotaGb);
            return this;
        }

        /**
         * Data classification (ADR-0048 D3, decision 13). <code>High</code> is refused when the
         * zone's resolved backend perimeter is <code>Outside</code> the customer's certified
         * perimeter. <code>None</code> means "unset / low default".
         *
         * @param sensitivity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sensitivity(String sensitivity) {
            this.sensitivity = JsonField.ofNullable(sensitivity);
            return this;
        }

        /**
         * Bucket tags. Omitted or empty writes nothing. Needs <code>bucket:update</code>.
         *
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(List<BucketTagInput> tags) {
            this.tags = JsonField.ofNullable(Utils.mutableList(tags));
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(BucketTagInput item) {
            List<BucketTagInput> items = this.tags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tags = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * <code>true</code> turns object versioning on from the first write; omitted or <code>false
         * </code> writes nothing. Needs <code>bucket:protection_update</code> on the bucket.
         * Versioning cannot be removed later, only suspended.
         *
         * @param versioning the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder versioning(Boolean versioning) {
            this.versioning = JsonField.ofNullable(versioning);
            return this;
        }

        /**
         * Storage zone the bucket lands in; omit for the primary. A non-default value must be a
         * zone the org has enabled.
         *
         * @param zoneId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = JsonField.ofNullable(zoneId);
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
         * The {@code CreateHfBucketRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateHfBucketRequest build() {
            Utils.checkRequired(name, "name");
            return new CreateHfBucketRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateHfBucketRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateHfBucketRequest fromJson(String json) {
        return Utils.parse(json, CreateHfBucketRequest.class);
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
