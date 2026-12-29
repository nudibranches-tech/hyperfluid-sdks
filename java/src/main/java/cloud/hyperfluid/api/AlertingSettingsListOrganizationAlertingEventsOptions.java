// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code listOrganizationAlertingEvents}, immutable: build them with {@link
 * #builder()}.
 */
public final class AlertingSettingsListOrganizationAlertingEventsOptions {
    private final Long limit;
    private final UUID before;

    private AlertingSettingsListOrganizationAlertingEventsOptions(Builder builder) {
        this.limit = builder.limit;
        this.before = builder.before;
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
    public static AlertingSettingsListOrganizationAlertingEventsOptions none() {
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
        builder.before = before;
        return builder;
    }

    /**
     * Page size, 50 by default and at most 500.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Id of the last event of the previous page: returns the events older than it. Omit for the
     * newest ones.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> before() {
        return Optional.ofNullable(before);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AlertingSettingsListOrganizationAlertingEventsOptions that =
                (AlertingSettingsListOrganizationAlertingEventsOptions) o;
        return Objects.equals(limit, that.limit) && Objects.equals(before, that.before);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit, before);
    }

    @Override
    public String toString() {
        return "AlertingSettingsListOrganizationAlertingEventsOptions{"
                + "limit="
                + limit
                + ", before="
                + before
                + "}";
    }

    /** Builds {@link AlertingSettingsListOrganizationAlertingEventsOptions}. */
    public static final class Builder {
        private Long limit;
        private UUID before;

        private Builder() {}

        /**
         * Page size, 50 by default and at most 500.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Id of the last event of the previous page: returns the events older than it. Omit for the
         * newest ones.
         *
         * @param before the value, null to leave it out
         * @return this builder
         */
        public Builder before(UUID before) {
            this.before = before;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AlertingSettingsListOrganizationAlertingEventsOptions build() {
            return new AlertingSettingsListOrganizationAlertingEventsOptions(this);
        }
    }
}
