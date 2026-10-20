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
 * One image a tenant may boot.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualMachineImageCatalogImage {
    @JsonProperty("description")
    private String description;

    @JsonProperty("key")
    private String key;

    @JsonProperty("kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VmImageKind> kind = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachineImageCatalogImage() {}

    private VirtualMachineImageCatalogImage(Builder builder) {
        this.description = builder.description;
        this.key = builder.key;
        this.kind = builder.kind;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachineImageCatalogImage}.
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
        builder.key = key;
        builder.kind = kind;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What the platform team wrote about the image.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * Object key. Sent back as <code>image_key</code> when creating the VM.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VmImageKind> kind() {
        return kind.asOptional();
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
        VirtualMachineImageCatalogImage that = (VirtualMachineImageCatalogImage) o;
        return Objects.equals(description, that.description)
                && Objects.equals(key, that.key)
                && Objects.equals(kind, that.kind)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, key, kind, additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachineImageCatalogImage{"
                + "description="
                + description
                + ", key="
                + key
                + ", kind="
                + kind
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachineImageCatalogImage}. */
    public static final class Builder {
        private String description;
        private String key;
        private JsonField<VmImageKind> kind = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What the platform team wrote about the image.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Object key. Sent back as <code>image_key</code> when creating the VM.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kind(VmImageKind kind) {
            this.kind = JsonField.ofNullable(kind);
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
         * The {@code VirtualMachineImageCatalogImage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachineImageCatalogImage build() {
            Utils.checkRequired(description, "description");
            Utils.checkRequired(key, "key");
            return new VirtualMachineImageCatalogImage(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachineImageCatalogImage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachineImageCatalogImage fromJson(String json) {
        return Utils.parse(json, VirtualMachineImageCatalogImage.class);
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
