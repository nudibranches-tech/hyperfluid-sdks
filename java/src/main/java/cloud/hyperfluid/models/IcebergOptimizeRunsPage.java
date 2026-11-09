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
 * One page of <code>GET /data-containers/{data_container_id}/optimize/history</code>.
 *
 * <p>Same pagination contract as <code>PipelinesPage</code> (<code>data</code>/<code>total</code>/
 * <code>page</code>/<code>limit</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IcebergOptimizeRunsPage {
    @JsonProperty("data")
    private List<IcebergOptimizeRun> data;

    @JsonProperty("limit")
    private Long limit;

    @JsonProperty("page")
    private Long page;

    @JsonProperty("total")
    private Long total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IcebergOptimizeRunsPage() {}

    private IcebergOptimizeRunsPage(Builder builder) {
        this.data = Utils.copyList(builder.data);
        this.limit = builder.limit;
        this.page = builder.page;
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IcebergOptimizeRunsPage}.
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
        builder.data = Utils.mutableList(data);
        builder.limit = limit;
        builder.page = page;
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Newest first. Each run comes without its heavy fields (<code>error_details</code>, <code>
     * log_output</code> and <code>table_results</code> are <code>null</code>); the run's own route
     * returns them.
     *
     * @return the value, never null
     */
    public List<IcebergOptimizeRun> data() {
        return Utils.required(data, "data");
    }

    /**
     * Page size actually served.
     *
     * @return the value, never null
     */
    public Long limit() {
        return Utils.required(limit, "limit");
    }

    /**
     * Zero-based page index actually served.
     *
     * @return the value, never null
     */
    public Long page() {
        return Utils.required(page, "page");
    }

    /**
     * Every run of this catalog, ignoring <code>page</code>/<code>limit</code>.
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
        IcebergOptimizeRunsPage that = (IcebergOptimizeRunsPage) o;
        return Objects.equals(data, that.data)
                && Objects.equals(limit, that.limit)
                && Objects.equals(page, that.page)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data, limit, page, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "IcebergOptimizeRunsPage{"
                + "data="
                + data
                + ", limit="
                + limit
                + ", page="
                + page
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IcebergOptimizeRunsPage}. */
    public static final class Builder {
        private List<IcebergOptimizeRun> data;
        private Long limit;
        private Long page;
        private Long total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Newest first. Each run comes without its heavy fields (<code>error_details</code>, <code>
         * log_output</code> and <code>table_results</code> are <code>null</code>); the run's own
         * route returns them.
         *
         * @param data the value
         * @return this builder
         */
        public Builder data(List<IcebergOptimizeRun> data) {
            this.data = Utils.mutableList(data);
            return this;
        }

        /**
         * Adds an item to {@code data}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataItem(IcebergOptimizeRun item) {
            if (this.data == null) {
                this.data = new ArrayList<>();
            }
            this.data.add(item);
            return this;
        }

        /**
         * Page size actually served.
         *
         * @param limit the value
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Zero-based page index actually served.
         *
         * @param page the value
         * @return this builder
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * Every run of this catalog, ignoring <code>page</code>/<code>limit</code>.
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
         * The {@code IcebergOptimizeRunsPage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IcebergOptimizeRunsPage build() {
            Utils.checkRequired(data, "data");
            Utils.checkRequired(limit, "limit");
            Utils.checkRequired(page, "page");
            Utils.checkRequired(total, "total");
            return new IcebergOptimizeRunsPage(this);
        }
    }

    /**
     * Parse {@code json} as {@code IcebergOptimizeRunsPage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IcebergOptimizeRunsPage fromJson(String json) {
        return Utils.parse(json, IcebergOptimizeRunsPage.class);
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
