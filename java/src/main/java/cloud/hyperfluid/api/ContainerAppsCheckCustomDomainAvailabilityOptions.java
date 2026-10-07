// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code checkCustomDomainAvailability}, immutable: build them with {@link
 * #builder()}.
 */
public final class ContainerAppsCheckCustomDomainAvailabilityOptions {
    private final UUID appId;

    private ContainerAppsCheckCustomDomainAvailabilityOptions(Builder builder) {
        this.appId = builder.appId;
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
    public static ContainerAppsCheckCustomDomainAvailabilityOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.appId = appId;
        return builder;
    }

    /**
     * Container app the FQDN would be assigned to. When set, that app's own claim on the FQDN is
     * not reported as a conflict, so an edit dialog can re-submit unchanged domains.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> appId() {
        return Optional.ofNullable(appId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ContainerAppsCheckCustomDomainAvailabilityOptions that =
                (ContainerAppsCheckCustomDomainAvailabilityOptions) o;
        return Objects.equals(appId, that.appId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(appId);
    }

    @Override
    public String toString() {
        return "ContainerAppsCheckCustomDomainAvailabilityOptions{" + "appId=" + appId + "}";
    }

    /** Builds {@link ContainerAppsCheckCustomDomainAvailabilityOptions}. */
    public static final class Builder {
        private UUID appId;

        private Builder() {}

        /**
         * Container app the FQDN would be assigned to. When set, that app's own claim on the FQDN
         * is not reported as a conflict, so an edit dialog can re-submit unchanged domains.
         *
         * @param appId the value, null to leave it out
         * @return this builder
         */
        public Builder appId(UUID appId) {
            this.appId = appId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ContainerAppsCheckCustomDomainAvailabilityOptions build() {
            return new ContainerAppsCheckCustomDomainAvailabilityOptions(this);
        }
    }
}
