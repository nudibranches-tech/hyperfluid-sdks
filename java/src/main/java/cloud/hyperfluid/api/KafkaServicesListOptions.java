// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class KafkaServicesListOptions {
    private final Long limit;
    private final Long offset;

    private KafkaServicesListOptions(Builder builder) {
        this.limit = builder.limit;
        this.offset = builder.offset;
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
    public static KafkaServicesListOptions none() {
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
        builder.offset = offset;
        return builder;
    }

    /**
     * Maximum results (default 100).
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Pagination offset (default 0).
     *
     * @return the value, empty when unset
     */
    public Optional<Long> offset() {
        return Optional.ofNullable(offset);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        KafkaServicesListOptions that = (KafkaServicesListOptions) o;
        return Objects.equals(limit, that.limit) && Objects.equals(offset, that.offset);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit, offset);
    }

    @Override
    public String toString() {
        return "KafkaServicesListOptions{" + "limit=" + limit + ", offset=" + offset + "}";
    }

    /** Builds {@link KafkaServicesListOptions}. */
    public static final class Builder {
        private Long limit;
        private Long offset;

        private Builder() {}

        /**
         * Maximum results (default 100).
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Pagination offset (default 0).
         *
         * @param offset the value, null to leave it out
         * @return this builder
         */
        public Builder offset(Long offset) {
            this.offset = offset;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public KafkaServicesListOptions build() {
            return new KafkaServicesListOptions(this);
        }
    }
}
