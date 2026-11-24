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
public final class VolumeFillDto {
    @JsonProperty("capacity_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> capacityBytes = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("used_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> usedBytes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeFillDto() {}

    private VolumeFillDto(Builder builder) {
        this.capacityBytes = builder.capacityBytes;
        this.name = builder.name;
        this.usedBytes = builder.usedBytes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeFillDto}.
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
        builder.capacityBytes = capacityBytes;
        builder.name = name;
        builder.usedBytes = usedBytes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The filesystem's capacity in bytes, a little over the volume's size (the platform adds the
     * file-system overhead).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> capacityBytes() {
        return capacityBytes.asOptional();
    }

    /**
     * The volume's name, as the Volumes list shows it.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Bytes used on the volume's filesystem: the guest disk image's blocks, so roughly what the
     * guest has written (space it frees inside is only returned if it discards).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> usedBytes() {
        return usedBytes.asOptional();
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
        VolumeFillDto that = (VolumeFillDto) o;
        return Objects.equals(capacityBytes, that.capacityBytes)
                && Objects.equals(name, that.name)
                && Objects.equals(usedBytes, that.usedBytes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(capacityBytes, name, usedBytes, additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeFillDto{"
                + "capacityBytes="
                + capacityBytes
                + ", name="
                + name
                + ", usedBytes="
                + usedBytes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeFillDto}. */
    public static final class Builder {
        private JsonField<Long> capacityBytes = JsonField.missing();
        private String name;
        private JsonField<Long> usedBytes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The filesystem's capacity in bytes, a little over the volume's size (the platform adds
         * the file-system overhead).
         *
         * @param capacityBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder capacityBytes(Long capacityBytes) {
            this.capacityBytes = JsonField.ofNullable(capacityBytes);
            return this;
        }

        /**
         * The volume's name, as the Volumes list shows it.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Bytes used on the volume's filesystem: the guest disk image's blocks, so roughly what the
         * guest has written (space it frees inside is only returned if it discards).
         *
         * @param usedBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder usedBytes(Long usedBytes) {
            this.usedBytes = JsonField.ofNullable(usedBytes);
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
         * The {@code VolumeFillDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeFillDto build() {
            Utils.checkRequired(name, "name");
            return new VolumeFillDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeFillDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeFillDto fromJson(String json) {
        return Utils.parse(json, VolumeFillDto.class);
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
