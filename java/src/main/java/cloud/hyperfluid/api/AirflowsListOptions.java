// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class AirflowsListOptions {
    private final String slug;

    private AirflowsListOptions(Builder builder) {
        this.slug = builder.slug;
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
    public static AirflowsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.slug = slug;
        return builder;
    }

    /**
     * Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> slug() {
        return Optional.ofNullable(slug);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AirflowsListOptions that = (AirflowsListOptions) o;
        return Objects.equals(slug, that.slug);
    }

    @Override
    public int hashCode() {
        return Objects.hash(slug);
    }

    @Override
    public String toString() {
        return "AirflowsListOptions{" + "slug=" + slug + "}";
    }

    /** Builds {@link AirflowsListOptions}. */
    public static final class Builder {
        private String slug;

        private Builder() {}

        /**
         * Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter.
         *
         * @param slug the value, null to leave it out
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public AirflowsListOptions build() {
            return new AirflowsListOptions(this);
        }
    }
}
