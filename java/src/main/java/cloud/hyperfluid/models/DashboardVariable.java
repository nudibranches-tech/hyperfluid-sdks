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

/**
 * A dashboard-level filter (issue #2948). Its value is substituted into widget SQL wherever <code>
 * {{name}}</code> appears; substitution happens client-side with typed escaping, and Bifrost's
 * SELECT-only validator is the security backstop (a value that tries to inject non-SELECT is
 * rejected at execution).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DashboardVariable {
    @JsonProperty("default")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> default_ = JsonField.missing();

    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> label = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("options_sql")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> optionsSql = JsonField.missing();

    @JsonProperty("var_type")
    private String varType;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DashboardVariable() {}

    private DashboardVariable(Builder builder) {
        this.default_ = builder.default_;
        this.label = builder.label;
        this.name = builder.name;
        this.optionsSql = builder.optionsSql;
        this.varType = builder.varType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DashboardVariable}.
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
        builder.default_ = default_;
        builder.label = label;
        builder.name = name;
        builder.optionsSql = optionsSql;
        builder.varType = varType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Default value (string form; date_range is "start,end").
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> default_() {
        return default_.asOptional();
    }

    /**
     * Human label for the filter bar.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> label() {
        return label.asOptional();
    }

    /**
     * Placeholder name; <code>{{name}}</code> in widget SQL is replaced by the value.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * For <code>select</code>: a SELECT returning one column of options.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> optionsSql() {
        return optionsSql.asOptional();
    }

    /**
     * "text" | "number" | "date" | "date_range" | "select".
     *
     * @return the value, never null
     */
    public String varType() {
        return Utils.required(varType, "var_type");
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
        DashboardVariable that = (DashboardVariable) o;
        return Objects.equals(default_, that.default_)
                && Objects.equals(label, that.label)
                && Objects.equals(name, that.name)
                && Objects.equals(optionsSql, that.optionsSql)
                && Objects.equals(varType, that.varType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(default_, label, name, optionsSql, varType, additionalProperties);
    }

    @Override
    public String toString() {
        return "DashboardVariable{"
                + "default_="
                + default_
                + ", label="
                + label
                + ", name="
                + name
                + ", optionsSql="
                + optionsSql
                + ", varType="
                + varType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DashboardVariable}. */
    public static final class Builder {
        private JsonField<String> default_ = JsonField.missing();
        private JsonField<String> label = JsonField.missing();
        private String name;
        private JsonField<String> optionsSql = JsonField.missing();
        private String varType;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Default value (string form; date_range is "start,end").
         *
         * @param default_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder default_(String default_) {
            this.default_ = JsonField.ofNullable(default_);
            return this;
        }

        /**
         * Human label for the filter bar.
         *
         * @param label the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder label(String label) {
            this.label = JsonField.ofNullable(label);
            return this;
        }

        /**
         * Placeholder name; <code>{{name}}</code> in widget SQL is replaced by the value.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * For <code>select</code>: a SELECT returning one column of options.
         *
         * @param optionsSql the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder optionsSql(String optionsSql) {
            this.optionsSql = JsonField.ofNullable(optionsSql);
            return this;
        }

        /**
         * "text" | "number" | "date" | "date_range" | "select".
         *
         * @param varType the value
         * @return this builder
         */
        public Builder varType(String varType) {
            this.varType = varType;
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
         * The {@code DashboardVariable}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DashboardVariable build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(varType, "var_type");
            return new DashboardVariable(this);
        }
    }

    /**
     * Parse {@code json} as {@code DashboardVariable}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DashboardVariable fromJson(String json) {
        return Utils.parse(json, DashboardVariable.class);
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
