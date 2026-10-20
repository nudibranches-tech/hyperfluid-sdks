// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.ManagedPostgresqlBackupResponse;
import cloud.hyperfluid.models.ManagedPostgresqlBackupsPage;

import java.util.List;
import java.util.function.Supplier;

/**
 * A page of {@link ManagedPostgresqlBackups#listOrganizationManagedPostgresqlBackups}: the {@link
 * ManagedPostgresqlBackupResponse} items of one response, and the properties of its body, {@link
 * ManagedPostgresqlBackupsPage}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage
        extends Page<
                ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage,
                ManagedPostgresqlBackupResponse> {
    private final ManagedPostgresqlBackupsPage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage(
            ManagedPostgresqlBackupsPage body,
            List<ManagedPostgresqlBackupResponse> items,
            Supplier<ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage> next) {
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
        return "ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
