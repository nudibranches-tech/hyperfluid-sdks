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
import java.util.UUID;

/**
 * A release named by its number, as a Change's "Live in Release N" links it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ReleaseRef {
    @JsonProperty("id")
    private UUID id;

    @JsonProperty("number")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> number = JsonField.missing();

    @JsonProperty("patch")
    private Integer patch;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReleaseRef() {}

    private ReleaseRef(Builder builder) {
        this.id = builder.id;
        this.number = builder.number;
        this.patch = builder.patch;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReleaseRef}.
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
        builder.id = id;
        builder.number = number;
        builder.patch = patch;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
        ReleaseRef that = (ReleaseRef) o;
        return Objects.equals(id, that.id)
                && Objects.equals(number, that.number)
                && Objects.equals(patch, that.patch)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, number, patch, additionalProperties);
    }

    @Override
    public String toString() {
        return "ReleaseRef{"
                + "id="
                + id
                + ", number="
                + number
                + ", patch="
                + patch
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReleaseRef}. */
    public static final class Builder {
        private UUID id;
        private JsonField<Integer> number = JsonField.missing();
        private Integer patch;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code ReleaseRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReleaseRef build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(patch, "patch");
            return new ReleaseRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReleaseRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ReleaseRef fromJson(String json) {
        return Utils.parse(json, ReleaseRef.class);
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
