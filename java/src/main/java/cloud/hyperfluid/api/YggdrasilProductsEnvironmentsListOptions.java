// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class YggdrasilProductsEnvironmentsListOptions {
    private final UUID releaseId;

    private YggdrasilProductsEnvironmentsListOptions(Builder builder) {
        this.releaseId = builder.releaseId;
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
    public static YggdrasilProductsEnvironmentsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.releaseId = releaseId;
        return builder;
    }

    /**
     * A Release: adds what pinning it does to each environment.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> releaseId() {
        return Optional.ofNullable(releaseId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        YggdrasilProductsEnvironmentsListOptions that =
                (YggdrasilProductsEnvironmentsListOptions) o;
        return Objects.equals(releaseId, that.releaseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(releaseId);
    }

    @Override
    public String toString() {
        return "YggdrasilProductsEnvironmentsListOptions{" + "releaseId=" + releaseId + "}";
    }

    /** Builds {@link YggdrasilProductsEnvironmentsListOptions}. */
    public static final class Builder {
        private UUID releaseId;

        private Builder() {}

        /**
         * A Release: adds what pinning it does to each environment.
         *
         * @param releaseId the value, null to leave it out
         * @return this builder
         */
        public Builder releaseId(UUID releaseId) {
            this.releaseId = releaseId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public YggdrasilProductsEnvironmentsListOptions build() {
            return new YggdrasilProductsEnvironmentsListOptions(this);
        }
    }
}
