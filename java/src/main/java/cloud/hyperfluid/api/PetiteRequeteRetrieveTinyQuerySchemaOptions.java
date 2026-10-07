// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveTinyQuerySchema}, immutable: build them with {@link
 * #builder()}.
 */
public final class PetiteRequeteRetrieveTinyQuerySchemaOptions {
    private final Boolean refresh;

    private PetiteRequeteRetrieveTinyQuerySchemaOptions(Builder builder) {
        this.refresh = builder.refresh;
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
    public static PetiteRequeteRetrieveTinyQuerySchemaOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.refresh = refresh;
        return builder;
    }

    /**
     * Re-introspect the cluster instead of serving the cached schema.
     *
     * <p>This is what the schema browser's refresh button sends. Absent or <code>false</code> is
     * the normal path and answers from cache while it is warm.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> refresh() {
        return Optional.ofNullable(refresh);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PetiteRequeteRetrieveTinyQuerySchemaOptions that =
                (PetiteRequeteRetrieveTinyQuerySchemaOptions) o;
        return Objects.equals(refresh, that.refresh);
    }

    @Override
    public int hashCode() {
        return Objects.hash(refresh);
    }

    @Override
    public String toString() {
        return "PetiteRequeteRetrieveTinyQuerySchemaOptions{" + "refresh=" + refresh + "}";
    }

    /** Builds {@link PetiteRequeteRetrieveTinyQuerySchemaOptions}. */
    public static final class Builder {
        private Boolean refresh;

        private Builder() {}

        /**
         * Re-introspect the cluster instead of serving the cached schema.
         *
         * <p>This is what the schema browser's refresh button sends. Absent or <code>false</code>
         * is the normal path and answers from cache while it is warm.
         *
         * @param refresh the value, null to leave it out
         * @return this builder
         */
        public Builder refresh(Boolean refresh) {
            this.refresh = refresh;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PetiteRequeteRetrieveTinyQuerySchemaOptions build() {
            return new PetiteRequeteRetrieveTinyQuerySchemaOptions(this);
        }
    }
}
