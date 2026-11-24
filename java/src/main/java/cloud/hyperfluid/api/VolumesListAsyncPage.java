// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.VolumeResponse;
import cloud.hyperfluid.models.VolumesPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link VolumesAsync#list}: the {@link VolumeResponse} items of one response, and the
 * properties of its body, {@link VolumesPage}.
 */
public final class VolumesListAsyncPage extends AsyncPage<VolumesListAsyncPage, VolumeResponse> {
    private final VolumesPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public VolumesListAsyncPage(
            VolumesPage body,
            List<VolumeResponse> items,
            Supplier<CompletableFuture<VolumesListAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public VolumesPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<VolumeResponse> data() {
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
        return "VolumesListAsyncPage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
