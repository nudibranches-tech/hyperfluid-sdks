// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.TicketStatus;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listTickets}, immutable: build them with {@link #builder()}. */
public final class SupportListTicketsOptions {
    private final TicketStatus status;

    private SupportListTicketsOptions(Builder builder) {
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
    public static SupportListTicketsOptions none() {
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
     * Restrict to one status. Absent returns every ticket the caller can see.
     *
     * @return the value, empty when unset
     */
    public Optional<TicketStatus> status() {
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
        SupportListTicketsOptions that = (SupportListTicketsOptions) o;
        return Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status);
    }

    @Override
    public String toString() {
        return "SupportListTicketsOptions{" + "status=" + status + "}";
    }

    /** Builds {@link SupportListTicketsOptions}. */
    public static final class Builder {
        private TicketStatus status;

        private Builder() {}

        /**
         * Restrict to one status. Absent returns every ticket the caller can see.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(TicketStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public SupportListTicketsOptions build() {
            return new SupportListTicketsOptions(this);
        }
    }
}
