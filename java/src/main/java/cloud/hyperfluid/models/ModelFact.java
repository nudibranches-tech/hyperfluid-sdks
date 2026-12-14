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
 * A model resource as a rule sees it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ModelFact {
    @JsonProperty("declared")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> declared = JsonField.missing();

    @JsonProperty("external")
    private Boolean external;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("purpose")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> purpose = JsonField.missing();

    @JsonProperty("resource")
    private String resource;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ModelFact() {}

    private ModelFact(Builder builder) {
        this.declared = builder.declared;
        this.external = builder.external;
        this.model = builder.model;
        this.purpose = builder.purpose;
        this.resource = builder.resource;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ModelFact}.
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
        builder.declared = declared;
        builder.external = external;
        builder.model = model;
        builder.purpose = purpose;
        builder.resource = resource;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The model its config names; absent when it lets the platform pick one for its purpose.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> declared() {
        return declared.asOptional();
    }

    /**
     * Served by an outside provider, as the organization's catalog declares its models (served or
     * not right now). A model the catalog does not declare, or a catalog that could not be read,
     * counts as outside: the rule asks rather than guesses.
     *
     * @return the value, never null
     */
    public Boolean external() {
        return Utils.required(external, "external");
    }

    /**
     * The model it resolves to with the organization's offer now, for display; absent when none
     * fits. Never part of what an approval binds to: a model going down does not move it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * What it is for (<code>chat</code>, <code>ocr</code>...); absent when its config does not
     * read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> purpose() {
        return purpose.asOptional();
    }

    /**
     * The resource id.
     *
     * @return the value, never null
     */
    public String resource() {
        return Utils.required(resource, "resource");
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
        ModelFact that = (ModelFact) o;
        return Objects.equals(declared, that.declared)
                && Objects.equals(external, that.external)
                && Objects.equals(model, that.model)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(resource, that.resource)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(declared, external, model, purpose, resource, additionalProperties);
    }

    @Override
    public String toString() {
        return "ModelFact{"
                + "declared="
                + declared
                + ", external="
                + external
                + ", model="
                + model
                + ", purpose="
                + purpose
                + ", resource="
                + resource
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ModelFact}. */
    public static final class Builder {
        private JsonField<String> declared = JsonField.missing();
        private Boolean external;
        private JsonField<String> model = JsonField.missing();
        private JsonField<String> purpose = JsonField.missing();
        private String resource;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The model its config names; absent when it lets the platform pick one for its purpose.
         *
         * @param declared the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder declared(String declared) {
            this.declared = JsonField.ofNullable(declared);
            return this;
        }

        /**
         * Served by an outside provider, as the organization's catalog declares its models (served
         * or not right now). A model the catalog does not declare, or a catalog that could not be
         * read, counts as outside: the rule asks rather than guesses.
         *
         * @param external the value
         * @return this builder
         */
        public Builder external(Boolean external) {
            this.external = external;
            return this;
        }

        /**
         * The model it resolves to with the organization's offer now, for display; absent when none
         * fits. Never part of what an approval binds to: a model going down does not move it.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * What it is for (<code>chat</code>, <code>ocr</code>...); absent when its config does not
         * read.
         *
         * @param purpose the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder purpose(String purpose) {
            this.purpose = JsonField.ofNullable(purpose);
            return this;
        }

        /**
         * The resource id.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(String resource) {
            this.resource = resource;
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
         * The {@code ModelFact}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ModelFact build() {
            Utils.checkRequired(external, "external");
            Utils.checkRequired(resource, "resource");
            return new ModelFact(this);
        }
    }

    /**
     * Parse {@code json} as {@code ModelFact}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ModelFact fromJson(String json) {
        return Utils.parse(json, ModelFact.class);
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
