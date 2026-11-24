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

/**
 * "Move previous versions" to another storage class of the zone.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NoncurrentVersionTransitionInput {
    @JsonProperty("newer_noncurrent_versions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> newerNoncurrentVersions = JsonField.missing();

    @JsonProperty("noncurrent_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> noncurrentDays = JsonField.missing();

    @JsonProperty("storage_class")
    private String storageClass;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NoncurrentVersionTransitionInput() {}

    private NoncurrentVersionTransitionInput(Builder builder) {
        this.newerNoncurrentVersions = builder.newerNoncurrentVersions;
        this.noncurrentDays = builder.noncurrentDays;
        this.storageClass = builder.storageClass;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NoncurrentVersionTransitionInput}.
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
        builder.newerNoncurrentVersions = newerNoncurrentVersions;
        builder.noncurrentDays = noncurrentDays;
        builder.storageClass = storageClass;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code newer_noncurrent_versions} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> newerNoncurrentVersions() {
        return newerNoncurrentVersions.asOptional();
    }

    /**
     * The {@code noncurrent_days} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> noncurrentDays() {
        return noncurrentDays.asOptional();
    }

    /**
     * The {@code storage_class} property.
     *
     * @return the value, never null
     */
    public String storageClass() {
        return Utils.required(storageClass, "storage_class");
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
        NoncurrentVersionTransitionInput that = (NoncurrentVersionTransitionInput) o;
        return Objects.equals(newerNoncurrentVersions, that.newerNoncurrentVersions)
                && Objects.equals(noncurrentDays, that.noncurrentDays)
                && Objects.equals(storageClass, that.storageClass)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                newerNoncurrentVersions, noncurrentDays, storageClass, additionalProperties);
    }

    @Override
    public String toString() {
        return "NoncurrentVersionTransitionInput{"
                + "newerNoncurrentVersions="
                + newerNoncurrentVersions
                + ", noncurrentDays="
                + noncurrentDays
                + ", storageClass="
                + storageClass
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NoncurrentVersionTransitionInput}. */
    public static final class Builder {
        private JsonField<Integer> newerNoncurrentVersions = JsonField.missing();
        private JsonField<Integer> noncurrentDays = JsonField.missing();
        private String storageClass;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code newer_noncurrent_versions} property.
         *
         * @param newerNoncurrentVersions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder newerNoncurrentVersions(Integer newerNoncurrentVersions) {
            this.newerNoncurrentVersions = JsonField.ofNullable(newerNoncurrentVersions);
            return this;
        }

        /**
         * The {@code noncurrent_days} property.
         *
         * @param noncurrentDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder noncurrentDays(Integer noncurrentDays) {
            this.noncurrentDays = JsonField.ofNullable(noncurrentDays);
            return this;
        }

        /**
         * The {@code storage_class} property.
         *
         * @param storageClass the value
         * @return this builder
         */
        public Builder storageClass(String storageClass) {
            this.storageClass = storageClass;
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
         * The {@code NoncurrentVersionTransitionInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NoncurrentVersionTransitionInput build() {
            Utils.checkRequired(storageClass, "storage_class");
            return new NoncurrentVersionTransitionInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code NoncurrentVersionTransitionInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NoncurrentVersionTransitionInput fromJson(String json) {
        return Utils.parse(json, NoncurrentVersionTransitionInput.class);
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
