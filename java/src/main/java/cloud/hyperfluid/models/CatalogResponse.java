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

/**
 * The filtered catalog: repositories the caller may pull from.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CatalogResponse {
    @JsonProperty("repositories")
    private List<CatalogRepositoryResponse> repositories;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CatalogResponse() {}

    private CatalogResponse(Builder builder) {
        this.repositories = Utils.copyList(builder.repositories);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CatalogResponse}.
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
        builder.repositories = Utils.mutableList(repositories);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code repositories} property.
     *
     * @return the value, never null
     */
    public List<CatalogRepositoryResponse> repositories() {
        return Utils.required(repositories, "repositories");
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
        CatalogResponse that = (CatalogResponse) o;
        return Objects.equals(repositories, that.repositories)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(repositories, additionalProperties);
    }

    @Override
    public String toString() {
        return "CatalogResponse{"
                + "repositories="
                + repositories
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CatalogResponse}. */
    public static final class Builder {
        private List<CatalogRepositoryResponse> repositories;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code repositories} property.
         *
         * @param repositories the value
         * @return this builder
         */
        public Builder repositories(List<CatalogRepositoryResponse> repositories) {
            this.repositories = Utils.mutableList(repositories);
            return this;
        }

        /**
         * Adds an item to {@code repositories}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRepositoriesItem(CatalogRepositoryResponse item) {
            if (this.repositories == null) {
                this.repositories = new ArrayList<>();
            }
            this.repositories.add(item);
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
         * The {@code CatalogResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CatalogResponse build() {
            Utils.checkRequired(repositories, "repositories");
            return new CatalogResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CatalogResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CatalogResponse fromJson(String json) {
        return Utils.parse(json, CatalogResponse.class);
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
