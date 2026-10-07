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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateManagedPostgresqlImportCrdRequestBody {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("compression")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ManagedPostgresqlImportCompression> compression = JsonField.missing();

    @JsonProperty("format")
    private ManagedPostgresqlImportFormat format;

    @JsonProperty("managed_postgresql_user_id")
    private UUID managedPostgresqlUserId;

    @JsonProperty("object_key")
    private String objectKey;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateManagedPostgresqlImportCrdRequestBody() {}

    private CreateManagedPostgresqlImportCrdRequestBody(Builder builder) {
        this.bucketName = builder.bucketName;
        this.compression = builder.compression;
        this.format = builder.format;
        this.managedPostgresqlUserId = builder.managedPostgresqlUserId;
        this.objectKey = builder.objectKey;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateManagedPostgresqlImportCrdRequestBody}.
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
        builder.compression = compression;
        builder.format = format;
        builder.managedPostgresqlUserId = managedPostgresqlUserId;
        builder.objectKey = objectKey;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Bucket the file was staged in (one of the instance's harbor's).
     *
     * @return the value, never null
     */
    public String bucketName() {
        return Utils.required(bucketName, "bucket_name");
    }

    /**
     * The {@code compression} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ManagedPostgresqlImportCompression> compression() {
        return compression.asOptional();
    }

    /**
     * The {@code format} property.
     *
     * @return the value, never null
     */
    public ManagedPostgresqlImportFormat format() {
        return Utils.required(format, "format");
    }

    /**
     * The database user the import runs as. Must be a Ready <code>editor</code> of this instance:
     * every object the import creates is owned by that role.
     *
     * @return the value, never null
     */
    public UUID managedPostgresqlUserId() {
        return Utils.required(managedPostgresqlUserId, "managed_postgresql_user_id");
    }

    /**
     * The <code>object_key</code> prepare-upload returned.
     *
     * @return the value, never null
     */
    public String objectKey() {
        return Utils.required(objectKey, "object_key");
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
        CreateManagedPostgresqlImportCrdRequestBody that =
                (CreateManagedPostgresqlImportCrdRequestBody) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(compression, that.compression)
                && Objects.equals(format, that.format)
                && Objects.equals(managedPostgresqlUserId, that.managedPostgresqlUserId)
                && Objects.equals(objectKey, that.objectKey)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketName,
                compression,
                format,
                managedPostgresqlUserId,
                objectKey,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateManagedPostgresqlImportCrdRequestBody{"
                + "bucketName="
                + bucketName
                + ", compression="
                + compression
                + ", format="
                + format
                + ", managedPostgresqlUserId="
                + managedPostgresqlUserId
                + ", objectKey="
                + objectKey
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateManagedPostgresqlImportCrdRequestBody}. */
    public static final class Builder {
        private String bucketName;
        private JsonField<ManagedPostgresqlImportCompression> compression = JsonField.missing();
        private ManagedPostgresqlImportFormat format;
        private UUID managedPostgresqlUserId;
        private String objectKey;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Bucket the file was staged in (one of the instance's harbor's).
         *
         * @param bucketName the value
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }

        /**
         * The {@code compression} property.
         *
         * @param compression the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder compression(ManagedPostgresqlImportCompression compression) {
            this.compression = JsonField.ofNullable(compression);
            return this;
        }

        /**
         * The {@code format} property.
         *
         * @param format the value
         * @return this builder
         */
        public Builder format(ManagedPostgresqlImportFormat format) {
            this.format = format;
            return this;
        }

        /**
         * The database user the import runs as. Must be a Ready <code>editor</code> of this
         * instance: every object the import creates is owned by that role.
         *
         * @param managedPostgresqlUserId the value
         * @return this builder
         */
        public Builder managedPostgresqlUserId(UUID managedPostgresqlUserId) {
            this.managedPostgresqlUserId = managedPostgresqlUserId;
            return this;
        }

        /**
         * The <code>object_key</code> prepare-upload returned.
         *
         * @param objectKey the value
         * @return this builder
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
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
         * The {@code CreateManagedPostgresqlImportCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateManagedPostgresqlImportCrdRequestBody build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(format, "format");
            Utils.checkRequired(managedPostgresqlUserId, "managed_postgresql_user_id");
            Utils.checkRequired(objectKey, "object_key");
            return new CreateManagedPostgresqlImportCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateManagedPostgresqlImportCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateManagedPostgresqlImportCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateManagedPostgresqlImportCrdRequestBody.class);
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
