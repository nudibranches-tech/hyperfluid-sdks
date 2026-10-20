// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.CatalogModel;
import cloud.hyperfluid.models.ModelCatalogResponse;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link ModelCatalogAsync#retrieve}: the {@link CatalogModel} items of one response, and
 * the properties of its body, {@link ModelCatalogResponse}.
 */
public final class ModelCatalogRetrieveAsyncPage
        extends AsyncPage<ModelCatalogRetrieveAsyncPage, CatalogModel> {
    private final ModelCatalogResponse body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public ModelCatalogRetrieveAsyncPage(
            ModelCatalogResponse body,
            List<CatalogModel> items,
            Supplier<CompletableFuture<ModelCatalogRetrieveAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public ModelCatalogResponse body() {
        return body;
    }

    /**
     * The {@code models} property.
     *
     * @return the value, never null
     */
    public List<CatalogModel> models() {
        return body.models();
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Long total() {
        return body.total();
    }

    /**
     * The {@code vendors} property.
     *
     * @return the value, never null
     */
    public List<String> vendors() {
        return body.vendors();
    }

    @Override
    public String toString() {
        return "ModelCatalogRetrieveAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
