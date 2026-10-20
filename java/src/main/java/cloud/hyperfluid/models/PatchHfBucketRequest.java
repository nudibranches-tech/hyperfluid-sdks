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
public final class PatchHfBucketRequest {
    @JsonProperty("freeze_writes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> freezeWrites = JsonField.missing();

    @JsonProperty("quota_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> quotaGb = JsonField.missing();

    @JsonProperty("sensitivity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sensitivity = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchHfBucketRequest() {}

    private PatchHfBucketRequest(Builder builder) {
        this.freezeWrites = builder.freezeWrites;
        this.quotaGb = builder.quotaGb;
        this.sensitivity = builder.sensitivity;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchHfBucketRequest}.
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
        builder.freezeWrites = freezeWrites;
        builder.quotaGb = quotaGb;
        builder.sensitivity = sensitivity;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Toggle write freeze. Reads stay unaffected.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> freezeWrites() {
        return freezeWrites.asOptional();
    }

    /**
     * New per-bucket quota in GB. <code>Some(0)</code> clears the quota (admins only).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> quotaGb() {
        return quotaGb.asOptional();
    }

    /**
     * Raise or lower the data classification (ADR-0048 D3, decision 13). Raising to <code>High
     * </code> is refused when the bucket's zone resolves to a backend whose perimeter is <code>
     * Outside</code> the customer's certified perimeter.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sensitivity() {
        return sensitivity.asOptional();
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
        PatchHfBucketRequest that = (PatchHfBucketRequest) o;
        return Objects.equals(freezeWrites, that.freezeWrites)
                && Objects.equals(quotaGb, that.quotaGb)
                && Objects.equals(sensitivity, that.sensitivity)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(freezeWrites, quotaGb, sensitivity, additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchHfBucketRequest{"
                + "freezeWrites="
                + freezeWrites
                + ", quotaGb="
                + quotaGb
                + ", sensitivity="
                + sensitivity
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchHfBucketRequest}. */
    public static final class Builder {
        private JsonField<Boolean> freezeWrites = JsonField.missing();
        private JsonField<Integer> quotaGb = JsonField.missing();
        private JsonField<String> sensitivity = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Toggle write freeze. Reads stay unaffected.
         *
         * @param freezeWrites the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder freezeWrites(Boolean freezeWrites) {
            this.freezeWrites = JsonField.ofNullable(freezeWrites);
            return this;
        }

        /**
         * New per-bucket quota in GB. <code>Some(0)</code> clears the quota (admins only).
         *
         * @param quotaGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quotaGb(Integer quotaGb) {
            this.quotaGb = JsonField.ofNullable(quotaGb);
            return this;
        }

        /**
         * Raise or lower the data classification (ADR-0048 D3, decision 13). Raising to <code>High
         * </code> is refused when the bucket's zone resolves to a backend whose perimeter is <code>
         * Outside</code> the customer's certified perimeter.
         *
         * @param sensitivity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sensitivity(String sensitivity) {
            this.sensitivity = JsonField.ofNullable(sensitivity);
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
         * The {@code PatchHfBucketRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchHfBucketRequest build() {
            return new PatchHfBucketRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchHfBucketRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchHfBucketRequest fromJson(String json) {
        return Utils.parse(json, PatchHfBucketRequest.class);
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
