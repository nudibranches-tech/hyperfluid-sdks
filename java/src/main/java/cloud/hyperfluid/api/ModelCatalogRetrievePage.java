// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.CatalogModel;
import cloud.hyperfluid.models.ModelCatalogResponse;

import java.util.List;
import java.util.function.Supplier;

/**
 * A page of {@link ModelCatalog#retrieve}: the {@link CatalogModel} items of one response, and the
 * properties of its body, {@link ModelCatalogResponse}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class ModelCatalogRetrievePage extends Page<ModelCatalogRetrievePage, CatalogModel> {
    private final ModelCatalogResponse body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public ModelCatalogRetrievePage(
            ModelCatalogResponse body,
            List<CatalogModel> items,
            Supplier<ModelCatalogRetrievePage> next) {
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
        return "ModelCatalogRetrievePage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
