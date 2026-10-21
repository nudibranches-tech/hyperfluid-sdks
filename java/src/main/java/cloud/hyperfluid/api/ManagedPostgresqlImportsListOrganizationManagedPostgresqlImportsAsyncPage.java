// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.ManagedPostgresqlImportResponse;
import cloud.hyperfluid.models.ManagedPostgresqlImportsPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link ManagedPostgresqlImportsAsync#listOrganizationManagedPostgresqlImports}: the
 * {@link ManagedPostgresqlImportResponse} items of one response, and the properties of its body,
 * {@link ManagedPostgresqlImportsPage}.
 */
public final class ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage
        extends AsyncPage<
                ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage,
                ManagedPostgresqlImportResponse> {
    private final ManagedPostgresqlImportsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage(
            ManagedPostgresqlImportsPage body,
            List<ManagedPostgresqlImportResponse> items,
            Supplier<
                            CompletableFuture<
                                    ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage>>
                    next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public ManagedPostgresqlImportsPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<ManagedPostgresqlImportResponse> data() {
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
        return "ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
