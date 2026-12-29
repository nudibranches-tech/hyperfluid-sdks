// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.KafkaHfAccessResponse;
import cloud.hyperfluid.models.KafkaHfAccessesPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link KafkaAccessesAsync#listKafkaServiceAccesses}: the {@link KafkaHfAccessResponse}
 * items of one response, and the properties of its body, {@link KafkaHfAccessesPage}.
 */
public final class KafkaAccessesListKafkaServiceAccessesAsyncPage
        extends AsyncPage<KafkaAccessesListKafkaServiceAccessesAsyncPage, KafkaHfAccessResponse> {
    private final KafkaHfAccessesPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public KafkaAccessesListKafkaServiceAccessesAsyncPage(
            KafkaHfAccessesPage body,
            List<KafkaHfAccessResponse> items,
            Supplier<CompletableFuture<KafkaAccessesListKafkaServiceAccessesAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public KafkaHfAccessesPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<KafkaHfAccessResponse> data() {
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
     * Accesses matching the filters, across every page.
     *
     * @return the value, never null
     */
    public Long total() {
        return body.total();
    }

    @Override
    public String toString() {
        return "KafkaAccessesListKafkaServiceAccessesAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
