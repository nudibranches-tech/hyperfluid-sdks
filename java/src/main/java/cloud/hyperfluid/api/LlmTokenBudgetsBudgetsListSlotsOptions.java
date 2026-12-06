// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listSlots}, immutable: build them with {@link #builder()}. */
public final class LlmTokenBudgetsBudgetsListSlotsOptions {
    private final String scope;

    private LlmTokenBudgetsBudgetsListSlotsOptions(Builder builder) {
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
    public static LlmTokenBudgetsBudgetsListSlotsOptions none() {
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
     * Only this scope (<code>api_key</code>, <code>environment_model</code>, <code>environment
     * </code>, <code>model</code>, <code>organization</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<String> scope() {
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
        LlmTokenBudgetsBudgetsListSlotsOptions that = (LlmTokenBudgetsBudgetsListSlotsOptions) o;
        return Objects.equals(scope, that.scope);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scope);
    }

    @Override
    public String toString() {
        return "LlmTokenBudgetsBudgetsListSlotsOptions{" + "scope=" + scope + "}";
    }

    /** Builds {@link LlmTokenBudgetsBudgetsListSlotsOptions}. */
    public static final class Builder {
        private String scope;

        private Builder() {}

        /**
         * Only this scope (<code>api_key</code>, <code>environment_model</code>, <code>environment
         * </code>, <code>model</code>, <code>organization</code>).
         *
         * @param scope the value, null to leave it out
         * @return this builder
         */
        public Builder scope(String scope) {
            this.scope = scope;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public LlmTokenBudgetsBudgetsListSlotsOptions build() {
            return new LlmTokenBudgetsBudgetsListSlotsOptions(this);
        }
    }
}
