// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class HelmConversionRunsListOptions {
    private final Long limit;

    private HelmConversionRunsListOptions(Builder builder) {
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
    public static HelmConversionRunsListOptions none() {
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
     * At most this many runs, newest first (default 50, at most 200).
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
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
        HelmConversionRunsListOptions that = (HelmConversionRunsListOptions) o;
        return Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit);
    }

    @Override
    public String toString() {
        return "HelmConversionRunsListOptions{" + "limit=" + limit + "}";
    }

    /** Builds {@link HelmConversionRunsListOptions}. */
    public static final class Builder {
        private Long limit;

        private Builder() {}

        /**
         * At most this many runs, newest first (default 50, at most 200).
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public HelmConversionRunsListOptions build() {
            return new HelmConversionRunsListOptions(this);
        }
    }
}
