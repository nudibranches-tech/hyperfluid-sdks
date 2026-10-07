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
public final class UpdateOptimizeRunStatusRequest {
    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("errors")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<Object>> errors = JsonField.missing();

    @JsonProperty("logs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> logs = JsonField.missing();

    @JsonProperty("metrics")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OptimizeRunMetrics> metrics = JsonField.missing();

    @JsonProperty("status")
    private String status;

    @JsonProperty("table_results")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<OptimizeTableResult>> tableResults = JsonField.missing();

    @JsonProperty("tables_failed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tablesFailed = JsonField.missing();

    @JsonProperty("tables_processed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tablesProcessed = JsonField.missing();

    @JsonProperty("tables_succeeded")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tablesSucceeded = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateOptimizeRunStatusRequest() {}

    private UpdateOptimizeRunStatusRequest(Builder builder) {
        this.durationMs = builder.durationMs;
        this.errors = builder.errors.map(Utils::copyList);
        this.logs = builder.logs.map(Utils::copyList);
        this.metrics = builder.metrics;
        this.status = builder.status;
        this.tableResults = builder.tableResults.map(Utils::copyList);
        this.tablesFailed = builder.tablesFailed;
        this.tablesProcessed = builder.tablesProcessed;
        this.tablesSucceeded = builder.tablesSucceeded;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateOptimizeRunStatusRequest}.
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
        builder.durationMs = durationMs;
        builder.errors = errors.map(Utils::mutableList);
        builder.logs = logs.map(Utils::mutableList);
        builder.metrics = metrics;
        builder.status = status;
        builder.tableResults = tableResults.map(Utils::mutableList);
        builder.tablesFailed = tablesFailed;
        builder.tablesProcessed = tablesProcessed;
        builder.tablesSucceeded = tablesSucceeded;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code duration_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationMs() {
        return durationMs.asOptional();
    }

    /**
     * The {@code errors} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<Object>> errors() {
        return errors.asOptional();
    }

    /**
     * The {@code logs} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> logs() {
        return logs.asOptional();
    }

    /**
     * The {@code metrics} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OptimizeRunMetrics> metrics() {
        return metrics.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code table_results} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<OptimizeTableResult>> tableResults() {
        return tableResults.asOptional();
    }

    /**
     * The {@code tables_failed} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tablesFailed() {
        return tablesFailed.asOptional();
    }

    /**
     * The {@code tables_processed} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tablesProcessed() {
        return tablesProcessed.asOptional();
    }

    /**
     * The {@code tables_succeeded} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tablesSucceeded() {
        return tablesSucceeded.asOptional();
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
        UpdateOptimizeRunStatusRequest that = (UpdateOptimizeRunStatusRequest) o;
        return Objects.equals(durationMs, that.durationMs)
                && Objects.equals(errors, that.errors)
                && Objects.equals(logs, that.logs)
                && Objects.equals(metrics, that.metrics)
                && Objects.equals(status, that.status)
                && Objects.equals(tableResults, that.tableResults)
                && Objects.equals(tablesFailed, that.tablesFailed)
                && Objects.equals(tablesProcessed, that.tablesProcessed)
                && Objects.equals(tablesSucceeded, that.tablesSucceeded)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                durationMs,
                errors,
                logs,
                metrics,
                status,
                tableResults,
                tablesFailed,
                tablesProcessed,
                tablesSucceeded,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateOptimizeRunStatusRequest{"
                + "durationMs="
                + durationMs
                + ", errors="
                + errors
                + ", logs="
                + logs
                + ", metrics="
                + metrics
                + ", status="
                + status
                + ", tableResults="
                + tableResults
                + ", tablesFailed="
                + tablesFailed
                + ", tablesProcessed="
                + tablesProcessed
                + ", tablesSucceeded="
                + tablesSucceeded
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateOptimizeRunStatusRequest}. */
    public static final class Builder {
        private JsonField<Long> durationMs = JsonField.missing();
        private JsonField<List<Object>> errors = JsonField.missing();
        private JsonField<List<String>> logs = JsonField.missing();
        private JsonField<OptimizeRunMetrics> metrics = JsonField.missing();
        private String status;
        private JsonField<List<OptimizeTableResult>> tableResults = JsonField.missing();
        private JsonField<Integer> tablesFailed = JsonField.missing();
        private JsonField<Integer> tablesProcessed = JsonField.missing();
        private JsonField<Integer> tablesSucceeded = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code duration_ms} property.
         *
         * @param durationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = JsonField.ofNullable(durationMs);
            return this;
        }

        /**
         * The {@code errors} property.
         *
         * @param errors the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errors(List<Object> errors) {
            this.errors = JsonField.ofNullable(Utils.mutableList(errors));
            return this;
        }

        /**
         * Adds an item to {@code errors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addErrorsItem(Object item) {
            List<Object> items = this.errors.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.errors = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code logs} property.
         *
         * @param logs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder logs(List<String> logs) {
            this.logs = JsonField.ofNullable(Utils.mutableList(logs));
            return this;
        }

        /**
         * Adds an item to {@code logs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLogsItem(String item) {
            List<String> items = this.logs.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.logs = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code metrics} property.
         *
         * @param metrics the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder metrics(OptimizeRunMetrics metrics) {
            this.metrics = JsonField.ofNullable(metrics);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code table_results} property.
         *
         * @param tableResults the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tableResults(List<OptimizeTableResult> tableResults) {
            this.tableResults = JsonField.ofNullable(Utils.mutableList(tableResults));
            return this;
        }

        /**
         * Adds an item to {@code table_results}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTableResultsItem(OptimizeTableResult item) {
            List<OptimizeTableResult> items = this.tableResults.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tableResults = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code tables_failed} property.
         *
         * @param tablesFailed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tablesFailed(Integer tablesFailed) {
            this.tablesFailed = JsonField.ofNullable(tablesFailed);
            return this;
        }

        /**
         * The {@code tables_processed} property.
         *
         * @param tablesProcessed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tablesProcessed(Integer tablesProcessed) {
            this.tablesProcessed = JsonField.ofNullable(tablesProcessed);
            return this;
        }

        /**
         * The {@code tables_succeeded} property.
         *
         * @param tablesSucceeded the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tablesSucceeded(Integer tablesSucceeded) {
            this.tablesSucceeded = JsonField.ofNullable(tablesSucceeded);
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
         * The {@code UpdateOptimizeRunStatusRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateOptimizeRunStatusRequest build() {
            Utils.checkRequired(status, "status");
            return new UpdateOptimizeRunStatusRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateOptimizeRunStatusRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateOptimizeRunStatusRequest fromJson(String json) {
        return Utils.parse(json, UpdateOptimizeRunStatusRequest.class);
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
