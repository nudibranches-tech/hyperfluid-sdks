// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.BifrostEventStatus;
import cloud.hyperfluid.models.BifrostProtocol;
import cloud.hyperfluid.models.MetricsRange;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listEvents}, immutable: build them with {@link #builder()}. */
public final class MonitoringBifrostListEventsOptions {
    private final MetricsRange range;
    private final OffsetDateTime from;
    private final OffsetDateTime to;
    private final String search;
    private final BifrostProtocol protocol;
    private final BifrostEventStatus status;
    private final String cursor;
    private final Integer limit;

    private MonitoringBifrostListEventsOptions(Builder builder) {
        this.range = builder.range;
        this.from = builder.from;
        this.to = builder.to;
        this.search = builder.search;
        this.protocol = builder.protocol;
        this.status = builder.status;
        this.cursor = builder.cursor;
        this.limit = builder.limit;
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
    public static MonitoringBifrostListEventsOptions none() {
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
        builder.from = from;
        builder.to = to;
        builder.search = search;
        builder.protocol = protocol;
        builder.status = status;
        builder.cursor = cursor;
        builder.limit = limit;
        return builder;
    }

    /**
     * Trailing window ending now (default <code>1h</code>). Not combined with <code>from</code>/
     * <code>to</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<MetricsRange> range() {
        return Optional.ofNullable(range);
    }

    /**
     * Start of an explicit window, RFC 3339. Given with <code>to</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> from() {
        return Optional.ofNullable(from);
    }

    /**
     * End of an explicit window, RFC 3339, after <code>from</code>. The window is fitted (read up
     * to now, its newest 30 days, at least one step) and echoed.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> to() {
        return Optional.ofNullable(to);
    }

    /**
     * Free-text search, matched case-insensitively as a substring against the raw event line
     * (fingerprint/table/principal — whichever field the term appears in).
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    /**
     * The {@code protocol} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<BifrostProtocol> protocol() {
        return Optional.ofNullable(protocol);
    }

    /**
     * The {@code status} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<BifrostEventStatus> status() {
        return Optional.ofNullable(status);
    }

    /**
     * Opaque pagination cursor from a previous page's <code>next_cursor</code>. Absent for the
     * first page.
     *
     * @return the value, empty when unset
     */
    public Optional<String> cursor() {
        return Optional.ofNullable(cursor);
    }

    /**
     * Page size, clamped to 1..=500 (default 100).
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
        return Optional.ofNullable(limit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MonitoringBifrostListEventsOptions that = (MonitoringBifrostListEventsOptions) o;
        return Objects.equals(range, that.range)
                && Objects.equals(from, that.from)
                && Objects.equals(to, that.to)
                && Objects.equals(search, that.search)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(status, that.status)
                && Objects.equals(cursor, that.cursor)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(range, from, to, search, protocol, status, cursor, limit);
    }

    @Override
    public String toString() {
        return "MonitoringBifrostListEventsOptions{"
                + "range="
                + range
                + ", from="
                + from
                + ", to="
                + to
                + ", search="
                + search
                + ", protocol="
                + protocol
                + ", status="
                + status
                + ", cursor="
                + cursor
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link MonitoringBifrostListEventsOptions}. */
    public static final class Builder {
        private MetricsRange range;
        private OffsetDateTime from;
        private OffsetDateTime to;
        private String search;
        private BifrostProtocol protocol;
        private BifrostEventStatus status;
        private String cursor;
        private Integer limit;

        private Builder() {}

        /**
         * Trailing window ending now (default <code>1h</code>). Not combined with <code>from</code>
         * /<code>to</code>.
         *
         * @param range the value, null to leave it out
         * @return this builder
         */
        public Builder range(MetricsRange range) {
            this.range = range;
            return this;
        }

        /**
         * Start of an explicit window, RFC 3339. Given with <code>to</code>.
         *
         * @param from the value, null to leave it out
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
            return this;
        }

        /**
         * End of an explicit window, RFC 3339, after <code>from</code>. The window is fitted (read
         * up to now, its newest 30 days, at least one step) and echoed.
         *
         * @param to the value, null to leave it out
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = to;
            return this;
        }

        /**
         * Free-text search, matched case-insensitively as a substring against the raw event line
         * (fingerprint/table/principal — whichever field the term appears in).
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * The {@code protocol} parameter.
         *
         * @param protocol the value, null to leave it out
         * @return this builder
         */
        public Builder protocol(BifrostProtocol protocol) {
            this.protocol = protocol;
            return this;
        }

        /**
         * The {@code status} parameter.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(BifrostEventStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Opaque pagination cursor from a previous page's <code>next_cursor</code>. Absent for the
         * first page.
         *
         * @param cursor the value, null to leave it out
         * @return this builder
         */
        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        /**
         * Page size, clamped to 1..=500 (default 100).
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public MonitoringBifrostListEventsOptions build() {
            return new MonitoringBifrostListEventsOptions(this);
        }
    }
}
