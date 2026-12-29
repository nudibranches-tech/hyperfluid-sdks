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
 * The part of an operation only a copy or a move has.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BucketTransfer {
    @JsonProperty("destination_prefix")
    private String destinationPrefix;

    @JsonProperty("objects_copied")
    private Long objectsCopied;

    @JsonProperty("objects_skipped")
    private Long objectsSkipped;

    @JsonProperty("objects_unconfirmed")
    private Long objectsUnconfirmed;

    @JsonProperty("on_conflict")
    private TransferConflict onConflict;

    @JsonProperty("sources_deleted")
    private Long sourcesDeleted;

    @JsonProperty("sources_kept")
    private Long sourcesKept;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketTransfer() {}

    private BucketTransfer(Builder builder) {
        this.destinationPrefix = builder.destinationPrefix;
        this.objectsCopied = builder.objectsCopied;
        this.objectsSkipped = builder.objectsSkipped;
        this.objectsUnconfirmed = builder.objectsUnconfirmed;
        this.onConflict = builder.onConflict;
        this.sourcesDeleted = builder.sourcesDeleted;
        this.sourcesKept = builder.sourcesKept;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketTransfer}.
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
        builder.destinationPrefix = destinationPrefix;
        builder.objectsCopied = objectsCopied;
        builder.objectsSkipped = objectsSkipped;
        builder.objectsUnconfirmed = objectsUnconfirmed;
        builder.onConflict = onConflict;
        builder.sourcesDeleted = sourcesDeleted;
        builder.sourcesKept = sourcesKept;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The folder of the destination bucket the objects are written under: <code>""</code> or a
     * value ending in <code>/</code>.
     *
     * @return the value, never null
     */
    public String destinationPrefix() {
        return Utils.required(destinationPrefix, "destination_prefix");
    }

    /**
     * The verified copies that exist at the destination, once the operation ended, failed or not.
     *
     * @return the value, never null
     */
    public Long objectsCopied() {
        return Utils.required(objectsCopied, "objects_copied");
    }

    /**
     * The objects left alone because one exists at the destination.
     *
     * @return the value, never null
     */
    public Long objectsSkipped() {
        return Utils.required(objectsSkipped, "objects_skipped");
    }

    /**
     * The objects a copy or a move wrote without the storage ever confirming it: their copies may
     * disappear, and count in no other field. The originals were kept, and are to be copied or
     * moved again.
     *
     * @return the value, never null
     */
    public Long objectsUnconfirmed() {
        return Utils.required(objectsUnconfirmed, "objects_unconfirmed");
    }

    /**
     * The {@code on_conflict} property.
     *
     * @return the value, never null
     */
    public TransferConflict onConflict() {
        return Utils.required(onConflict, "on_conflict");
    }

    /**
     * The originals a move deleted.
     *
     * @return the value, never null
     */
    public Long sourcesDeleted() {
        return Utils.required(sourcesDeleted, "sources_deleted");
    }

    /**
     * The originals a move could not delete, or kept because they or their copy changed since.
     * Their copies were verified, and count in <code>objects_copied</code>.
     *
     * @return the value, never null
     */
    public Long sourcesKept() {
        return Utils.required(sourcesKept, "sources_kept");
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
        BucketTransfer that = (BucketTransfer) o;
        return Objects.equals(destinationPrefix, that.destinationPrefix)
                && Objects.equals(objectsCopied, that.objectsCopied)
                && Objects.equals(objectsSkipped, that.objectsSkipped)
                && Objects.equals(objectsUnconfirmed, that.objectsUnconfirmed)
                && Objects.equals(onConflict, that.onConflict)
                && Objects.equals(sourcesDeleted, that.sourcesDeleted)
                && Objects.equals(sourcesKept, that.sourcesKept)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                destinationPrefix,
                objectsCopied,
                objectsSkipped,
                objectsUnconfirmed,
                onConflict,
                sourcesDeleted,
                sourcesKept,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketTransfer{"
                + "destinationPrefix="
                + destinationPrefix
                + ", objectsCopied="
                + objectsCopied
                + ", objectsSkipped="
                + objectsSkipped
                + ", objectsUnconfirmed="
                + objectsUnconfirmed
                + ", onConflict="
                + onConflict
                + ", sourcesDeleted="
                + sourcesDeleted
                + ", sourcesKept="
                + sourcesKept
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketTransfer}. */
    public static final class Builder {
        private String destinationPrefix;
        private Long objectsCopied;
        private Long objectsSkipped;
        private Long objectsUnconfirmed;
        private TransferConflict onConflict;
        private Long sourcesDeleted;
        private Long sourcesKept;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The folder of the destination bucket the objects are written under: <code>""</code> or a
         * value ending in <code>/</code>.
         *
         * @param destinationPrefix the value
         * @return this builder
         */
        public Builder destinationPrefix(String destinationPrefix) {
            this.destinationPrefix = destinationPrefix;
            return this;
        }

        /**
         * The verified copies that exist at the destination, once the operation ended, failed or
         * not.
         *
         * @param objectsCopied the value
         * @return this builder
         */
        public Builder objectsCopied(Long objectsCopied) {
            this.objectsCopied = objectsCopied;
            return this;
        }

        /**
         * The objects left alone because one exists at the destination.
         *
         * @param objectsSkipped the value
         * @return this builder
         */
        public Builder objectsSkipped(Long objectsSkipped) {
            this.objectsSkipped = objectsSkipped;
            return this;
        }

        /**
         * The objects a copy or a move wrote without the storage ever confirming it: their copies
         * may disappear, and count in no other field. The originals were kept, and are to be copied
         * or moved again.
         *
         * @param objectsUnconfirmed the value
         * @return this builder
         */
        public Builder objectsUnconfirmed(Long objectsUnconfirmed) {
            this.objectsUnconfirmed = objectsUnconfirmed;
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
         * The originals a move deleted.
         *
         * @param sourcesDeleted the value
         * @return this builder
         */
        public Builder sourcesDeleted(Long sourcesDeleted) {
            this.sourcesDeleted = sourcesDeleted;
            return this;
        }

        /**
         * The originals a move could not delete, or kept because they or their copy changed since.
         * Their copies were verified, and count in <code>objects_copied</code>.
         *
         * @param sourcesKept the value
         * @return this builder
         */
        public Builder sourcesKept(Long sourcesKept) {
            this.sourcesKept = sourcesKept;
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
         * The {@code BucketTransfer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketTransfer build() {
            Utils.checkRequired(destinationPrefix, "destination_prefix");
            Utils.checkRequired(objectsCopied, "objects_copied");
            Utils.checkRequired(objectsSkipped, "objects_skipped");
            Utils.checkRequired(objectsUnconfirmed, "objects_unconfirmed");
            Utils.checkRequired(onConflict, "on_conflict");
            Utils.checkRequired(sourcesDeleted, "sources_deleted");
            Utils.checkRequired(sourcesKept, "sources_kept");
            return new BucketTransfer(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketTransfer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketTransfer fromJson(String json) {
        return Utils.parse(json, BucketTransfer.class);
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
