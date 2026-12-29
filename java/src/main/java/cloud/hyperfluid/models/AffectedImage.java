// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Unions;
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
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * An image a vulnerability was found in.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AffectedImage {
    @JsonProperty("targets")
    private Set<String> targets;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AffectedImage() {}

    private AffectedImage(Builder builder) {
        this.targets = Utils.copySet(builder.targets);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AffectedImage}.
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
        builder.targets = Utils.mutableSet(targets);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link ExportedImage}, which this schema extends.
     *
     * @return the properties of this part
     */
    public ExportedImage exportedImage() {
        return Unions.convert(additionalProperties, ExportedImage.class);
    }

    /**
     * Where in the image the package was found: a lockfile, a binary or the operating system layer.
     *
     * @return the value, never null
     */
    public Set<String> targets() {
        return Utils.required(targets, "targets");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(exportedImage().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        AffectedImage that = (AffectedImage) o;
        return Objects.equals(targets, that.targets)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(targets, additionalProperties);
    }

    @Override
    public String toString() {
        return "AffectedImage{"
                + "targets="
                + targets
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AffectedImage}. */
    public static final class Builder {
        private Set<String> targets;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link ExportedImage}, which this schema extends.
         *
         * @param exportedImage the properties
         * @return this builder
         */
        public Builder exportedImage(ExportedImage exportedImage) {
            additionalProperties.putAll(Utils.properties(exportedImage));
            return this;
        }

        /**
         * Where in the image the package was found: a lockfile, a binary or the operating system
         * layer.
         *
         * @param targets the value
         * @return this builder
         */
        public Builder targets(Set<String> targets) {
            this.targets = Utils.mutableSet(targets);
            return this;
        }

        /**
         * Adds an item to {@code targets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTargetsItem(String item) {
            if (this.targets == null) {
                this.targets = new LinkedHashSet<>();
            }
            this.targets.add(item);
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
         * The {@code AffectedImage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AffectedImage build() {
            Utils.checkRequired(targets, "targets");
            return new AffectedImage(this);
        }
    }

    /**
     * Parse {@code json} as {@code AffectedImage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AffectedImage fromJson(String json) {
        return Utils.parse(json, AffectedImage.class);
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
