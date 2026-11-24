// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code deleteDevWorkstation}, immutable: build them with {@link
 * #builder()}.
 */
public final class DevWorkstationsDeleteDevWorkstationOptions {
    private final Boolean skipFinalBackup;

    private DevWorkstationsDeleteDevWorkstationOptions(Builder builder) {
        this.skipFinalBackup = builder.skipFinalBackup;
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
    public static DevWorkstationsDeleteDevWorkstationOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.skipFinalBackup = skipFinalBackup;
        return builder;
    }

    /**
     * Delete the workstation without taking the final restore point of its workspace (ADR-0063 D9).
     * The workspace is lost with the workstation. Audited. Defaults to <code>false</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> skipFinalBackup() {
        return Optional.ofNullable(skipFinalBackup);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DevWorkstationsDeleteDevWorkstationOptions that =
                (DevWorkstationsDeleteDevWorkstationOptions) o;
        return Objects.equals(skipFinalBackup, that.skipFinalBackup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(skipFinalBackup);
    }

    @Override
    public String toString() {
        return "DevWorkstationsDeleteDevWorkstationOptions{"
                + "skipFinalBackup="
                + skipFinalBackup
                + "}";
    }

    /** Builds {@link DevWorkstationsDeleteDevWorkstationOptions}. */
    public static final class Builder {
        private Boolean skipFinalBackup;

        private Builder() {}

        /**
         * Delete the workstation without taking the final restore point of its workspace (ADR-0063
         * D9). The workspace is lost with the workstation. Audited. Defaults to <code>false</code>.
         *
         * @param skipFinalBackup the value, null to leave it out
         * @return this builder
         */
        public Builder skipFinalBackup(Boolean skipFinalBackup) {
            this.skipFinalBackup = skipFinalBackup;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public DevWorkstationsDeleteDevWorkstationOptions build() {
            return new DevWorkstationsDeleteDevWorkstationOptions(this);
        }
    }
}
