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
 * "Clean up unfinished uploads".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AbortIncompleteMultipartUploadInput {
    @JsonProperty("days_after_initiation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> daysAfterInitiation = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AbortIncompleteMultipartUploadInput() {}

    private AbortIncompleteMultipartUploadInput(Builder builder) {
        this.daysAfterInitiation = builder.daysAfterInitiation;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AbortIncompleteMultipartUploadInput}.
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
        builder.daysAfterInitiation = daysAfterInitiation;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code days_after_initiation} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> daysAfterInitiation() {
        return daysAfterInitiation.asOptional();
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
        AbortIncompleteMultipartUploadInput that = (AbortIncompleteMultipartUploadInput) o;
        return Objects.equals(daysAfterInitiation, that.daysAfterInitiation)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(daysAfterInitiation, additionalProperties);
    }

    @Override
    public String toString() {
        return "AbortIncompleteMultipartUploadInput{"
                + "daysAfterInitiation="
                + daysAfterInitiation
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AbortIncompleteMultipartUploadInput}. */
    public static final class Builder {
        private JsonField<Integer> daysAfterInitiation = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code days_after_initiation} property.
         *
         * @param daysAfterInitiation the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder daysAfterInitiation(Integer daysAfterInitiation) {
            this.daysAfterInitiation = JsonField.ofNullable(daysAfterInitiation);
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
         * The {@code AbortIncompleteMultipartUploadInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AbortIncompleteMultipartUploadInput build() {
            return new AbortIncompleteMultipartUploadInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code AbortIncompleteMultipartUploadInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AbortIncompleteMultipartUploadInput fromJson(String json) {
        return Utils.parse(json, AbortIncompleteMultipartUploadInput.class);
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
