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
public final class OpenDataDatasetResponse {
    @JsonProperty("columns")
    private List<OpenDataColumnResponse> columns;

    @JsonProperty("csv_delimiter")
    private String csvDelimiter;

    @JsonProperty("description")
    private String description;

    @JsonProperty("estimated_size_mb")
    private Integer estimatedSizeMb;

    @JsonProperty("id")
    private String id;

    @JsonProperty("license")
    private String license;

    @JsonProperty("name")
    private String name;

    @JsonProperty("provider")
    private String provider;

    @JsonProperty("update_frequency")
    private String updateFrequency;

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OpenDataDatasetResponse() {}

    private OpenDataDatasetResponse(Builder builder) {
        this.columns = Utils.copyList(builder.columns);
        this.csvDelimiter = builder.csvDelimiter;
        this.description = builder.description;
        this.estimatedSizeMb = builder.estimatedSizeMb;
        this.id = builder.id;
        this.license = builder.license;
        this.name = builder.name;
        this.provider = builder.provider;
        this.updateFrequency = builder.updateFrequency;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OpenDataDatasetResponse}.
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
        builder.columns = Utils.mutableList(columns);
        builder.csvDelimiter = csvDelimiter;
        builder.description = description;
        builder.estimatedSizeMb = estimatedSizeMb;
        builder.id = id;
        builder.license = license;
        builder.name = name;
        builder.provider = provider;
        builder.updateFrequency = updateFrequency;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code columns} property.
     *
     * @return the value, never null
     */
    public List<OpenDataColumnResponse> columns() {
        return Utils.required(columns, "columns");
    }

    /**
     * The {@code csv_delimiter} property.
     *
     * @return the value, never null
     */
    public String csvDelimiter() {
        return Utils.required(csvDelimiter, "csv_delimiter");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The {@code estimated_size_mb} property.
     *
     * @return the value, never null
     */
    public Integer estimatedSizeMb() {
        return Utils.required(estimatedSizeMb, "estimated_size_mb");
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
     * The {@code license} property.
     *
     * @return the value, never null
     */
    public String license() {
        return Utils.required(license, "license");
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
     * The {@code provider} property.
     *
     * @return the value, never null
     */
    public String provider() {
        return Utils.required(provider, "provider");
    }

    /**
     * The {@code update_frequency} property.
     *
     * @return the value, never null
     */
    public String updateFrequency() {
        return Utils.required(updateFrequency, "update_frequency");
    }

    /**
     * The {@code url} property.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        OpenDataDatasetResponse that = (OpenDataDatasetResponse) o;
        return Objects.equals(columns, that.columns)
                && Objects.equals(csvDelimiter, that.csvDelimiter)
                && Objects.equals(description, that.description)
                && Objects.equals(estimatedSizeMb, that.estimatedSizeMb)
                && Objects.equals(id, that.id)
                && Objects.equals(license, that.license)
                && Objects.equals(name, that.name)
                && Objects.equals(provider, that.provider)
                && Objects.equals(updateFrequency, that.updateFrequency)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                columns,
                csvDelimiter,
                description,
                estimatedSizeMb,
                id,
                license,
                name,
                provider,
                updateFrequency,
                url,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OpenDataDatasetResponse{"
                + "columns="
                + columns
                + ", csvDelimiter="
                + csvDelimiter
                + ", description="
                + description
                + ", estimatedSizeMb="
                + estimatedSizeMb
                + ", id="
                + id
                + ", license="
                + license
                + ", name="
                + name
                + ", provider="
                + provider
                + ", updateFrequency="
                + updateFrequency
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OpenDataDatasetResponse}. */
    public static final class Builder {
        private List<OpenDataColumnResponse> columns;
        private String csvDelimiter;
        private String description;
        private Integer estimatedSizeMb;
        private String id;
        private String license;
        private String name;
        private String provider;
        private String updateFrequency;
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code columns} property.
         *
         * @param columns the value
         * @return this builder
         */
        public Builder columns(List<OpenDataColumnResponse> columns) {
            this.columns = Utils.mutableList(columns);
            return this;
        }

        /**
         * Adds an item to {@code columns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addColumnsItem(OpenDataColumnResponse item) {
            if (this.columns == null) {
                this.columns = new ArrayList<>();
            }
            this.columns.add(item);
            return this;
        }

        /**
         * The {@code csv_delimiter} property.
         *
         * @param csvDelimiter the value
         * @return this builder
         */
        public Builder csvDelimiter(String csvDelimiter) {
            this.csvDelimiter = csvDelimiter;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The {@code estimated_size_mb} property.
         *
         * @param estimatedSizeMb the value
         * @return this builder
         */
        public Builder estimatedSizeMb(Integer estimatedSizeMb) {
            this.estimatedSizeMb = estimatedSizeMb;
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
         * The {@code license} property.
         *
         * @param license the value
         * @return this builder
         */
        public Builder license(String license) {
            this.license = license;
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
         * The {@code provider} property.
         *
         * @param provider the value
         * @return this builder
         */
        public Builder provider(String provider) {
            this.provider = provider;
            return this;
        }

        /**
         * The {@code update_frequency} property.
         *
         * @param updateFrequency the value
         * @return this builder
         */
        public Builder updateFrequency(String updateFrequency) {
            this.updateFrequency = updateFrequency;
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code OpenDataDatasetResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OpenDataDatasetResponse build() {
            Utils.checkRequired(columns, "columns");
            Utils.checkRequired(csvDelimiter, "csv_delimiter");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(estimatedSizeMb, "estimated_size_mb");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(license, "license");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(provider, "provider");
            Utils.checkRequired(updateFrequency, "update_frequency");
            Utils.checkRequired(url, "url");
            return new OpenDataDatasetResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OpenDataDatasetResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OpenDataDatasetResponse fromJson(String json) {
        return Utils.parse(json, OpenDataDatasetResponse.class);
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
