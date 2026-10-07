// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code agentGitCheckoutDevWorkstation}, immutable: build them with {@link
 * #builder()}.
 */
public final class DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions {
    private final String repo;

    private DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions(Builder builder) {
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
    public static DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions none() {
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
     * Clone directory under <code>/workspace</code>, as returned by <code>
     * GET /api/dev/workstations/{id}/repositories</code>.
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
        DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions that =
                (DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions) o;
        return Objects.equals(repo, that.repo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(repo);
    }

    @Override
    public String toString() {
        return "DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions{" + "repo=" + repo + "}";
    }

    /** Builds {@link DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions}. */
    public static final class Builder {
        private String repo;

        private Builder() {}

        /**
         * Clone directory under <code>/workspace</code>, as returned by <code>
         * GET /api/dev/workstations/{id}/repositories</code>.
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
        public DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions build() {
            return new DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions(this);
        }
    }
}
