// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code delete}, immutable: build them with {@link #builder()}. */
public final class BucketsDeleteOptions {
    private final Boolean deleteContents;

    private BucketsDeleteOptions(Builder builder) {
        this.deleteContents = builder.deleteContents;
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
    public static BucketsDeleteOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.deleteContents = deleteContents;
        return builder;
    }

    /**
     * Also delete everything the bucket holds: every object, previous version, delete marker and
     * unfinished upload. Without it, the bucket is deleted only when it is empty. A bucket under
     * Object Lock is never emptied, whatever this says.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> deleteContents() {
        return Optional.ofNullable(deleteContents);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BucketsDeleteOptions that = (BucketsDeleteOptions) o;
        return Objects.equals(deleteContents, that.deleteContents);
    }

    @Override
    public int hashCode() {
        return Objects.hash(deleteContents);
    }

    @Override
    public String toString() {
        return "BucketsDeleteOptions{" + "deleteContents=" + deleteContents + "}";
    }

    /** Builds {@link BucketsDeleteOptions}. */
    public static final class Builder {
        private Boolean deleteContents;

        private Builder() {}

        /**
         * Also delete everything the bucket holds: every object, previous version, delete marker
         * and unfinished upload. Without it, the bucket is deleted only when it is empty. A bucket
         * under Object Lock is never emptied, whatever this says.
         *
         * @param deleteContents the value, null to leave it out
         * @return this builder
         */
        public Builder deleteContents(Boolean deleteContents) {
            this.deleteContents = deleteContents;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public BucketsDeleteOptions build() {
            return new BucketsDeleteOptions(this);
        }
    }
}
