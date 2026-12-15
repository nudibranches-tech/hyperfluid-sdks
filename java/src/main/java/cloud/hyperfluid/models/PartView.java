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
 * A part with the Spec it holds.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PartView {
    @JsonProperty("part")
    private PartDecl part;

    @JsonProperty("spec")
    private Spec spec;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PartView() {}

    private PartView(Builder builder) {
        this.part = builder.part;
        this.spec = builder.spec;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PartView}.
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
        builder.part = part;
        builder.spec = spec;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code part} property.
     *
     * @return the value, never null
     */
    public PartDecl part() {
        return Utils.required(part, "part");
    }

    /**
     * The {@code spec} property.
     *
     * @return the value, never null
     */
    public Spec spec() {
        return Utils.required(spec, "spec");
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
        PartView that = (PartView) o;
        return Objects.equals(part, that.part)
                && Objects.equals(spec, that.spec)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(part, spec, additionalProperties);
    }

    @Override
    public String toString() {
        return "PartView{"
                + "part="
                + part
                + ", spec="
                + spec
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PartView}. */
    public static final class Builder {
        private PartDecl part;
        private Spec spec;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code part} property.
         *
         * @param part the value
         * @return this builder
         */
        public Builder part(PartDecl part) {
            this.part = part;
            return this;
        }

        /**
         * The {@code spec} property.
         *
         * @param spec the value
         * @return this builder
         */
        public Builder spec(Spec spec) {
            this.spec = spec;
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
         * The {@code PartView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PartView build() {
            Utils.checkRequired(part, "part");
            Utils.checkRequired(spec, "spec");
            return new PartView(this);
        }
    }

    /**
     * Parse {@code json} as {@code PartView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PartView fromJson(String json) {
        return Utils.parse(json, PartView.class);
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
