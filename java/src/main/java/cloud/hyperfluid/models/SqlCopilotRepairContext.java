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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Carries a previously-generated SQL statement back to the model along with why it didn't validate,
 * so the copilot can fix it instead of starting over. Constructed by the handler (not the frontend)
 * when a first generation fails <code>TinyQueryService::validate_sql</code> — there is no
 * user-facing "fix it" trigger yet, unlike the dashboards copilot's repair mode, but the shape
 * mirrors it so one is a small addition later.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SqlCopilotRepairContext {
    @JsonProperty("error")
    private String error;

    @JsonProperty("sql")
    private String sql;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SqlCopilotRepairContext() {}

    private SqlCopilotRepairContext(Builder builder) {
        this.error = builder.error;
        this.sql = builder.sql;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SqlCopilotRepairContext}.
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
        builder.sql = sql;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code error} property.
     *
     * @return the value, never null
     */
    public String error() {
        return Utils.required(error, "error");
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
        SqlCopilotRepairContext that = (SqlCopilotRepairContext) o;
        return Objects.equals(error, that.error)
                && Objects.equals(sql, that.sql)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(error, sql, additionalProperties);
    }

    @Override
    public String toString() {
        return "SqlCopilotRepairContext{"
                + "error="
                + error
                + ", sql="
                + sql
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SqlCopilotRepairContext}. */
    public static final class Builder {
        private String error;
        private String sql;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code error} property.
         *
         * @param error the value
         * @return this builder
         */
        public Builder error(String error) {
            this.error = error;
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
         * The {@code SqlCopilotRepairContext}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SqlCopilotRepairContext build() {
            Utils.checkRequired(error, "error");
            Utils.checkRequired(sql, "sql");
            return new SqlCopilotRepairContext(this);
        }
    }

    /**
     * Parse {@code json} as {@code SqlCopilotRepairContext}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SqlCopilotRepairContext fromJson(String json) {
        return Utils.parse(json, SqlCopilotRepairContext.class);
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
