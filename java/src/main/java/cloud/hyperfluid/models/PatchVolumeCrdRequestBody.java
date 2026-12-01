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
public final class PatchVolumeCrdRequestBody {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("size_gib")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> sizeGib = JsonField.missing();

    @JsonProperty("volume_backup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchVolumeCrdRequestBody() {}

    private PatchVolumeCrdRequestBody(Builder builder) {
        this.description = builder.description;
        this.sizeGib = builder.sizeGib;
        this.volumeBackup = builder.volumeBackup;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchVolumeCrdRequestBody}.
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
        builder.description = description;
        builder.sizeGib = sizeGib;
        builder.volumeBackup = volumeBackup;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The new description, at most 500 characters. An empty string clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The new size in GiB. A volume can only grow, and only when its storage class supports
     * expansion.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> sizeGib() {
        return sizeGib.asOptional();
    }

    /**
     * The {@code volume_backup} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackupInput> volumeBackup() {
        return volumeBackup.asOptional();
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
        PatchVolumeCrdRequestBody that = (PatchVolumeCrdRequestBody) o;
        return Objects.equals(description, that.description)
                && Objects.equals(sizeGib, that.sizeGib)
                && Objects.equals(volumeBackup, that.volumeBackup)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, sizeGib, volumeBackup, additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchVolumeCrdRequestBody{"
                + "description="
                + description
                + ", sizeGib="
                + sizeGib
                + ", volumeBackup="
                + volumeBackup
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchVolumeCrdRequestBody}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<Integer> sizeGib = JsonField.missing();
        private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The new description, at most 500 characters. An empty string clears it.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The new size in GiB. A volume can only grow, and only when its storage class supports
         * expansion.
         *
         * @param sizeGib the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sizeGib(Integer sizeGib) {
            this.sizeGib = JsonField.ofNullable(sizeGib);
            return this;
        }

        /**
         * The {@code volume_backup} property.
         *
         * @param volumeBackup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackup(VolumeBackupInput volumeBackup) {
            this.volumeBackup = JsonField.ofNullable(volumeBackup);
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
         * The {@code PatchVolumeCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchVolumeCrdRequestBody build() {
            return new PatchVolumeCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchVolumeCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchVolumeCrdRequestBody fromJson(String json) {
        return Utils.parse(json, PatchVolumeCrdRequestBody.class);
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
