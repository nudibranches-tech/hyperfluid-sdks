// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.CodeSessionScope;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code codeListOrganizationSessions}, immutable: build them with {@link
 * #builder()}.
 */
public final class CodeSessionsCodeListOrganizationSessionsOptions {
    private final CodeSessionScope scope;

    private CodeSessionsCodeListOrganizationSessionsOptions(Builder builder) {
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
    public static CodeSessionsCodeListOrganizationSessionsOptions none() {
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
        CodeSessionsCodeListOrganizationSessionsOptions that =
                (CodeSessionsCodeListOrganizationSessionsOptions) o;
        return Objects.equals(scope, that.scope);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scope);
    }

    @Override
    public String toString() {
        return "CodeSessionsCodeListOrganizationSessionsOptions{" + "scope=" + scope + "}";
    }

    /** Builds {@link CodeSessionsCodeListOrganizationSessionsOptions}. */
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
        public CodeSessionsCodeListOrganizationSessionsOptions build() {
            return new CodeSessionsCodeListOrganizationSessionsOptions(this);
        }
    }
}
