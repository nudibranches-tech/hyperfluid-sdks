// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code retrieveOrganizationOverview}, immutable: build them with {@link
 * #builder()}.
 */
public final class InventoryRetrieveOrganizationOverviewOptions {
    private final UUID environmentId;

    private InventoryRetrieveOrganizationOverviewOptions(Builder builder) {
        this.environmentId = builder.environmentId;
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
    public static InventoryRetrieveOrganizationOverviewOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.environmentId = environmentId;
        return builder;
    }

    /**
     * Only what needs attention, what is recent and the weekly count of this environment. The
     * counts stay organization-wide.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> environmentId() {
        return Optional.ofNullable(environmentId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        InventoryRetrieveOrganizationOverviewOptions that =
                (InventoryRetrieveOrganizationOverviewOptions) o;
        return Objects.equals(environmentId, that.environmentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(environmentId);
    }

    @Override
    public String toString() {
        return "InventoryRetrieveOrganizationOverviewOptions{"
                + "environmentId="
                + environmentId
                + "}";
    }

    /** Builds {@link InventoryRetrieveOrganizationOverviewOptions}. */
    public static final class Builder {
        private UUID environmentId;

        private Builder() {}

        /**
         * Only what needs attention, what is recent and the weekly count of this environment. The
         * counts stay organization-wide.
         *
         * @param environmentId the value, null to leave it out
         * @return this builder
         */
        public Builder environmentId(UUID environmentId) {
            this.environmentId = environmentId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public InventoryRetrieveOrganizationOverviewOptions build() {
            return new InventoryRetrieveOrganizationOverviewOptions(this);
        }
    }
}
