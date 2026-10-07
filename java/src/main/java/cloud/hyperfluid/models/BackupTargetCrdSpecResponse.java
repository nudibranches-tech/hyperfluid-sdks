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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BackupTargetCrdSpecResponse {
    @JsonProperty("access_key_secret_name")
    private String accessKeySecretName;

    @JsonProperty("destination_path")
    private String destinationPath;

    @JsonProperty("endpoint_url")
    private String endpointUrl;

    @JsonProperty("retention_days")
    private Integer retentionDays;

    @JsonProperty("secret_access_key_secret_name")
    private String secretAccessKeySecretName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BackupTargetCrdSpecResponse() {}

    private BackupTargetCrdSpecResponse(Builder builder) {
        this.accessKeySecretName = builder.accessKeySecretName;
        this.destinationPath = builder.destinationPath;
        this.endpointUrl = builder.endpointUrl;
        this.retentionDays = builder.retentionDays;
        this.secretAccessKeySecretName = builder.secretAccessKeySecretName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BackupTargetCrdSpecResponse}.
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
        builder.retentionDays = retentionDays;
        builder.secretAccessKeySecretName = secretAccessKeySecretName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access_key_secret_name} property.
     *
     * @return the value, never null
     */
    public String accessKeySecretName() {
        return Utils.required(accessKeySecretName, "access_key_secret_name");
    }

    /**
     * The {@code destination_path} property.
     *
     * @return the value, never null
     */
    public String destinationPath() {
        return Utils.required(destinationPath, "destination_path");
    }

    /**
     * The {@code endpoint_url} property.
     *
     * @return the value, never null
     */
    public String endpointUrl() {
        return Utils.required(endpointUrl, "endpoint_url");
    }

    /**
     * Effective retention window in days — the spec value, or the platform default when the spec
     * leaves it unset.
     *
     * @return the value, never null
     */
    public Integer retentionDays() {
        return Utils.required(retentionDays, "retention_days");
    }

    /**
     * The {@code secret_access_key_secret_name} property.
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
        BackupTargetCrdSpecResponse that = (BackupTargetCrdSpecResponse) o;
        return Objects.equals(accessKeySecretName, that.accessKeySecretName)
                && Objects.equals(destinationPath, that.destinationPath)
                && Objects.equals(endpointUrl, that.endpointUrl)
                && Objects.equals(retentionDays, that.retentionDays)
                && Objects.equals(secretAccessKeySecretName, that.secretAccessKeySecretName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessKeySecretName,
                destinationPath,
                endpointUrl,
                retentionDays,
                secretAccessKeySecretName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BackupTargetCrdSpecResponse{"
                + "accessKeySecretName="
                + accessKeySecretName
                + ", destinationPath="
                + destinationPath
                + ", endpointUrl="
                + endpointUrl
                + ", retentionDays="
                + retentionDays
                + ", secretAccessKeySecretName="
                + secretAccessKeySecretName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BackupTargetCrdSpecResponse}. */
    public static final class Builder {
        private String accessKeySecretName;
        private String destinationPath;
        private String endpointUrl;
        private Integer retentionDays;
        private String secretAccessKeySecretName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access_key_secret_name} property.
         *
         * @param accessKeySecretName the value
         * @return this builder
         */
        public Builder accessKeySecretName(String accessKeySecretName) {
            this.accessKeySecretName = accessKeySecretName;
            return this;
        }

        /**
         * The {@code destination_path} property.
         *
         * @param destinationPath the value
         * @return this builder
         */
        public Builder destinationPath(String destinationPath) {
            this.destinationPath = destinationPath;
            return this;
        }

        /**
         * The {@code endpoint_url} property.
         *
         * @param endpointUrl the value
         * @return this builder
         */
        public Builder endpointUrl(String endpointUrl) {
            this.endpointUrl = endpointUrl;
            return this;
        }

        /**
         * Effective retention window in days — the spec value, or the platform default when the
         * spec leaves it unset.
         *
         * @param retentionDays the value
         * @return this builder
         */
        public Builder retentionDays(Integer retentionDays) {
            this.retentionDays = retentionDays;
            return this;
        }

        /**
         * The {@code secret_access_key_secret_name} property.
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
         * The {@code BackupTargetCrdSpecResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BackupTargetCrdSpecResponse build() {
            Utils.checkRequired(accessKeySecretName, "access_key_secret_name");
            Utils.checkRequired(destinationPath, "destination_path");
            Utils.checkRequired(endpointUrl, "endpoint_url");
            Utils.checkRequired(retentionDays, "retention_days");
            Utils.checkRequired(secretAccessKeySecretName, "secret_access_key_secret_name");
            return new BackupTargetCrdSpecResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BackupTargetCrdSpecResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BackupTargetCrdSpecResponse fromJson(String json) {
        return Utils.parse(json, BackupTargetCrdSpecResponse.class);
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
