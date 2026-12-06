// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listEvents}, immutable: build them with {@link #builder()}. */
public final class LogInvestigationsListEventsOptions {
    private final Long afterSeq;

    private LogInvestigationsListEventsOptions(Builder builder) {
        this.afterSeq = builder.afterSeq;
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
    public static LogInvestigationsListEventsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.afterSeq = afterSeq;
        return builder;
    }

    /**
     * Resume after this event. The <code>Last-Event-ID</code> header does the same, and wins when
     * both are sent.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> afterSeq() {
        return Optional.ofNullable(afterSeq);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LogInvestigationsListEventsOptions that = (LogInvestigationsListEventsOptions) o;
        return Objects.equals(afterSeq, that.afterSeq);
    }

    @Override
    public int hashCode() {
        return Objects.hash(afterSeq);
    }

    @Override
    public String toString() {
        return "LogInvestigationsListEventsOptions{" + "afterSeq=" + afterSeq + "}";
    }

    /** Builds {@link LogInvestigationsListEventsOptions}. */
    public static final class Builder {
        private Long afterSeq;

        private Builder() {}

        /**
         * Resume after this event. The <code>Last-Event-ID</code> header does the same, and wins
         * when both are sent.
         *
         * @param afterSeq the value, null to leave it out
         * @return this builder
         */
        public Builder afterSeq(Long afterSeq) {
            this.afterSeq = afterSeq;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public LogInvestigationsListEventsOptions build() {
            return new LogInvestigationsListEventsOptions(this);
        }
    }
}
