// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code delete}, immutable: build them with {@link #builder()}. */
public final class ArgoCdConnectionDeleteOptions {
    private final Boolean abandonOpenRecords;

    private ArgoCdConnectionDeleteOptions(Builder builder) {
        this.abandonOpenRecords = builder.abandonOpenRecords;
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
    public static ArgoCdConnectionDeleteOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.abandonOpenRecords = abandonOpenRecords;
        return builder;
    }

    /**
     * Close, as abandoned, the pauses and revision changes Hyperfluid holds on the Argo CD being
     * left. Without it, they block the change.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> abandonOpenRecords() {
        return Optional.ofNullable(abandonOpenRecords);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ArgoCdConnectionDeleteOptions that = (ArgoCdConnectionDeleteOptions) o;
        return Objects.equals(abandonOpenRecords, that.abandonOpenRecords);
    }

    @Override
    public int hashCode() {
        return Objects.hash(abandonOpenRecords);
    }

    @Override
    public String toString() {
        return "ArgoCdConnectionDeleteOptions{" + "abandonOpenRecords=" + abandonOpenRecords + "}";
    }

    /** Builds {@link ArgoCdConnectionDeleteOptions}. */
    public static final class Builder {
        private Boolean abandonOpenRecords;

        private Builder() {}

        /**
         * Close, as abandoned, the pauses and revision changes Hyperfluid holds on the Argo CD
         * being left. Without it, they block the change.
         *
         * @param abandonOpenRecords the value, null to leave it out
         * @return this builder
         */
        public Builder abandonOpenRecords(Boolean abandonOpenRecords) {
            this.abandonOpenRecords = abandonOpenRecords;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ArgoCdConnectionDeleteOptions build() {
            return new ArgoCdConnectionDeleteOptions(this);
        }
    }
}
