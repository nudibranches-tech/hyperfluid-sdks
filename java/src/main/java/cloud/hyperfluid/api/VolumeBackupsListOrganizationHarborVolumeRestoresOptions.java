// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.VolumeBackupSourceKind;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listOrganizationHarborVolumeRestores}, immutable: build them with
 * {@link #builder()}.
 */
public final class VolumeBackupsListOrganizationHarborVolumeRestoresOptions {
    private final VolumeBackupSourceKind consumerKind;
    private final String consumerName;

    private VolumeBackupsListOrganizationHarborVolumeRestoresOptions(Builder builder) {
        this.consumerKind = builder.consumerKind;
        this.consumerName = builder.consumerName;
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
    public static VolumeBackupsListOrganizationHarborVolumeRestoresOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.consumerKind = consumerKind;
        builder.consumerName = consumerName;
        return builder;
    }

    /**
     * The {@code consumer_kind} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<VolumeBackupSourceKind> consumerKind() {
        return Optional.ofNullable(consumerKind);
    }

    /**
     * The {@code consumer_name} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> consumerName() {
        return Optional.ofNullable(consumerName);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        VolumeBackupsListOrganizationHarborVolumeRestoresOptions that =
                (VolumeBackupsListOrganizationHarborVolumeRestoresOptions) o;
        return Objects.equals(consumerKind, that.consumerKind)
                && Objects.equals(consumerName, that.consumerName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(consumerKind, consumerName);
    }

    @Override
    public String toString() {
        return "VolumeBackupsListOrganizationHarborVolumeRestoresOptions{"
                + "consumerKind="
                + consumerKind
                + ", consumerName="
                + consumerName
                + "}";
    }

    /** Builds {@link VolumeBackupsListOrganizationHarborVolumeRestoresOptions}. */
    public static final class Builder {
        private VolumeBackupSourceKind consumerKind;
        private String consumerName;

        private Builder() {}

        /**
         * The {@code consumer_kind} parameter.
         *
         * @param consumerKind the value, null to leave it out
         * @return this builder
         */
        public Builder consumerKind(VolumeBackupSourceKind consumerKind) {
            this.consumerKind = consumerKind;
            return this;
        }

        /**
         * The {@code consumer_name} parameter.
         *
         * @param consumerName the value, null to leave it out
         * @return this builder
         */
        public Builder consumerName(String consumerName) {
            this.consumerName = consumerName;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public VolumeBackupsListOrganizationHarborVolumeRestoresOptions build() {
            return new VolumeBackupsListOrganizationHarborVolumeRestoresOptions(this);
        }
    }
}
