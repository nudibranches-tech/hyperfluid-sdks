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
public final class AtlasSearchResponse {
    @JsonProperty("organization_content_available")
    private Boolean organizationContentAvailable;

    @JsonProperty("query")
    private String query;

    @JsonProperty("results")
    private List<AtlasSearchResult> results;

    @JsonProperty("total")
    private Long total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasSearchResponse() {}

    private AtlasSearchResponse(Builder builder) {
        this.organizationContentAvailable = builder.organizationContentAvailable;
        this.query = builder.query;
        this.results = Utils.copyList(builder.results);
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasSearchResponse}.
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
        builder.organizationContentAvailable = organizationContentAvailable;
        builder.query = query;
        builder.results = Utils.mutableList(results);
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * False when organization procedures could not be loaded; official results remain usable.
     *
     * @return the value, never null
     */
    public Boolean organizationContentAvailable() {
        return Utils.required(organizationContentAvailable, "organization_content_available");
    }

    /**
     * The {@code query} property.
     *
     * @return the value, never null
     */
    public String query() {
        return Utils.required(query, "query");
    }

    /**
     * The {@code results} property.
     *
     * @return the value, never null
     */
    public List<AtlasSearchResult> results() {
        return Utils.required(results, "results");
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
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
        AtlasSearchResponse that = (AtlasSearchResponse) o;
        return Objects.equals(organizationContentAvailable, that.organizationContentAvailable)
                && Objects.equals(query, that.query)
                && Objects.equals(results, that.results)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                organizationContentAvailable, query, results, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasSearchResponse{"
                + "organizationContentAvailable="
                + organizationContentAvailable
                + ", query="
                + query
                + ", results="
                + results
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasSearchResponse}. */
    public static final class Builder {
        private Boolean organizationContentAvailable;
        private String query;
        private List<AtlasSearchResult> results;
        private Long total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * False when organization procedures could not be loaded; official results remain usable.
         *
         * @param organizationContentAvailable the value
         * @return this builder
         */
        public Builder organizationContentAvailable(Boolean organizationContentAvailable) {
            this.organizationContentAvailable = organizationContentAvailable;
            return this;
        }

        /**
         * The {@code query} property.
         *
         * @param query the value
         * @return this builder
         */
        public Builder query(String query) {
            this.query = query;
            return this;
        }

        /**
         * The {@code results} property.
         *
         * @param results the value
         * @return this builder
         */
        public Builder results(List<AtlasSearchResult> results) {
            this.results = Utils.mutableList(results);
            return this;
        }

        /**
         * Adds an item to {@code results}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResultsItem(AtlasSearchResult item) {
            if (this.results == null) {
                this.results = new ArrayList<>();
            }
            this.results.add(item);
            return this;
        }

        /**
         * The {@code total} property.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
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
         * The {@code AtlasSearchResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasSearchResponse build() {
            Utils.checkRequired(organizationContentAvailable, "organization_content_available");
            Utils.checkRequired(query, "query");
            Utils.checkRequired(results, "results");
            Utils.checkRequired(total, "total");
            return new AtlasSearchResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasSearchResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasSearchResponse fromJson(String json) {
        return Utils.parse(json, AtlasSearchResponse.class);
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
