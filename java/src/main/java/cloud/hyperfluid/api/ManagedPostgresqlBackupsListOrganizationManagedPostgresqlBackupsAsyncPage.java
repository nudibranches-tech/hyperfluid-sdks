// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.ManagedPostgresqlBackupResponse;
import cloud.hyperfluid.models.ManagedPostgresqlBackupsPage;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link ManagedPostgresqlBackupsAsync#listOrganizationManagedPostgresqlBackups}: the
 * {@link ManagedPostgresqlBackupResponse} items of one response, and the properties of its body,
 * {@link ManagedPostgresqlBackupsPage}.
 */
public final class ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage
        extends AsyncPage<
                ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage,
                ManagedPostgresqlBackupResponse> {
    private final ManagedPostgresqlBackupsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage(
            ManagedPostgresqlBackupsPage body,
            List<ManagedPostgresqlBackupResponse> items,
            Supplier<
                            CompletableFuture<
                                    ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage>>
                    next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public ManagedPostgresqlBackupsPage body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<ManagedPostgresqlBackupResponse> data() {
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
        return "ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
