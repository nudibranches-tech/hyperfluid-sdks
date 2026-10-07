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
 * Caller supplies a fully-formed S3 endpoint and pre-existing control-plane secrets. Used for
 * external backends (AWS, etc.).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BackupTargetSourceRequestExternalVariant {
    @JsonProperty("access_key_secret_name")
    private String accessKeySecretName;

    @JsonProperty("destination_path")
    private String destinationPath;

    @JsonProperty("endpoint_url")
    private String endpointUrl;

    @JsonProperty("mode")
    private String mode = "external";

    @JsonProperty("secret_access_key_secret_name")
    private String secretAccessKeySecretName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BackupTargetSourceRequestExternalVariant() {}

    private BackupTargetSourceRequestExternalVariant(Builder builder) {
        this.accessKeySecretName = builder.accessKeySecretName;
        this.destinationPath = builder.destinationPath;
        this.endpointUrl = builder.endpointUrl;
        this.mode = builder.mode;
        this.secretAccessKeySecretName = builder.secretAccessKeySecretName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BackupTargetSourceRequestExternalVariant}.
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
        builder.accessKeySecretName = accessKeySecretName;
        builder.destinationPath = destinationPath;
        builder.endpointUrl = endpointUrl;
        builder.mode = mode;
        builder.secretAccessKeySecretName = secretAccessKeySecretName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of the control-plane secret holding the S3 access key id.
     *
     * @return the value, never null
     */
    public String accessKeySecretName() {
        return Utils.required(accessKeySecretName, "access_key_secret_name");
    }

    /**
     * Bucket + prefix (e.g. "s3://backups/").
     *
     * @return the value, never null
     */
    public String destinationPath() {
        return Utils.required(destinationPath, "destination_path");
    }

    /**
     * S3-compatible endpoint URL (e.g. "https://s3.eu-west-3.amazonaws.com").
     *
     * @return the value, never null
     */
    public String endpointUrl() {
        return Utils.required(endpointUrl, "endpoint_url");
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
     * Name of the control-plane secret holding the S3 secret access key.
     *
     * @return the value, never null
     */
    public String secretAccessKeySecretName() {
        return Utils.required(secretAccessKeySecretName, "secret_access_key_secret_name");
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
        BackupTargetSourceRequestExternalVariant that =
                (BackupTargetSourceRequestExternalVariant) o;
        return Objects.equals(accessKeySecretName, that.accessKeySecretName)
                && Objects.equals(destinationPath, that.destinationPath)
                && Objects.equals(endpointUrl, that.endpointUrl)
                && Objects.equals(mode, that.mode)
                && Objects.equals(secretAccessKeySecretName, that.secretAccessKeySecretName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessKeySecretName,
                destinationPath,
                endpointUrl,
                mode,
                secretAccessKeySecretName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BackupTargetSourceRequestExternalVariant{"
                + "accessKeySecretName="
                + accessKeySecretName
                + ", destinationPath="
                + destinationPath
                + ", endpointUrl="
                + endpointUrl
                + ", mode="
                + mode
                + ", secretAccessKeySecretName="
                + secretAccessKeySecretName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BackupTargetSourceRequestExternalVariant}. */
    public static final class Builder {
        private String accessKeySecretName;
        private String destinationPath;
        private String endpointUrl;
        private String mode = "external";
        private String secretAccessKeySecretName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of the control-plane secret holding the S3 access key id.
         *
         * @param accessKeySecretName the value
         * @return this builder
         */
        public Builder accessKeySecretName(String accessKeySecretName) {
            this.accessKeySecretName = accessKeySecretName;
            return this;
        }

        /**
         * Bucket + prefix (e.g. "s3://backups/").
         *
         * @param destinationPath the value
         * @return this builder
         */
        public Builder destinationPath(String destinationPath) {
            this.destinationPath = destinationPath;
            return this;
        }

        /**
         * S3-compatible endpoint URL (e.g. "https://s3.eu-west-3.amazonaws.com").
         *
         * @param endpointUrl the value
         * @return this builder
         */
        public Builder endpointUrl(String endpointUrl) {
            this.endpointUrl = endpointUrl;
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
         * Name of the control-plane secret holding the S3 secret access key.
         *
         * @param secretAccessKeySecretName the value
         * @return this builder
         */
        public Builder secretAccessKeySecretName(String secretAccessKeySecretName) {
            this.secretAccessKeySecretName = secretAccessKeySecretName;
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
         * The {@code BackupTargetSourceRequestExternalVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BackupTargetSourceRequestExternalVariant build() {
            Utils.checkRequired(accessKeySecretName, "access_key_secret_name");
            Utils.checkRequired(destinationPath, "destination_path");
            Utils.checkRequired(endpointUrl, "endpoint_url");
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(secretAccessKeySecretName, "secret_access_key_secret_name");
            return new BackupTargetSourceRequestExternalVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code BackupTargetSourceRequestExternalVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BackupTargetSourceRequestExternalVariant fromJson(String json) {
        return Utils.parse(json, BackupTargetSourceRequestExternalVariant.class);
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
