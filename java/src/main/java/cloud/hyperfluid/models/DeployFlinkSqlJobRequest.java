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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DeployFlinkSqlJobRequest {
    @JsonProperty("name")
    private String name;

    @JsonProperty("parallelism")
    private Integer parallelism;

    @JsonProperty("statement")
    private String statement;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DeployFlinkSqlJobRequest() {}

    private DeployFlinkSqlJobRequest(Builder builder) {
        this.name = builder.name;
        this.parallelism = builder.parallelism;
        this.statement = builder.statement;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DeployFlinkSqlJobRequest}.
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
        builder.name = name;
        builder.parallelism = parallelism;
        builder.statement = statement;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The new deployment's name (same rules as a deployment's).
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code parallelism} property.
     *
     * @return the value, never null
     */
    public Integer parallelism() {
        return Utils.required(parallelism, "parallelism");
    }

    /**
     * One <code>INSERT INTO</code> statement, at most 64 KiB, validated by the gateway's <code>
     * EXPLAIN</code>.
     *
     * @return the value, never null
     */
    public String statement() {
        return Utils.required(statement, "statement");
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
        DeployFlinkSqlJobRequest that = (DeployFlinkSqlJobRequest) o;
        return Objects.equals(name, that.name)
                && Objects.equals(parallelism, that.parallelism)
                && Objects.equals(statement, that.statement)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, parallelism, statement, additionalProperties);
    }

    @Override
    public String toString() {
        return "DeployFlinkSqlJobRequest{"
                + "name="
                + name
                + ", parallelism="
                + parallelism
                + ", statement="
                + statement
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DeployFlinkSqlJobRequest}. */
    public static final class Builder {
        private String name;
        private Integer parallelism;
        private String statement;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The new deployment's name (same rules as a deployment's).
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code parallelism} property.
         *
         * @param parallelism the value
         * @return this builder
         */
        public Builder parallelism(Integer parallelism) {
            this.parallelism = parallelism;
            return this;
        }

        /**
         * One <code>INSERT INTO</code> statement, at most 64 KiB, validated by the gateway's <code>
         * EXPLAIN</code>.
         *
         * @param statement the value
         * @return this builder
         */
        public Builder statement(String statement) {
            this.statement = statement;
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
         * The {@code DeployFlinkSqlJobRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DeployFlinkSqlJobRequest build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(parallelism, "parallelism");
            Utils.checkRequired(statement, "statement");
            return new DeployFlinkSqlJobRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code DeployFlinkSqlJobRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DeployFlinkSqlJobRequest fromJson(String json) {
        return Utils.parse(json, DeployFlinkSqlJobRequest.class);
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
