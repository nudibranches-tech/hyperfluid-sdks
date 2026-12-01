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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An account's source restriction, before and after a change. <code>null</code> is no restriction,
 * <code>[]</code> no source allowed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpSourceCidrsChange {
    @JsonProperty("current")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> current = JsonField.missing();

    @JsonProperty("previous")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> previous = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpSourceCidrsChange() {}

    private SftpSourceCidrsChange(Builder builder) {
        this.current = builder.current.map(Utils::copyList);
        this.previous = builder.previous.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpSourceCidrsChange}.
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
        builder.current = current.map(Utils::mutableList);
        builder.previous = previous.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code current} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> current() {
        return current.asOptional();
    }

    /**
     * The {@code previous} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> previous() {
        return previous.asOptional();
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
        SftpSourceCidrsChange that = (SftpSourceCidrsChange) o;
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
        return "SftpSourceCidrsChange{"
                + "current="
                + current
                + ", previous="
                + previous
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SftpSourceCidrsChange}. */
    public static final class Builder {
        private JsonField<List<String>> current = JsonField.missing();
        private JsonField<List<String>> previous = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code current} property.
         *
         * @param current the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder current(List<String> current) {
            this.current = JsonField.ofNullable(Utils.mutableList(current));
            return this;
        }

        /**
         * Adds an item to {@code current}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCurrentItem(String item) {
            List<String> items = this.current.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.current = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code previous} property.
         *
         * @param previous the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previous(List<String> previous) {
            this.previous = JsonField.ofNullable(Utils.mutableList(previous));
            return this;
        }

        /**
         * Adds an item to {@code previous}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPreviousItem(String item) {
            List<String> items = this.previous.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.previous = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code SftpSourceCidrsChange}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpSourceCidrsChange build() {
            return new SftpSourceCidrsChange(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpSourceCidrsChange}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpSourceCidrsChange fromJson(String json) {
        return Utils.parse(json, SftpSourceCidrsChange.class);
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
