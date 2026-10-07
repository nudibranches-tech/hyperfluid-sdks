// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listOrganizationAlertingEvents}, immutable: build them with {@link
 * #builder()}.
 */
public final class AlertingSettingsListOrganizationAlertingEventsOptions {
    private final Long limit;

    private AlertingSettingsListOrganizationAlertingEventsOptions(Builder builder) {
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
        return builder;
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
        AlertingSettingsListOrganizationAlertingEventsOptions that =
                (AlertingSettingsListOrganizationAlertingEventsOptions) o;
        return Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit);
    }

    @Override
    public String toString() {
        return "AlertingSettingsListOrganizationAlertingEventsOptions{" + "limit=" + limit + "}";
    }

    /** Builds {@link AlertingSettingsListOrganizationAlertingEventsOptions}. */
    public static final class Builder {
        private Long limit;

        private Builder() {}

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
        public AlertingSettingsListOrganizationAlertingEventsOptions build() {
            return new AlertingSettingsListOrganizationAlertingEventsOptions(this);
        }
    }
}
