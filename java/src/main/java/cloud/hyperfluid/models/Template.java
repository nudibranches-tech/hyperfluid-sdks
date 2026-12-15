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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The starting architecture of a new product (glossary: Template).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Template {
    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("parts")
    private List<TemplatePart> parts;

    @JsonProperty("resources")
    private List<TemplateResource> resources;

    @JsonProperty("sign_in")
    private Boolean signIn;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Template() {}

    private Template(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.parts = Utils.copyList(builder.parts);
        this.resources = Utils.copyList(builder.resources);
        this.signIn = builder.signIn;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Template}.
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
        builder.id = id;
        builder.name = name;
        builder.parts = Utils.mutableList(parts);
        builder.resources = Utils.mutableList(resources);
        builder.signIn = signIn;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>internal-web-app-python-v3</code>.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * "Internal web app (Python) 3".
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code parts} property.
     *
     * @return the value, never null
     */
    public List<TemplatePart> parts() {
        return Utils.required(parts, "parts");
    }

    /**
     * The platform resources the template starts a product with, one per environment (template 3: a
     * PostgreSQL database and a bucket); empty for a template keeping SQLite on a volume.
     *
     * @return the value, empty when unset
     */
    public Optional<List<TemplateResource>> resources() {
        return Optional.ofNullable(resources);
    }

    /**
     * The template signs people in: Access items can be enforced.
     *
     * @return the value, never null
     */
    public Boolean signIn() {
        return Utils.required(signIn, "sign_in");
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
        Template that = (Template) o;
        return Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(parts, that.parts)
                && Objects.equals(resources, that.resources)
                && Objects.equals(signIn, that.signIn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, parts, resources, signIn, additionalProperties);
    }

    @Override
    public String toString() {
        return "Template{"
                + "id="
                + id
                + ", name="
                + name
                + ", parts="
                + parts
                + ", resources="
                + resources
                + ", signIn="
                + signIn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Template}. */
    public static final class Builder {
        private String id;
        private String name;
        private List<TemplatePart> parts;
        private List<TemplateResource> resources;
        private Boolean signIn;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>internal-web-app-python-v3</code>.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * "Internal web app (Python) 3".
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code parts} property.
         *
         * @param parts the value
         * @return this builder
         */
        public Builder parts(List<TemplatePart> parts) {
            this.parts = Utils.mutableList(parts);
            return this;
        }

        /**
         * Adds an item to {@code parts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartsItem(TemplatePart item) {
            if (this.parts == null) {
                this.parts = new ArrayList<>();
            }
            this.parts.add(item);
            return this;
        }

        /**
         * The platform resources the template starts a product with, one per environment (template
         * 3: a PostgreSQL database and a bucket); empty for a template keeping SQLite on a volume.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(List<TemplateResource> resources) {
            this.resources = Utils.mutableList(resources);
            return this;
        }

        /**
         * Adds an item to {@code resources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResourcesItem(TemplateResource item) {
            if (this.resources == null) {
                this.resources = new ArrayList<>();
            }
            this.resources.add(item);
            return this;
        }

        /**
         * The template signs people in: Access items can be enforced.
         *
         * @param signIn the value
         * @return this builder
         */
        public Builder signIn(Boolean signIn) {
            this.signIn = signIn;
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
         * The {@code Template}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Template build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(parts, "parts");
            Utils.checkRequired(signIn, "sign_in");
            return new Template(this);
        }
    }

    /**
     * Parse {@code json} as {@code Template}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Template fromJson(String json) {
        return Utils.parse(json, Template.class);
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
