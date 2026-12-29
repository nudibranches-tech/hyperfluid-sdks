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
public final class PatchOrgStorageRequest {
    @JsonProperty("default_per_bucket_quota_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> defaultPerBucketQuotaGb = JsonField.missing();

    @JsonProperty("freeze_writes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> freezeWrites = JsonField.missing();

    @JsonProperty("rgw_instances")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> rgwInstances = JsonField.missing();

    @JsonProperty("storage_quota_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> storageQuotaGb = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchOrgStorageRequest() {}

    private PatchOrgStorageRequest(Builder builder) {
        this.defaultPerBucketQuotaGb = builder.defaultPerBucketQuotaGb;
        this.freezeWrites = builder.freezeWrites;
        this.rgwInstances = builder.rgwInstances;
        this.storageQuotaGb = builder.storageQuotaGb;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchOrgStorageRequest}.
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
        builder.defaultPerBucketQuotaGb = defaultPerBucketQuotaGb;
        builder.freezeWrites = freezeWrites;
        builder.rgwInstances = rgwInstances;
        builder.storageQuotaGb = storageQuotaGb;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * New default per-bucket quota in GB. Applied to *new* buckets.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> defaultPerBucketQuotaGb() {
        return defaultPerBucketQuotaGb.asOptional();
    }

    /**
     * Org-wide kill switch. <code>true</code> denies all mutating S3 ops across the org until
     * flipped back. Reads stay unaffected.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> freezeWrites() {
        return freezeWrites.asOptional();
    }

    /**
     * Object storage gateway replicas.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> rgwInstances() {
        return rgwInstances.asOptional();
    }

    /**
     * Org-wide soft cap in GB. Advisory; sum-of-tenant quotas should fit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> storageQuotaGb() {
        return storageQuotaGb.asOptional();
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
        PatchOrgStorageRequest that = (PatchOrgStorageRequest) o;
        return Objects.equals(defaultPerBucketQuotaGb, that.defaultPerBucketQuotaGb)
                && Objects.equals(freezeWrites, that.freezeWrites)
                && Objects.equals(rgwInstances, that.rgwInstances)
                && Objects.equals(storageQuotaGb, that.storageQuotaGb)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                defaultPerBucketQuotaGb,
                freezeWrites,
                rgwInstances,
                storageQuotaGb,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchOrgStorageRequest{"
                + "defaultPerBucketQuotaGb="
                + defaultPerBucketQuotaGb
                + ", freezeWrites="
                + freezeWrites
                + ", rgwInstances="
                + rgwInstances
                + ", storageQuotaGb="
                + storageQuotaGb
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchOrgStorageRequest}. */
    public static final class Builder {
        private JsonField<Integer> defaultPerBucketQuotaGb = JsonField.missing();
        private JsonField<Boolean> freezeWrites = JsonField.missing();
        private JsonField<Integer> rgwInstances = JsonField.missing();
        private JsonField<Integer> storageQuotaGb = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * New default per-bucket quota in GB. Applied to *new* buckets.
         *
         * @param defaultPerBucketQuotaGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultPerBucketQuotaGb(Integer defaultPerBucketQuotaGb) {
            this.defaultPerBucketQuotaGb = JsonField.ofNullable(defaultPerBucketQuotaGb);
            return this;
        }

        /**
         * Org-wide kill switch. <code>true</code> denies all mutating S3 ops across the org until
         * flipped back. Reads stay unaffected.
         *
         * @param freezeWrites the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder freezeWrites(Boolean freezeWrites) {
            this.freezeWrites = JsonField.ofNullable(freezeWrites);
            return this;
        }

        /**
         * Object storage gateway replicas.
         *
         * @param rgwInstances the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rgwInstances(Integer rgwInstances) {
            this.rgwInstances = JsonField.ofNullable(rgwInstances);
            return this;
        }

        /**
         * Org-wide soft cap in GB. Advisory; sum-of-tenant quotas should fit.
         *
         * @param storageQuotaGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageQuotaGb(Integer storageQuotaGb) {
            this.storageQuotaGb = JsonField.ofNullable(storageQuotaGb);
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
         * The {@code PatchOrgStorageRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchOrgStorageRequest build() {
            return new PatchOrgStorageRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchOrgStorageRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchOrgStorageRequest fromJson(String json) {
        return Utils.parse(json, PatchOrgStorageRequest.class);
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
