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
import java.util.UUID;

/**
 * A describe Change's proposals as the Spec tab reads them (<code>GET …/changes/{id}/describe
 * </code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DescribeView {
    @JsonProperty("assistant")
    private AssistantState assistant;

    @JsonProperty("change_id")
    private UUID changeId;

    @JsonProperty("counts")
    private DescribeCounts counts;

    @JsonProperty("crawl")
    private CrawlState crawl;

    @JsonProperty("rows")
    private List<DescribeRow> rows;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DescribeView() {}

    private DescribeView(Builder builder) {
        this.assistant = builder.assistant;
        this.changeId = builder.changeId;
        this.counts = builder.counts;
        this.crawl = builder.crawl;
        this.rows = Utils.copyList(builder.rows);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DescribeView}.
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
        builder.assistant = assistant;
        builder.changeId = changeId;
        builder.counts = counts;
        builder.crawl = crawl;
        builder.rows = Utils.mutableList(rows);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code assistant} property.
     *
     * @return the value, never null
     */
    public AssistantState assistant() {
        return Utils.required(assistant, "assistant");
    }

    /**
     * The {@code change_id} property.
     *
     * @return the value, never null
     */
    public UUID changeId() {
        return Utils.required(changeId, "change_id");
    }

    /**
     * The {@code counts} property.
     *
     * @return the value, never null
     */
    public DescribeCounts counts() {
        return Utils.required(counts, "counts");
    }

    /**
     * The {@code crawl} property.
     *
     * @return the value, never null
     */
    public CrawlState crawl() {
        return Utils.required(crawl, "crawl");
    }

    /**
     * The {@code rows} property.
     *
     * @return the value, never null
     */
    public List<DescribeRow> rows() {
        return Utils.required(rows, "rows");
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
        DescribeView that = (DescribeView) o;
        return Objects.equals(assistant, that.assistant)
                && Objects.equals(changeId, that.changeId)
                && Objects.equals(counts, that.counts)
                && Objects.equals(crawl, that.crawl)
                && Objects.equals(rows, that.rows)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assistant, changeId, counts, crawl, rows, additionalProperties);
    }

    @Override
    public String toString() {
        return "DescribeView{"
                + "assistant="
                + assistant
                + ", changeId="
                + changeId
                + ", counts="
                + counts
                + ", crawl="
                + crawl
                + ", rows="
                + rows
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DescribeView}. */
    public static final class Builder {
        private AssistantState assistant;
        private UUID changeId;
        private DescribeCounts counts;
        private CrawlState crawl;
        private List<DescribeRow> rows;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code assistant} property.
         *
         * @param assistant the value
         * @return this builder
         */
        public Builder assistant(AssistantState assistant) {
            this.assistant = assistant;
            return this;
        }

        /**
         * The {@code change_id} property.
         *
         * @param changeId the value
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = changeId;
            return this;
        }

        /**
         * The {@code counts} property.
         *
         * @param counts the value
         * @return this builder
         */
        public Builder counts(DescribeCounts counts) {
            this.counts = counts;
            return this;
        }

        /**
         * The {@code crawl} property.
         *
         * @param crawl the value
         * @return this builder
         */
        public Builder crawl(CrawlState crawl) {
            this.crawl = crawl;
            return this;
        }

        /**
         * The {@code rows} property.
         *
         * @param rows the value
         * @return this builder
         */
        public Builder rows(List<DescribeRow> rows) {
            this.rows = Utils.mutableList(rows);
            return this;
        }

        /**
         * Adds an item to {@code rows}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRowsItem(DescribeRow item) {
            if (this.rows == null) {
                this.rows = new ArrayList<>();
            }
            this.rows.add(item);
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
         * The {@code DescribeView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DescribeView build() {
            Utils.checkRequired(assistant, "assistant");
            Utils.checkRequired(changeId, "change_id");
            Utils.checkRequired(counts, "counts");
            Utils.checkRequired(crawl, "crawl");
            Utils.checkRequired(rows, "rows");
            return new DescribeView(this);
        }
    }

    /**
     * Parse {@code json} as {@code DescribeView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DescribeView fromJson(String json) {
        return Utils.parse(json, DescribeView.class);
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
