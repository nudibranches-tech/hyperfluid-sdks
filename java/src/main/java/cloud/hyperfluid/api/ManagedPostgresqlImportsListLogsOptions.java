// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listLogs}, immutable: build them with {@link #builder()}. */
public final class ManagedPostgresqlImportsListLogsOptions {
    private final Long tailLines;

    private ManagedPostgresqlImportsListLogsOptions(Builder builder) {
        this.tailLines = builder.tailLines;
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
    public static ManagedPostgresqlImportsListLogsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.tailLines = tailLines;
        return builder;
    }

    /**
     * Number of trailing lines to return per container (default 500, at most 5000).
     *
     * @return the value, empty when unset
     */
    public Optional<Long> tailLines() {
        return Optional.ofNullable(tailLines);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ManagedPostgresqlImportsListLogsOptions that = (ManagedPostgresqlImportsListLogsOptions) o;
        return Objects.equals(tailLines, that.tailLines);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tailLines);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlImportsListLogsOptions{" + "tailLines=" + tailLines + "}";
    }

    /** Builds {@link ManagedPostgresqlImportsListLogsOptions}. */
    public static final class Builder {
        private Long tailLines;

        private Builder() {}

        /**
         * Number of trailing lines to return per container (default 500, at most 5000).
         *
         * @param tailLines the value, null to leave it out
         * @return this builder
         */
        public Builder tailLines(Long tailLines) {
            this.tailLines = tailLines;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ManagedPostgresqlImportsListLogsOptions build() {
            return new ManagedPostgresqlImportsListLogsOptions(this);
        }
    }
}
