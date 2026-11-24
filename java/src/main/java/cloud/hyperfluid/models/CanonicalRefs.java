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
public final class CanonicalRefs {
    @JsonProperty("attack_class")
    private String attackClass;

    @JsonProperty("boundary")
    private String boundary;

    @JsonProperty("lifecycle")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lifecycle = JsonField.missing();

    @JsonProperty("subsystem")
    private String subsystem;

    @JsonProperty("surface")
    private String surface;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CanonicalRefs() {}

    private CanonicalRefs(Builder builder) {
        this.attackClass = builder.attackClass;
        this.boundary = builder.boundary;
        this.lifecycle = builder.lifecycle;
        this.subsystem = builder.subsystem;
        this.surface = builder.surface;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CanonicalRefs}.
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
        builder.attackClass = attackClass;
        builder.boundary = boundary;
        builder.lifecycle = lifecycle;
        builder.subsystem = subsystem;
        builder.surface = surface;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code attack_class} property.
     *
     * @return the value, never null
     */
    public String attackClass() {
        return Utils.required(attackClass, "attack_class");
    }

    /**
     * The {@code boundary} property.
     *
     * @return the value, never null
     */
    public String boundary() {
        return Utils.required(boundary, "boundary");
    }

    /**
     * The {@code lifecycle} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lifecycle() {
        return lifecycle.asOptional();
    }

    /**
     * The {@code subsystem} property.
     *
     * @return the value, never null
     */
    public String subsystem() {
        return Utils.required(subsystem, "subsystem");
    }

    /**
     * The {@code surface} property.
     *
     * @return the value, never null
     */
    public String surface() {
        return Utils.required(surface, "surface");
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
        CanonicalRefs that = (CanonicalRefs) o;
        return Objects.equals(attackClass, that.attackClass)
                && Objects.equals(boundary, that.boundary)
                && Objects.equals(lifecycle, that.lifecycle)
                && Objects.equals(subsystem, that.subsystem)
                && Objects.equals(surface, that.surface)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attackClass, boundary, lifecycle, subsystem, surface, additionalProperties);
    }

    @Override
    public String toString() {
        return "CanonicalRefs{"
                + "attackClass="
                + attackClass
                + ", boundary="
                + boundary
                + ", lifecycle="
                + lifecycle
                + ", subsystem="
                + subsystem
                + ", surface="
                + surface
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CanonicalRefs}. */
    public static final class Builder {
        private String attackClass;
        private String boundary;
        private JsonField<String> lifecycle = JsonField.missing();
        private String subsystem;
        private String surface;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code attack_class} property.
         *
         * @param attackClass the value
         * @return this builder
         */
        public Builder attackClass(String attackClass) {
            this.attackClass = attackClass;
            return this;
        }

        /**
         * The {@code boundary} property.
         *
         * @param boundary the value
         * @return this builder
         */
        public Builder boundary(String boundary) {
            this.boundary = boundary;
            return this;
        }

        /**
         * The {@code lifecycle} property.
         *
         * @param lifecycle the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lifecycle(String lifecycle) {
            this.lifecycle = JsonField.ofNullable(lifecycle);
            return this;
        }

        /**
         * The {@code subsystem} property.
         *
         * @param subsystem the value
         * @return this builder
         */
        public Builder subsystem(String subsystem) {
            this.subsystem = subsystem;
            return this;
        }

        /**
         * The {@code surface} property.
         *
         * @param surface the value
         * @return this builder
         */
        public Builder surface(String surface) {
            this.surface = surface;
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
         * The {@code CanonicalRefs}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CanonicalRefs build() {
            Utils.checkRequired(attackClass, "attack_class");
            Utils.checkRequired(boundary, "boundary");
            Utils.checkRequired(subsystem, "subsystem");
            Utils.checkRequired(surface, "surface");
            return new CanonicalRefs(this);
        }
    }

    /**
     * Parse {@code json} as {@code CanonicalRefs}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CanonicalRefs fromJson(String json) {
        return Utils.parse(json, CanonicalRefs.class);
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
