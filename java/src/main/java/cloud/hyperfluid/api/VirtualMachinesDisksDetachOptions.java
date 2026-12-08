// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.DiskApplyMode;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code detach}, immutable: build them with {@link #builder()}. */
public final class VirtualMachinesDisksDetachOptions {
    private final String reason;
    private final DiskApplyMode apply;

    private VirtualMachinesDisksDetachOptions(Builder builder) {
        this.reason = builder.reason;
        this.apply = builder.apply;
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
    public static VirtualMachinesDisksDetachOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.reason = reason;
        builder.apply = apply;
        return builder;
    }

    /**
     * Why the disk of a desktop that is not yours is detached (1 to 500 characters). Required when
     * the virtual machine is a desktop and the caller is not its owner, where the change is
     * break-glass (ADR-0078, C-BG-1) and is audited with it; ignored otherwise.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reason() {
        return Optional.ofNullable(reason);
    }

    /**
     * <code>restart</code> (absent) stages the detach until the next restart; <code>now</code>
     * detaches it from a running guest at once and applies every other pending data-disk change
     * with it.
     *
     * @return the value, empty when unset
     */
    public Optional<DiskApplyMode> apply() {
        return Optional.ofNullable(apply);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        VirtualMachinesDisksDetachOptions that = (VirtualMachinesDisksDetachOptions) o;
        return Objects.equals(reason, that.reason) && Objects.equals(apply, that.apply);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reason, apply);
    }

    @Override
    public String toString() {
        return "VirtualMachinesDisksDetachOptions{" + "reason=" + reason + ", apply=" + apply + "}";
    }

    /** Builds {@link VirtualMachinesDisksDetachOptions}. */
    public static final class Builder {
        private String reason;
        private DiskApplyMode apply;

        private Builder() {}

        /**
         * Why the disk of a desktop that is not yours is detached (1 to 500 characters). Required
         * when the virtual machine is a desktop and the caller is not its owner, where the change
         * is break-glass (ADR-0078, C-BG-1) and is audited with it; ignored otherwise.
         *
         * @param reason the value, null to leave it out
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * <code>restart</code> (absent) stages the detach until the next restart; <code>now</code>
         * detaches it from a running guest at once and applies every other pending data-disk change
         * with it.
         *
         * @param apply the value, null to leave it out
         * @return this builder
         */
        public Builder apply(DiskApplyMode apply) {
            this.apply = apply;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public VirtualMachinesDisksDetachOptions build() {
            return new VirtualMachinesDisksDetachOptions(this);
        }
    }
}
