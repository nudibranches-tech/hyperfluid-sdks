// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listFlinkDeploymentSavepoints}, immutable: build them with {@link
 * #builder()}.
 */
public final class FlinkSavepointsListFlinkDeploymentSavepointsOptions {
    private final Long page;
    private final Long limit;

    private FlinkSavepointsListFlinkDeploymentSavepointsOptions(Builder builder) {
        this.page = builder.page;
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
    public static FlinkSavepointsListFlinkDeploymentSavepointsOptions none() {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        FlinkSavepointsListFlinkDeploymentSavepointsOptions that =
                (FlinkSavepointsListFlinkDeploymentSavepointsOptions) o;
        return Objects.equals(page, that.page) && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, limit);
    }

    @Override
    public String toString() {
        return "FlinkSavepointsListFlinkDeploymentSavepointsOptions{"
                + "page="
                + page
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link FlinkSavepointsListFlinkDeploymentSavepointsOptions}. */
    public static final class Builder {
        private Long page;
        private Long limit;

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
         * The parameters.
         *
         * @return immutable parameters
         */
        public FlinkSavepointsListFlinkDeploymentSavepointsOptions build() {
            return new FlinkSavepointsListFlinkDeploymentSavepointsOptions(this);
        }
    }
}
