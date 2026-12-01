// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * An account's access, before and after a change.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpAccessChange {
    @JsonProperty("current")
    private SftpAccessSetting current;

    @JsonProperty("previous")
    private SftpAccessSetting previous;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpAccessChange() {}

    private SftpAccessChange(Builder builder) {
        this.current = builder.current;
        this.previous = builder.previous;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpAccessChange}.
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
        builder.current = current;
        builder.previous = previous;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code current} property.
     *
     * @return the value, never null
     */
    public SftpAccessSetting current() {
        return Utils.required(current, "current");
    }

    /**
     * The {@code previous} property.
     *
     * @return the value, never null
     */
    public SftpAccessSetting previous() {
        return Utils.required(previous, "previous");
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
        SftpAccessChange that = (SftpAccessChange) o;
        return Objects.equals(current, that.current)
                && Objects.equals(previous, that.previous)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(current, previous, additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpAccessChange{"
                + "current="
                + current
                + ", previous="
                + previous
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SftpAccessChange}. */
    public static final class Builder {
        private SftpAccessSetting current;
        private SftpAccessSetting previous;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code current} property.
         *
         * @param current the value
         * @return this builder
         */
        public Builder current(SftpAccessSetting current) {
            this.current = current;
            return this;
        }

        /**
         * The {@code previous} property.
         *
         * @param previous the value
         * @return this builder
         */
        public Builder previous(SftpAccessSetting previous) {
            this.previous = previous;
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
         * The {@code SftpAccessChange}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpAccessChange build() {
            Utils.checkRequired(current, "current");
            Utils.checkRequired(previous, "previous");
            return new SftpAccessChange(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpAccessChange}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpAccessChange fromJson(String json) {
        return Utils.parse(json, SftpAccessChange.class);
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
