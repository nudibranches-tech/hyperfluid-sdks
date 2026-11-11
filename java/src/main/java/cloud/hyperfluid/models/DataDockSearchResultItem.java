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
public final class DataDockSearchResultItem {
    @JsonProperty("record")
    private Object record_;

    @JsonProperty("score")
    private Float score;

    @JsonProperty("sources")
    private List<String> sources;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataDockSearchResultItem() {}

    private DataDockSearchResultItem(Builder builder) {
        this.record_ = builder.record_;
        this.score = builder.score;
        this.sources = Utils.copyList(builder.sources);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataDockSearchResultItem}.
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
        builder.record_ = record_;
        builder.score = score;
        builder.sources = Utils.mutableList(sources);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The matching record, narrowed to <code>return_columns</code> (<code>columns</code> by
     * default).
     *
     * @return the value, never null
     */
    public Object record_() {
        return Utils.required(record_, "record");
    }

    /**
     * Fused relevance score (higher = more relevant).
     *
     * @return the value, never null
     */
    public Float score() {
        return Utils.required(score, "score");
    }

    /**
     * Which search legs contributed (e.g. ["fts", "vector"]).
     *
     * @return the value, never null
     */
    public List<String> sources() {
        return Utils.required(sources, "sources");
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
        DataDockSearchResultItem that = (DataDockSearchResultItem) o;
        return Objects.equals(record_, that.record_)
                && Objects.equals(score, that.score)
                && Objects.equals(sources, that.sources)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(record_, score, sources, additionalProperties);
    }

    @Override
    public String toString() {
        return "DataDockSearchResultItem{"
                + "record_="
                + record_
                + ", score="
                + score
                + ", sources="
                + sources
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataDockSearchResultItem}. */
    public static final class Builder {
        private Object record_;
        private Float score;
        private List<String> sources;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The matching record, narrowed to <code>return_columns</code> (<code>columns</code> by
         * default).
         *
         * @param record_ the value
         * @return this builder
         */
        public Builder record_(Object record_) {
            this.record_ = record_;
            return this;
        }

        /**
         * Fused relevance score (higher = more relevant).
         *
         * @param score the value
         * @return this builder
         */
        public Builder score(Float score) {
            this.score = score;
            return this;
        }

        /**
         * Which search legs contributed (e.g. ["fts", "vector"]).
         *
         * @param sources the value
         * @return this builder
         */
        public Builder sources(List<String> sources) {
            this.sources = Utils.mutableList(sources);
            return this;
        }

        /**
         * Adds an item to {@code sources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSourcesItem(String item) {
            if (this.sources == null) {
                this.sources = new ArrayList<>();
            }
            this.sources.add(item);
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
         * The {@code DataDockSearchResultItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataDockSearchResultItem build() {
            Utils.checkRequired(record_, "record");
            Utils.checkRequired(score, "score");
            Utils.checkRequired(sources, "sources");
            return new DataDockSearchResultItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataDockSearchResultItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataDockSearchResultItem fromJson(String json) {
        return Utils.parse(json, DataDockSearchResultItem.class);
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
