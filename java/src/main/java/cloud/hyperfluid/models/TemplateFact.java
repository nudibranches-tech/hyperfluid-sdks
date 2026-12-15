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
 * The template <code>yggdrasil.yaml</code> names, and the newer one offered.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TemplateFact {
    @JsonProperty("available")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> available = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("sign_in")
    private Boolean signIn;

    @JsonProperty("version")
    private String version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TemplateFact() {}

    private TemplateFact(Builder builder) {
        this.available = builder.available;
        this.id = builder.id;
        this.name = builder.name;
        this.signIn = builder.signIn;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TemplateFact}.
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
        builder.available = available;
        builder.id = id;
        builder.name = name;
        builder.signIn = signIn;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code available} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> available() {
        return available.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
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
     * The template signs people in: a state seen as a Role can be rendered.
     *
     * @return the value, never null
     */
    public Boolean signIn() {
        return Utils.required(signIn, "sign_in");
    }

    /**
     * The {@code version} property.
     *
     * @return the value, never null
     */
    public String version() {
        return Utils.required(version, "version");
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
        TemplateFact that = (TemplateFact) o;
        return Objects.equals(available, that.available)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(signIn, that.signIn)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(available, id, name, signIn, version, additionalProperties);
    }

    @Override
    public String toString() {
        return "TemplateFact{"
                + "available="
                + available
                + ", id="
                + id
                + ", name="
                + name
                + ", signIn="
                + signIn
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TemplateFact}. */
    public static final class Builder {
        private JsonField<String> available = JsonField.missing();
        private String id;
        private String name;
        private Boolean signIn;
        private String version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code available} property.
         *
         * @param available the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder available(String available) {
            this.available = JsonField.ofNullable(available);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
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
         * The template signs people in: a state seen as a Role can be rendered.
         *
         * @param signIn the value
         * @return this builder
         */
        public Builder signIn(Boolean signIn) {
            this.signIn = signIn;
            return this;
        }

        /**
         * The {@code version} property.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(String version) {
            this.version = version;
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
         * The {@code TemplateFact}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TemplateFact build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(signIn, "sign_in");
            Utils.checkRequired(version, "version");
            return new TemplateFact(this);
        }
    }

    /**
     * Parse {@code json} as {@code TemplateFact}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TemplateFact fromJson(String json) {
        return Utils.parse(json, TemplateFact.class);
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
