// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listOrganizationManagedPostgresqlBackups}, immutable: build them
 * with {@link #builder()}.
 */
public final class ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions {
    private final Long page;
    private final Long limit;

    private ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions(
            Builder builder) {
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
    public static ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.page = page;
        builder.limit = limit;
        return builder;
    }

    /**
     * Zero-based page index.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> page() {
        return Optional.ofNullable(page);
    }

    /**
     * Page size (max 50).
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
        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions that =
                (ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions) o;
        return Objects.equals(page, that.page) && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, limit);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions{"
                + "page="
                + page
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions}. */
    public static final class Builder {
        private Long page;
        private Long limit;

        private Builder() {}

        /**
         * Zero-based page index.
         *
         * @param page the value, null to leave it out
         * @return this builder
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * Page size (max 50).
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
        public ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions build() {
            return new ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions(
                    this);
        }
    }
}
