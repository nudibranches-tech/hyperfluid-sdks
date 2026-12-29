// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.StreamConnectorResponse;
import cloud.hyperfluid.models.StreamConnectorsPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link StreamConnectorsAsync#list}: the {@link StreamConnectorResponse} items of one
 * response, and the properties of its body, {@link StreamConnectorsPage}.
 */
public final class StreamConnectorsListAsyncPage
        extends AsyncPage<StreamConnectorsListAsyncPage, StreamConnectorResponse> {
    private final StreamConnectorsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public StreamConnectorsListAsyncPage(
            StreamConnectorsPage body,
            List<StreamConnectorResponse> items,
            Supplier<CompletableFuture<StreamConnectorsListAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public StreamConnectorsPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<StreamConnectorResponse> data() {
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
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Long total() {
        return body.total();
    }

    @Override
    public String toString() {
        return "StreamConnectorsListAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
