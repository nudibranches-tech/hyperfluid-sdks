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
public final class BifrostTopRowDto {
    @JsonProperty("key")
    private String key;

    @JsonProperty("queries")
    private Long queries;

    @JsonProperty("rows")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> rows = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BifrostTopRowDto() {}

    private BifrostTopRowDto(Builder builder) {
        this.key = builder.key;
        this.queries = builder.queries;
        this.rows = builder.rows;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BifrostTopRowDto}.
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
        builder.key = key;
        builder.queries = queries;
        builder.rows = rows;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The dimension's key. For <code>dimension=table</code>/<code>tier</code>, a
     * blank/"unclassified" key means the underlying events had no captured <code>table</code>
     * (raw-SQL paths — ADR-0022 non-goal, no SQL parser yet).
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code queries} property.
     *
     * @return the value, never null
     */
    public Long queries() {
        return Utils.required(queries, "queries");
    }

    /**
     * The {@code rows} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> rows() {
        return rows.asOptional();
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
        BifrostTopRowDto that = (BifrostTopRowDto) o;
        return Objects.equals(key, that.key)
                && Objects.equals(queries, that.queries)
                && Objects.equals(rows, that.rows)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, queries, rows, additionalProperties);
    }

    @Override
    public String toString() {
        return "BifrostTopRowDto{"
                + "key="
                + key
                + ", queries="
                + queries
                + ", rows="
                + rows
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BifrostTopRowDto}. */
    public static final class Builder {
        private String key;
        private Long queries;
        private JsonField<Long> rows = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The dimension's key. For <code>dimension=table</code>/<code>tier</code>, a
         * blank/"unclassified" key means the underlying events had no captured <code>table</code>
         * (raw-SQL paths — ADR-0022 non-goal, no SQL parser yet).
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code queries} property.
         *
         * @param queries the value
         * @return this builder
         */
        public Builder queries(Long queries) {
            this.queries = queries;
            return this;
        }

        /**
         * The {@code rows} property.
         *
         * @param rows the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rows(Long rows) {
            this.rows = JsonField.ofNullable(rows);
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
         * The {@code BifrostTopRowDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BifrostTopRowDto build() {
            Utils.checkRequired(key, "key");
            Utils.checkRequired(queries, "queries");
            return new BifrostTopRowDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code BifrostTopRowDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BifrostTopRowDto fromJson(String json) {
        return Utils.parse(json, BifrostTopRowDto.class);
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
