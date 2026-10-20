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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QueryRun {
    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<QueryRunError> error = JsonField.missing();

    @JsonProperty("query_id")
    private UUID queryId;

    @JsonProperty("result")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<QueryResult> result = JsonField.missing();

    @JsonProperty("status")
    private QueryRunStatus status;

    @JsonProperty("timeout_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> timeoutSeconds = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QueryRun() {}

    private QueryRun(Builder builder) {
        this.error = builder.error;
        this.queryId = builder.queryId;
        this.result = builder.result;
        this.status = builder.status;
        this.timeoutSeconds = builder.timeoutSeconds;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QueryRun}.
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
        builder.error = error;
        builder.queryId = queryId;
        builder.result = result;
        builder.status = status;
        builder.timeoutSeconds = timeoutSeconds;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<QueryRunError> error() {
        return error.asOptional();
    }

    /**
     * The {@code query_id} property.
     *
     * @return the value, never null
     */
    public UUID queryId() {
        return Utils.required(queryId, "query_id");
    }

    /**
     * The {@code result} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<QueryResult> result() {
        return result.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public QueryRunStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The timeout the run executes with, in seconds. Absent when this console instance no longer
     * tracks the run.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> timeoutSeconds() {
        return timeoutSeconds.asOptional();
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
        QueryRun that = (QueryRun) o;
        return Objects.equals(error, that.error)
                && Objects.equals(queryId, that.queryId)
                && Objects.equals(result, that.result)
                && Objects.equals(status, that.status)
                && Objects.equals(timeoutSeconds, that.timeoutSeconds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(error, queryId, result, status, timeoutSeconds, additionalProperties);
    }

    @Override
    public String toString() {
        return "QueryRun{"
                + "error="
                + error
                + ", queryId="
                + queryId
                + ", result="
                + result
                + ", status="
                + status
                + ", timeoutSeconds="
                + timeoutSeconds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QueryRun}. */
    public static final class Builder {
        private JsonField<QueryRunError> error = JsonField.missing();
        private UUID queryId;
        private JsonField<QueryResult> result = JsonField.missing();
        private QueryRunStatus status;
        private JsonField<Long> timeoutSeconds = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(QueryRunError error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The {@code query_id} property.
         *
         * @param queryId the value
         * @return this builder
         */
        public Builder queryId(UUID queryId) {
            this.queryId = queryId;
            return this;
        }

        /**
         * The {@code result} property.
         *
         * @param result the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder result(QueryResult result) {
            this.result = JsonField.ofNullable(result);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(QueryRunStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The timeout the run executes with, in seconds. Absent when this console instance no
         * longer tracks the run.
         *
         * @param timeoutSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder timeoutSeconds(Long timeoutSeconds) {
            this.timeoutSeconds = JsonField.ofNullable(timeoutSeconds);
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
         * The {@code QueryRun}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QueryRun build() {
            Utils.checkRequired(queryId, "query_id");
            Utils.checkRequired(status, "status");
            return new QueryRun(this);
        }
    }

    /**
     * Parse {@code json} as {@code QueryRun}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static QueryRun fromJson(String json) {
        return Utils.parse(json, QueryRun.class);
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
