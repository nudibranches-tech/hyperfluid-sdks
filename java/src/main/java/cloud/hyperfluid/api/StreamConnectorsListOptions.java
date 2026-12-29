// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class StreamConnectorsListOptions {
    private final Long page;
    private final Long limit;
    private final UUID kafkaServiceId;

    private StreamConnectorsListOptions(Builder builder) {
        this.page = builder.page;
        this.limit = builder.limit;
        this.kafkaServiceId = builder.kafkaServiceId;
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
    public static StreamConnectorsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.page = page;
        builder.limit = limit;
        builder.kafkaServiceId = kafkaServiceId;
        return builder;
    }

    /**
     * The {@code page} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> page() {
        return Optional.ofNullable(page);
    }

    /**
     * The {@code limit} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Only the connectors of this Kafka cluster.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> kafkaServiceId() {
        return Optional.ofNullable(kafkaServiceId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        StreamConnectorsListOptions that = (StreamConnectorsListOptions) o;
        return Objects.equals(page, that.page)
                && Objects.equals(limit, that.limit)
                && Objects.equals(kafkaServiceId, that.kafkaServiceId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, limit, kafkaServiceId);
    }

    @Override
    public String toString() {
        return "StreamConnectorsListOptions{"
                + "page="
                + page
                + ", limit="
                + limit
                + ", kafkaServiceId="
                + kafkaServiceId
                + "}";
    }

    /** Builds {@link StreamConnectorsListOptions}. */
    public static final class Builder {
        private Long page;
        private Long limit;
        private UUID kafkaServiceId;

        private Builder() {}

        /**
         * The {@code page} parameter.
         *
         * @param page the value, null to leave it out
         * @return this builder
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * The {@code limit} parameter.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Only the connectors of this Kafka cluster.
         *
         * @param kafkaServiceId the value, null to leave it out
         * @return this builder
         */
        public Builder kafkaServiceId(UUID kafkaServiceId) {
            this.kafkaServiceId = kafkaServiceId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public StreamConnectorsListOptions build() {
            return new StreamConnectorsListOptions(this);
        }
    }
}
