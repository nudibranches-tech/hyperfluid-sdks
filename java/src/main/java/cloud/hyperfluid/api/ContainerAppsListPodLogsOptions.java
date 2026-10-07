// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listPodLogs}, immutable: build them with {@link #builder()}. */
public final class ContainerAppsListPodLogsOptions {
    private final Long tailLines;
    private final Boolean previous;

    private ContainerAppsListPodLogsOptions(Builder builder) {
        this.tailLines = builder.tailLines;
        this.previous = builder.previous;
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
    public static ContainerAppsListPodLogsOptions none() {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ContainerAppsListPodLogsOptions that = (ContainerAppsListPodLogsOptions) o;
        return Objects.equals(tailLines, that.tailLines) && Objects.equals(previous, that.previous);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tailLines, previous);
    }

    @Override
    public String toString() {
        return "ContainerAppsListPodLogsOptions{"
                + "tailLines="
                + tailLines
                + ", previous="
                + previous
                + "}";
    }

    /** Builds {@link ContainerAppsListPodLogsOptions}. */
    public static final class Builder {
        private Long tailLines;
        private Boolean previous;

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
         * The parameters.
         *
         * @return immutable parameters
         */
        public ContainerAppsListPodLogsOptions build() {
            return new ContainerAppsListPodLogsOptions(this);
        }
    }
}
