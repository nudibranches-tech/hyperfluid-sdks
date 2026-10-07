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
 * Response for <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code>.
 *
 * <p>Returned immediately after the <code>TrinoCatalog</code> CRD is applied.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateDataDockCatalogResponse {
    @JsonProperty("catalog_name")
    private String catalogName;

    @JsonProperty("data_dock_slug")
    private String dataDockSlug;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateDataDockCatalogResponse() {}

    private CreateDataDockCatalogResponse(Builder builder) {
        this.catalogName = builder.catalogName;
        this.dataDockSlug = builder.dataDockSlug;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateDataDockCatalogResponse}.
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
        builder.catalogName = catalogName;
        builder.dataDockSlug = dataDockSlug;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of the <code>TrinoCatalog</code> CR that was created.
     *
     * @return the value, never null
     */
    public String catalogName() {
        return Utils.required(catalogName, "catalog_name");
    }

    /**
     * Slug of the DataDock that owns the catalog.
     *
     * @return the value, never null
     */
    public String dataDockSlug() {
        return Utils.required(dataDockSlug, "data_dock_slug");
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
        CreateDataDockCatalogResponse that = (CreateDataDockCatalogResponse) o;
        return Objects.equals(catalogName, that.catalogName)
                && Objects.equals(dataDockSlug, that.dataDockSlug)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(catalogName, dataDockSlug, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateDataDockCatalogResponse{"
                + "catalogName="
                + catalogName
                + ", dataDockSlug="
                + dataDockSlug
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateDataDockCatalogResponse}. */
    public static final class Builder {
        private String catalogName;
        private String dataDockSlug;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of the <code>TrinoCatalog</code> CR that was created.
         *
         * @param catalogName the value
         * @return this builder
         */
        public Builder catalogName(String catalogName) {
            this.catalogName = catalogName;
            return this;
        }

        /**
         * Slug of the DataDock that owns the catalog.
         *
         * @param dataDockSlug the value
         * @return this builder
         */
        public Builder dataDockSlug(String dataDockSlug) {
            this.dataDockSlug = dataDockSlug;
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
         * The {@code CreateDataDockCatalogResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateDataDockCatalogResponse build() {
            Utils.checkRequired(catalogName, "catalog_name");
            Utils.checkRequired(dataDockSlug, "data_dock_slug");
            return new CreateDataDockCatalogResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateDataDockCatalogResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateDataDockCatalogResponse fromJson(String json) {
        return Utils.parse(json, CreateDataDockCatalogResponse.class);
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
