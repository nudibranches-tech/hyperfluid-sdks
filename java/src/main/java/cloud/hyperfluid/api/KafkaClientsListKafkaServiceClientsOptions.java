// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listKafkaServiceClients}, immutable: build them with {@link
 * #builder()}.
 */
public final class KafkaClientsListKafkaServiceClientsOptions {
    private final Long page;
    private final Long limit;
    private final String search;

    private KafkaClientsListKafkaServiceClientsOptions(Builder builder) {
        this.page = builder.page;
        this.limit = builder.limit;
        this.search = builder.search;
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
    public static KafkaClientsListKafkaServiceClientsOptions none() {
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
     * Case-insensitive match on the client name.
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        KafkaClientsListKafkaServiceClientsOptions that =
                (KafkaClientsListKafkaServiceClientsOptions) o;
        return Objects.equals(page, that.page)
                && Objects.equals(limit, that.limit)
                && Objects.equals(search, that.search);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, limit, search);
    }

    @Override
    public String toString() {
        return "KafkaClientsListKafkaServiceClientsOptions{"
                + "page="
                + page
                + ", limit="
                + limit
                + ", search="
                + search
                + "}";
    }

    /** Builds {@link KafkaClientsListKafkaServiceClientsOptions}. */
    public static final class Builder {
        private Long page;
        private Long limit;
        private String search;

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
         * Case-insensitive match on the client name.
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public KafkaClientsListKafkaServiceClientsOptions build() {
            return new KafkaClientsListKafkaServiceClientsOptions(this);
        }
    }
}
