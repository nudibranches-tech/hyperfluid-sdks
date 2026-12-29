// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.FlinkComponent;
import cloud.hyperfluid.models.LogLevel;
import cloud.hyperfluid.models.LogStream;
import cloud.hyperfluid.models.LogsInclude;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.SearchMode;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listFlinkDeploymentLogs}, immutable: build them with {@link
 * #builder()}.
 */
public final class MonitoringListFlinkDeploymentLogsOptions {
    private final MetricsRange range;
    private final String search;
    private final SearchMode searchMode;
    private final String pod;
    private final String container;
    private final LogStream stream;
    private final LogLevel level;
    private final Long start;
    private final Long end;
    private final Integer limit;
    private final LogsInclude include;
    private final FlinkComponent component;
    private final Integer tail;

    private MonitoringListFlinkDeploymentLogsOptions(Builder builder) {
        this.range = builder.range;
        this.search = builder.search;
        this.searchMode = builder.searchMode;
        this.pod = builder.pod;
        this.container = builder.container;
        this.stream = builder.stream;
        this.level = builder.level;
        this.start = builder.start;
        this.end = builder.end;
        this.limit = builder.limit;
        this.include = builder.include;
        this.component = builder.component;
        this.tail = builder.tail;
    }

    /**
     * A builder of parameters.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * No parameters.
     *
     * @return empty parameters
     */
    public static MonitoringListFlinkDeploymentLogsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.range = range;
        builder.search = search;
        builder.searchMode = searchMode;
        builder.pod = pod;
        builder.container = container;
        builder.stream = stream;
        builder.level = level;
        builder.start = start;
        builder.end = end;
        builder.limit = limit;
        builder.include = include;
        builder.component = component;
        builder.tail = tail;
        return builder;
    }

    /**
     * The {@code range} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<MetricsRange> range() {
        return Optional.ofNullable(range);
    }

    /**
     * Optional free-text search term, matched against the log message. Interpreted according to
     * <code>search_mode</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    /**
     * How to interpret <code>search</code>: <code>text</code> (default, case-insensitive substring)
     * or <code>regex</code> (a validated RE2 pattern). Ignored when <code>search</code> is empty.
     *
     * @return the value, empty when unset
     */
    public Optional<SearchMode> searchMode() {
        return Optional.ofNullable(searchMode);
    }

    /**
     * Optional exact <code>kubernetes.pod_name</code> source filter (one entry from the <code>
     * sources</code> facet). Validated as a plausible k8s name and embedded as an exact <code>:=
     * </code> filter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> pod() {
        return Optional.ofNullable(pod);
    }

    /**
     * Optional exact <code>kubernetes.container_name</code> source filter (one entry from the
     * <code>sources</code> facet). Validated as a plausible k8s name and embedded as an exact
     * <code>:=</code> filter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> container() {
        return Optional.ofNullable(container);
    }

    /**
     * Optional CRI stream filter (<code>stdout</code> | <code>stderr</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<LogStream> stream() {
        return Optional.ofNullable(stream);
    }

    /**
     * Optional severity filter.
     *
     * @return the value, empty when unset
     */
    public Optional<LogLevel> level() {
        return Optional.ofNullable(level);
    }

    /**
     * Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH <code>
     * start</code> and <code>end</code> are provided they define the query window and <code>range
     * </code> is ignored; otherwise <code>range</code> applies. The effective (possibly
     * org-retention-clamped) window is echoed back in the response <code>start</code>/<code>end
     * </code> fields.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> start() {
        return Optional.ofNullable(start);
    }

    /**
     * Optional custom window end (unix epoch SECONDS). See <code>start</code>. The window is
     * fitted: read up to now, to its newest 30 days, at least a minute.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> end() {
        return Optional.ofNullable(end);
    }

    /**
     * Maximum number of entries to return (clamped to 1..=1000, default 500).
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Which parts of the answer to compute: <code>all</code> (default), <code>entries</code> (one
     * query; <code>sources</code> and <code>histogram</code> are empty and <code>skipped</code>) or
     * <code>facets</code> (the two facet queries; <code>entries</code> is empty and <code>skipped
     * </code>). The answer's <code>parts</code> field says what each part holds.
     *
     * @return the value, empty when unset
     */
    public Optional<LogsInclude> include() {
        return Optional.ofNullable(include);
    }

    /**
     * Only the pods of this component: <code>jobmanager</code> or <code>taskmanager</code>.
     * Omitted: every pod of the deployment.
     *
     * @return the value, empty when unset
     */
    public Optional<FlinkComponent> component() {
        return Optional.ofNullable(component);
    }

    /**
     * The number of newest lines to return (clamped to 1..=1000). Takes the place of the shared
     * <code>limit</code> when both are given and is the smaller of the two.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> tail() {
        return Optional.ofNullable(tail);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MonitoringListFlinkDeploymentLogsOptions that =
                (MonitoringListFlinkDeploymentLogsOptions) o;
        return Objects.equals(range, that.range)
                && Objects.equals(search, that.search)
                && Objects.equals(searchMode, that.searchMode)
                && Objects.equals(pod, that.pod)
                && Objects.equals(container, that.container)
                && Objects.equals(stream, that.stream)
                && Objects.equals(level, that.level)
                && Objects.equals(start, that.start)
                && Objects.equals(end, that.end)
                && Objects.equals(limit, that.limit)
                && Objects.equals(include, that.include)
                && Objects.equals(component, that.component)
                && Objects.equals(tail, that.tail);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                range,
                search,
                searchMode,
                pod,
                container,
                stream,
                level,
                start,
                end,
                limit,
                include,
                component,
                tail);
    }

    @Override
    public String toString() {
        return "MonitoringListFlinkDeploymentLogsOptions{"
                + "range="
                + range
                + ", search="
                + search
                + ", searchMode="
                + searchMode
                + ", pod="
                + pod
                + ", container="
                + container
                + ", stream="
                + stream
                + ", level="
                + level
                + ", start="
                + start
                + ", end="
                + end
                + ", limit="
                + limit
                + ", include="
                + include
                + ", component="
                + component
                + ", tail="
                + tail
                + "}";
    }

    /** Builds {@link MonitoringListFlinkDeploymentLogsOptions}. */
    public static final class Builder {
        private MetricsRange range;
        private String search;
        private SearchMode searchMode;
        private String pod;
        private String container;
        private LogStream stream;
        private LogLevel level;
        private Long start;
        private Long end;
        private Integer limit;
        private LogsInclude include;
        private FlinkComponent component;
        private Integer tail;

        private Builder() {}

        /**
         * The {@code range} parameter.
         *
         * @param range the value, null to leave it out
         * @return this builder
         */
        public Builder range(MetricsRange range) {
            this.range = range;
            return this;
        }

        /**
         * Optional free-text search term, matched against the log message. Interpreted according to
         * <code>search_mode</code>.
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * How to interpret <code>search</code>: <code>text</code> (default, case-insensitive
         * substring) or <code>regex</code> (a validated RE2 pattern). Ignored when <code>search
         * </code> is empty.
         *
         * @param searchMode the value, null to leave it out
         * @return this builder
         */
        public Builder searchMode(SearchMode searchMode) {
            this.searchMode = searchMode;
            return this;
        }

        /**
         * Optional exact <code>kubernetes.pod_name</code> source filter (one entry from the <code>
         * sources</code> facet). Validated as a plausible k8s name and embedded as an exact <code>
         * :=</code> filter.
         *
         * @param pod the value, null to leave it out
         * @return this builder
         */
        public Builder pod(String pod) {
            this.pod = pod;
            return this;
        }

        /**
         * Optional exact <code>kubernetes.container_name</code> source filter (one entry from the
         * <code>sources</code> facet). Validated as a plausible k8s name and embedded as an exact
         * <code>:=</code> filter.
         *
         * @param container the value, null to leave it out
         * @return this builder
         */
        public Builder container(String container) {
            this.container = container;
            return this;
        }

        /**
         * Optional CRI stream filter (<code>stdout</code> | <code>stderr</code>).
         *
         * @param stream the value, null to leave it out
         * @return this builder
         */
        public Builder stream(LogStream stream) {
            this.stream = stream;
            return this;
        }

        /**
         * Optional severity filter.
         *
         * @param level the value, null to leave it out
         * @return this builder
         */
        public Builder level(LogLevel level) {
            this.level = level;
            return this;
        }

        /**
         * Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH
         * <code>start</code> and <code>end</code> are provided they define the query window and
         * <code>range</code> is ignored; otherwise <code>range</code> applies. The effective
         * (possibly org-retention-clamped) window is echoed back in the response <code>start</code>
         * /<code>end</code> fields.
         *
         * @param start the value, null to leave it out
         * @return this builder
         */
        public Builder start(Long start) {
            this.start = start;
            return this;
        }

        /**
         * Optional custom window end (unix epoch SECONDS). See <code>start</code>. The window is
         * fitted: read up to now, to its newest 30 days, at least a minute.
         *
         * @param end the value, null to leave it out
         * @return this builder
         */
        public Builder end(Long end) {
            this.end = end;
            return this;
        }

        /**
         * Maximum number of entries to return (clamped to 1..=1000, default 500).
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Which parts of the answer to compute: <code>all</code> (default), <code>entries</code>
         * (one query; <code>sources</code> and <code>histogram</code> are empty and <code>skipped
         * </code>) or <code>facets</code> (the two facet queries; <code>entries</code> is empty and
         * <code>skipped</code>). The answer's <code>parts</code> field says what each part holds.
         *
         * @param include the value, null to leave it out
         * @return this builder
         */
        public Builder include(LogsInclude include) {
            this.include = include;
            return this;
        }

        /**
         * Only the pods of this component: <code>jobmanager</code> or <code>taskmanager</code>.
         * Omitted: every pod of the deployment.
         *
         * @param component the value, null to leave it out
         * @return this builder
         */
        public Builder component(FlinkComponent component) {
            this.component = component;
            return this;
        }

        /**
         * The number of newest lines to return (clamped to 1..=1000). Takes the place of the shared
         * <code>limit</code> when both are given and is the smaller of the two.
         *
         * @param tail the value, null to leave it out
         * @return this builder
         */
        public Builder tail(Integer tail) {
            this.tail = tail;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public MonitoringListFlinkDeploymentLogsOptions build() {
            return new MonitoringListFlinkDeploymentLogsOptions(this);
        }
    }
}
