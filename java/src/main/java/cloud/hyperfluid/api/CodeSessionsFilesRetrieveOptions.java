// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieve}, immutable: build them with {@link #builder()}. */
public final class CodeSessionsFilesRetrieveOptions {
    private final String path;
    private final String repository;

    private CodeSessionsFilesRetrieveOptions(Builder builder) {
        this.path = builder.path;
        this.repository = builder.repository;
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
    public static CodeSessionsFilesRetrieveOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.path = path;
        builder.repository = repository;
        return builder;
    }

    /**
     * Path relative to the repository (empty = its root).
     *
     * @return the value, empty when unset
     */
    public Optional<String> path() {
        return Optional.ofNullable(path);
    }

    /**
     * The repository name. Absent = <code>/workspace</code> (every clone, credential files left
     * out) for the owner; the primary clone for anyone else, or, in a scratch session, <code>
     * /workspace</code> without its hidden paths.
     *
     * @return the value, empty when unset
     */
    public Optional<String> repository() {
        return Optional.ofNullable(repository);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CodeSessionsFilesRetrieveOptions that = (CodeSessionsFilesRetrieveOptions) o;
        return Objects.equals(path, that.path) && Objects.equals(repository, that.repository);
    }

    @Override
    public int hashCode() {
        return Objects.hash(path, repository);
    }

    @Override
    public String toString() {
        return "CodeSessionsFilesRetrieveOptions{"
                + "path="
                + path
                + ", repository="
                + repository
                + "}";
    }

    /** Builds {@link CodeSessionsFilesRetrieveOptions}. */
    public static final class Builder {
        private String path;
        private String repository;

        private Builder() {}

        /**
         * Path relative to the repository (empty = its root).
         *
         * @param path the value, null to leave it out
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * The repository name. Absent = <code>/workspace</code> (every clone, credential files left
         * out) for the owner; the primary clone for anyone else, or, in a scratch session, <code>
         * /workspace</code> without its hidden paths.
         *
         * @param repository the value, null to leave it out
         * @return this builder
         */
        public Builder repository(String repository) {
            this.repository = repository;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public CodeSessionsFilesRetrieveOptions build() {
            return new CodeSessionsFilesRetrieveOptions(this);
        }
    }
}
