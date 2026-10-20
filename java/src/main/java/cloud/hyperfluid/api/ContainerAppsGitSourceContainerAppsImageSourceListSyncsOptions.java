// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listSyncs}, immutable: build them with {@link #builder()}. */
public final class ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions {
    private final Long limit;
    private final String cursor;

    private ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions(Builder builder) {
        this.limit = builder.limit;
        this.cursor = builder.cursor;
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
    public static ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.limit = limit;
        builder.cursor = cursor;
        return builder;
    }

    /**
     * Page size, 1 to 100 (default 10).
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * <code>next_cursor</code> of the previous page.
     *
     * @return the value, empty when unset
     */
    public Optional<String> cursor() {
        return Optional.ofNullable(cursor);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions that =
                (ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions) o;
        return Objects.equals(limit, that.limit) && Objects.equals(cursor, that.cursor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit, cursor);
    }

    @Override
    public String toString() {
        return "ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions{"
                + "limit="
                + limit
                + ", cursor="
                + cursor
                + "}";
    }

    /** Builds {@link ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions}. */
    public static final class Builder {
        private Long limit;
        private String cursor;

        private Builder() {}

        /**
         * Page size, 1 to 100 (default 10).
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * <code>next_cursor</code> of the previous page.
         *
         * @param cursor the value, null to leave it out
         * @return this builder
         */
        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions build() {
            return new ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions(this);
        }
    }
}
