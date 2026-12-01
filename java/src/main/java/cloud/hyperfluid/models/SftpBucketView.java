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
 * A bucket of the environment, as a home for an SFTP account: whether the SFTP front of its storage
 * zone can check a source restriction. What the account form needs, readable by whoever may list
 * the environment's SFTP accounts without the organization's storage settings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpBucketView {
    @JsonProperty("bucket")
    private String bucket;

    @JsonProperty("client_address")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SftpClientAddress> clientAddress = JsonField.missing();

    @JsonProperty("source_restrictions_enforceable")
    private Boolean sourceRestrictionsEnforceable;

    @JsonProperty("zone_id")
    private String zoneId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpBucketView() {}

    private SftpBucketView(Builder builder) {
        this.bucket = builder.bucket;
        this.clientAddress = builder.clientAddress;
        this.sourceRestrictionsEnforceable = builder.sourceRestrictionsEnforceable;
        this.zoneId = builder.zoneId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpBucketView}.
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
        builder.bucket = bucket;
        builder.clientAddress = clientAddress;
        builder.sourceRestrictionsEnforceable = sourceRestrictionsEnforceable;
        builder.zoneId = zoneId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The bucket's name in the environment (its <code>HFBucket</code> name).
     *
     * @return the value, never null
     */
    public String bucket() {
        return Utils.required(bucket, "bucket");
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
     * Whether an account homed in this bucket may carry a source restriction: the create and patch
     * routes accept one exactly when this is <code>true</code>.
     *
     * @return the value, never null
     */
    public Boolean sourceRestrictionsEnforceable() {
        return Utils.required(sourceRestrictionsEnforceable, "source_restrictions_enforceable");
    }

    /**
     * Catalog id of the bucket's storage zone.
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
        SftpBucketView that = (SftpBucketView) o;
        return Objects.equals(bucket, that.bucket)
                && Objects.equals(clientAddress, that.clientAddress)
                && Objects.equals(sourceRestrictionsEnforceable, that.sourceRestrictionsEnforceable)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucket, clientAddress, sourceRestrictionsEnforceable, zoneId, additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpBucketView{"
                + "bucket="
                + bucket
                + ", clientAddress="
                + clientAddress
                + ", sourceRestrictionsEnforceable="
                + sourceRestrictionsEnforceable
                + ", zoneId="
                + zoneId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SftpBucketView}. */
    public static final class Builder {
        private String bucket;
        private JsonField<SftpClientAddress> clientAddress = JsonField.missing();
        private Boolean sourceRestrictionsEnforceable;
        private String zoneId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The bucket's name in the environment (its <code>HFBucket</code> name).
         *
         * @param bucket the value
         * @return this builder
         */
        public Builder bucket(String bucket) {
            this.bucket = bucket;
            return this;
        }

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
         * Whether an account homed in this bucket may carry a source restriction: the create and
         * patch routes accept one exactly when this is <code>true</code>.
         *
         * @param sourceRestrictionsEnforceable the value
         * @return this builder
         */
        public Builder sourceRestrictionsEnforceable(Boolean sourceRestrictionsEnforceable) {
            this.sourceRestrictionsEnforceable = sourceRestrictionsEnforceable;
            return this;
        }

        /**
         * Catalog id of the bucket's storage zone.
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
         * The {@code SftpBucketView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpBucketView build() {
            Utils.checkRequired(bucket, "bucket");
            Utils.checkRequired(sourceRestrictionsEnforceable, "source_restrictions_enforceable");
            Utils.checkRequired(zoneId, "zone_id");
            return new SftpBucketView(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpBucketView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpBucketView fromJson(String json) {
        return Utils.parse(json, SftpBucketView.class);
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
