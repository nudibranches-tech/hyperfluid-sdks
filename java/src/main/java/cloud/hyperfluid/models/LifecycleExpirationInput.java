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
 * "Expire current versions" (after <code>days</code>, or on <code>date</code> at midnight UTC), or
 * "remove expired delete markers": one of them per rule.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LifecycleExpirationInput {
    @JsonProperty("date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> date = JsonField.missing();

    @JsonProperty("days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> days = JsonField.missing();

    @JsonProperty("expired_object_delete_marker")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> expiredObjectDeleteMarker = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LifecycleExpirationInput() {}

    private LifecycleExpirationInput(Builder builder) {
        this.date = builder.date;
        this.days = builder.days;
        this.expiredObjectDeleteMarker = builder.expiredObjectDeleteMarker;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LifecycleExpirationInput}.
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
        builder.date = date;
        builder.days = days;
        builder.expiredObjectDeleteMarker = expiredObjectDeleteMarker;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * RFC 3339, midnight UTC.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> date() {
        return date.asOptional();
    }

    /**
     * The {@code days} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> days() {
        return days.asOptional();
    }

    /**
     * The {@code expired_object_delete_marker} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> expiredObjectDeleteMarker() {
        return expiredObjectDeleteMarker.asOptional();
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
        LifecycleExpirationInput that = (LifecycleExpirationInput) o;
        return Objects.equals(date, that.date)
                && Objects.equals(days, that.days)
                && Objects.equals(expiredObjectDeleteMarker, that.expiredObjectDeleteMarker)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, days, expiredObjectDeleteMarker, additionalProperties);
    }

    @Override
    public String toString() {
        return "LifecycleExpirationInput{"
                + "date="
                + date
                + ", days="
                + days
                + ", expiredObjectDeleteMarker="
                + expiredObjectDeleteMarker
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LifecycleExpirationInput}. */
    public static final class Builder {
        private JsonField<String> date = JsonField.missing();
        private JsonField<Integer> days = JsonField.missing();
        private JsonField<Boolean> expiredObjectDeleteMarker = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * RFC 3339, midnight UTC.
         *
         * @param date the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder date(String date) {
            this.date = JsonField.ofNullable(date);
            return this;
        }

        /**
         * The {@code days} property.
         *
         * @param days the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder days(Integer days) {
            this.days = JsonField.ofNullable(days);
            return this;
        }

        /**
         * The {@code expired_object_delete_marker} property.
         *
         * @param expiredObjectDeleteMarker the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiredObjectDeleteMarker(Boolean expiredObjectDeleteMarker) {
            this.expiredObjectDeleteMarker = JsonField.ofNullable(expiredObjectDeleteMarker);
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
         * The {@code LifecycleExpirationInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LifecycleExpirationInput build() {
            return new LifecycleExpirationInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code LifecycleExpirationInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LifecycleExpirationInput fromJson(String json) {
        return Utils.parse(json, LifecycleExpirationInput.class);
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
