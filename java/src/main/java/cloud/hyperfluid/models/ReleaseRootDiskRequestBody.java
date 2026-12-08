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
public final class ReleaseRootDiskRequestBody {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("volume_name")
    private String volumeName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReleaseRootDiskRequestBody() {}

    private ReleaseRootDiskRequestBody(Builder builder) {
        this.description = builder.description;
        this.volumeName = builder.volumeName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReleaseRootDiskRequestBody}.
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
        builder.volumeName = volumeName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Optional description of the volume, at most 500 characters.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Name of the volume the root disk becomes: a lowercase DNS-1123 label of 1 to 57 characters,
     * unique in the environment, not starting with <code>vm-</code> or <code>hfvol-</code>.
     *
     * @return the value, never null
     */
    public String volumeName() {
        return Utils.required(volumeName, "volume_name");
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
        ReleaseRootDiskRequestBody that = (ReleaseRootDiskRequestBody) o;
        return Objects.equals(description, that.description)
                && Objects.equals(volumeName, that.volumeName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, volumeName, additionalProperties);
    }

    @Override
    public String toString() {
        return "ReleaseRootDiskRequestBody{"
                + "description="
                + description
                + ", volumeName="
                + volumeName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReleaseRootDiskRequestBody}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private String volumeName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Optional description of the volume, at most 500 characters.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Name of the volume the root disk becomes: a lowercase DNS-1123 label of 1 to 57
         * characters, unique in the environment, not starting with <code>vm-</code> or <code>hfvol-
         * </code>.
         *
         * @param volumeName the value
         * @return this builder
         */
        public Builder volumeName(String volumeName) {
            this.volumeName = volumeName;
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
         * The {@code ReleaseRootDiskRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReleaseRootDiskRequestBody build() {
            Utils.checkRequired(volumeName, "volume_name");
            return new ReleaseRootDiskRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReleaseRootDiskRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ReleaseRootDiskRequestBody fromJson(String json) {
        return Utils.parse(json, ReleaseRootDiskRequestBody.class);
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
