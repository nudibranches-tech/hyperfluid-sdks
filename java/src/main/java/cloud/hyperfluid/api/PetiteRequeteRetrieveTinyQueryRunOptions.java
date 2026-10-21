// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveTinyQueryRun}, immutable: build them with {@link
 * #builder()}.
 */
public final class PetiteRequeteRetrieveTinyQueryRunOptions {
    private final Long waitSeconds;

    private PetiteRequeteRetrieveTinyQueryRunOptions(Builder builder) {
        this.waitSeconds = builder.waitSeconds;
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
    public static PetiteRequeteRetrieveTinyQueryRunOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.waitSeconds = waitSeconds;
        return builder;
    }

    /**
     * Seconds to wait for the run to finish before answering <code>running</code> (0 to 30, default
     * 0).
     *
     * @return the value, empty when unset
     */
    public Optional<Long> waitSeconds() {
        return Optional.ofNullable(waitSeconds);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PetiteRequeteRetrieveTinyQueryRunOptions that =
                (PetiteRequeteRetrieveTinyQueryRunOptions) o;
        return Objects.equals(waitSeconds, that.waitSeconds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(waitSeconds);
    }

    @Override
    public String toString() {
        return "PetiteRequeteRetrieveTinyQueryRunOptions{" + "waitSeconds=" + waitSeconds + "}";
    }

    /** Builds {@link PetiteRequeteRetrieveTinyQueryRunOptions}. */
    public static final class Builder {
        private Long waitSeconds;

        private Builder() {}

        /**
         * Seconds to wait for the run to finish before answering <code>running</code> (0 to 30,
         * default 0).
         *
         * @param waitSeconds the value, null to leave it out
         * @return this builder
         */
        public Builder waitSeconds(Long waitSeconds) {
            this.waitSeconds = waitSeconds;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PetiteRequeteRetrieveTinyQueryRunOptions build() {
            return new PetiteRequeteRetrieveTinyQueryRunOptions(this);
        }
    }
}
