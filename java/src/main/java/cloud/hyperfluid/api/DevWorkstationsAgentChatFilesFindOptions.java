// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code find}, immutable: build them with {@link #builder()}. */
public final class DevWorkstationsAgentChatFilesFindOptions {
    private final String repo;
    private final Integer limit;

    private DevWorkstationsAgentChatFilesFindOptions(Builder builder) {
        this.repo = builder.repo;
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
    public static DevWorkstationsAgentChatFilesFindOptions none() {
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
        builder.limit = limit;
        return builder;
    }

    /**
     * Clone directory of the repository to search, as returned by <code>
     * GET /api/dev/workstations/{id}/repositories</code>. Absent = the primary one.
     *
     * @return the value, empty when unset
     */
    public Optional<String> repo() {
        return Optional.ofNullable(repo);
    }

    /**
     * Most matches to return: 200 by default, 500 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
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
        DevWorkstationsAgentChatFilesFindOptions that =
                (DevWorkstationsAgentChatFilesFindOptions) o;
        return Objects.equals(repo, that.repo) && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(repo, limit);
    }

    @Override
    public String toString() {
        return "DevWorkstationsAgentChatFilesFindOptions{"
                + "repo="
                + repo
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link DevWorkstationsAgentChatFilesFindOptions}. */
    public static final class Builder {
        private String repo;
        private Integer limit;

        private Builder() {}

        /**
         * Clone directory of the repository to search, as returned by <code>
         * GET /api/dev/workstations/{id}/repositories</code>. Absent = the primary one.
         *
         * @param repo the value, null to leave it out
         * @return this builder
         */
        public Builder repo(String repo) {
            this.repo = repo;
            return this;
        }

        /**
         * Most matches to return: 200 by default, 500 at most.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public DevWorkstationsAgentChatFilesFindOptions build() {
            return new DevWorkstationsAgentChatFilesFindOptions(this);
        }
    }
}
