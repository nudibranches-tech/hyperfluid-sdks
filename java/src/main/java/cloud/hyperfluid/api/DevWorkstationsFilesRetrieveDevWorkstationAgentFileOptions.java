// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveDevWorkstationAgentFile}, immutable: build them with {@link
 * #builder()}.
 */
public final class DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions {
    private final String repo;

    private DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions(Builder builder) {
        this.repo = builder.repo;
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
    public static DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.repo = repo;
        return builder;
    }

    /**
     * Clone directory of the repository the path is relative to, as returned by <code>
     * GET /api/dev/workstations/{id}/repositories</code>. Absent = the primary repository, which is
     * what a single-repo workstation always resolves to.
     *
     * @return the value, empty when unset
     */
    public Optional<String> repo() {
        return Optional.ofNullable(repo);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions that =
                (DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions) o;
        return Objects.equals(repo, that.repo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(repo);
    }

    @Override
    public String toString() {
        return "DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions{" + "repo=" + repo + "}";
    }

    /** Builds {@link DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions}. */
    public static final class Builder {
        private String repo;

        private Builder() {}

        /**
         * Clone directory of the repository the path is relative to, as returned by <code>
         * GET /api/dev/workstations/{id}/repositories</code>. Absent = the primary repository,
         * which is what a single-repo workstation always resolves to.
         *
         * @param repo the value, null to leave it out
         * @return this builder
         */
        public Builder repo(String repo) {
            this.repo = repo;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions build() {
            return new DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions(this);
        }
    }
}
