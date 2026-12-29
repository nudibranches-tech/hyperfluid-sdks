// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listCalls}, immutable: build them with {@link #builder()}. */
public final class ToolServersServersListCallsOptions {
    private final Integer hours;
    private final Integer limit;
    private final String cursor;

    private ToolServersServersListCallsOptions(Builder builder) {
        this.hours = builder.hours;
        this.limit = builder.limit;
        this.cursor = builder.cursor;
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
    public static ToolServersServersListCallsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.hours = hours;
        builder.limit = limit;
        builder.cursor = cursor;
        return builder;
    }

    /**
     * How many hours back to look: 24 when left out, at most 168.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> hours() {
        return Optional.ofNullable(hours);
    }

    /**
     * Lines per page: 20 when left out, at most 100.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * <code>next_cursor</code> of the page before.
     *
     * @return the value, empty when unset
     */
    public Optional<String> cursor() {
        return Optional.ofNullable(cursor);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ToolServersServersListCallsOptions that = (ToolServersServersListCallsOptions) o;
        return Objects.equals(hours, that.hours)
                && Objects.equals(limit, that.limit)
                && Objects.equals(cursor, that.cursor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hours, limit, cursor);
    }

    @Override
    public String toString() {
        return "ToolServersServersListCallsOptions{"
                + "hours="
                + hours
                + ", limit="
                + limit
                + ", cursor="
                + cursor
                + "}";
    }

    /** Builds {@link ToolServersServersListCallsOptions}. */
    public static final class Builder {
        private Integer hours;
        private Integer limit;
        private String cursor;

        private Builder() {}

        /**
         * How many hours back to look: 24 when left out, at most 168.
         *
         * @param hours the value, null to leave it out
         * @return this builder
         */
        public Builder hours(Integer hours) {
            this.hours = hours;
            return this;
        }

        /**
         * Lines per page: 20 when left out, at most 100.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * <code>next_cursor</code> of the page before.
         *
         * @param cursor the value, null to leave it out
         * @return this builder
         */
        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ToolServersServersListCallsOptions build() {
            return new ToolServersServersListCallsOptions(this);
        }
    }
}
