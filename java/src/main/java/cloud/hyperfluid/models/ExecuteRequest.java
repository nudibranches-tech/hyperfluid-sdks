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
public final class ExecuteRequest {
    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> limit = JsonField.missing();

    @JsonProperty("query_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> queryId = JsonField.missing();

    @JsonProperty("read_only")
    private Boolean readOnly;

    @JsonProperty("sql")
    private String sql;

    @JsonProperty("timeout_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> timeoutSeconds = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExecuteRequest() {}

    private ExecuteRequest(Builder builder) {
        this.dataDockId = builder.dataDockId;
        this.limit = builder.limit;
        this.queryId = builder.queryId;
        this.readOnly = builder.readOnly;
        this.sql = builder.sql;
        this.timeoutSeconds = builder.timeoutSeconds;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExecuteRequest}.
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
        builder.dataDockId = dataDockId;
        builder.limit = limit;
        builder.queryId = queryId;
        builder.readOnly = readOnly;
        builder.sql = sql;
        builder.timeoutSeconds = timeoutSeconds;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * Rows a <code>SELECT</code> without a <code>LIMIT</code> of its own may return, at least 1.
     * Omitted, the server default applies. No statement returns more than 10,000 rows, whatever its
     * limit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> limit() {
        return limit.asOptional();
    }

    /**
     * Id for the run's history entry, chosen by the caller so it can cancel the run while it
     * executes. Generated server-side when absent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> queryId() {
        return queryId.asOptional();
    }

    /**
     * Refuse the statement with a 400 unless it only reads (<code>SELECT</code>, <code>WITH</code>,
     * <code>VALUES</code>, <code>TABLE</code>, <code>SHOW</code>, <code>DESCRIBE</code>, <code>
     * EXPLAIN</code>). Nothing runs then.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> readOnly() {
        return Optional.ofNullable(readOnly);
    }

    /**
     * The {@code sql} property.
     *
     * @return the value, never null
     */
    public String sql() {
        return Utils.required(sql, "sql");
    }

    /**
     * Seconds before the statement is cancelled. Must sit inside the range <code>
     * GET /api/v1/harbors/{harbor_id}/tiny-query/limits</code> returns; omitted, the server default
     * applies.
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
        ExecuteRequest that = (ExecuteRequest) o;
        return Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(limit, that.limit)
                && Objects.equals(queryId, that.queryId)
                && Objects.equals(readOnly, that.readOnly)
                && Objects.equals(sql, that.sql)
                && Objects.equals(timeoutSeconds, that.timeoutSeconds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                dataDockId, limit, queryId, readOnly, sql, timeoutSeconds, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExecuteRequest{"
                + "dataDockId="
                + dataDockId
                + ", limit="
                + limit
                + ", queryId="
                + queryId
                + ", readOnly="
                + readOnly
                + ", sql="
                + sql
                + ", timeoutSeconds="
                + timeoutSeconds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExecuteRequest}. */
    public static final class Builder {
        private UUID dataDockId;
        private JsonField<Long> limit = JsonField.missing();
        private JsonField<UUID> queryId = JsonField.missing();
        private Boolean readOnly;
        private String sql;
        private JsonField<Long> timeoutSeconds = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * Rows a <code>SELECT</code> without a <code>LIMIT</code> of its own may return, at least
         * 1. Omitted, the server default applies. No statement returns more than 10,000 rows,
         * whatever its limit.
         *
         * @param limit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = JsonField.ofNullable(limit);
            return this;
        }

        /**
         * Id for the run's history entry, chosen by the caller so it can cancel the run while it
         * executes. Generated server-side when absent.
         *
         * @param queryId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder queryId(UUID queryId) {
            this.queryId = JsonField.ofNullable(queryId);
            return this;
        }

        /**
         * Refuse the statement with a 400 unless it only reads (<code>SELECT</code>, <code>WITH
         * </code>, <code>VALUES</code>, <code>TABLE</code>, <code>SHOW</code>, <code>DESCRIBE
         * </code>, <code>EXPLAIN</code>). Nothing runs then.
         *
         * @param readOnly the value
         * @return this builder
         */
        public Builder readOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }

        /**
         * The {@code sql} property.
         *
         * @param sql the value
         * @return this builder
         */
        public Builder sql(String sql) {
            this.sql = sql;
            return this;
        }

        /**
         * Seconds before the statement is cancelled. Must sit inside the range <code>
         * GET /api/v1/harbors/{harbor_id}/tiny-query/limits</code> returns; omitted, the server
         * default applies.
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
         * The {@code ExecuteRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExecuteRequest build() {
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(sql, "sql");
            return new ExecuteRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExecuteRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExecuteRequest fromJson(String json) {
        return Utils.parse(json, ExecuteRequest.class);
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
