// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listHarborTinyQueryQueriesTags}, immutable: build them with {@link
 * #builder()}.
 */
public final class PetiteRequeteListHarborTinyQueryQueriesTagsOptions {
    private final Boolean scheduled;

    private PetiteRequeteListHarborTinyQueryQueriesTagsOptions(Builder builder) {
        this.scheduled = builder.scheduled;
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
    public static PetiteRequeteListHarborTinyQueryQueriesTagsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.scheduled = scheduled;
        return builder;
    }

    /**
     * The list's view: true for the scheduled queries' tags, false for the unscheduled ones'.
     * Absent: both.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> scheduled() {
        return Optional.ofNullable(scheduled);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PetiteRequeteListHarborTinyQueryQueriesTagsOptions that =
                (PetiteRequeteListHarborTinyQueryQueriesTagsOptions) o;
        return Objects.equals(scheduled, that.scheduled);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scheduled);
    }

    @Override
    public String toString() {
        return "PetiteRequeteListHarborTinyQueryQueriesTagsOptions{"
                + "scheduled="
                + scheduled
                + "}";
    }

    /** Builds {@link PetiteRequeteListHarborTinyQueryQueriesTagsOptions}. */
    public static final class Builder {
        private Boolean scheduled;

        private Builder() {}

        /**
         * The list's view: true for the scheduled queries' tags, false for the unscheduled ones'.
         * Absent: both.
         *
         * @param scheduled the value, null to leave it out
         * @return this builder
         */
        public Builder scheduled(Boolean scheduled) {
            this.scheduled = scheduled;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PetiteRequeteListHarborTinyQueryQueriesTagsOptions build() {
            return new PetiteRequeteListHarborTinyQueryQueriesTagsOptions(this);
        }
    }
}
