// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listEnforcements}, immutable: build them with {@link #builder()}.
 */
public final class WorkloadSecurityCvePoliciesListEnforcementsOptions {
    private final Boolean includeReleased;

    private WorkloadSecurityCvePoliciesListEnforcementsOptions(Builder builder) {
        this.includeReleased = builder.includeReleased;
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
    public static WorkloadSecurityCvePoliciesListEnforcementsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.includeReleased = includeReleased;
        return builder;
    }

    /**
     * Only violations still open (default true).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> includeReleased() {
        return Optional.ofNullable(includeReleased);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WorkloadSecurityCvePoliciesListEnforcementsOptions that =
                (WorkloadSecurityCvePoliciesListEnforcementsOptions) o;
        return Objects.equals(includeReleased, that.includeReleased);
    }

    @Override
    public int hashCode() {
        return Objects.hash(includeReleased);
    }

    @Override
    public String toString() {
        return "WorkloadSecurityCvePoliciesListEnforcementsOptions{"
                + "includeReleased="
                + includeReleased
                + "}";
    }

    /** Builds {@link WorkloadSecurityCvePoliciesListEnforcementsOptions}. */
    public static final class Builder {
        private Boolean includeReleased;

        private Builder() {}

        /**
         * Only violations still open (default true).
         *
         * @param includeReleased the value, null to leave it out
         * @return this builder
         */
        public Builder includeReleased(Boolean includeReleased) {
            this.includeReleased = includeReleased;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public WorkloadSecurityCvePoliciesListEnforcementsOptions build() {
            return new WorkloadSecurityCvePoliciesListEnforcementsOptions(this);
        }
    }
}
