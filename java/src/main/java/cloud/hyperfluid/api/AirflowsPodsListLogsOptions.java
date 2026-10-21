// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listLogs}, immutable: build them with {@link #builder()}. */
public final class AirflowsPodsListLogsOptions {
    private final Long tailLines;
    private final Boolean previous;
    private final String container;

    private AirflowsPodsListLogsOptions(Builder builder) {
        this.tailLines = builder.tailLines;
        this.previous = builder.previous;
        this.container = builder.container;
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
    public static AirflowsPodsListLogsOptions none() {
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
        builder.previous = previous;
        builder.container = container;
        return builder;
    }

    /**
     * Number of tail lines to start from (default: 100)
     *
     * @return the value, empty when unset
     */
    public Optional<Long> tailLines() {
        return Optional.ofNullable(tailLines);
    }

    /**
     * Read logs from the previous (last terminated) container instance so crash-loop output
     * survives a restart (default: false)
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> previous() {
        return Optional.ofNullable(previous);
    }

    /**
     * Container to read. Defaults to the component's own container (<code>airflow-scheduler</code>
     * and friends, <code>base</code> on a task pod); name one explicitly to read a component pod's
     * <code>dag-sync</code> sidecar or an init container.
     *
     * @return the value, empty when unset
     */
    public Optional<String> container() {
        return Optional.ofNullable(container);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AirflowsPodsListLogsOptions that = (AirflowsPodsListLogsOptions) o;
        return Objects.equals(tailLines, that.tailLines)
                && Objects.equals(previous, that.previous)
                && Objects.equals(container, that.container);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tailLines, previous, container);
    }

    @Override
    public String toString() {
        return "AirflowsPodsListLogsOptions{"
                + "tailLines="
                + tailLines
                + ", previous="
                + previous
                + ", container="
                + container
                + "}";
    }

    /** Builds {@link AirflowsPodsListLogsOptions}. */
    public static final class Builder {
        private Long tailLines;
        private Boolean previous;
        private String container;

        private Builder() {}

        /**
         * Number of tail lines to start from (default: 100)
         *
         * @param tailLines the value, null to leave it out
         * @return this builder
         */
        public Builder tailLines(Long tailLines) {
            this.tailLines = tailLines;
            return this;
        }

        /**
         * Read logs from the previous (last terminated) container instance so crash-loop output
         * survives a restart (default: false)
         *
         * @param previous the value, null to leave it out
         * @return this builder
         */
        public Builder previous(Boolean previous) {
            this.previous = previous;
            return this;
        }

        /**
         * Container to read. Defaults to the component's own container (<code>airflow-scheduler
         * </code> and friends, <code>base</code> on a task pod); name one explicitly to read a
         * component pod's <code>dag-sync</code> sidecar or an init container.
         *
         * @param container the value, null to leave it out
         * @return this builder
         */
        public Builder container(String container) {
            this.container = container;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AirflowsPodsListLogsOptions build() {
            return new AirflowsPodsListLogsOptions(this);
        }
    }
}
