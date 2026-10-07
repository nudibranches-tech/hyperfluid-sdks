// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listOrganizationManagedPostgresqlLogs}, immutable: build them with
 * {@link #builder()}.
 */
public final class ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions {
    private final Long tailLines;
    private final Boolean follow;

    private ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions(Builder builder) {
        this.tailLines = builder.tailLines;
        this.follow = builder.follow;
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
    public static ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.tailLines = tailLines;
        builder.follow = follow;
        return builder;
    }

    /**
     * Number of recent log lines to include before streaming live output. Defaults to 100.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> tailLines() {
        return Optional.ofNullable(tailLines);
    }

    /**
     * Keep streaming after the initial tail. Defaults to true (frontend) — pass false to get a
     * finite response.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> follow() {
        return Optional.ofNullable(follow);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions that =
                (ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions) o;
        return Objects.equals(tailLines, that.tailLines) && Objects.equals(follow, that.follow);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tailLines, follow);
    }

    @Override
    public String toString() {
        return "ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions{"
                + "tailLines="
                + tailLines
                + ", follow="
                + follow
                + "}";
    }

    /** Builds {@link ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions}. */
    public static final class Builder {
        private Long tailLines;
        private Boolean follow;

        private Builder() {}

        /**
         * Number of recent log lines to include before streaming live output. Defaults to 100.
         *
         * @param tailLines the value, null to leave it out
         * @return this builder
         */
        public Builder tailLines(Long tailLines) {
            this.tailLines = tailLines;
            return this;
        }

        /**
         * Keep streaming after the initial tail. Defaults to true (frontend) — pass false to get a
         * finite response.
         *
         * @param follow the value, null to leave it out
         * @return this builder
         */
        public Builder follow(Boolean follow) {
            this.follow = follow;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions build() {
            return new ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions(this);
        }
    }
}
