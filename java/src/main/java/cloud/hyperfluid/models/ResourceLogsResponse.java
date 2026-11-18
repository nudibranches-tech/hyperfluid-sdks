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
public final class ResourceLogsResponse {
    @JsonProperty("end")
    private Long end;

    @JsonProperty("entries")
    private List<LogEntryDto> entries;

    @JsonProperty("histogram")
    private List<HistogramBucketDto> histogram;

    @JsonProperty("limit")
    private Integer limit;

    @JsonProperty("parts")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LogsPartsDto> parts = JsonField.missing();

    @JsonProperty("range")
    private MetricsRange range;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("resource_type")
    private String resourceType;

    @JsonProperty("sources")
    private List<LogSourceDto> sources;

    @JsonProperty("start")
    private Long start;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceLogsResponse() {}

    private ResourceLogsResponse(Builder builder) {
        this.end = builder.end;
        this.entries = Utils.copyList(builder.entries);
        this.histogram = Utils.copyList(builder.histogram);
        this.limit = builder.limit;
        this.parts = builder.parts;
        this.range = builder.range;
        this.resourceId = builder.resourceId;
        this.resourceType = builder.resourceType;
        this.sources = Utils.copyList(builder.sources);
        this.start = builder.start;
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceLogsResponse}.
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
        builder.end = end;
        builder.entries = Utils.mutableList(entries);
        builder.histogram = Utils.mutableList(histogram);
        builder.limit = limit;
        builder.parts = parts;
        builder.range = range;
        builder.resourceId = resourceId;
        builder.resourceType = resourceType;
        builder.sources = Utils.mutableList(sources);
        builder.start = start;
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code end} property.
     *
     * @return the value, never null
     */
    public Long end() {
        return Utils.required(end, "end");
    }

    /**
     * Log entries, newest first.
     *
     * @return the value, never null
     */
    public List<LogEntryDto> entries() {
        return Utils.required(entries, "entries");
    }

    /**
     * Volume-over-time histogram buckets, ascending by time — for the bar chart above the entries.
     * Reflects the active search/level/pod/container filters and the query window. Best-effort:
     * empty when the facet query returned nothing or failed.
     *
     * @return the value, never null
     */
    public List<HistogramBucketDto> histogram() {
        return Utils.required(histogram, "histogram");
    }

    /**
     * Effective (clamped) entry cap applied to this query.
     *
     * @return the value, never null
     */
    public Integer limit() {
        return Utils.required(limit, "limit");
    }

    /**
     * The {@code parts} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LogsPartsDto> parts() {
        return parts.asOptional();
    }

    /**
     * The {@code range} property.
     *
     * @return the value, never null
     */
    public MetricsRange range() {
        return Utils.required(range, "range");
    }

    /**
     * The {@code resource_id} property.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The {@code resource_type} property.
     *
     * @return the value, never null
     */
    public String resourceType() {
        return Utils.required(resourceType, "resource_type");
    }

    /**
     * Distinct (pod, container) sources present in scope, most active first — for the UI source
     * filter. Best-effort: empty when the facet query returned nothing or failed.
     *
     * @return the value, never null
     */
    public List<LogSourceDto> sources() {
        return Utils.required(sources, "sources");
    }

    /**
     * The {@code start} property.
     *
     * @return the value, never null
     */
    public Long start() {
        return Utils.required(start, "start");
    }

    /**
     * True when the backend returned <code>limit</code> entries — older matching entries likely
     * exist beyond the cap.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return Utils.required(truncated, "truncated");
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
        ResourceLogsResponse that = (ResourceLogsResponse) o;
        return Objects.equals(end, that.end)
                && Objects.equals(entries, that.entries)
                && Objects.equals(histogram, that.histogram)
                && Objects.equals(limit, that.limit)
                && Objects.equals(parts, that.parts)
                && Objects.equals(range, that.range)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(sources, that.sources)
                && Objects.equals(start, that.start)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                end,
                entries,
                histogram,
                limit,
                parts,
                range,
                resourceId,
                resourceType,
                sources,
                start,
                truncated,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceLogsResponse{"
                + "end="
                + end
                + ", entries="
                + entries
                + ", histogram="
                + histogram
                + ", limit="
                + limit
                + ", parts="
                + parts
                + ", range="
                + range
                + ", resourceId="
                + resourceId
                + ", resourceType="
                + resourceType
                + ", sources="
                + sources
                + ", start="
                + start
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResourceLogsResponse}. */
    public static final class Builder {
        private Long end;
        private List<LogEntryDto> entries;
        private List<HistogramBucketDto> histogram;
        private Integer limit;
        private JsonField<LogsPartsDto> parts = JsonField.missing();
        private MetricsRange range;
        private String resourceId;
        private String resourceType;
        private List<LogSourceDto> sources;
        private Long start;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code end} property.
         *
         * @param end the value
         * @return this builder
         */
        public Builder end(Long end) {
            this.end = end;
            return this;
        }

        /**
         * Log entries, newest first.
         *
         * @param entries the value
         * @return this builder
         */
        public Builder entries(List<LogEntryDto> entries) {
            this.entries = Utils.mutableList(entries);
            return this;
        }

        /**
         * Adds an item to {@code entries}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntriesItem(LogEntryDto item) {
            if (this.entries == null) {
                this.entries = new ArrayList<>();
            }
            this.entries.add(item);
            return this;
        }

        /**
         * Volume-over-time histogram buckets, ascending by time — for the bar chart above the
         * entries. Reflects the active search/level/pod/container filters and the query window.
         * Best-effort: empty when the facet query returned nothing or failed.
         *
         * @param histogram the value
         * @return this builder
         */
        public Builder histogram(List<HistogramBucketDto> histogram) {
            this.histogram = Utils.mutableList(histogram);
            return this;
        }

        /**
         * Adds an item to {@code histogram}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHistogramItem(HistogramBucketDto item) {
            if (this.histogram == null) {
                this.histogram = new ArrayList<>();
            }
            this.histogram.add(item);
            return this;
        }

        /**
         * Effective (clamped) entry cap applied to this query.
         *
         * @param limit the value
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The {@code parts} property.
         *
         * @param parts the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parts(LogsPartsDto parts) {
            this.parts = JsonField.ofNullable(parts);
            return this;
        }

        /**
         * The {@code range} property.
         *
         * @param range the value
         * @return this builder
         */
        public Builder range(MetricsRange range) {
            this.range = range;
            return this;
        }

        /**
         * The {@code resource_id} property.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The {@code resource_type} property.
         *
         * @param resourceType the value
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * Distinct (pod, container) sources present in scope, most active first — for the UI source
         * filter. Best-effort: empty when the facet query returned nothing or failed.
         *
         * @param sources the value
         * @return this builder
         */
        public Builder sources(List<LogSourceDto> sources) {
            this.sources = Utils.mutableList(sources);
            return this;
        }

        /**
         * Adds an item to {@code sources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSourcesItem(LogSourceDto item) {
            if (this.sources == null) {
                this.sources = new ArrayList<>();
            }
            this.sources.add(item);
            return this;
        }

        /**
         * The {@code start} property.
         *
         * @param start the value
         * @return this builder
         */
        public Builder start(Long start) {
            this.start = start;
            return this;
        }

        /**
         * True when the backend returned <code>limit</code> entries — older matching entries likely
         * exist beyond the cap.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code ResourceLogsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceLogsResponse build() {
            Utils.checkRequired(end, "end");
            Utils.checkRequired(entries, "entries");
            Utils.checkRequired(histogram, "histogram");
            Utils.checkRequired(limit, "limit");
            Utils.checkRequired(range, "range");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(resourceType, "resource_type");
            Utils.checkRequired(sources, "sources");
            Utils.checkRequired(start, "start");
            Utils.checkRequired(truncated, "truncated");
            return new ResourceLogsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceLogsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResourceLogsResponse fromJson(String json) {
        return Utils.parse(json, ResourceLogsResponse.class);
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
