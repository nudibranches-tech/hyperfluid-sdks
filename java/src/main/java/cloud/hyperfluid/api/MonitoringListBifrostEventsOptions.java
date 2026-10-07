// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.BifrostEventStatus;
import cloud.hyperfluid.models.BifrostProtocol;
import cloud.hyperfluid.models.MetricsRange;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listBifrostEvents}, immutable: build them with {@link #builder()}.
 */
public final class MonitoringListBifrostEventsOptions {
    private final MetricsRange range;
    private final String search;
    private final BifrostProtocol protocol;
    private final BifrostEventStatus status;
    private final String cursor;
    private final Integer limit;

    private MonitoringListBifrostEventsOptions(Builder builder) {
        this.range = builder.range;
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
    public static MonitoringListBifrostEventsOptions none() {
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
        builder.protocol = protocol;
        builder.status = status;
        builder.cursor = cursor;
        builder.limit = limit;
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
        MonitoringListBifrostEventsOptions that = (MonitoringListBifrostEventsOptions) o;
        return Objects.equals(range, that.range)
                && Objects.equals(search, that.search)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(status, that.status)
                && Objects.equals(cursor, that.cursor)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(range, search, protocol, status, cursor, limit);
    }

    @Override
    public String toString() {
        return "MonitoringListBifrostEventsOptions{"
                + "range="
                + range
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

    /** Builds {@link MonitoringListBifrostEventsOptions}. */
    public static final class Builder {
        private MetricsRange range;
        private String search;
        private BifrostProtocol protocol;
        private BifrostEventStatus status;
        private String cursor;
        private Integer limit;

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
        public MonitoringListBifrostEventsOptions build() {
            return new MonitoringListBifrostEventsOptions(this);
        }
    }
}
