// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.VulnerabilityExportFormat;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code exportHarborVulnerabilities}, immutable: build them with {@link
 * #builder()}.
 */
public final class WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions {
    private final VulnerabilityExportFormat format;

    private WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions(Builder builder) {
        this.format = builder.format;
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
    public static WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.format = format;
        return builder;
    }

    /**
     * <code>json</code> (default), <code>csv</code> or <code>markdown</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<VulnerabilityExportFormat> format() {
        return Optional.ofNullable(format);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions that =
                (WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions) o;
        return Objects.equals(format, that.format);
    }

    @Override
    public int hashCode() {
        return Objects.hash(format);
    }

    @Override
    public String toString() {
        return "WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions{"
                + "format="
                + format
                + "}";
    }

    /** Builds {@link WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions}. */
    public static final class Builder {
        private VulnerabilityExportFormat format;

        private Builder() {}

        /**
         * <code>json</code> (default), <code>csv</code> or <code>markdown</code>.
         *
         * @param format the value, null to leave it out
         * @return this builder
         */
        public Builder format(VulnerabilityExportFormat format) {
            this.format = format;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions build() {
            return new WorkloadSecurityVulnerabilitiesExportHarborVulnerabilitiesOptions(this);
        }
    }
}
