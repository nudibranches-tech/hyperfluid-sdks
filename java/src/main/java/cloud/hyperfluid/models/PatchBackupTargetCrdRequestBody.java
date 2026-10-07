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
public final class PatchBackupTargetCrdRequestBody {
    @JsonProperty("access_key_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> accessKeySecretName = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("destination_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationPath = JsonField.missing();

    @JsonProperty("endpoint_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpointUrl = JsonField.missing();

    @JsonProperty("retention_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> retentionDays = JsonField.missing();

    @JsonProperty("secret_access_key_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> secretAccessKeySecretName = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tags = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchBackupTargetCrdRequestBody() {}

    private PatchBackupTargetCrdRequestBody(Builder builder) {
        this.accessKeySecretName = builder.accessKeySecretName;
        this.description = builder.description;
        this.destinationPath = builder.destinationPath;
        this.endpointUrl = builder.endpointUrl;
        this.retentionDays = builder.retentionDays;
        this.secretAccessKeySecretName = builder.secretAccessKeySecretName;
        this.tags = builder.tags.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchBackupTargetCrdRequestBody}.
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
        builder.description = description;
        builder.destinationPath = destinationPath;
        builder.endpointUrl = endpointUrl;
        builder.retentionDays = retentionDays;
        builder.secretAccessKeySecretName = secretAccessKeySecretName;
        builder.tags = tags.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access_key_secret_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> accessKeySecretName() {
        return accessKeySecretName.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code destination_path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationPath() {
        return destinationPath.asOptional();
    }

    /**
     * The {@code endpoint_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpointUrl() {
        return endpointUrl.asOptional();
    }

    /**
     * Days of backups and WAL archives to keep before expiring them, 1..=35.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> retentionDays() {
        return retentionDays.asOptional();
    }

    /**
     * The {@code secret_access_key_secret_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> secretAccessKeySecretName() {
        return secretAccessKeySecretName.asOptional();
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tags() {
        return tags.asOptional();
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
        PatchBackupTargetCrdRequestBody that = (PatchBackupTargetCrdRequestBody) o;
        return Objects.equals(accessKeySecretName, that.accessKeySecretName)
                && Objects.equals(description, that.description)
                && Objects.equals(destinationPath, that.destinationPath)
                && Objects.equals(endpointUrl, that.endpointUrl)
                && Objects.equals(retentionDays, that.retentionDays)
                && Objects.equals(secretAccessKeySecretName, that.secretAccessKeySecretName)
                && Objects.equals(tags, that.tags)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessKeySecretName,
                description,
                destinationPath,
                endpointUrl,
                retentionDays,
                secretAccessKeySecretName,
                tags,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchBackupTargetCrdRequestBody{"
                + "accessKeySecretName="
                + accessKeySecretName
                + ", description="
                + description
                + ", destinationPath="
                + destinationPath
                + ", endpointUrl="
                + endpointUrl
                + ", retentionDays="
                + retentionDays
                + ", secretAccessKeySecretName="
                + secretAccessKeySecretName
                + ", tags="
                + tags
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchBackupTargetCrdRequestBody}. */
    public static final class Builder {
        private JsonField<String> accessKeySecretName = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> destinationPath = JsonField.missing();
        private JsonField<String> endpointUrl = JsonField.missing();
        private JsonField<Integer> retentionDays = JsonField.missing();
        private JsonField<String> secretAccessKeySecretName = JsonField.missing();
        private JsonField<List<String>> tags = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access_key_secret_name} property.
         *
         * @param accessKeySecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder accessKeySecretName(String accessKeySecretName) {
            this.accessKeySecretName = JsonField.ofNullable(accessKeySecretName);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code destination_path} property.
         *
         * @param destinationPath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationPath(String destinationPath) {
            this.destinationPath = JsonField.ofNullable(destinationPath);
            return this;
        }

        /**
         * The {@code endpoint_url} property.
         *
         * @param endpointUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpointUrl(String endpointUrl) {
            this.endpointUrl = JsonField.ofNullable(endpointUrl);
            return this;
        }

        /**
         * Days of backups and WAL archives to keep before expiring them, 1..=35.
         *
         * @param retentionDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder retentionDays(Integer retentionDays) {
            this.retentionDays = JsonField.ofNullable(retentionDays);
            return this;
        }

        /**
         * The {@code secret_access_key_secret_name} property.
         *
         * @param secretAccessKeySecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder secretAccessKeySecretName(String secretAccessKeySecretName) {
            this.secretAccessKeySecretName = JsonField.ofNullable(secretAccessKeySecretName);
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = JsonField.ofNullable(Utils.mutableList(tags));
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            List<String> items = this.tags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tags = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code PatchBackupTargetCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchBackupTargetCrdRequestBody build() {
            return new PatchBackupTargetCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchBackupTargetCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchBackupTargetCrdRequestBody fromJson(String json) {
        return Utils.parse(json, PatchBackupTargetCrdRequestBody.class);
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
