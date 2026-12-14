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
 * A component observed in the renders (<code>data-ygg-component</code>): a fact, never written by a
 * person.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignComponent {
    @JsonProperty("marker")
    private String marker;

    @JsonProperty("name")
    private String name;

    @JsonProperty("origin")
    private ComponentOrigin origin;

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> version = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignComponent() {}

    private DesignComponent(Builder builder) {
        this.marker = builder.marker;
        this.name = builder.name;
        this.origin = builder.origin;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignComponent}.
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
        builder.marker = marker;
        builder.name = name;
        builder.origin = origin;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * As the marker says it (<code>data-table&#64;1.0</code>, <code>product/activity-gauge</code>).
     *
     * @return the value, never null
     */
    public String marker() {
        return Utils.required(marker, "marker");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code origin} property.
     *
     * @return the value, never null
     */
    public ComponentOrigin origin() {
        return Utils.required(origin, "origin");
    }

    /**
     * The {@code version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> version() {
        return version.asOptional();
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
        DesignComponent that = (DesignComponent) o;
        return Objects.equals(marker, that.marker)
                && Objects.equals(name, that.name)
                && Objects.equals(origin, that.origin)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(marker, name, origin, version, additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignComponent{"
                + "marker="
                + marker
                + ", name="
                + name
                + ", origin="
                + origin
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignComponent}. */
    public static final class Builder {
        private String marker;
        private String name;
        private ComponentOrigin origin;
        private JsonField<String> version = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * As the marker says it (<code>data-table&#64;1.0</code>, <code>product/activity-gauge
         * </code>).
         *
         * @param marker the value
         * @return this builder
         */
        public Builder marker(String marker) {
            this.marker = marker;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code origin} property.
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(ComponentOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * The {@code version} property.
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(String version) {
            this.version = JsonField.ofNullable(version);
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
         * The {@code DesignComponent}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignComponent build() {
            Utils.checkRequired(marker, "marker");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(origin, "origin");
            return new DesignComponent(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignComponent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignComponent fromJson(String json) {
        return Utils.parse(json, DesignComponent.class);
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
