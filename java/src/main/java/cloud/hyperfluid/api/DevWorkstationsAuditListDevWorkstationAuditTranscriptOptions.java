// this file is @generated
package cloud.hyperfluid.api;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code listDevWorkstationAuditTranscript}, immutable: build them with
 * {@link #builder()}.
 */
public final class DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions {
    private final UUID actor;
    private final OffsetDateTime startDate;
    private final OffsetDateTime endDate;
    private final Long page;
    private final Long limit;

    private DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions(Builder builder) {
        this.actor = builder.actor;
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.page = builder.page;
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
    public static DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.actor = actor;
        builder.startDate = startDate;
        builder.endDate = endDate;
        builder.page = page;
        builder.limit = limit;
        return builder;
    }

    /**
     * Restrict to one actor. The common review is "what did this person do".
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> actor() {
        return Optional.ofNullable(actor);
    }

    /**
     * The {@code start_date} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> startDate() {
        return Optional.ofNullable(startDate);
    }

    /**
     * The {@code end_date} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> endDate() {
        return Optional.ofNullable(endDate);
    }

    /**
     * The {@code page} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> page() {
        return Optional.ofNullable(page);
    }

    /**
     * The {@code limit} parameter.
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
        DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions that =
                (DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(page, that.page)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actor, startDate, endDate, page, limit);
    }

    @Override
    public String toString() {
        return "DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions{"
                + "actor="
                + actor
                + ", startDate="
                + startDate
                + ", endDate="
                + endDate
                + ", page="
                + page
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions}. */
    public static final class Builder {
        private UUID actor;
        private OffsetDateTime startDate;
        private OffsetDateTime endDate;
        private Long page;
        private Long limit;

        private Builder() {}

        /**
         * Restrict to one actor. The common review is "what did this person do".
         *
         * @param actor the value, null to leave it out
         * @return this builder
         */
        public Builder actor(UUID actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The {@code start_date} parameter.
         *
         * @param startDate the value, null to leave it out
         * @return this builder
         */
        public Builder startDate(OffsetDateTime startDate) {
            this.startDate = startDate;
            return this;
        }

        /**
         * The {@code end_date} parameter.
         *
         * @param endDate the value, null to leave it out
         * @return this builder
         */
        public Builder endDate(OffsetDateTime endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * The {@code page} parameter.
         *
         * @param page the value, null to leave it out
         * @return this builder
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * The {@code limit} parameter.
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
        public DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions build() {
            return new DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions(this);
        }
    }
}
