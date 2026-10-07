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

/**
 * A widget takes its data from exactly one source (text widgets, which carry markdown only, from
 * none): - SQL: <code>data_dock_id</code> + <code>sql</code>, run through Bifrost as the viewer; -
 * app metrics: <code>container_app_id</code> + <code>promql</code>, run against the app's own
 * custom metrics through the tenant-scoped monitoring API (ADR-0051).
 *
 * <p>The source is a set of optional fields rather than a tagged enum so every widget already
 * stored in <code>dashboards.widgets</code> (top-level <code>data_dock_id</code> and <code>sql
 * </code>) deserialises untouched, with no migration and no <code>#[serde(untagged)]</code>
 * fallback. [<code>DashboardWidget::source</code>] gives the typed view; <code>spec.rs</code>
 * enforces "exactly one source" on save.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DashboardWidget {
    @JsonProperty("chart")
    private WidgetChart chart;

    @JsonProperty("container_app_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> containerAppId = JsonField.missing();

    @JsonProperty("data_dock_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> dataDockId = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("layout")
    private WidgetLayout layout;

    @JsonProperty("promql")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> promql = JsonField.missing();

    @JsonProperty("sql")
    private String sql;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DashboardWidget() {}

    private DashboardWidget(Builder builder) {
        this.chart = builder.chart;
        this.containerAppId = builder.containerAppId;
        this.dataDockId = builder.dataDockId;
        this.id = builder.id;
        this.layout = builder.layout;
        this.promql = builder.promql;
        this.sql = builder.sql;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DashboardWidget}.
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
        builder.containerAppId = containerAppId;
        builder.dataDockId = dataDockId;
        builder.id = id;
        builder.layout = layout;
        builder.promql = promql;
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
     * Metrics source: the Container App whose custom metrics the widget charts. Must belong to the
     * dashboard's organization and Harbor.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> containerAppId() {
        return containerAppId.asOptional();
    }

    /**
     * SQL source: the Data Dock the widget's SQL runs against (via Bifrost, as the viewer). Absent
     * on metrics and text widgets.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> dataDockId() {
        return dataDockId.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code layout} property.
     *
     * @return the value, never null
     */
    public WidgetLayout layout() {
        return Utils.required(layout, "layout");
    }

    /**
     * Metrics source: a PromQL expression (at most 2000 characters), confined server-side to the
     * app's own series.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> promql() {
        return promql.asOptional();
    }

    /**
     * SQL source: a single SELECT statement (Trino SQL). Validated at save AND at execution — the
     * widget of a shared dashboard must never run writes. Empty on metrics and text widgets.
     *
     * @return the value, empty when unset
     */
    public Optional<String> sql() {
        return Optional.ofNullable(sql);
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
        DashboardWidget that = (DashboardWidget) o;
        return Objects.equals(chart, that.chart)
                && Objects.equals(containerAppId, that.containerAppId)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(id, that.id)
                && Objects.equals(layout, that.layout)
                && Objects.equals(promql, that.promql)
                && Objects.equals(sql, that.sql)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                chart,
                containerAppId,
                dataDockId,
                id,
                layout,
                promql,
                sql,
                title,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DashboardWidget{"
                + "chart="
                + chart
                + ", containerAppId="
                + containerAppId
                + ", dataDockId="
                + dataDockId
                + ", id="
                + id
                + ", layout="
                + layout
                + ", promql="
                + promql
                + ", sql="
                + sql
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DashboardWidget}. */
    public static final class Builder {
        private WidgetChart chart;
        private JsonField<UUID> containerAppId = JsonField.missing();
        private JsonField<UUID> dataDockId = JsonField.missing();
        private UUID id;
        private WidgetLayout layout;
        private JsonField<String> promql = JsonField.missing();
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
         * Metrics source: the Container App whose custom metrics the widget charts. Must belong to
         * the dashboard's organization and Harbor.
         *
         * @param containerAppId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder containerAppId(UUID containerAppId) {
            this.containerAppId = JsonField.ofNullable(containerAppId);
            return this;
        }

        /**
         * SQL source: the Data Dock the widget's SQL runs against (via Bifrost, as the viewer).
         * Absent on metrics and text widgets.
         *
         * @param dataDockId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = JsonField.ofNullable(dataDockId);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code layout} property.
         *
         * @param layout the value
         * @return this builder
         */
        public Builder layout(WidgetLayout layout) {
            this.layout = layout;
            return this;
        }

        /**
         * Metrics source: a PromQL expression (at most 2000 characters), confined server-side to
         * the app's own series.
         *
         * @param promql the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder promql(String promql) {
            this.promql = JsonField.ofNullable(promql);
            return this;
        }

        /**
         * SQL source: a single SELECT statement (Trino SQL). Validated at save AND at execution —
         * the widget of a shared dashboard must never run writes. Empty on metrics and text
         * widgets.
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
         * The {@code DashboardWidget}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DashboardWidget build() {
            Utils.checkRequired(chart, "chart");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(layout, "layout");
            Utils.checkRequired(title, "title");
            return new DashboardWidget(this);
        }
    }

    /**
     * Parse {@code json} as {@code DashboardWidget}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DashboardWidget fromJson(String json) {
        return Utils.parse(json, DashboardWidget.class);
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
