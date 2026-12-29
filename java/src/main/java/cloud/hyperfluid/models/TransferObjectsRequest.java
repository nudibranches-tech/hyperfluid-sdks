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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TransferObjectsRequest {
    @JsonProperty("destination_bucket_name")
    private String destinationBucketName;

    @JsonProperty("destination_prefix")
    private String destinationPrefix;

    @JsonProperty("on_conflict")
    private TransferConflict onConflict;

    @JsonProperty("operation")
    private TransferOperation operation;

    @JsonProperty("selection")
    private ArchiveSelection selection;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TransferObjectsRequest() {}

    private TransferObjectsRequest(Builder builder) {
        this.destinationBucketName = builder.destinationBucketName;
        this.destinationPrefix = builder.destinationPrefix;
        this.onConflict = builder.onConflict;
        this.operation = builder.operation;
        this.selection = builder.selection;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TransferObjectsRequest}.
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
        builder.destinationPrefix = destinationPrefix;
        builder.onConflict = onConflict;
        builder.operation = operation;
        builder.selection = selection;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A bucket of the same environment and storage zone; may be the same bucket.
     *
     * @return the value, never null
     */
    public String destinationBucketName() {
        return Utils.required(destinationBucketName, "destination_bucket_name");
    }

    /**
     * The folder the objects are written under: empty (the bucket's root) or ending in <code>/
     * </code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> destinationPrefix() {
        return Optional.ofNullable(destinationPrefix);
    }

    /**
     * The {@code on_conflict} property.
     *
     * @return the value, empty when unset
     */
    public Optional<TransferConflict> onConflict() {
        return Optional.ofNullable(onConflict);
    }

    /**
     * The {@code operation} property.
     *
     * @return the value, never null
     */
    public TransferOperation operation() {
        return Utils.required(operation, "operation");
    }

    /**
     * The {@code selection} property.
     *
     * @return the value, never null
     */
    public ArchiveSelection selection() {
        return Utils.required(selection, "selection");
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
        TransferObjectsRequest that = (TransferObjectsRequest) o;
        return Objects.equals(destinationBucketName, that.destinationBucketName)
                && Objects.equals(destinationPrefix, that.destinationPrefix)
                && Objects.equals(onConflict, that.onConflict)
                && Objects.equals(operation, that.operation)
                && Objects.equals(selection, that.selection)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                destinationBucketName,
                destinationPrefix,
                onConflict,
                operation,
                selection,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TransferObjectsRequest{"
                + "destinationBucketName="
                + destinationBucketName
                + ", destinationPrefix="
                + destinationPrefix
                + ", onConflict="
                + onConflict
                + ", operation="
                + operation
                + ", selection="
                + selection
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TransferObjectsRequest}. */
    public static final class Builder {
        private String destinationBucketName;
        private String destinationPrefix;
        private TransferConflict onConflict;
        private TransferOperation operation;
        private ArchiveSelection selection;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A bucket of the same environment and storage zone; may be the same bucket.
         *
         * @param destinationBucketName the value
         * @return this builder
         */
        public Builder destinationBucketName(String destinationBucketName) {
            this.destinationBucketName = destinationBucketName;
            return this;
        }

        /**
         * The folder the objects are written under: empty (the bucket's root) or ending in <code>/
         * </code>.
         *
         * @param destinationPrefix the value
         * @return this builder
         */
        public Builder destinationPrefix(String destinationPrefix) {
            this.destinationPrefix = destinationPrefix;
            return this;
        }

        /**
         * The {@code on_conflict} property.
         *
         * @param onConflict the value
         * @return this builder
         */
        public Builder onConflict(TransferConflict onConflict) {
            this.onConflict = onConflict;
            return this;
        }

        /**
         * The {@code operation} property.
         *
         * @param operation the value
         * @return this builder
         */
        public Builder operation(TransferOperation operation) {
            this.operation = operation;
            return this;
        }

        /**
         * The {@code selection} property.
         *
         * @param selection the value
         * @return this builder
         */
        public Builder selection(ArchiveSelection selection) {
            this.selection = selection;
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
         * The {@code TransferObjectsRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TransferObjectsRequest build() {
            Utils.checkRequired(destinationBucketName, "destination_bucket_name");
            Utils.checkRequired(operation, "operation");
            Utils.checkRequired(selection, "selection");
            return new TransferObjectsRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code TransferObjectsRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TransferObjectsRequest fromJson(String json) {
        return Utils.parse(json, TransferObjectsRequest.class);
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
