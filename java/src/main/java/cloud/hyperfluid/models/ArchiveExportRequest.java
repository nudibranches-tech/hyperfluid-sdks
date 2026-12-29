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
public final class ArchiveExportRequest {
    @JsonProperty("destination_bucket_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationBucketName = JsonField.missing();

    @JsonProperty("destination_file_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationFileName = JsonField.missing();

    @JsonProperty("destination_file_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationFilePath = JsonField.missing();

    @JsonProperty("prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> prefix = JsonField.missing();

    @JsonProperty("selection")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArchiveSelection> selection = JsonField.missing();

    @JsonProperty("strip_prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> stripPrefix = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchiveExportRequest() {}

    private ArchiveExportRequest(Builder builder) {
        this.destinationBucketName = builder.destinationBucketName;
        this.destinationFileName = builder.destinationFileName;
        this.destinationFilePath = builder.destinationFilePath;
        this.prefix = builder.prefix;
        this.selection = builder.selection;
        this.stripPrefix = builder.stripPrefix;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchiveExportRequest}.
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
        builder.destinationBucketName = destinationBucketName;
        builder.destinationFileName = destinationFileName;
        builder.destinationFilePath = destinationFilePath;
        builder.prefix = prefix;
        builder.selection = selection;
        builder.stripPrefix = stripPrefix;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Staging bucket the exported archive is written to (same Harbor). Absent: the environment's
     * transit space.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationBucketName() {
        return destinationBucketName.asOptional();
    }

    /**
     * Defaults to <code>&lt;bucket_name&gt;.zip</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationFileName() {
        return destinationFileName.asOptional();
    }

    /**
     * Path within an explicit staging bucket. Refused with transit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationFilePath() {
        return destinationFilePath.asOptional();
    }

    /**
     * Prefix filtering which objects are included in the archive.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> prefix() {
        return prefix.asOptional();
    }

    /**
     * The {@code selection} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArchiveSelection> selection() {
        return selection.asOptional();
    }

    /**
     * Whether to strip the prefix from paths inside the archive.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> stripPrefix() {
        return stripPrefix.asOptional();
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
        ArchiveExportRequest that = (ArchiveExportRequest) o;
        return Objects.equals(destinationBucketName, that.destinationBucketName)
                && Objects.equals(destinationFileName, that.destinationFileName)
                && Objects.equals(destinationFilePath, that.destinationFilePath)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(selection, that.selection)
                && Objects.equals(stripPrefix, that.stripPrefix)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                destinationBucketName,
                destinationFileName,
                destinationFilePath,
                prefix,
                selection,
                stripPrefix,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchiveExportRequest{"
                + "destinationBucketName="
                + destinationBucketName
                + ", destinationFileName="
                + destinationFileName
                + ", destinationFilePath="
                + destinationFilePath
                + ", prefix="
                + prefix
                + ", selection="
                + selection
                + ", stripPrefix="
                + stripPrefix
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchiveExportRequest}. */
    public static final class Builder {
        private JsonField<String> destinationBucketName = JsonField.missing();
        private JsonField<String> destinationFileName = JsonField.missing();
        private JsonField<String> destinationFilePath = JsonField.missing();
        private JsonField<String> prefix = JsonField.missing();
        private JsonField<ArchiveSelection> selection = JsonField.missing();
        private JsonField<Boolean> stripPrefix = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Staging bucket the exported archive is written to (same Harbor). Absent: the
         * environment's transit space.
         *
         * @param destinationBucketName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationBucketName(String destinationBucketName) {
            this.destinationBucketName = JsonField.ofNullable(destinationBucketName);
            return this;
        }

        /**
         * Defaults to <code>&lt;bucket_name&gt;.zip</code>.
         *
         * @param destinationFileName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationFileName(String destinationFileName) {
            this.destinationFileName = JsonField.ofNullable(destinationFileName);
            return this;
        }

        /**
         * Path within an explicit staging bucket. Refused with transit.
         *
         * @param destinationFilePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationFilePath(String destinationFilePath) {
            this.destinationFilePath = JsonField.ofNullable(destinationFilePath);
            return this;
        }

        /**
         * Prefix filtering which objects are included in the archive.
         *
         * @param prefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = JsonField.ofNullable(prefix);
            return this;
        }

        /**
         * The {@code selection} property.
         *
         * @param selection the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder selection(ArchiveSelection selection) {
            this.selection = JsonField.ofNullable(selection);
            return this;
        }

        /**
         * Whether to strip the prefix from paths inside the archive.
         *
         * @param stripPrefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stripPrefix(Boolean stripPrefix) {
            this.stripPrefix = JsonField.ofNullable(stripPrefix);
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
         * The {@code ArchiveExportRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchiveExportRequest build() {
            return new ArchiveExportRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchiveExportRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchiveExportRequest fromJson(String json) {
        return Utils.parse(json, ArchiveExportRequest.class);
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
