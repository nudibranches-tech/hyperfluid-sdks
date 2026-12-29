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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DataDockSearchResponse {
    @JsonProperty("fts_succeeded")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> ftsSucceeded = JsonField.missing();

    @JsonProperty("results")
    private List<DataDockSearchResultItem> results;

    @JsonProperty("took_ms")
    private Long tookMs;

    @JsonProperty("total")
    private Long total;

    @JsonProperty("vector_fallback")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> vectorFallback = JsonField.missing();

    @JsonProperty("vector_succeeded")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> vectorSucceeded = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataDockSearchResponse() {}

    private DataDockSearchResponse(Builder builder) {
        this.ftsSucceeded = builder.ftsSucceeded;
        this.results = Utils.copyList(builder.results);
        this.tookMs = builder.tookMs;
        this.total = builder.total;
        this.vectorFallback = builder.vectorFallback;
        this.vectorSucceeded = builder.vectorSucceeded;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataDockSearchResponse}.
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
        builder.ftsSucceeded = ftsSucceeded;
        builder.results = Utils.mutableList(results);
        builder.tookMs = tookMs;
        builder.total = total;
        builder.vectorFallback = vectorFallback;
        builder.vectorSucceeded = vectorSucceeded;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the full-text half of the search ran. When false, the results come from the vector
     * half alone. Absent when the search backend is a version that does not report it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> ftsSucceeded() {
        return ftsSucceeded.asOptional();
    }

    /**
     * The {@code results} property.
     *
     * @return the value, never null
     */
    public List<DataDockSearchResultItem> results() {
        return Utils.required(results, "results");
    }

    /**
     * The {@code took_ms} property.
     *
     * @return the value, never null
     */
    public Long tookMs() {
        return Utils.required(tookMs, "took_ms");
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
     * Whether the query was matched on its spelling (character n-grams) instead of its meaning,
     * because no embedding model is configured. Absent when the search backend is a version that
     * does not report it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> vectorFallback() {
        return vectorFallback.asOptional();
    }

    /**
     * Whether the vector half of the search ran. When false, the results come from the full-text
     * half alone: nothing was matched by meaning. Absent when the search backend is a version that
     * does not report it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> vectorSucceeded() {
        return vectorSucceeded.asOptional();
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
        DataDockSearchResponse that = (DataDockSearchResponse) o;
        return Objects.equals(ftsSucceeded, that.ftsSucceeded)
                && Objects.equals(results, that.results)
                && Objects.equals(tookMs, that.tookMs)
                && Objects.equals(total, that.total)
                && Objects.equals(vectorFallback, that.vectorFallback)
                && Objects.equals(vectorSucceeded, that.vectorSucceeded)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                ftsSucceeded,
                results,
                tookMs,
                total,
                vectorFallback,
                vectorSucceeded,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DataDockSearchResponse{"
                + "ftsSucceeded="
                + ftsSucceeded
                + ", results="
                + results
                + ", tookMs="
                + tookMs
                + ", total="
                + total
                + ", vectorFallback="
                + vectorFallback
                + ", vectorSucceeded="
                + vectorSucceeded
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataDockSearchResponse}. */
    public static final class Builder {
        private JsonField<Boolean> ftsSucceeded = JsonField.missing();
        private List<DataDockSearchResultItem> results;
        private Long tookMs;
        private Long total;
        private JsonField<Boolean> vectorFallback = JsonField.missing();
        private JsonField<Boolean> vectorSucceeded = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the full-text half of the search ran. When false, the results come from the
         * vector half alone. Absent when the search backend is a version that does not report it.
         *
         * @param ftsSucceeded the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ftsSucceeded(Boolean ftsSucceeded) {
            this.ftsSucceeded = JsonField.ofNullable(ftsSucceeded);
            return this;
        }

        /**
         * The {@code results} property.
         *
         * @param results the value
         * @return this builder
         */
        public Builder results(List<DataDockSearchResultItem> results) {
            this.results = Utils.mutableList(results);
            return this;
        }

        /**
         * Adds an item to {@code results}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResultsItem(DataDockSearchResultItem item) {
            if (this.results == null) {
                this.results = new ArrayList<>();
            }
            this.results.add(item);
            return this;
        }

        /**
         * The {@code took_ms} property.
         *
         * @param tookMs the value
         * @return this builder
         */
        public Builder tookMs(Long tookMs) {
            this.tookMs = tookMs;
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
         * Whether the query was matched on its spelling (character n-grams) instead of its meaning,
         * because no embedding model is configured. Absent when the search backend is a version
         * that does not report it.
         *
         * @param vectorFallback the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder vectorFallback(Boolean vectorFallback) {
            this.vectorFallback = JsonField.ofNullable(vectorFallback);
            return this;
        }

        /**
         * Whether the vector half of the search ran. When false, the results come from the
         * full-text half alone: nothing was matched by meaning. Absent when the search backend is a
         * version that does not report it.
         *
         * @param vectorSucceeded the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder vectorSucceeded(Boolean vectorSucceeded) {
            this.vectorSucceeded = JsonField.ofNullable(vectorSucceeded);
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
         * The {@code DataDockSearchResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataDockSearchResponse build() {
            Utils.checkRequired(results, "results");
            Utils.checkRequired(tookMs, "took_ms");
            Utils.checkRequired(total, "total");
            return new DataDockSearchResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataDockSearchResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataDockSearchResponse fromJson(String json) {
        return Utils.parse(json, DataDockSearchResponse.class);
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
