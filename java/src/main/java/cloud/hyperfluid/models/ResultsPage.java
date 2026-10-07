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
public final class ResultsPage {
    @JsonProperty("has_more")
    private Boolean hasMore;

    @JsonProperty("rows")
    private List<List<Object>> rows;

    @JsonProperty("total_rows")
    private Long totalRows;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResultsPage() {}

    private ResultsPage(Builder builder) {
        this.hasMore = builder.hasMore;
        this.rows = Utils.copyList(builder.rows);
        this.totalRows = builder.totalRows;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResultsPage}.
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
        builder.hasMore = hasMore;
        builder.rows = Utils.mutableList(rows);
        builder.totalRows = totalRows;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code has_more} property.
     *
     * @return the value, never null
     */
    public Boolean hasMore() {
        return Utils.required(hasMore, "has_more");
    }

    /**
     * The {@code rows} property.
     *
     * @return the value, never null
     */
    public List<List<Object>> rows() {
        return Utils.required(rows, "rows");
    }

    /**
     * The {@code total_rows} property.
     *
     * @return the value, never null
     */
    public Long totalRows() {
        return Utils.required(totalRows, "total_rows");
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
        ResultsPage that = (ResultsPage) o;
        return Objects.equals(hasMore, that.hasMore)
                && Objects.equals(rows, that.rows)
                && Objects.equals(totalRows, that.totalRows)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasMore, rows, totalRows, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResultsPage{"
                + "hasMore="
                + hasMore
                + ", rows="
                + rows
                + ", totalRows="
                + totalRows
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResultsPage}. */
    public static final class Builder {
        private Boolean hasMore;
        private List<List<Object>> rows;
        private Long totalRows;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code has_more} property.
         *
         * @param hasMore the value
         * @return this builder
         */
        public Builder hasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }

        /**
         * The {@code rows} property.
         *
         * @param rows the value
         * @return this builder
         */
        public Builder rows(List<List<Object>> rows) {
            this.rows = Utils.mutableList(rows);
            return this;
        }

        /**
         * Adds an item to {@code rows}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRowsItem(List<Object> item) {
            if (this.rows == null) {
                this.rows = new ArrayList<>();
            }
            this.rows.add(item);
            return this;
        }

        /**
         * The {@code total_rows} property.
         *
         * @param totalRows the value
         * @return this builder
         */
        public Builder totalRows(Long totalRows) {
            this.totalRows = totalRows;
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
         * The {@code ResultsPage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResultsPage build() {
            Utils.checkRequired(hasMore, "has_more");
            Utils.checkRequired(rows, "rows");
            Utils.checkRequired(totalRows, "total_rows");
            return new ResultsPage(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResultsPage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResultsPage fromJson(String json) {
        return Utils.parse(json, ResultsPage.class);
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
