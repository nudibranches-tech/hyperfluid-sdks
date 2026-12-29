// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class KafkaTopicsLiveTopicsListOptions {
    private final Long page;
    private final Long limit;
    private final String search;
    private final Boolean includeInternal;

    private KafkaTopicsLiveTopicsListOptions(Builder builder) {
        this.page = builder.page;
        this.limit = builder.limit;
        this.search = builder.search;
        this.includeInternal = builder.includeInternal;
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
    public static KafkaTopicsLiveTopicsListOptions none() {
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
        builder.includeInternal = includeInternal;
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
     * The {@code search} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    /**
     * Lists the platform's reserved topics too (always <code>internal: true</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> includeInternal() {
        return Optional.ofNullable(includeInternal);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        KafkaTopicsLiveTopicsListOptions that = (KafkaTopicsLiveTopicsListOptions) o;
        return Objects.equals(page, that.page)
                && Objects.equals(limit, that.limit)
                && Objects.equals(search, that.search)
                && Objects.equals(includeInternal, that.includeInternal);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, limit, search, includeInternal);
    }

    @Override
    public String toString() {
        return "KafkaTopicsLiveTopicsListOptions{"
                + "page="
                + page
                + ", limit="
                + limit
                + ", search="
                + search
                + ", includeInternal="
                + includeInternal
                + "}";
    }

    /** Builds {@link KafkaTopicsLiveTopicsListOptions}. */
    public static final class Builder {
        private Long page;
        private Long limit;
        private String search;
        private Boolean includeInternal;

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
         * The {@code search} parameter.
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * Lists the platform's reserved topics too (always <code>internal: true</code>).
         *
         * @param includeInternal the value, null to leave it out
         * @return this builder
         */
        public Builder includeInternal(Boolean includeInternal) {
            this.includeInternal = includeInternal;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public KafkaTopicsLiveTopicsListOptions build() {
            return new KafkaTopicsLiveTopicsListOptions(this);
        }
    }
}
