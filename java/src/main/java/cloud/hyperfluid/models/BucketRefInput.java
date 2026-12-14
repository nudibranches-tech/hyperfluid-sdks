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
 * An env var whose value is one fact about an <code>HFBucket</code> of the app's organization,
 * resolved by the operator at reconcile time (<code>valueFrom: {type: Bucket}</code>). The bucket
 * must exist in the organization and the caller must hold the bucket permissions the reference
 * amounts to (<code>bucket:read</code>, plus object read/write for the credential fields).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BucketRefInput {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("env_var_name")
    private String envVarName;

    @JsonProperty("field")
    private BucketField field;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketRefInput() {}

    private BucketRefInput(Builder builder) {
        this.bucketName = builder.bucketName;
        this.envVarName = builder.envVarName;
        this.field = builder.field;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketRefInput}.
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
        builder.envVarName = envVarName;
        builder.field = field;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>HFBucket</code> CR name in the organization namespace.
     *
     * @return the value, never null
     */
    public String bucketName() {
        return Utils.required(bucketName, "bucket_name");
    }

    /**
     * Environment variable name (<code>[A-Za-z_][A-Za-z0-9_]*</code>).
     *
     * @return the value, never null
     */
    public String envVarName() {
        return Utils.required(envVarName, "env_var_name");
    }

    /**
     * The {@code field} property.
     *
     * @return the value, never null
     */
    public BucketField field() {
        return Utils.required(field, "field");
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
        BucketRefInput that = (BucketRefInput) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(envVarName, that.envVarName)
                && Objects.equals(field, that.field)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bucketName, envVarName, field, additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketRefInput{"
                + "bucketName="
                + bucketName
                + ", envVarName="
                + envVarName
                + ", field="
                + field
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketRefInput}. */
    public static final class Builder {
        private String bucketName;
        private String envVarName;
        private BucketField field;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>HFBucket</code> CR name in the organization namespace.
         *
         * @param bucketName the value
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }

        /**
         * Environment variable name (<code>[A-Za-z_][A-Za-z0-9_]*</code>).
         *
         * @param envVarName the value
         * @return this builder
         */
        public Builder envVarName(String envVarName) {
            this.envVarName = envVarName;
            return this;
        }

        /**
         * The {@code field} property.
         *
         * @param field the value
         * @return this builder
         */
        public Builder field(BucketField field) {
            this.field = field;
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
         * The {@code BucketRefInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketRefInput build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(envVarName, "env_var_name");
            Utils.checkRequired(field, "field");
            return new BucketRefInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketRefInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketRefInput fromJson(String json) {
        return Utils.parse(json, BucketRefInput.class);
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
