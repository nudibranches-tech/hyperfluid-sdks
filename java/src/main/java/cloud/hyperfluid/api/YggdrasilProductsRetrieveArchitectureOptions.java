// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code retrieveArchitecture}, immutable: build them with {@link
 * #builder()}.
 */
public final class YggdrasilProductsRetrieveArchitectureOptions {
    private final Integer version;
    private final UUID change;

    private YggdrasilProductsRetrieveArchitectureOptions(Builder builder) {
        this.version = builder.version;
        this.change = builder.change;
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
    public static YggdrasilProductsRetrieveArchitectureOptions none() {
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
        builder.change = change;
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
     * A Change: its architecture once applied, beside the one it started from.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> change() {
        return Optional.ofNullable(change);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        YggdrasilProductsRetrieveArchitectureOptions that =
                (YggdrasilProductsRetrieveArchitectureOptions) o;
        return Objects.equals(version, that.version) && Objects.equals(change, that.change);
    }

    @Override
    public int hashCode() {
        return Objects.hash(version, change);
    }

    @Override
    public String toString() {
        return "YggdrasilProductsRetrieveArchitectureOptions{"
                + "version="
                + version
                + ", change="
                + change
                + "}";
    }

    /** Builds {@link YggdrasilProductsRetrieveArchitectureOptions}. */
    public static final class Builder {
        private Integer version;
        private UUID change;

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
         * A Change: its architecture once applied, beside the one it started from.
         *
         * @param change the value, null to leave it out
         * @return this builder
         */
        public Builder change(UUID change) {
            this.change = change;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public YggdrasilProductsRetrieveArchitectureOptions build() {
            return new YggdrasilProductsRetrieveArchitectureOptions(this);
        }
    }
}
