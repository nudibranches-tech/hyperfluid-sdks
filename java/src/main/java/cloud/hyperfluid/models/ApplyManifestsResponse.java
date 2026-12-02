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
public final class ApplyManifestsResponse {
    @JsonProperty("results")
    private List<ManifestResult> results;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApplyManifestsResponse() {}

    private ApplyManifestsResponse(Builder builder) {
        this.results = Utils.copyList(builder.results);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApplyManifestsResponse}.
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
        builder.results = Utils.mutableList(results);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code results} property.
     *
     * @return the value, never null
     */
    public List<ManifestResult> results() {
        return Utils.required(results, "results");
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
        ApplyManifestsResponse that = (ApplyManifestsResponse) o;
        return Objects.equals(results, that.results)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(results, additionalProperties);
    }

    @Override
    public String toString() {
        return "ApplyManifestsResponse{"
                + "results="
                + results
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApplyManifestsResponse}. */
    public static final class Builder {
        private List<ManifestResult> results;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code results} property.
         *
         * @param results the value
         * @return this builder
         */
        public Builder results(List<ManifestResult> results) {
            this.results = Utils.mutableList(results);
            return this;
        }

        /**
         * Adds an item to {@code results}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResultsItem(ManifestResult item) {
            if (this.results == null) {
                this.results = new ArrayList<>();
            }
            this.results.add(item);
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
         * The {@code ApplyManifestsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApplyManifestsResponse build() {
            Utils.checkRequired(results, "results");
            return new ApplyManifestsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApplyManifestsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApplyManifestsResponse fromJson(String json) {
        return Utils.parse(json, ApplyManifestsResponse.class);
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
