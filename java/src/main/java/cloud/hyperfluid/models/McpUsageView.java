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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Tool calls of the organization. They use no tokens and no credits.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpUsageView {
    @JsonProperty("bucket_seconds")
    private Long bucketSeconds;

    @JsonProperty("callers")
    private List<McpCallerUsage> callers;

    @JsonProperty("coverage")
    private McpUsageCoverage coverage;

    @JsonProperty("from")
    private OffsetDateTime from;

    @JsonProperty("more_callers")
    private Boolean moreCallers;

    @JsonProperty("more_tools")
    private Boolean moreTools;

    @JsonProperty("series")
    private List<McpUsagePoint> series;

    @JsonProperty("servers")
    private List<McpServerUsage> servers;

    @JsonProperty("to")
    private OffsetDateTime to;

    @JsonProperty("tools")
    private List<McpToolUsage> tools;

    @JsonProperty("totals")
    private McpCallCounts totals;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpUsageView() {}

    private McpUsageView(Builder builder) {
        this.bucketSeconds = builder.bucketSeconds;
        this.callers = Utils.copyList(builder.callers);
        this.coverage = builder.coverage;
        this.from = builder.from;
        this.moreCallers = builder.moreCallers;
        this.moreTools = builder.moreTools;
        this.series = Utils.copyList(builder.series);
        this.servers = Utils.copyList(builder.servers);
        this.to = builder.to;
        this.tools = Utils.copyList(builder.tools);
        this.totals = builder.totals;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpUsageView}.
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
        builder.bucketSeconds = bucketSeconds;
        builder.callers = Utils.mutableList(callers);
        builder.coverage = coverage;
        builder.from = from;
        builder.moreCallers = moreCallers;
        builder.moreTools = moreTools;
        builder.series = Utils.mutableList(series);
        builder.servers = Utils.mutableList(servers);
        builder.to = to;
        builder.tools = Utils.mutableList(tools);
        builder.totals = totals;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bucket_seconds} property.
     *
     * @return the value, never null
     */
    public Long bucketSeconds() {
        return Utils.required(bucketSeconds, "bucket_seconds");
    }

    /**
     * The 50 that call the most.
     *
     * @return the value, never null
     */
    public List<McpCallerUsage> callers() {
        return Utils.required(callers, "callers");
    }

    /**
     * The {@code coverage} property.
     *
     * @return the value, never null
     */
    public McpUsageCoverage coverage() {
        return Utils.required(coverage, "coverage");
    }

    /**
     * The period read, in whole hours.
     *
     * @return the value, never null
     */
    public OffsetDateTime from() {
        return Utils.required(from, "from");
    }

    /**
     * Whether there are others.
     *
     * @return the value, never null
     */
    public Boolean moreCallers() {
        return Utils.required(moreCallers, "more_callers");
    }

    /**
     * Whether there are others.
     *
     * @return the value, never null
     */
    public Boolean moreTools() {
        return Utils.required(moreTools, "more_tools");
    }

    /**
     * The {@code series} property.
     *
     * @return the value, never null
     */
    public List<McpUsagePoint> series() {
        return Utils.required(series, "series");
    }

    /**
     * The {@code servers} property.
     *
     * @return the value, never null
     */
    public List<McpServerUsage> servers() {
        return Utils.required(servers, "servers");
    }

    /**
     * The {@code to} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime to() {
        return Utils.required(to, "to");
    }

    /**
     * The 50 most called.
     *
     * @return the value, never null
     */
    public List<McpToolUsage> tools() {
        return Utils.required(tools, "tools");
    }

    /**
     * The {@code totals} property.
     *
     * @return the value, never null
     */
    public McpCallCounts totals() {
        return Utils.required(totals, "totals");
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
        McpUsageView that = (McpUsageView) o;
        return Objects.equals(bucketSeconds, that.bucketSeconds)
                && Objects.equals(callers, that.callers)
                && Objects.equals(coverage, that.coverage)
                && Objects.equals(from, that.from)
                && Objects.equals(moreCallers, that.moreCallers)
                && Objects.equals(moreTools, that.moreTools)
                && Objects.equals(series, that.series)
                && Objects.equals(servers, that.servers)
                && Objects.equals(to, that.to)
                && Objects.equals(tools, that.tools)
                && Objects.equals(totals, that.totals)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketSeconds,
                callers,
                coverage,
                from,
                moreCallers,
                moreTools,
                series,
                servers,
                to,
                tools,
                totals,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "McpUsageView{"
                + "bucketSeconds="
                + bucketSeconds
                + ", callers="
                + callers
                + ", coverage="
                + coverage
                + ", from="
                + from
                + ", moreCallers="
                + moreCallers
                + ", moreTools="
                + moreTools
                + ", series="
                + series
                + ", servers="
                + servers
                + ", to="
                + to
                + ", tools="
                + tools
                + ", totals="
                + totals
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpUsageView}. */
    public static final class Builder {
        private Long bucketSeconds;
        private List<McpCallerUsage> callers;
        private McpUsageCoverage coverage;
        private OffsetDateTime from;
        private Boolean moreCallers;
        private Boolean moreTools;
        private List<McpUsagePoint> series;
        private List<McpServerUsage> servers;
        private OffsetDateTime to;
        private List<McpToolUsage> tools;
        private McpCallCounts totals;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bucket_seconds} property.
         *
         * @param bucketSeconds the value
         * @return this builder
         */
        public Builder bucketSeconds(Long bucketSeconds) {
            this.bucketSeconds = bucketSeconds;
            return this;
        }

        /**
         * The 50 that call the most.
         *
         * @param callers the value
         * @return this builder
         */
        public Builder callers(List<McpCallerUsage> callers) {
            this.callers = Utils.mutableList(callers);
            return this;
        }

        /**
         * Adds an item to {@code callers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCallersItem(McpCallerUsage item) {
            if (this.callers == null) {
                this.callers = new ArrayList<>();
            }
            this.callers.add(item);
            return this;
        }

        /**
         * The {@code coverage} property.
         *
         * @param coverage the value
         * @return this builder
         */
        public Builder coverage(McpUsageCoverage coverage) {
            this.coverage = coverage;
            return this;
        }

        /**
         * The period read, in whole hours.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
            return this;
        }

        /**
         * Whether there are others.
         *
         * @param moreCallers the value
         * @return this builder
         */
        public Builder moreCallers(Boolean moreCallers) {
            this.moreCallers = moreCallers;
            return this;
        }

        /**
         * Whether there are others.
         *
         * @param moreTools the value
         * @return this builder
         */
        public Builder moreTools(Boolean moreTools) {
            this.moreTools = moreTools;
            return this;
        }

        /**
         * The {@code series} property.
         *
         * @param series the value
         * @return this builder
         */
        public Builder series(List<McpUsagePoint> series) {
            this.series = Utils.mutableList(series);
            return this;
        }

        /**
         * Adds an item to {@code series}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSeriesItem(McpUsagePoint item) {
            if (this.series == null) {
                this.series = new ArrayList<>();
            }
            this.series.add(item);
            return this;
        }

        /**
         * The {@code servers} property.
         *
         * @param servers the value
         * @return this builder
         */
        public Builder servers(List<McpServerUsage> servers) {
            this.servers = Utils.mutableList(servers);
            return this;
        }

        /**
         * Adds an item to {@code servers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addServersItem(McpServerUsage item) {
            if (this.servers == null) {
                this.servers = new ArrayList<>();
            }
            this.servers.add(item);
            return this;
        }

        /**
         * The {@code to} property.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = to;
            return this;
        }

        /**
         * The 50 most called.
         *
         * @param tools the value
         * @return this builder
         */
        public Builder tools(List<McpToolUsage> tools) {
            this.tools = Utils.mutableList(tools);
            return this;
        }

        /**
         * Adds an item to {@code tools}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolsItem(McpToolUsage item) {
            if (this.tools == null) {
                this.tools = new ArrayList<>();
            }
            this.tools.add(item);
            return this;
        }

        /**
         * The {@code totals} property.
         *
         * @param totals the value
         * @return this builder
         */
        public Builder totals(McpCallCounts totals) {
            this.totals = totals;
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
         * The {@code McpUsageView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpUsageView build() {
            Utils.checkRequired(bucketSeconds, "bucket_seconds");
            Utils.checkRequired(callers, "callers");
            Utils.checkRequired(coverage, "coverage");
            Utils.checkRequired(from, "from");
            Utils.checkRequired(moreCallers, "more_callers");
            Utils.checkRequired(moreTools, "more_tools");
            Utils.checkRequired(series, "series");
            Utils.checkRequired(servers, "servers");
            Utils.checkRequired(to, "to");
            Utils.checkRequired(tools, "tools");
            Utils.checkRequired(totals, "totals");
            return new McpUsageView(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpUsageView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpUsageView fromJson(String json) {
        return Utils.parse(json, McpUsageView.class);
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
