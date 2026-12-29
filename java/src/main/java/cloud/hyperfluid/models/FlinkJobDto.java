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
 * The job of an <code>application</code> deployment: exactly one of <code>jar</code> and <code>sql
 * </code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FlinkJobDto {
    @JsonProperty("allow_non_restored_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> allowNonRestoredState = JsonField.missing();

    @JsonProperty("jar")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkJarDto> jar = JsonField.missing();

    @JsonProperty("parallelism")
    private Integer parallelism;

    @JsonProperty("sql")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkSqlDto> sql = JsonField.missing();

    @JsonProperty("upgrade_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkUpgradeModeDto> upgradeMode = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkJobDto() {}

    private FlinkJobDto(Builder builder) {
        this.allowNonRestoredState = builder.allowNonRestoredState;
        this.jar = builder.jar;
        this.parallelism = builder.parallelism;
        this.sql = builder.sql;
        this.upgradeMode = builder.upgradeMode;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkJobDto}.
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
        builder.allowNonRestoredState = allowNonRestoredState;
        builder.jar = jar;
        builder.parallelism = parallelism;
        builder.sql = sql;
        builder.upgradeMode = upgradeMode;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code allow_non_restored_state} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> allowNonRestoredState() {
        return allowNonRestoredState.asOptional();
    }

    /**
     * The {@code jar} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FlinkJarDto> jar() {
        return jar.asOptional();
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
     * The {@code sql} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FlinkSqlDto> sql() {
        return sql.asOptional();
    }

    /**
     * The {@code upgrade_mode} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FlinkUpgradeModeDto> upgradeMode() {
        return upgradeMode.asOptional();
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
        FlinkJobDto that = (FlinkJobDto) o;
        return Objects.equals(allowNonRestoredState, that.allowNonRestoredState)
                && Objects.equals(jar, that.jar)
                && Objects.equals(parallelism, that.parallelism)
                && Objects.equals(sql, that.sql)
                && Objects.equals(upgradeMode, that.upgradeMode)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowNonRestoredState, jar, parallelism, sql, upgradeMode, additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkJobDto{"
                + "allowNonRestoredState="
                + allowNonRestoredState
                + ", jar="
                + jar
                + ", parallelism="
                + parallelism
                + ", sql="
                + sql
                + ", upgradeMode="
                + upgradeMode
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkJobDto}. */
    public static final class Builder {
        private JsonField<Boolean> allowNonRestoredState = JsonField.missing();
        private JsonField<FlinkJarDto> jar = JsonField.missing();
        private Integer parallelism;
        private JsonField<FlinkSqlDto> sql = JsonField.missing();
        private JsonField<FlinkUpgradeModeDto> upgradeMode = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code allow_non_restored_state} property.
         *
         * @param allowNonRestoredState the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder allowNonRestoredState(Boolean allowNonRestoredState) {
            this.allowNonRestoredState = JsonField.ofNullable(allowNonRestoredState);
            return this;
        }

        /**
         * The {@code jar} property.
         *
         * @param jar the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder jar(FlinkJarDto jar) {
            this.jar = JsonField.ofNullable(jar);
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
         * The {@code sql} property.
         *
         * @param sql the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sql(FlinkSqlDto sql) {
            this.sql = JsonField.ofNullable(sql);
            return this;
        }

        /**
         * The {@code upgrade_mode} property.
         *
         * @param upgradeMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder upgradeMode(FlinkUpgradeModeDto upgradeMode) {
            this.upgradeMode = JsonField.ofNullable(upgradeMode);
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
         * The {@code FlinkJobDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkJobDto build() {
            Utils.checkRequired(parallelism, "parallelism");
            return new FlinkJobDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkJobDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkJobDto fromJson(String json) {
        return Utils.parse(json, FlinkJobDto.class);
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
