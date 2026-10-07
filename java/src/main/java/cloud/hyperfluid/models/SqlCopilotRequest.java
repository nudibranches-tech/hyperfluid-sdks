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
public final class SqlCopilotRequest {
    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("prompt")
    private String prompt;

    @JsonProperty("repair")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SqlCopilotRepairContext> repair = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SqlCopilotRequest() {}

    private SqlCopilotRequest(Builder builder) {
        this.dataDockId = builder.dataDockId;
        this.model = builder.model;
        this.prompt = builder.prompt;
        this.repair = builder.repair;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SqlCopilotRequest}.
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
        builder.model = model;
        builder.prompt = prompt;
        builder.repair = repair;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Data Dock whose schema grounds the generation.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * Model override; defaults to the platform's generation model.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The user's natural-language ask ("insert a daily rollup of order totals into a new table").
     * May be empty when <code>repair</code> drives the request.
     *
     * @return the value, empty when unset
     */
    public Optional<String> prompt() {
        return Optional.ofNullable(prompt);
    }

    /**
     * The {@code repair} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SqlCopilotRepairContext> repair() {
        return repair.asOptional();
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
        SqlCopilotRequest that = (SqlCopilotRequest) o;
        return Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(model, that.model)
                && Objects.equals(prompt, that.prompt)
                && Objects.equals(repair, that.repair)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataDockId, model, prompt, repair, additionalProperties);
    }

    @Override
    public String toString() {
        return "SqlCopilotRequest{"
                + "dataDockId="
                + dataDockId
                + ", model="
                + model
                + ", prompt="
                + prompt
                + ", repair="
                + repair
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SqlCopilotRequest}. */
    public static final class Builder {
        private UUID dataDockId;
        private JsonField<String> model = JsonField.missing();
        private String prompt;
        private JsonField<SqlCopilotRepairContext> repair = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Data Dock whose schema grounds the generation.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * Model override; defaults to the platform's generation model.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The user's natural-language ask ("insert a daily rollup of order totals into a new
         * table"). May be empty when <code>repair</code> drives the request.
         *
         * @param prompt the value
         * @return this builder
         */
        public Builder prompt(String prompt) {
            this.prompt = prompt;
            return this;
        }

        /**
         * The {@code repair} property.
         *
         * @param repair the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repair(SqlCopilotRepairContext repair) {
            this.repair = JsonField.ofNullable(repair);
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
         * The {@code SqlCopilotRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SqlCopilotRequest build() {
            Utils.checkRequired(dataDockId, "data_dock_id");
            return new SqlCopilotRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SqlCopilotRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SqlCopilotRequest fromJson(String json) {
        return Utils.parse(json, SqlCopilotRequest.class);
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
