// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listOrganizationVirtualMachineUsers}, immutable: build them with
 * {@link #builder()}.
 */
public final class VirtualMachineUsersListOrganizationVirtualMachineUsersOptions {
    private final Long page;
    private final Long limit;
    private final String search;

    private VirtualMachineUsersListOrganizationVirtualMachineUsersOptions(Builder builder) {
        this.page = builder.page;
        this.limit = builder.limit;
        this.search = builder.search;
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
    public static VirtualMachineUsersListOrganizationVirtualMachineUsersOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.page = page;
        builder.limit = limit;
        builder.search = search;
        return builder;
    }

    /**
     * Zero-based page index. Absent or omitted defaults to the first page.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> page() {
        return Optional.ofNullable(page);
    }

    /**
     * Page size, clamped to <code>[1, 200]</code>. Absent defaults to 50.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * Case-insensitive substring match on the username. Absent matches every username.
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        VirtualMachineUsersListOrganizationVirtualMachineUsersOptions that =
                (VirtualMachineUsersListOrganizationVirtualMachineUsersOptions) o;
        return Objects.equals(page, that.page)
                && Objects.equals(limit, that.limit)
                && Objects.equals(search, that.search);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, limit, search);
    }

    @Override
    public String toString() {
        return "VirtualMachineUsersListOrganizationVirtualMachineUsersOptions{"
                + "page="
                + page
                + ", limit="
                + limit
                + ", search="
                + search
                + "}";
    }

    /** Builds {@link VirtualMachineUsersListOrganizationVirtualMachineUsersOptions}. */
    public static final class Builder {
        private Long page;
        private Long limit;
        private String search;

        private Builder() {}

        /**
         * Zero-based page index. Absent or omitted defaults to the first page.
         *
         * @param page the value, null to leave it out
         * @return this builder
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * Page size, clamped to <code>[1, 200]</code>. Absent defaults to 50.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Case-insensitive substring match on the username. Absent matches every username.
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public VirtualMachineUsersListOrganizationVirtualMachineUsersOptions build() {
            return new VirtualMachineUsersListOrganizationVirtualMachineUsersOptions(this);
        }
    }
}
