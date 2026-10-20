// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listHistory}, immutable: build them with {@link #builder()}. */
public final class AtlasEntriesListHistoryOptions {
    private final Long before;

    private AtlasEntriesListHistoryOptions(Builder builder) {
        this.before = builder.before;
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
    public static AtlasEntriesListHistoryOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.before = before;
        return builder;
    }

    /**
     * The {@code before} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> before() {
        return Optional.ofNullable(before);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AtlasEntriesListHistoryOptions that = (AtlasEntriesListHistoryOptions) o;
        return Objects.equals(before, that.before);
    }

    @Override
    public int hashCode() {
        return Objects.hash(before);
    }

    @Override
    public String toString() {
        return "AtlasEntriesListHistoryOptions{" + "before=" + before + "}";
    }

    /** Builds {@link AtlasEntriesListHistoryOptions}. */
    public static final class Builder {
        private Long before;

        private Builder() {}

        /**
         * The {@code before} parameter.
         *
         * @param before the value, null to leave it out
         * @return this builder
         */
        public Builder before(Long before) {
            this.before = before;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AtlasEntriesListHistoryOptions build() {
            return new AtlasEntriesListHistoryOptions(this);
        }
    }
}
