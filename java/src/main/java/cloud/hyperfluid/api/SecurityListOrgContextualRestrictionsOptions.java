// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code listOrgContextualRestrictions}, immutable: build them with {@link
 * #builder()}.
 */
public final class SecurityListOrgContextualRestrictionsOptions {
    private final UUID dataDockId;

    private SecurityListOrgContextualRestrictionsOptions(Builder builder) {
        this.dataDockId = builder.dataDockId;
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
    public static SecurityListOrgContextualRestrictionsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.dataDockId = dataDockId;
        return builder;
    }

    /**
     * Filter by DataDock ID
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> dataDockId() {
        return Optional.ofNullable(dataDockId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SecurityListOrgContextualRestrictionsOptions that =
                (SecurityListOrgContextualRestrictionsOptions) o;
        return Objects.equals(dataDockId, that.dataDockId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataDockId);
    }

    @Override
    public String toString() {
        return "SecurityListOrgContextualRestrictionsOptions{" + "dataDockId=" + dataDockId + "}";
    }

    /** Builds {@link SecurityListOrgContextualRestrictionsOptions}. */
    public static final class Builder {
        private UUID dataDockId;

        private Builder() {}

        /**
         * Filter by DataDock ID
         *
         * @param dataDockId the value, null to leave it out
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public SecurityListOrgContextualRestrictionsOptions build() {
            return new SecurityListOrgContextualRestrictionsOptions(this);
        }
    }
}
