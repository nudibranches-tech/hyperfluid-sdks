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
public final class FlinkSavepointPolicyDto {
    @JsonProperty("interval_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> intervalMinutes = JsonField.missing();

    @JsonProperty("retention")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> retention = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkSavepointPolicyDto() {}

    private FlinkSavepointPolicyDto(Builder builder) {
        this.intervalMinutes = builder.intervalMinutes;
        this.retention = builder.retention;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkSavepointPolicyDto}.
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
        builder.intervalMinutes = intervalMinutes;
        builder.retention = retention;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code interval_minutes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> intervalMinutes() {
        return intervalMinutes.asOptional();
    }

    /**
     * The {@code retention} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> retention() {
        return retention.asOptional();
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
        FlinkSavepointPolicyDto that = (FlinkSavepointPolicyDto) o;
        return Objects.equals(intervalMinutes, that.intervalMinutes)
                && Objects.equals(retention, that.retention)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(intervalMinutes, retention, additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkSavepointPolicyDto{"
                + "intervalMinutes="
                + intervalMinutes
                + ", retention="
                + retention
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkSavepointPolicyDto}. */
    public static final class Builder {
        private JsonField<Integer> intervalMinutes = JsonField.missing();
        private JsonField<Integer> retention = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code interval_minutes} property.
         *
         * @param intervalMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder intervalMinutes(Integer intervalMinutes) {
            this.intervalMinutes = JsonField.ofNullable(intervalMinutes);
            return this;
        }

        /**
         * The {@code retention} property.
         *
         * @param retention the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder retention(Integer retention) {
            this.retention = JsonField.ofNullable(retention);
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
         * The {@code FlinkSavepointPolicyDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkSavepointPolicyDto build() {
            return new FlinkSavepointPolicyDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkSavepointPolicyDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkSavepointPolicyDto fromJson(String json) {
        return Utils.parse(json, FlinkSavepointPolicyDto.class);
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
