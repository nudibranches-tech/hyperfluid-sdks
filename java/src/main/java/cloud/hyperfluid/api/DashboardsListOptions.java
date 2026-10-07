// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class DashboardsListOptions {
    private final UUID containerAppId;

    private DashboardsListOptions(Builder builder) {
        this.containerAppId = builder.containerAppId;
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
    public static DashboardsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.containerAppId = containerAppId;
        return builder;
    }

    /**
     * Only dashboards attached to this Container App (issue #4727).
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> containerAppId() {
        return Optional.ofNullable(containerAppId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DashboardsListOptions that = (DashboardsListOptions) o;
        return Objects.equals(containerAppId, that.containerAppId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(containerAppId);
    }

    @Override
    public String toString() {
        return "DashboardsListOptions{" + "containerAppId=" + containerAppId + "}";
    }

    /** Builds {@link DashboardsListOptions}. */
    public static final class Builder {
        private UUID containerAppId;

        private Builder() {}

        /**
         * Only dashboards attached to this Container App (issue #4727).
         *
         * @param containerAppId the value, null to leave it out
         * @return this builder
         */
        public Builder containerAppId(UUID containerAppId) {
            this.containerAppId = containerAppId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public DashboardsListOptions build() {
            return new DashboardsListOptions(this);
        }
    }
}
