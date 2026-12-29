// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class ComputeDocksListOptions {
    private final String slug;

    private ComputeDocksListOptions(Builder builder) {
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
    public static ComputeDocksListOptions none() {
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
        ComputeDocksListOptions that = (ComputeDocksListOptions) o;
        return Objects.equals(slug, that.slug);
    }

    @Override
    public int hashCode() {
        return Objects.hash(slug);
    }

    @Override
    public String toString() {
        return "ComputeDocksListOptions{" + "slug=" + slug + "}";
    }

    /** Builds {@link ComputeDocksListOptions}. */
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
        public ComputeDocksListOptions build() {
            return new ComputeDocksListOptions(this);
        }
    }
}
