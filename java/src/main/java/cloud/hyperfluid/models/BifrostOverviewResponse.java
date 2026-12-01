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

import java.util.Collections;
import java.util.LinkedHashMap;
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
public final class BifrostOverviewResponse {
    @JsonProperty("distinct_principals")
    private Long distinctPrincipals;

    @JsonProperty("distinct_tables")
    private Long distinctTables;

    @JsonProperty("end")
    private Long end;

    @JsonProperty("error_rate")
    private Double errorRate;

    @JsonProperty("p50_duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> p50DurationMs = JsonField.missing();

    @JsonProperty("p95_duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> p95DurationMs = JsonField.missing();

    @JsonProperty("p99_duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> p99DurationMs = JsonField.missing();

    @JsonProperty("range")
    private String range;

    @JsonProperty("start")
    private Long start;

    @JsonProperty("total_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> totalBytes = JsonField.missing();

    @JsonProperty("total_queries")
    private Long totalQueries;

    @JsonProperty("total_rows")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> totalRows = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BifrostOverviewResponse() {}

    private BifrostOverviewResponse(Builder builder) {
        this.distinctPrincipals = builder.distinctPrincipals;
        this.distinctTables = builder.distinctTables;
        this.end = builder.end;
        this.errorRate = builder.errorRate;
        this.p50DurationMs = builder.p50DurationMs;
        this.p95DurationMs = builder.p95DurationMs;
        this.p99DurationMs = builder.p99DurationMs;
        this.range = builder.range;
        this.start = builder.start;
        this.totalBytes = builder.totalBytes;
        this.totalQueries = builder.totalQueries;
        this.totalRows = builder.totalRows;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BifrostOverviewResponse}.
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
        builder.distinctPrincipals = distinctPrincipals;
        builder.distinctTables = distinctTables;
        builder.end = end;
        builder.errorRate = errorRate;
        builder.p50DurationMs = p50DurationMs;
        builder.p95DurationMs = p95DurationMs;
        builder.p99DurationMs = p99DurationMs;
        builder.range = range;
        builder.start = start;
        builder.totalBytes = totalBytes;
        builder.totalQueries = totalQueries;
        builder.totalRows = totalRows;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code distinct_principals} property.
     *
     * @return the value, never null
     */
    public Long distinctPrincipals() {
        return Utils.required(distinctPrincipals, "distinct_principals");
    }

    /**
     * The {@code distinct_tables} property.
     *
     * @return the value, never null
     */
    public Long distinctTables() {
        return Utils.required(distinctTables, "distinct_tables");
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
     * The {@code error_rate} property.
     *
     * @return the value, never null
     */
    public Double errorRate() {
        return Utils.required(errorRate, "error_rate");
    }

    /**
     * The {@code p50_duration_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> p50DurationMs() {
        return p50DurationMs.asOptional();
    }

    /**
     * The {@code p95_duration_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> p95DurationMs() {
        return p95DurationMs.asOptional();
    }

    /**
     * The {@code p99_duration_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> p99DurationMs() {
        return p99DurationMs.asOptional();
    }

    /**
     * The preset read (<code>1h</code>…), or <code>custom</code> for an explicit <code>from</code>/
     * <code>to</code>.
     *
     * @return the value, never null
     */
    public String range() {
        return Utils.required(range, "range");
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
     * <code>None</code> under the same empty-window rule as <code>total_rows</code>; also honestly
     * PARTIAL by construction — <code>bytes_scanned</code> is Trino-only (ADR-0022: null on
     * graphql/fts/vector paths), so a non-<code>None</code> value still undercounts non-Trino
     * consumption.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> totalBytes() {
        return totalBytes.asOptional();
    }

    /**
     * The {@code total_queries} property.
     *
     * @return the value, never null
     */
    public Long totalQueries() {
        return Utils.required(totalQueries, "total_queries");
    }

    /**
     * <code>None</code> when the window has zero matching events.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> totalRows() {
        return totalRows.asOptional();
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
        BifrostOverviewResponse that = (BifrostOverviewResponse) o;
        return Objects.equals(distinctPrincipals, that.distinctPrincipals)
                && Objects.equals(distinctTables, that.distinctTables)
                && Objects.equals(end, that.end)
                && Objects.equals(errorRate, that.errorRate)
                && Objects.equals(p50DurationMs, that.p50DurationMs)
                && Objects.equals(p95DurationMs, that.p95DurationMs)
                && Objects.equals(p99DurationMs, that.p99DurationMs)
                && Objects.equals(range, that.range)
                && Objects.equals(start, that.start)
                && Objects.equals(totalBytes, that.totalBytes)
                && Objects.equals(totalQueries, that.totalQueries)
                && Objects.equals(totalRows, that.totalRows)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                distinctPrincipals,
                distinctTables,
                end,
                errorRate,
                p50DurationMs,
                p95DurationMs,
                p99DurationMs,
                range,
                start,
                totalBytes,
                totalQueries,
                totalRows,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BifrostOverviewResponse{"
                + "distinctPrincipals="
                + distinctPrincipals
                + ", distinctTables="
                + distinctTables
                + ", end="
                + end
                + ", errorRate="
                + errorRate
                + ", p50DurationMs="
                + p50DurationMs
                + ", p95DurationMs="
                + p95DurationMs
                + ", p99DurationMs="
                + p99DurationMs
                + ", range="
                + range
                + ", start="
                + start
                + ", totalBytes="
                + totalBytes
                + ", totalQueries="
                + totalQueries
                + ", totalRows="
                + totalRows
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BifrostOverviewResponse}. */
    public static final class Builder {
        private Long distinctPrincipals;
        private Long distinctTables;
        private Long end;
        private Double errorRate;
        private JsonField<Double> p50DurationMs = JsonField.missing();
        private JsonField<Double> p95DurationMs = JsonField.missing();
        private JsonField<Double> p99DurationMs = JsonField.missing();
        private String range;
        private Long start;
        private JsonField<Long> totalBytes = JsonField.missing();
        private Long totalQueries;
        private JsonField<Long> totalRows = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code distinct_principals} property.
         *
         * @param distinctPrincipals the value
         * @return this builder
         */
        public Builder distinctPrincipals(Long distinctPrincipals) {
            this.distinctPrincipals = distinctPrincipals;
            return this;
        }

        /**
         * The {@code distinct_tables} property.
         *
         * @param distinctTables the value
         * @return this builder
         */
        public Builder distinctTables(Long distinctTables) {
            this.distinctTables = distinctTables;
            return this;
        }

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
         * The {@code error_rate} property.
         *
         * @param errorRate the value
         * @return this builder
         */
        public Builder errorRate(Double errorRate) {
            this.errorRate = errorRate;
            return this;
        }

        /**
         * The {@code p50_duration_ms} property.
         *
         * @param p50DurationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder p50DurationMs(Double p50DurationMs) {
            this.p50DurationMs = JsonField.ofNullable(p50DurationMs);
            return this;
        }

        /**
         * The {@code p95_duration_ms} property.
         *
         * @param p95DurationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder p95DurationMs(Double p95DurationMs) {
            this.p95DurationMs = JsonField.ofNullable(p95DurationMs);
            return this;
        }

        /**
         * The {@code p99_duration_ms} property.
         *
         * @param p99DurationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder p99DurationMs(Double p99DurationMs) {
            this.p99DurationMs = JsonField.ofNullable(p99DurationMs);
            return this;
        }

        /**
         * The preset read (<code>1h</code>…), or <code>custom</code> for an explicit <code>from
         * </code>/<code>to</code>.
         *
         * @param range the value
         * @return this builder
         */
        public Builder range(String range) {
            this.range = range;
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
         * <code>None</code> under the same empty-window rule as <code>total_rows</code>; also
         * honestly PARTIAL by construction — <code>bytes_scanned</code> is Trino-only (ADR-0022:
         * null on graphql/fts/vector paths), so a non-<code>None</code> value still undercounts
         * non-Trino consumption.
         *
         * @param totalBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder totalBytes(Long totalBytes) {
            this.totalBytes = JsonField.ofNullable(totalBytes);
            return this;
        }

        /**
         * The {@code total_queries} property.
         *
         * @param totalQueries the value
         * @return this builder
         */
        public Builder totalQueries(Long totalQueries) {
            this.totalQueries = totalQueries;
            return this;
        }

        /**
         * <code>None</code> when the window has zero matching events.
         *
         * @param totalRows the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder totalRows(Long totalRows) {
            this.totalRows = JsonField.ofNullable(totalRows);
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
         * The {@code BifrostOverviewResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BifrostOverviewResponse build() {
            Utils.checkRequired(distinctPrincipals, "distinct_principals");
            Utils.checkRequired(distinctTables, "distinct_tables");
            Utils.checkRequired(end, "end");
            Utils.checkRequired(errorRate, "error_rate");
            Utils.checkRequired(range, "range");
            Utils.checkRequired(start, "start");
            Utils.checkRequired(totalQueries, "total_queries");
            return new BifrostOverviewResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BifrostOverviewResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BifrostOverviewResponse fromJson(String json) {
        return Utils.parse(json, BifrostOverviewResponse.class);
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
