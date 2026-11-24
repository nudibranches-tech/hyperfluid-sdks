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
public final class BucketVersioningResponse {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("noncurrent_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> noncurrentBytes = JsonField.missing();

    @JsonProperty("pending")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BucketVersioningSetting> pending = JsonField.missing();

    @JsonProperty("status")
    private BucketVersioningStatus status;

    @JsonProperty("unavailable_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BucketOptionUnavailable> unavailableReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketVersioningResponse() {}

    private BucketVersioningResponse(Builder builder) {
        this.available = builder.available;
        this.noncurrentBytes = builder.noncurrentBytes;
        this.pending = builder.pending;
        this.status = builder.status;
        this.unavailableReason = builder.unavailableReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketVersioningResponse}.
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
        builder.available = available;
        builder.noncurrentBytes = noncurrentBytes;
        builder.pending = pending;
        builder.status = status;
        builder.unavailableReason = unavailableReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether versioning can be changed on this bucket.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * Bytes held by versions that are no longer the current one, as of the last usage sweep. Absent
     * while no recent reading exists.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> noncurrentBytes() {
        return noncurrentBytes.asOptional();
    }

    /**
     * The {@code pending} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BucketVersioningSetting> pending() {
        return pending.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public BucketVersioningStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code unavailable_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BucketOptionUnavailable> unavailableReason() {
        return unavailableReason.asOptional();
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
        BucketVersioningResponse that = (BucketVersioningResponse) o;
        return Objects.equals(available, that.available)
                && Objects.equals(noncurrentBytes, that.noncurrentBytes)
                && Objects.equals(pending, that.pending)
                && Objects.equals(status, that.status)
                && Objects.equals(unavailableReason, that.unavailableReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                noncurrentBytes,
                pending,
                status,
                unavailableReason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketVersioningResponse{"
                + "available="
                + available
                + ", noncurrentBytes="
                + noncurrentBytes
                + ", pending="
                + pending
                + ", status="
                + status
                + ", unavailableReason="
                + unavailableReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketVersioningResponse}. */
    public static final class Builder {
        private Boolean available;
        private JsonField<Long> noncurrentBytes = JsonField.missing();
        private JsonField<BucketVersioningSetting> pending = JsonField.missing();
        private BucketVersioningStatus status;
        private JsonField<BucketOptionUnavailable> unavailableReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether versioning can be changed on this bucket.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * Bytes held by versions that are no longer the current one, as of the last usage sweep.
         * Absent while no recent reading exists.
         *
         * @param noncurrentBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder noncurrentBytes(Long noncurrentBytes) {
            this.noncurrentBytes = JsonField.ofNullable(noncurrentBytes);
            return this;
        }

        /**
         * The {@code pending} property.
         *
         * @param pending the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pending(BucketVersioningSetting pending) {
            this.pending = JsonField.ofNullable(pending);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(BucketVersioningStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code unavailable_reason} property.
         *
         * @param unavailableReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unavailableReason(BucketOptionUnavailable unavailableReason) {
            this.unavailableReason = JsonField.ofNullable(unavailableReason);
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
         * The {@code BucketVersioningResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketVersioningResponse build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(status, "status");
            return new BucketVersioningResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketVersioningResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketVersioningResponse fromJson(String json) {
        return Utils.parse(json, BucketVersioningResponse.class);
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
