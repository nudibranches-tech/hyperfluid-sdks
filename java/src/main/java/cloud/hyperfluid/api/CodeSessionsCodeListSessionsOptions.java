// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.CodeSessionScope;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code codeListSessions}, immutable: build them with {@link #builder()}.
 */
public final class CodeSessionsCodeListSessionsOptions {
    private final CodeSessionScope scope;

    private CodeSessionsCodeListSessionsOptions(Builder builder) {
        this.scope = builder.scope;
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
    public static CodeSessionsCodeListSessionsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.scope = scope;
        return builder;
    }

    /**
     * The {@code scope} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<CodeSessionScope> scope() {
        return Optional.ofNullable(scope);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CodeSessionsCodeListSessionsOptions that = (CodeSessionsCodeListSessionsOptions) o;
        return Objects.equals(scope, that.scope);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scope);
    }

    @Override
    public String toString() {
        return "CodeSessionsCodeListSessionsOptions{" + "scope=" + scope + "}";
    }

    /** Builds {@link CodeSessionsCodeListSessionsOptions}. */
    public static final class Builder {
        private CodeSessionScope scope;

        private Builder() {}

        /**
         * The {@code scope} parameter.
         *
         * @param scope the value, null to leave it out
         * @return this builder
         */
        public Builder scope(CodeSessionScope scope) {
            this.scope = scope;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public CodeSessionsCodeListSessionsOptions build() {
            return new CodeSessionsCodeListSessionsOptions(this);
        }
    }
}
