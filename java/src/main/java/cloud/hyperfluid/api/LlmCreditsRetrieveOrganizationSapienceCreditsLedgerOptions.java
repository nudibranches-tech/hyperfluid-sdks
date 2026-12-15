// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.CreditLedgerSort;
import cloud.hyperfluid.models.SortDir;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveOrganizationSapienceCreditsLedger}, immutable: build them
 * with {@link #builder()}.
 */
public final class LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions {
    private final Long limit;
    private final Long offset;
    private final CreditLedgerSort sort;
    private final SortDir dir;

    private LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions(Builder builder) {
        this.limit = builder.limit;
        this.offset = builder.offset;
        this.sort = builder.sort;
        this.dir = builder.dir;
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
    public static LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions none() {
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
        builder.sort = sort;
        builder.dir = dir;
        return builder;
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
     * The {@code offset} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> offset() {
        return Optional.ofNullable(offset);
    }

    /**
     * Column to order by. Absent keeps the default, newest line first (<code>created_at</code>
     * descending).
     *
     * @return the value, empty when unset
     */
    public Optional<CreditLedgerSort> sort() {
        return Optional.ofNullable(sort);
    }

    /**
     * Sort direction; ignored when <code>sort</code> is absent. Defaults to <code>asc</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<SortDir> dir() {
        return Optional.ofNullable(dir);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions that =
                (LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions) o;
        return Objects.equals(limit, that.limit)
                && Objects.equals(offset, that.offset)
                && Objects.equals(sort, that.sort)
                && Objects.equals(dir, that.dir);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit, offset, sort, dir);
    }

    @Override
    public String toString() {
        return "LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions{"
                + "limit="
                + limit
                + ", offset="
                + offset
                + ", sort="
                + sort
                + ", dir="
                + dir
                + "}";
    }

    /** Builds {@link LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions}. */
    public static final class Builder {
        private Long limit;
        private Long offset;
        private CreditLedgerSort sort;
        private SortDir dir;

        private Builder() {}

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
         * The {@code offset} parameter.
         *
         * @param offset the value, null to leave it out
         * @return this builder
         */
        public Builder offset(Long offset) {
            this.offset = offset;
            return this;
        }

        /**
         * Column to order by. Absent keeps the default, newest line first (<code>created_at</code>
         * descending).
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(CreditLedgerSort sort) {
            this.sort = sort;
            return this;
        }

        /**
         * Sort direction; ignored when <code>sort</code> is absent. Defaults to <code>asc</code>.
         *
         * @param dir the value, null to leave it out
         * @return this builder
         */
        public Builder dir(SortDir dir) {
            this.dir = dir;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions build() {
            return new LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions(this);
        }
    }
}
