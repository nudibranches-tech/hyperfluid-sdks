// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listOperationResults}, immutable: build them with {@link
 * #builder()}.
 */
public final class FlinkSqlSessionsListOperationResultsOptions {
    private final String token;

    private FlinkSqlSessionsListOperationResultsOptions(Builder builder) {
        this.token = builder.token;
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
    public static FlinkSqlSessionsListOperationResultsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.token = token;
        return builder;
    }

    /**
     * The <code>next_token</code> of the previous page; absent for the first.
     *
     * @return the value, empty when unset
     */
    public Optional<String> token() {
        return Optional.ofNullable(token);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        FlinkSqlSessionsListOperationResultsOptions that =
                (FlinkSqlSessionsListOperationResultsOptions) o;
        return Objects.equals(token, that.token);
    }

    @Override
    public int hashCode() {
        return Objects.hash(token);
    }

    @Override
    public String toString() {
        return "FlinkSqlSessionsListOperationResultsOptions{" + "token=" + token + "}";
    }

    /** Builds {@link FlinkSqlSessionsListOperationResultsOptions}. */
    public static final class Builder {
        private String token;

        private Builder() {}

        /**
         * The <code>next_token</code> of the previous page; absent for the first.
         *
         * @param token the value, null to leave it out
         * @return this builder
         */
        public Builder token(String token) {
            this.token = token;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public FlinkSqlSessionsListOperationResultsOptions build() {
            return new FlinkSqlSessionsListOperationResultsOptions(this);
        }
    }
}
