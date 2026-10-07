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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The health list, plus the verdict of the catalog as a whole.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IcebergHealthReport {
    @JsonProperty("summary")
    private IcebergHealthSummary summary;

    @JsonProperty("tables")
    private List<IcebergTableHealth> tables;

    @JsonProperty("thresholds")
    private HealthThresholds thresholds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IcebergHealthReport() {}

    private IcebergHealthReport(Builder builder) {
        this.summary = builder.summary;
        this.tables = Utils.copyList(builder.tables);
        this.thresholds = builder.thresholds;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IcebergHealthReport}.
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
        builder.summary = summary;
        builder.tables = Utils.mutableList(tables);
        builder.thresholds = thresholds;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code summary} property.
     *
     * @return the value, never null
     */
    public IcebergHealthSummary summary() {
        return Utils.required(summary, "summary");
    }

    /**
     * Worst first, then stalest — the order someone reading top-down wants.
     *
     * @return the value, never null
     */
    public List<IcebergTableHealth> tables() {
        return Utils.required(tables, "tables");
    }

    /**
     * The {@code thresholds} property.
     *
     * @return the value, never null
     */
    public HealthThresholds thresholds() {
        return Utils.required(thresholds, "thresholds");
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
        IcebergHealthReport that = (IcebergHealthReport) o;
        return Objects.equals(summary, that.summary)
                && Objects.equals(tables, that.tables)
                && Objects.equals(thresholds, that.thresholds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(summary, tables, thresholds, additionalProperties);
    }

    @Override
    public String toString() {
        return "IcebergHealthReport{"
                + "summary="
                + summary
                + ", tables="
                + tables
                + ", thresholds="
                + thresholds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IcebergHealthReport}. */
    public static final class Builder {
        private IcebergHealthSummary summary;
        private List<IcebergTableHealth> tables;
        private HealthThresholds thresholds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code summary} property.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(IcebergHealthSummary summary) {
            this.summary = summary;
            return this;
        }

        /**
         * Worst first, then stalest — the order someone reading top-down wants.
         *
         * @param tables the value
         * @return this builder
         */
        public Builder tables(List<IcebergTableHealth> tables) {
            this.tables = Utils.mutableList(tables);
            return this;
        }

        /**
         * Adds an item to {@code tables}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTablesItem(IcebergTableHealth item) {
            if (this.tables == null) {
                this.tables = new ArrayList<>();
            }
            this.tables.add(item);
            return this;
        }

        /**
         * The {@code thresholds} property.
         *
         * @param thresholds the value
         * @return this builder
         */
        public Builder thresholds(HealthThresholds thresholds) {
            this.thresholds = thresholds;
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
         * The {@code IcebergHealthReport}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IcebergHealthReport build() {
            Utils.checkRequired(summary, "summary");
            Utils.checkRequired(tables, "tables");
            Utils.checkRequired(thresholds, "thresholds");
            return new IcebergHealthReport(this);
        }
    }

    /**
     * Parse {@code json} as {@code IcebergHealthReport}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IcebergHealthReport fromJson(String json) {
        return Utils.parse(json, IcebergHealthReport.class);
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
