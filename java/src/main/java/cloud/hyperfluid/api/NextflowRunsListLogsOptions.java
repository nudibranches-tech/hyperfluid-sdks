// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listLogs}, immutable: build them with {@link #builder()}. */
public final class NextflowRunsListLogsOptions {
    private final Long tailLines;

    private NextflowRunsListLogsOptions(Builder builder) {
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
    public static NextflowRunsListLogsOptions none() {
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
     * Number of tail lines to start from (default: 200).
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
        NextflowRunsListLogsOptions that = (NextflowRunsListLogsOptions) o;
        return Objects.equals(tailLines, that.tailLines);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tailLines);
    }

    @Override
    public String toString() {
        return "NextflowRunsListLogsOptions{" + "tailLines=" + tailLines + "}";
    }

    /** Builds {@link NextflowRunsListLogsOptions}. */
    public static final class Builder {
        private Long tailLines;

        private Builder() {}

        /**
         * Number of tail lines to start from (default: 200).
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
        public NextflowRunsListLogsOptions build() {
            return new NextflowRunsListLogsOptions(this);
        }
    }
}
