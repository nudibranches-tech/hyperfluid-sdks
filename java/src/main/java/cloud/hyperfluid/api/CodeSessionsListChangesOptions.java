// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listChanges}, immutable: build them with {@link #builder()}. */
public final class CodeSessionsListChangesOptions {
    private final String repository;

    private CodeSessionsListChangesOptions(Builder builder) {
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
    public static CodeSessionsListChangesOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.repository = repository;
        return builder;
    }

    /**
     * The repository name; absent = the primary (first) one.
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
        CodeSessionsListChangesOptions that = (CodeSessionsListChangesOptions) o;
        return Objects.equals(repository, that.repository);
    }

    @Override
    public int hashCode() {
        return Objects.hash(repository);
    }

    @Override
    public String toString() {
        return "CodeSessionsListChangesOptions{" + "repository=" + repository + "}";
    }

    /** Builds {@link CodeSessionsListChangesOptions}. */
    public static final class Builder {
        private String repository;

        private Builder() {}

        /**
         * The repository name; absent = the primary (first) one.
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
        public CodeSessionsListChangesOptions build() {
            return new CodeSessionsListChangesOptions(this);
        }
    }
}
