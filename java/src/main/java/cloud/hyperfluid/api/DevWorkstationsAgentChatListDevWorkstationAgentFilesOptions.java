// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listDevWorkstationAgentFiles}, immutable: build them with {@link
 * #builder()}.
 */
public final class DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions {
    private final String query;
    private final String repo;

    private DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions(Builder builder) {
        this.query = builder.query;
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
    public static DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.query = query;
        builder.repo = repo;
        return builder;
    }

    /**
     * The {@code query} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> query() {
        return Optional.ofNullable(query);
    }

    /**
     * Clone directory of the repository to browse/search, as returned by <code>
     * GET /api/dev/workstations/{id}/repositories</code>. Absent = the primary repository. Returned
     * paths are always relative to THIS repository, so they can be handed straight to the file and
     * git endpoints with the same <code>repo</code>.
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
        DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions that =
                (DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions) o;
        return Objects.equals(query, that.query) && Objects.equals(repo, that.repo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(query, repo);
    }

    @Override
    public String toString() {
        return "DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions{"
                + "query="
                + query
                + ", repo="
                + repo
                + "}";
    }

    /** Builds {@link DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions}. */
    public static final class Builder {
        private String query;
        private String repo;

        private Builder() {}

        /**
         * The {@code query} parameter.
         *
         * @param query the value, null to leave it out
         * @return this builder
         */
        public Builder query(String query) {
            this.query = query;
            return this;
        }

        /**
         * Clone directory of the repository to browse/search, as returned by <code>
         * GET /api/dev/workstations/{id}/repositories</code>. Absent = the primary repository.
         * Returned paths are always relative to THIS repository, so they can be handed straight to
         * the file and git endpoints with the same <code>repo</code>.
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
        public DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions build() {
            return new DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions(this);
        }
    }
}
