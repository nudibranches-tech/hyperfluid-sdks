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
public final class SqlCopilotResponse {
    @JsonProperty("model")
    private String model;

    @JsonProperty("notes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> notes = JsonField.missing();

    @JsonProperty("sql")
    private String sql;

    @JsonProperty("statement_type")
    private String statementType;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SqlCopilotResponse() {}

    private SqlCopilotResponse(Builder builder) {
        this.model = builder.model;
        this.notes = builder.notes;
        this.sql = builder.sql;
        this.statementType = builder.statementType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SqlCopilotResponse}.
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
        builder.model = model;
        builder.notes = notes;
        builder.sql = sql;
        builder.statementType = statementType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Model that produced the SQL.
     *
     * @return the value, never null
     */
    public String model() {
        return Utils.required(model, "model");
    }

    /**
     * Copilot commentary shown alongside the result (assumptions, caveats).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> notes() {
        return notes.asOptional();
    }

    /**
     * No SELECT-only restriction — unlike the dashboards copilot, Tiny Query is a general SQL IDE
     * (the scheduled-queries feature is built around INSERT/CTAS rollups), and running the result
     * is still a separate, explicit action.
     *
     * @return the value, never null
     */
    public String sql() {
        return Utils.required(sql, "sql");
    }

    /**
     * Leading-keyword classification of <code>sql</code> (SELECT/INSERT/CTAS/DDL/
     * DELETE/UPDATE/OTHER, see <code>detect_statement_type</code>) — lets the frontend hold the
     * review popover open and flag non-SELECT output instead of silently dropping it into the
     * editor.
     *
     * @return the value, never null
     */
    public String statementType() {
        return Utils.required(statementType, "statement_type");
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
        SqlCopilotResponse that = (SqlCopilotResponse) o;
        return Objects.equals(model, that.model)
                && Objects.equals(notes, that.notes)
                && Objects.equals(sql, that.sql)
                && Objects.equals(statementType, that.statementType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, notes, sql, statementType, additionalProperties);
    }

    @Override
    public String toString() {
        return "SqlCopilotResponse{"
                + "model="
                + model
                + ", notes="
                + notes
                + ", sql="
                + sql
                + ", statementType="
                + statementType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SqlCopilotResponse}. */
    public static final class Builder {
        private String model;
        private JsonField<String> notes = JsonField.missing();
        private String sql;
        private String statementType;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Model that produced the SQL.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * Copilot commentary shown alongside the result (assumptions, caveats).
         *
         * @param notes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notes(String notes) {
            this.notes = JsonField.ofNullable(notes);
            return this;
        }

        /**
         * No SELECT-only restriction — unlike the dashboards copilot, Tiny Query is a general SQL
         * IDE (the scheduled-queries feature is built around INSERT/CTAS rollups), and running the
         * result is still a separate, explicit action.
         *
         * @param sql the value
         * @return this builder
         */
        public Builder sql(String sql) {
            this.sql = sql;
            return this;
        }

        /**
         * Leading-keyword classification of <code>sql</code> (SELECT/INSERT/CTAS/DDL/
         * DELETE/UPDATE/OTHER, see <code>detect_statement_type</code>) — lets the frontend hold the
         * review popover open and flag non-SELECT output instead of silently dropping it into the
         * editor.
         *
         * @param statementType the value
         * @return this builder
         */
        public Builder statementType(String statementType) {
            this.statementType = statementType;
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
         * The {@code SqlCopilotResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SqlCopilotResponse build() {
            Utils.checkRequired(model, "model");
            Utils.checkRequired(sql, "sql");
            Utils.checkRequired(statementType, "statement_type");
            return new SqlCopilotResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SqlCopilotResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SqlCopilotResponse fromJson(String json) {
        return Utils.parse(json, SqlCopilotResponse.class);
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
