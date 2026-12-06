// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Unions;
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
 * A bucket on an S3-compatible server outside this environment, reached with a key the caller
 * stored as a <code>json</code> secret.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CopyS3SourceConfigExternalS3Variant {
    @JsonProperty("source_prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourcePrefix = JsonField.missing();

    @JsonProperty("type")
    private String type = "external_s3";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CopyS3SourceConfigExternalS3Variant() {}

    private CopyS3SourceConfigExternalS3Variant(Builder builder) {
        this.sourcePrefix = builder.sourcePrefix;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CopyS3SourceConfigExternalS3Variant}.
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
        builder.sourcePrefix = sourcePrefix;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link ExternalS3Bucket}, which this schema extends.
     *
     * @return the properties of this part
     */
    public ExternalS3Bucket externalS3Bucket() {
        return Unions.convert(additionalProperties, ExternalS3Bucket.class);
    }

    /**
     * Optional prefix to filter source files (stripped during copy)
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sourcePrefix() {
        return sourcePrefix.asOptional();
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(externalS3Bucket().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        CopyS3SourceConfigExternalS3Variant that = (CopyS3SourceConfigExternalS3Variant) o;
        return Objects.equals(sourcePrefix, that.sourcePrefix)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sourcePrefix, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "CopyS3SourceConfigExternalS3Variant{"
                + "sourcePrefix="
                + sourcePrefix
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CopyS3SourceConfigExternalS3Variant}. */
    public static final class Builder {
        private JsonField<String> sourcePrefix = JsonField.missing();
        private String type = "external_s3";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link ExternalS3Bucket}, which this schema extends.
         *
         * @param externalS3Bucket the properties
         * @return this builder
         */
        public Builder externalS3Bucket(ExternalS3Bucket externalS3Bucket) {
            additionalProperties.putAll(Utils.properties(externalS3Bucket));
            return this;
        }

        /**
         * Optional prefix to filter source files (stripped during copy)
         *
         * @param sourcePrefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourcePrefix(String sourcePrefix) {
            this.sourcePrefix = JsonField.ofNullable(sourcePrefix);
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code CopyS3SourceConfigExternalS3Variant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CopyS3SourceConfigExternalS3Variant build() {
            Utils.checkRequired(type, "type");
            return new CopyS3SourceConfigExternalS3Variant(this);
        }
    }

    /**
     * Parse {@code json} as {@code CopyS3SourceConfigExternalS3Variant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CopyS3SourceConfigExternalS3Variant fromJson(String json) {
        return Utils.parse(json, CopyS3SourceConfigExternalS3Variant.class);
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
