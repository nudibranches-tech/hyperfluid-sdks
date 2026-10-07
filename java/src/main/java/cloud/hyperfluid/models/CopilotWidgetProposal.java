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
import java.util.UUID;

/**
 * A widget proposal: everything but id/layout, which the client assigns when the user pins it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CopilotWidgetProposal {
    @JsonProperty("chart")
    private WidgetChart chart;

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("sql")
    private String sql;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CopilotWidgetProposal() {}

    private CopilotWidgetProposal(Builder builder) {
        this.chart = builder.chart;
        this.dataDockId = builder.dataDockId;
        this.sql = builder.sql;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CopilotWidgetProposal}.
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
        builder.chart = chart;
        builder.dataDockId = dataDockId;
        builder.sql = sql;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code chart} property.
     *
     * @return the value, never null
     */
    public WidgetChart chart() {
        return Utils.required(chart, "chart");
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
     * The {@code sql} property.
     *
     * @return the value, never null
     */
    public String sql() {
        return Utils.required(sql, "sql");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        CopilotWidgetProposal that = (CopilotWidgetProposal) o;
        return Objects.equals(chart, that.chart)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(sql, that.sql)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(chart, dataDockId, sql, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "CopilotWidgetProposal{"
                + "chart="
                + chart
                + ", dataDockId="
                + dataDockId
                + ", sql="
                + sql
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CopilotWidgetProposal}. */
    public static final class Builder {
        private WidgetChart chart;
        private UUID dataDockId;
        private String sql;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code chart} property.
         *
         * @param chart the value
         * @return this builder
         */
        public Builder chart(WidgetChart chart) {
            this.chart = chart;
            return this;
        }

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
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code CopilotWidgetProposal}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CopilotWidgetProposal build() {
            Utils.checkRequired(chart, "chart");
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(sql, "sql");
            Utils.checkRequired(title, "title");
            return new CopilotWidgetProposal(this);
        }
    }

    /**
     * Parse {@code json} as {@code CopilotWidgetProposal}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CopilotWidgetProposal fromJson(String json) {
        return Utils.parse(json, CopilotWidgetProposal.class);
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
