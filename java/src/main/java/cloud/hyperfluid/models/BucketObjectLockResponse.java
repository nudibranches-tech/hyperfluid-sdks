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
public final class BucketObjectLockResponse {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("default_retention")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DefaultRetentionInput> defaultRetention = JsonField.missing();

    @JsonProperty("managed")
    private Boolean managed;

    @JsonProperty("pending")
    private Boolean pending;

    @JsonProperty("status")
    private BucketObjectLockStatus status;

    @JsonProperty("unavailable_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BucketOptionUnavailable> unavailableReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketObjectLockResponse() {}

    private BucketObjectLockResponse(Builder builder) {
        this.available = builder.available;
        this.defaultRetention = builder.defaultRetention;
        this.managed = builder.managed;
        this.pending = builder.pending;
        this.status = builder.status;
        this.unavailableReason = builder.unavailableReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketObjectLockResponse}.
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
        builder.defaultRetention = defaultRetention;
        builder.managed = managed;
        builder.pending = pending;
        builder.status = status;
        builder.unavailableReason = unavailableReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the default retention can be changed now.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * The {@code default_retention} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DefaultRetentionInput> defaultRetention() {
        return defaultRetention.asOptional();
    }

    /**
     * Whether Hyperfluid manages this bucket's lock (it was created locked through Hyperfluid); a
     * lock set outside Hyperfluid is shown, not changed.
     *
     * @return the value, never null
     */
    public Boolean managed() {
        return Utils.required(managed, "managed");
    }

    /**
     * The retention asked for differs from what the backend holds yet.
     *
     * @return the value, never null
     */
    public Boolean pending() {
        return Utils.required(pending, "pending");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public BucketObjectLockStatus status() {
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
        BucketObjectLockResponse that = (BucketObjectLockResponse) o;
        return Objects.equals(available, that.available)
                && Objects.equals(defaultRetention, that.defaultRetention)
                && Objects.equals(managed, that.managed)
                && Objects.equals(pending, that.pending)
                && Objects.equals(status, that.status)
                && Objects.equals(unavailableReason, that.unavailableReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                defaultRetention,
                managed,
                pending,
                status,
                unavailableReason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketObjectLockResponse{"
                + "available="
                + available
                + ", defaultRetention="
                + defaultRetention
                + ", managed="
                + managed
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

    /** Builds {@link BucketObjectLockResponse}. */
    public static final class Builder {
        private Boolean available;
        private JsonField<DefaultRetentionInput> defaultRetention = JsonField.missing();
        private Boolean managed;
        private Boolean pending;
        private BucketObjectLockStatus status;
        private JsonField<BucketOptionUnavailable> unavailableReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the default retention can be changed now.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * The {@code default_retention} property.
         *
         * @param defaultRetention the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultRetention(DefaultRetentionInput defaultRetention) {
            this.defaultRetention = JsonField.ofNullable(defaultRetention);
            return this;
        }

        /**
         * Whether Hyperfluid manages this bucket's lock (it was created locked through Hyperfluid);
         * a lock set outside Hyperfluid is shown, not changed.
         *
         * @param managed the value
         * @return this builder
         */
        public Builder managed(Boolean managed) {
            this.managed = managed;
            return this;
        }

        /**
         * The retention asked for differs from what the backend holds yet.
         *
         * @param pending the value
         * @return this builder
         */
        public Builder pending(Boolean pending) {
            this.pending = pending;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(BucketObjectLockStatus status) {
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
         * The {@code BucketObjectLockResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketObjectLockResponse build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(managed, "managed");
            Utils.checkRequired(pending, "pending");
            Utils.checkRequired(status, "status");
            return new BucketObjectLockResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketObjectLockResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketObjectLockResponse fromJson(String json) {
        return Utils.parse(json, BucketObjectLockResponse.class);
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
