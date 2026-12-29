// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.ReviewStatusFilterDto;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class EgressReviewsListOptions {
    private final ReviewStatusFilterDto status;

    private EgressReviewsListOptions(Builder builder) {
        this.status = builder.status;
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
    public static EgressReviewsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.status = status;
        return builder;
    }

    /**
     * Default <code>proposed</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<ReviewStatusFilterDto> status() {
        return Optional.ofNullable(status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EgressReviewsListOptions that = (EgressReviewsListOptions) o;
        return Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status);
    }

    @Override
    public String toString() {
        return "EgressReviewsListOptions{" + "status=" + status + "}";
    }

    /** Builds {@link EgressReviewsListOptions}. */
    public static final class Builder {
        private ReviewStatusFilterDto status;

        private Builder() {}

        /**
         * Default <code>proposed</code>.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(ReviewStatusFilterDto status) {
            this.status = status;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public EgressReviewsListOptions build() {
            return new EgressReviewsListOptions(this);
        }
    }
}
