// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code createOrgContextualRestriction}, immutable: build them with {@link
 * #builder()}.
 */
public final class SecurityCreateOrgContextualRestrictionOptions {
    private final UUID dataDockId;

    private SecurityCreateOrgContextualRestrictionOptions(Builder builder) {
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
    public static SecurityCreateOrgContextualRestrictionOptions none() {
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
     * DataDock ID (optional for org-level)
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
        SecurityCreateOrgContextualRestrictionOptions that =
                (SecurityCreateOrgContextualRestrictionOptions) o;
        return Objects.equals(dataDockId, that.dataDockId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataDockId);
    }

    @Override
    public String toString() {
        return "SecurityCreateOrgContextualRestrictionOptions{" + "dataDockId=" + dataDockId + "}";
    }

    /** Builds {@link SecurityCreateOrgContextualRestrictionOptions}. */
    public static final class Builder {
        private UUID dataDockId;

        private Builder() {}

        /**
         * DataDock ID (optional for org-level)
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
        public SecurityCreateOrgContextualRestrictionOptions build() {
            return new SecurityCreateOrgContextualRestrictionOptions(this);
        }
    }
}
