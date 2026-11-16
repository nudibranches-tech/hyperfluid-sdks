// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code upload}, immutable: build them with {@link #builder()}. */
public final class DevWorkstationsFilesFileUploadOptions {
    private final String repo;
    private final Boolean overwrite;

    private DevWorkstationsFilesFileUploadOptions(Builder builder) {
        this.repo = builder.repo;
        this.overwrite = builder.overwrite;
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
    public static DevWorkstationsFilesFileUploadOptions none() {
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
        builder.overwrite = overwrite;
        return builder;
    }

    /**
     * Clone directory <code>path</code> is relative to. Absent = the primary repository.
     *
     * @return the value, empty when unset
     */
    public Optional<String> repo() {
        return Optional.ofNullable(repo);
    }

    /**
     * Replace the file when one is already there. Off by default: anything at <code>path</code> is
     * then a 409.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> overwrite() {
        return Optional.ofNullable(overwrite);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DevWorkstationsFilesFileUploadOptions that = (DevWorkstationsFilesFileUploadOptions) o;
        return Objects.equals(repo, that.repo) && Objects.equals(overwrite, that.overwrite);
    }

    @Override
    public int hashCode() {
        return Objects.hash(repo, overwrite);
    }

    @Override
    public String toString() {
        return "DevWorkstationsFilesFileUploadOptions{"
                + "repo="
                + repo
                + ", overwrite="
                + overwrite
                + "}";
    }

    /** Builds {@link DevWorkstationsFilesFileUploadOptions}. */
    public static final class Builder {
        private String repo;
        private Boolean overwrite;

        private Builder() {}

        /**
         * Clone directory <code>path</code> is relative to. Absent = the primary repository.
         *
         * @param repo the value, null to leave it out
         * @return this builder
         */
        public Builder repo(String repo) {
            this.repo = repo;
            return this;
        }

        /**
         * Replace the file when one is already there. Off by default: anything at <code>path</code>
         * is then a 409.
         *
         * @param overwrite the value, null to leave it out
         * @return this builder
         */
        public Builder overwrite(Boolean overwrite) {
            this.overwrite = overwrite;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public DevWorkstationsFilesFileUploadOptions build() {
            return new DevWorkstationsFilesFileUploadOptions(this);
        }
    }
}
