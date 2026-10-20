// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * Backup written to a bucket of this environment, on whichever storage backend the bucket lives.
 * The operator resolves the endpoint, bucket name, and credentials at reconcile time, through the
 * bucket's own storage gateway. The bucket must already exist, belong to this environment, and sit
 * on a backend the organization's grant covers for it (403 otherwise).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BackupTargetSourceRequestInternalVariant {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("mode")
    private String mode = "internal";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BackupTargetSourceRequestInternalVariant() {}

    private BackupTargetSourceRequestInternalVariant(Builder builder) {
        this.bucketName = builder.bucketName;
        this.mode = builder.mode;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BackupTargetSourceRequestInternalVariant}.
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
        builder.bucketName = bucketName;
        builder.mode = mode;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The bucket's object name (e.g. <code>"my-harbor-backup"</code>), as the bucket routes and
     * <code>HFBucket</code> name it. The bucket must already exist.
     *
     * @return the value, never null
     */
    public String bucketName() {
        return Utils.required(bucketName, "bucket_name");
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public String mode() {
        return Utils.required(mode, "mode");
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
        BackupTargetSourceRequestInternalVariant that =
                (BackupTargetSourceRequestInternalVariant) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(mode, that.mode)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bucketName, mode, additionalProperties);
    }

    @Override
    public String toString() {
        return "BackupTargetSourceRequestInternalVariant{"
                + "bucketName="
                + bucketName
                + ", mode="
                + mode
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BackupTargetSourceRequestInternalVariant}. */
    public static final class Builder {
        private String bucketName;
        private String mode = "internal";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The bucket's object name (e.g. <code>"my-harbor-backup"</code>), as the bucket routes and
         * <code>HFBucket</code> name it. The bucket must already exist.
         *
         * @param bucketName the value
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(String mode) {
            this.mode = mode;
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
         * The {@code BackupTargetSourceRequestInternalVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BackupTargetSourceRequestInternalVariant build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(mode, "mode");
            return new BackupTargetSourceRequestInternalVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code BackupTargetSourceRequestInternalVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BackupTargetSourceRequestInternalVariant fromJson(String json) {
        return Utils.parse(json, BackupTargetSourceRequestInternalVariant.class);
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
