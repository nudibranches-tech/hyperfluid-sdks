// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.VirtualMachineUserResponse;
import cloud.hyperfluid.models.VirtualMachineUsersPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link VirtualMachineUsersAsync#listOrganizationVirtualMachineUsers}: the {@link
 * VirtualMachineUserResponse} items of one response, and the properties of its body, {@link
 * VirtualMachineUsersPage}.
 */
public final class VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage
        extends AsyncPage<
                VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage,
                VirtualMachineUserResponse> {
    private final VirtualMachineUsersPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage(
            VirtualMachineUsersPage body,
            List<VirtualMachineUserResponse> items,
            Supplier<
                            CompletableFuture<
                                    VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage>>
                    next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public VirtualMachineUsersPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<VirtualMachineUserResponse> data() {
        return body.data();
    }

    /**
     * The {@code limit} property.
     *
     * @return the value, never null
     */
    public Long limit() {
        return body.limit();
    }

    /**
     * The {@code page} property.
     *
     * @return the value, never null
     */
    public Long page() {
        return body.page();
    }

    /**
     * Rows matching the filters across every page.
     *
     * @return the value, never null
     */
    public Long total() {
        return body.total();
    }

    @Override
    public String toString() {
        return "VirtualMachineUsersListOrganizationVirtualMachineUsersAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
