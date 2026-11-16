// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code delete}, immutable: build them with {@link #builder()}. */
public final class DevWorkstationsFilesFileDeleteOptions {
    private final String repo;

    private DevWorkstationsFilesFileDeleteOptions(Builder builder) {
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
    public static DevWorkstationsFilesFileDeleteOptions none() {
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
        DevWorkstationsFilesFileDeleteOptions that = (DevWorkstationsFilesFileDeleteOptions) o;
        return Objects.equals(repo, that.repo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(repo);
    }

    @Override
    public String toString() {
        return "DevWorkstationsFilesFileDeleteOptions{" + "repo=" + repo + "}";
    }

    /** Builds {@link DevWorkstationsFilesFileDeleteOptions}. */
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
        public DevWorkstationsFilesFileDeleteOptions build() {
            return new DevWorkstationsFilesFileDeleteOptions(this);
        }
    }
}
