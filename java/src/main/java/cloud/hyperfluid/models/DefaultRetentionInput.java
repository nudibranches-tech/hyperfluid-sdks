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
 * A bucket's default retention: a mode and exactly one of <code>days</code> (1 to 3650) or <code>
 * years</code> (1 to 10).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DefaultRetentionInput {
    @JsonProperty("days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> days = JsonField.missing();

    @JsonProperty("mode")
    private ObjectLockModeInput mode;

    @JsonProperty("years")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> years = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DefaultRetentionInput() {}

    private DefaultRetentionInput(Builder builder) {
        this.days = builder.days;
        this.mode = builder.mode;
        this.years = builder.years;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DefaultRetentionInput}.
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
        builder.days = days;
        builder.mode = mode;
        builder.years = years;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public ObjectLockModeInput mode() {
        return Utils.required(mode, "mode");
    }

    /**
     * The {@code years} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> years() {
        return years.asOptional();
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
        DefaultRetentionInput that = (DefaultRetentionInput) o;
        return Objects.equals(days, that.days)
                && Objects.equals(mode, that.mode)
                && Objects.equals(years, that.years)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(days, mode, years, additionalProperties);
    }

    @Override
    public String toString() {
        return "DefaultRetentionInput{"
                + "days="
                + days
                + ", mode="
                + mode
                + ", years="
                + years
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DefaultRetentionInput}. */
    public static final class Builder {
        private JsonField<Integer> days = JsonField.missing();
        private ObjectLockModeInput mode;
        private JsonField<Integer> years = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(ObjectLockModeInput mode) {
            this.mode = mode;
            return this;
        }

        /**
         * The {@code years} property.
         *
         * @param years the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder years(Integer years) {
            this.years = JsonField.ofNullable(years);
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
         * The {@code DefaultRetentionInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DefaultRetentionInput build() {
            Utils.checkRequired(mode, "mode");
            return new DefaultRetentionInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code DefaultRetentionInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DefaultRetentionInput fromJson(String json) {
        return Utils.parse(json, DefaultRetentionInput.class);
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
