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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The release an environment runs: what it is, who put it there and when.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PinnedRelease {
    @JsonProperty("at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> at = JsonField.missing();

    @JsonProperty("by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> by = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("number")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> number = JsonField.missing();

    @JsonProperty("patch")
    private Integer patch;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PinnedRelease() {}

    private PinnedRelease(Builder builder) {
        this.at = builder.at;
        this.by = builder.by;
        this.id = builder.id;
        this.number = builder.number;
        this.patch = builder.patch;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PinnedRelease}.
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
        builder.at = at;
        builder.by = by;
        builder.id = id;
        builder.number = number;
        builder.patch = patch;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Absent when the pin did not record the time.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> at() {
        return at.asOptional();
    }

    /**
     * Absent when the pin did not record the person.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> by() {
        return by.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code number} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> number() {
        return number.asOptional();
    }

    /**
     * The {@code patch} property.
     *
     * @return the value, never null
     */
    public Integer patch() {
        return Utils.required(patch, "patch");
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
        PinnedRelease that = (PinnedRelease) o;
        return Objects.equals(at, that.at)
                && Objects.equals(by, that.by)
                && Objects.equals(id, that.id)
                && Objects.equals(number, that.number)
                && Objects.equals(patch, that.patch)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(at, by, id, number, patch, additionalProperties);
    }

    @Override
    public String toString() {
        return "PinnedRelease{"
                + "at="
                + at
                + ", by="
                + by
                + ", id="
                + id
                + ", number="
                + number
                + ", patch="
                + patch
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PinnedRelease}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> at = JsonField.missing();
        private JsonField<UUID> by = JsonField.missing();
        private UUID id;
        private JsonField<Integer> number = JsonField.missing();
        private Integer patch;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Absent when the pin did not record the time.
         *
         * @param at the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = JsonField.ofNullable(at);
            return this;
        }

        /**
         * Absent when the pin did not record the person.
         *
         * @param by the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder by(UUID by) {
            this.by = JsonField.ofNullable(by);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code number} property.
         *
         * @param number the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder number(Integer number) {
            this.number = JsonField.ofNullable(number);
            return this;
        }

        /**
         * The {@code patch} property.
         *
         * @param patch the value
         * @return this builder
         */
        public Builder patch(Integer patch) {
            this.patch = patch;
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
         * The {@code PinnedRelease}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PinnedRelease build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(patch, "patch");
            return new PinnedRelease(this);
        }
    }

    /**
     * Parse {@code json} as {@code PinnedRelease}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PinnedRelease fromJson(String json) {
        return Utils.parse(json, PinnedRelease.class);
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
