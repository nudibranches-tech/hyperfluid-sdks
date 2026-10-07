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
 * One catalog repository entry, already filtered to a project the caller can pull from.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CatalogRepositoryResponse {
    @JsonProperty("harbor")
    private String harbor;

    @JsonProperty("image")
    private String image;

    @JsonProperty("project")
    private String project;

    @JsonProperty("repository")
    private String repository;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CatalogRepositoryResponse() {}

    private CatalogRepositoryResponse(Builder builder) {
        this.harbor = builder.harbor;
        this.image = builder.image;
        this.project = builder.project;
        this.repository = builder.repository;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CatalogRepositoryResponse}.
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
        builder.harbor = harbor;
        builder.image = image;
        builder.project = project;
        builder.repository = repository;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The <code>&lt;harbor-slug&gt;</code> segment (the harbor this repo lives under).
     *
     * @return the value, never null
     */
    public String harbor() {
        return Utils.required(harbor, "harbor");
    }

    /**
     * The <code>&lt;image&gt;</code> segment (the repo name within the project).
     *
     * @return the value, never null
     */
    public String image() {
        return Utils.required(image, "image");
    }

    /**
     * The <code>&lt;project-name&gt;</code> segment (the logical project this repo lives under).
     *
     * @return the value, never null
     */
    public String project() {
        return Utils.required(project, "project");
    }

    /**
     * Full repository path <code>&lt;harbor-slug&gt;/&lt;project-name&gt;/&lt;image&gt;</code> (the
     * org is in the registry Host, not the path — ADR-0014 §Scoping amendment).
     *
     * @return the value, never null
     */
    public String repository() {
        return Utils.required(repository, "repository");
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
        CatalogRepositoryResponse that = (CatalogRepositoryResponse) o;
        return Objects.equals(harbor, that.harbor)
                && Objects.equals(image, that.image)
                && Objects.equals(project, that.project)
                && Objects.equals(repository, that.repository)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(harbor, image, project, repository, additionalProperties);
    }

    @Override
    public String toString() {
        return "CatalogRepositoryResponse{"
                + "harbor="
                + harbor
                + ", image="
                + image
                + ", project="
                + project
                + ", repository="
                + repository
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CatalogRepositoryResponse}. */
    public static final class Builder {
        private String harbor;
        private String image;
        private String project;
        private String repository;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The <code>&lt;harbor-slug&gt;</code> segment (the harbor this repo lives under).
         *
         * @param harbor the value
         * @return this builder
         */
        public Builder harbor(String harbor) {
            this.harbor = harbor;
            return this;
        }

        /**
         * The <code>&lt;image&gt;</code> segment (the repo name within the project).
         *
         * @param image the value
         * @return this builder
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * The <code>&lt;project-name&gt;</code> segment (the logical project this repo lives
         * under).
         *
         * @param project the value
         * @return this builder
         */
        public Builder project(String project) {
            this.project = project;
            return this;
        }

        /**
         * Full repository path <code>&lt;harbor-slug&gt;/&lt;project-name&gt;/&lt;image&gt;</code>
         * (the org is in the registry Host, not the path — ADR-0014 §Scoping amendment).
         *
         * @param repository the value
         * @return this builder
         */
        public Builder repository(String repository) {
            this.repository = repository;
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
         * The {@code CatalogRepositoryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CatalogRepositoryResponse build() {
            Utils.checkRequired(harbor, "harbor");
            Utils.checkRequired(image, "image");
            Utils.checkRequired(project, "project");
            Utils.checkRequired(repository, "repository");
            return new CatalogRepositoryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CatalogRepositoryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CatalogRepositoryResponse fromJson(String json) {
        return Utils.parse(json, CatalogRepositoryResponse.class);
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
