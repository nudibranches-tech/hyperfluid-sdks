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
 * Static description of one opendata connector: slug, human title, a one-line summary, catalog
 * facets (category + region), and the JSON Schema of the connector's params used to drive the
 * dynamic UI form.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ConnectorDescriptorResponse {
    @JsonProperty("category")
    private String category;

    @JsonProperty("description")
    private String description;

    @JsonProperty("params_schema")
    private Map<String, Object> paramsSchema;

    @JsonProperty("region")
    private String region;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ConnectorDescriptorResponse() {}

    private ConnectorDescriptorResponse(Builder builder) {
        this.category = builder.category;
        this.description = builder.description;
        this.paramsSchema = Utils.copyMap(builder.paramsSchema);
        this.region = builder.region;
        this.slug = builder.slug;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ConnectorDescriptorResponse}.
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
        builder.category = category;
        builder.description = description;
        builder.paramsSchema = Utils.mutableMap(paramsSchema);
        builder.region = region;
        builder.slug = slug;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Broad subject area (snake_case), e.g. <code>health</code>, <code>finance</code>, <code>
     * transport</code>.
     *
     * @return the value, never null
     */
    public String category() {
        return Utils.required(category, "category");
    }

    /**
     * One-line, human description of what the source provides.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * JSON Schema object describing the connector's <code>params</code> shape.
     *
     * @return the value, never null
     */
    public Map<String, Object> paramsSchema() {
        return Utils.required(paramsSchema, "params_schema");
    }

    /**
     * Geographic coverage (snake_case), e.g. <code>global</code>, <code>france</code>, <code>
     * united_kingdom</code>.
     *
     * @return the value, never null
     */
    public String region() {
        return Utils.required(region, "region");
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        ConnectorDescriptorResponse that = (ConnectorDescriptorResponse) o;
        return Objects.equals(category, that.category)
                && Objects.equals(description, that.description)
                && Objects.equals(paramsSchema, that.paramsSchema)
                && Objects.equals(region, that.region)
                && Objects.equals(slug, that.slug)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                category, description, paramsSchema, region, slug, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "ConnectorDescriptorResponse{"
                + "category="
                + category
                + ", description="
                + description
                + ", paramsSchema="
                + paramsSchema
                + ", region="
                + region
                + ", slug="
                + slug
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ConnectorDescriptorResponse}. */
    public static final class Builder {
        private String category;
        private String description;
        private Map<String, Object> paramsSchema;
        private String region;
        private String slug;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Broad subject area (snake_case), e.g. <code>health</code>, <code>finance</code>, <code>
         * transport</code>.
         *
         * @param category the value
         * @return this builder
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * One-line, human description of what the source provides.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * JSON Schema object describing the connector's <code>params</code> shape.
         *
         * @param paramsSchema the value
         * @return this builder
         */
        public Builder paramsSchema(Map<String, Object> paramsSchema) {
            this.paramsSchema = Utils.mutableMap(paramsSchema);
            return this;
        }

        /**
         * Puts an entry in {@code params_schema}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putParamsSchemaItem(String key, Object item) {
            if (this.paramsSchema == null) {
                this.paramsSchema = new LinkedHashMap<>();
            }
            this.paramsSchema.put(key, item);
            return this;
        }

        /**
         * Geographic coverage (snake_case), e.g. <code>global</code>, <code>france</code>, <code>
         * united_kingdom</code>.
         *
         * @param region the value
         * @return this builder
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code ConnectorDescriptorResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ConnectorDescriptorResponse build() {
            Utils.checkRequired(category, "category");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(paramsSchema, "params_schema");
            Utils.checkRequired(region, "region");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(title, "title");
            return new ConnectorDescriptorResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ConnectorDescriptorResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ConnectorDescriptorResponse fromJson(String json) {
        return Utils.parse(json, ConnectorDescriptorResponse.class);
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
