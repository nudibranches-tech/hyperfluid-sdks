// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveTinyQueryResult}, immutable: build them with {@link
 * #builder()}.
 */
public final class PetiteRequeteRetrieveTinyQueryResultOptions {
    private final Long offset;
    private final Long limit;

    private PetiteRequeteRetrieveTinyQueryResultOptions(Builder builder) {
        this.offset = builder.offset;
        this.limit = builder.limit;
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
    public static PetiteRequeteRetrieveTinyQueryResultOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.offset = offset;
        builder.limit = limit;
        return builder;
    }

    /**
     * Row offset (default 0)
     *
     * @return the value, empty when unset
     */
    public Optional<Long> offset() {
        return Optional.ofNullable(offset);
    }

    /**
     * Number of rows (default 500)
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PetiteRequeteRetrieveTinyQueryResultOptions that =
                (PetiteRequeteRetrieveTinyQueryResultOptions) o;
        return Objects.equals(offset, that.offset) && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(offset, limit);
    }

    @Override
    public String toString() {
        return "PetiteRequeteRetrieveTinyQueryResultOptions{"
                + "offset="
                + offset
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link PetiteRequeteRetrieveTinyQueryResultOptions}. */
    public static final class Builder {
        private Long offset;
        private Long limit;

        private Builder() {}

        /**
         * Row offset (default 0)
         *
         * @param offset the value, null to leave it out
         * @return this builder
         */
        public Builder offset(Long offset) {
            this.offset = offset;
            return this;
        }

        /**
         * Number of rows (default 500)
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PetiteRequeteRetrieveTinyQueryResultOptions build() {
            return new PetiteRequeteRetrieveTinyQueryResultOptions(this);
        }
    }
}
