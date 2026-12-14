// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieveLog}, immutable: build them with {@link #builder()}. */
public final class YggdrasilBuildsRetrieveLogOptions {
    private final Integer from;
    private final Integer to;

    private YggdrasilBuildsRetrieveLogOptions(Builder builder) {
        this.from = builder.from;
        this.to = builder.to;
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
    public static YggdrasilBuildsRetrieveLogOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.from = from;
        builder.to = to;
        return builder;
    }

    /**
     * The first line (from 1); 1 by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> from() {
        return Optional.ofNullable(from);
    }

    /**
     * The last line; 999 lines after <code>from</code> by default, never more than 4999 after it.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> to() {
        return Optional.ofNullable(to);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        YggdrasilBuildsRetrieveLogOptions that = (YggdrasilBuildsRetrieveLogOptions) o;
        return Objects.equals(from, that.from) && Objects.equals(to, that.to);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to);
    }

    @Override
    public String toString() {
        return "YggdrasilBuildsRetrieveLogOptions{" + "from=" + from + ", to=" + to + "}";
    }

    /** Builds {@link YggdrasilBuildsRetrieveLogOptions}. */
    public static final class Builder {
        private Integer from;
        private Integer to;

        private Builder() {}

        /**
         * The first line (from 1); 1 by default.
         *
         * @param from the value, null to leave it out
         * @return this builder
         */
        public Builder from(Integer from) {
            this.from = from;
            return this;
        }

        /**
         * The last line; 999 lines after <code>from</code> by default, never more than 4999 after
         * it.
         *
         * @param to the value, null to leave it out
         * @return this builder
         */
        public Builder to(Integer to) {
            this.to = to;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public YggdrasilBuildsRetrieveLogOptions build() {
            return new YggdrasilBuildsRetrieveLogOptions(this);
        }
    }
}
