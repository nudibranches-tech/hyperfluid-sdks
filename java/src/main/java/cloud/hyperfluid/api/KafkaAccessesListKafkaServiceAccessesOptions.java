// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code listKafkaServiceAccesses}, immutable: build them with {@link
 * #builder()}.
 */
public final class KafkaAccessesListKafkaServiceAccessesOptions {
    private final Long page;
    private final Long limit;
    private final String search;
    private final UUID clientId;

    private KafkaAccessesListKafkaServiceAccessesOptions(Builder builder) {
        this.page = builder.page;
        this.limit = builder.limit;
        this.search = builder.search;
        this.clientId = builder.clientId;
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
    public static KafkaAccessesListKafkaServiceAccessesOptions none() {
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
        builder.search = search;
        builder.clientId = clientId;
        return builder;
    }

    /**
     * Zero-based page (default 0).
     *
     * @return the value, empty when unset
     */
    public Optional<Long> page() {
        return Optional.ofNullable(page);
    }

    /**
     * Page size, 1 to 200 (default 50).
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Case-insensitive match on the access name.
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    /**
     * Only the accesses of this client.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> clientId() {
        return Optional.ofNullable(clientId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        KafkaAccessesListKafkaServiceAccessesOptions that =
                (KafkaAccessesListKafkaServiceAccessesOptions) o;
        return Objects.equals(page, that.page)
                && Objects.equals(limit, that.limit)
                && Objects.equals(search, that.search)
                && Objects.equals(clientId, that.clientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, limit, search, clientId);
    }

    @Override
    public String toString() {
        return "KafkaAccessesListKafkaServiceAccessesOptions{"
                + "page="
                + page
                + ", limit="
                + limit
                + ", search="
                + search
                + ", clientId="
                + clientId
                + "}";
    }

    /** Builds {@link KafkaAccessesListKafkaServiceAccessesOptions}. */
    public static final class Builder {
        private Long page;
        private Long limit;
        private String search;
        private UUID clientId;

        private Builder() {}

        /**
         * Zero-based page (default 0).
         *
         * @param page the value, null to leave it out
         * @return this builder
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * Page size, 1 to 200 (default 50).
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Case-insensitive match on the access name.
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * Only the accesses of this client.
         *
         * @param clientId the value, null to leave it out
         * @return this builder
         */
        public Builder clientId(UUID clientId) {
            this.clientId = clientId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public KafkaAccessesListKafkaServiceAccessesOptions build() {
            return new KafkaAccessesListKafkaServiceAccessesOptions(this);
        }
    }
}
