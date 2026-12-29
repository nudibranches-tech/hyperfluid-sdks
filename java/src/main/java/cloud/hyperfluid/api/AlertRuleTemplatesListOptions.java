// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.ResourceKind;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class AlertRuleTemplatesListOptions {
    private final ResourceKind resourceKind;

    private AlertRuleTemplatesListOptions(Builder builder) {
        this.resourceKind = builder.resourceKind;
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
    public static AlertRuleTemplatesListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.resourceKind = resourceKind;
        return builder;
    }

    /**
     * Only the templates of this resource kind.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceKind> resourceKind() {
        return Optional.ofNullable(resourceKind);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AlertRuleTemplatesListOptions that = (AlertRuleTemplatesListOptions) o;
        return Objects.equals(resourceKind, that.resourceKind);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resourceKind);
    }

    @Override
    public String toString() {
        return "AlertRuleTemplatesListOptions{" + "resourceKind=" + resourceKind + "}";
    }

    /** Builds {@link AlertRuleTemplatesListOptions}. */
    public static final class Builder {
        private ResourceKind resourceKind;

        private Builder() {}

        /**
         * Only the templates of this resource kind.
         *
         * @param resourceKind the value, null to leave it out
         * @return this builder
         */
        public Builder resourceKind(ResourceKind resourceKind) {
            this.resourceKind = resourceKind;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AlertRuleTemplatesListOptions build() {
            return new AlertRuleTemplatesListOptions(this);
        }
    }
}
