// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.VolumeBackupSourceKind;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class VolumeBackupsListOptions {
    private final VolumeBackupSourceKind sourceKind;
    private final String sourceName;
    private final String claimName;

    private VolumeBackupsListOptions(Builder builder) {
        this.sourceKind = builder.sourceKind;
        this.sourceName = builder.sourceName;
        this.claimName = builder.claimName;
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
    public static VolumeBackupsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.sourceKind = sourceKind;
        builder.sourceName = sourceName;
        builder.claimName = claimName;
        return builder;
    }

    /**
     * The {@code source_kind} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<VolumeBackupSourceKind> sourceKind() {
        return Optional.ofNullable(sourceKind);
    }

    /**
     * The {@code source_name} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> sourceName() {
        return Optional.ofNullable(sourceName);
    }

    /**
     * The {@code claim_name} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> claimName() {
        return Optional.ofNullable(claimName);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        VolumeBackupsListOptions that = (VolumeBackupsListOptions) o;
        return Objects.equals(sourceKind, that.sourceKind)
                && Objects.equals(sourceName, that.sourceName)
                && Objects.equals(claimName, that.claimName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sourceKind, sourceName, claimName);
    }

    @Override
    public String toString() {
        return "VolumeBackupsListOptions{"
                + "sourceKind="
                + sourceKind
                + ", sourceName="
                + sourceName
                + ", claimName="
                + claimName
                + "}";
    }

    /** Builds {@link VolumeBackupsListOptions}. */
    public static final class Builder {
        private VolumeBackupSourceKind sourceKind;
        private String sourceName;
        private String claimName;

        private Builder() {}

        /**
         * The {@code source_kind} parameter.
         *
         * @param sourceKind the value, null to leave it out
         * @return this builder
         */
        public Builder sourceKind(VolumeBackupSourceKind sourceKind) {
            this.sourceKind = sourceKind;
            return this;
        }

        /**
         * The {@code source_name} parameter.
         *
         * @param sourceName the value, null to leave it out
         * @return this builder
         */
        public Builder sourceName(String sourceName) {
            this.sourceName = sourceName;
            return this;
        }

        /**
         * The {@code claim_name} parameter.
         *
         * @param claimName the value, null to leave it out
         * @return this builder
         */
        public Builder claimName(String claimName) {
            this.claimName = claimName;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public VolumeBackupsListOptions build() {
            return new VolumeBackupsListOptions(this);
        }
    }
}
