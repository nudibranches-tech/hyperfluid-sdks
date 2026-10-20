// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.VirtualMachineResponse;
import cloud.hyperfluid.models.VirtualMachinesPage;

import java.util.List;
import java.util.function.Supplier;

/**
 * A page of {@link VirtualMachines#list}: the {@link VirtualMachineResponse} items of one response,
 * and the properties of its body, {@link VirtualMachinesPage}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class VirtualMachinesListPage
        extends Page<VirtualMachinesListPage, VirtualMachineResponse> {
    private final VirtualMachinesPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public VirtualMachinesListPage(
            VirtualMachinesPage body,
            List<VirtualMachineResponse> items,
            Supplier<VirtualMachinesListPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public VirtualMachinesPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<VirtualMachineResponse> data() {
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
        return "VirtualMachinesListPage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
