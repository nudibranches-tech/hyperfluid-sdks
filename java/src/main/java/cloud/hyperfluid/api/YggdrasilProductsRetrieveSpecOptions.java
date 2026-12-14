// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code retrieveSpec}, immutable: build them with {@link #builder()}. */
public final class YggdrasilProductsRetrieveSpecOptions {
    private final Integer version;
    private final UUID changeId;

    private YggdrasilProductsRetrieveSpecOptions(Builder builder) {
        this.version = builder.version;
        this.changeId = builder.changeId;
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
    public static YggdrasilProductsRetrieveSpecOptions none() {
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
        builder.changeId = changeId;
        return builder;
    }

    /**
     * A recorded version of <code>main</code>; the head by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> version() {
        return Optional.ofNullable(version);
    }

    /**
     * The open Change whose branch to read instead of <code>main</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> changeId() {
        return Optional.ofNullable(changeId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        YggdrasilProductsRetrieveSpecOptions that = (YggdrasilProductsRetrieveSpecOptions) o;
        return Objects.equals(version, that.version) && Objects.equals(changeId, that.changeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(version, changeId);
    }

    @Override
    public String toString() {
        return "YggdrasilProductsRetrieveSpecOptions{"
                + "version="
                + version
                + ", changeId="
                + changeId
                + "}";
    }

    /** Builds {@link YggdrasilProductsRetrieveSpecOptions}. */
    public static final class Builder {
        private Integer version;
        private UUID changeId;

        private Builder() {}

        /**
         * A recorded version of <code>main</code>; the head by default.
         *
         * @param version the value, null to leave it out
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = version;
            return this;
        }

        /**
         * The open Change whose branch to read instead of <code>main</code>.
         *
         * @param changeId the value, null to leave it out
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = changeId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public YggdrasilProductsRetrieveSpecOptions build() {
            return new YggdrasilProductsRetrieveSpecOptions(this);
        }
    }
}
