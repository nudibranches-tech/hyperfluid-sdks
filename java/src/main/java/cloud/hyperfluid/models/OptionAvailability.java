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
 * Whether an option can be set on a bucket of a zone, and why not.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OptionAvailability {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("unavailable_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BucketOptionUnavailable> unavailableReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OptionAvailability() {}

    private OptionAvailability(Builder builder) {
        this.available = builder.available;
        this.unavailableReason = builder.unavailableReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OptionAvailability}.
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
        builder.unavailableReason = unavailableReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code available} property.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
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
        OptionAvailability that = (OptionAvailability) o;
        return Objects.equals(available, that.available)
                && Objects.equals(unavailableReason, that.unavailableReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(available, unavailableReason, additionalProperties);
    }

    @Override
    public String toString() {
        return "OptionAvailability{"
                + "available="
                + available
                + ", unavailableReason="
                + unavailableReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OptionAvailability}. */
    public static final class Builder {
        private Boolean available;
        private JsonField<BucketOptionUnavailable> unavailableReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code available} property.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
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
         * The {@code OptionAvailability}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OptionAvailability build() {
            Utils.checkRequired(available, "available");
            return new OptionAvailability(this);
        }
    }

    /**
     * Parse {@code json} as {@code OptionAvailability}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OptionAvailability fromJson(String json) {
        return Utils.parse(json, OptionAvailability.class);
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
