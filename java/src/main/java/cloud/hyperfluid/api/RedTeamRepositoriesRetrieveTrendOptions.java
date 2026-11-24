// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieveTrend}, immutable: build them with {@link #builder()}. */
public final class RedTeamRepositoriesRetrieveTrendOptions {
    private final Integer limit;

    private RedTeamRepositoriesRetrieveTrendOptions(Builder builder) {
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
    public static RedTeamRepositoriesRetrieveTrendOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.limit = limit;
        return builder;
    }

    /**
     * At most 200; default 50.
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
        RedTeamRepositoriesRetrieveTrendOptions that = (RedTeamRepositoriesRetrieveTrendOptions) o;
        return Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit);
    }

    @Override
    public String toString() {
        return "RedTeamRepositoriesRetrieveTrendOptions{" + "limit=" + limit + "}";
    }

    /** Builds {@link RedTeamRepositoriesRetrieveTrendOptions}. */
    public static final class Builder {
        private Integer limit;

        private Builder() {}

        /**
         * At most 200; default 50.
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
        public RedTeamRepositoriesRetrieveTrendOptions build() {
            return new RedTeamRepositoriesRetrieveTrendOptions(this);
        }
    }
}
