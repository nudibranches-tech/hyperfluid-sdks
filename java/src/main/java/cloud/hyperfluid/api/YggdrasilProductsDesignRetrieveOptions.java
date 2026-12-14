// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code retrieve}, immutable: build them with {@link #builder()}. */
public final class YggdrasilProductsDesignRetrieveOptions {
    private final Integer version;
    private final UUID release;

    private YggdrasilProductsDesignRetrieveOptions(Builder builder) {
        this.version = builder.version;
        this.release = builder.release;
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
    public static YggdrasilProductsDesignRetrieveOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.version = version;
        builder.release = release;
        return builder;
    }

    /**
     * A recorded Spec version of <code>main</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> version() {
        return Optional.ofNullable(version);
    }

    /**
     * A release; wins over <code>version</code>. Neither: the release in Production, else on
     * Staging, else the head of <code>main</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> release() {
        return Optional.ofNullable(release);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        YggdrasilProductsDesignRetrieveOptions that = (YggdrasilProductsDesignRetrieveOptions) o;
        return Objects.equals(version, that.version) && Objects.equals(release, that.release);
    }

    @Override
    public int hashCode() {
        return Objects.hash(version, release);
    }

    @Override
    public String toString() {
        return "YggdrasilProductsDesignRetrieveOptions{"
                + "version="
                + version
                + ", release="
                + release
                + "}";
    }

    /** Builds {@link YggdrasilProductsDesignRetrieveOptions}. */
    public static final class Builder {
        private Integer version;
        private UUID release;

        private Builder() {}

        /**
         * A recorded Spec version of <code>main</code>.
         *
         * @param version the value, null to leave it out
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = version;
            return this;
        }

        /**
         * A release; wins over <code>version</code>. Neither: the release in Production, else on
         * Staging, else the head of <code>main</code>.
         *
         * @param release the value, null to leave it out
         * @return this builder
         */
        public Builder release(UUID release) {
            this.release = release;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public YggdrasilProductsDesignRetrieveOptions build() {
            return new YggdrasilProductsDesignRetrieveOptions(this);
        }
    }
}
