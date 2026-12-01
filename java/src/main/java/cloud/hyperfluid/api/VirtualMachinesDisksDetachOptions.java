// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code detach}, immutable: build them with {@link #builder()}. */
public final class VirtualMachinesDisksDetachOptions {
    private final String reason;

    private VirtualMachinesDisksDetachOptions(Builder builder) {
        this.reason = builder.reason;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        VirtualMachinesDisksDetachOptions that = (VirtualMachinesDisksDetachOptions) o;
        return Objects.equals(reason, that.reason);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reason);
    }

    @Override
    public String toString() {
        return "VirtualMachinesDisksDetachOptions{" + "reason=" + reason + "}";
    }

    /** Builds {@link VirtualMachinesDisksDetachOptions}. */
    public static final class Builder {
        private String reason;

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
         * The parameters.
         *
         * @return immutable parameters
         */
        public VirtualMachinesDisksDetachOptions build() {
            return new VirtualMachinesDisksDetachOptions(this);
        }
    }
}
