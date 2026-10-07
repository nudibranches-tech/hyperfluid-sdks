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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AtlasManifest {
    @JsonProperty("articles")
    private List<AtlasArticleSummary> articles;

    @JsonProperty("personas")
    private List<AtlasPersona> personas;

    @JsonProperty("schema_version")
    private Integer schemaVersion;

    @JsonProperty("version")
    private String version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasManifest() {}

    private AtlasManifest(Builder builder) {
        this.articles = Utils.copyList(builder.articles);
        this.personas = Utils.copyList(builder.personas);
        this.schemaVersion = builder.schemaVersion;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasManifest}.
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
        builder.articles = Utils.mutableList(articles);
        builder.personas = Utils.mutableList(personas);
        builder.schemaVersion = schemaVersion;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code articles} property.
     *
     * @return the value, never null
     */
    public List<AtlasArticleSummary> articles() {
        return Utils.required(articles, "articles");
    }

    /**
     * The {@code personas} property.
     *
     * @return the value, never null
     */
    public List<AtlasPersona> personas() {
        return Utils.required(personas, "personas");
    }

    /**
     * The {@code schema_version} property.
     *
     * @return the value, never null
     */
    public Integer schemaVersion() {
        return Utils.required(schemaVersion, "schema_version");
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
        AtlasManifest that = (AtlasManifest) o;
        return Objects.equals(articles, that.articles)
                && Objects.equals(personas, that.personas)
                && Objects.equals(schemaVersion, that.schemaVersion)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(articles, personas, schemaVersion, version, additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasManifest{"
                + "articles="
                + articles
                + ", personas="
                + personas
                + ", schemaVersion="
                + schemaVersion
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasManifest}. */
    public static final class Builder {
        private List<AtlasArticleSummary> articles;
        private List<AtlasPersona> personas;
        private Integer schemaVersion;
        private String version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code articles} property.
         *
         * @param articles the value
         * @return this builder
         */
        public Builder articles(List<AtlasArticleSummary> articles) {
            this.articles = Utils.mutableList(articles);
            return this;
        }

        /**
         * Adds an item to {@code articles}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addArticlesItem(AtlasArticleSummary item) {
            if (this.articles == null) {
                this.articles = new ArrayList<>();
            }
            this.articles.add(item);
            return this;
        }

        /**
         * The {@code personas} property.
         *
         * @param personas the value
         * @return this builder
         */
        public Builder personas(List<AtlasPersona> personas) {
            this.personas = Utils.mutableList(personas);
            return this;
        }

        /**
         * Adds an item to {@code personas}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPersonasItem(AtlasPersona item) {
            if (this.personas == null) {
                this.personas = new ArrayList<>();
            }
            this.personas.add(item);
            return this;
        }

        /**
         * The {@code schema_version} property.
         *
         * @param schemaVersion the value
         * @return this builder
         */
        public Builder schemaVersion(Integer schemaVersion) {
            this.schemaVersion = schemaVersion;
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
         * The {@code AtlasManifest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasManifest build() {
            Utils.checkRequired(articles, "articles");
            Utils.checkRequired(personas, "personas");
            Utils.checkRequired(schemaVersion, "schema_version");
            Utils.checkRequired(version, "version");
            return new AtlasManifest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasManifest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasManifest fromJson(String json) {
        return Utils.parse(json, AtlasManifest.class);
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
