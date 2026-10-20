// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.models.InstancePage;
import cloud.hyperfluid.models.ObjectInstance;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link OntologyObjectTypesInstancesAsync#retrieveLink}: the {@link ObjectInstance}
 * items of one response, and the properties of its body, {@link InstancePage}.
 */
public final class OntologyObjectTypesInstancesRetrieveLinkAsyncPage
        extends AsyncPage<OntologyObjectTypesInstancesRetrieveLinkAsyncPage, ObjectInstance> {
    private final InstancePage body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public OntologyObjectTypesInstancesRetrieveLinkAsyncPage(
            InstancePage body,
            List<ObjectInstance> items,
            Supplier<CompletableFuture<OntologyObjectTypesInstancesRetrieveLinkAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public InstancePage body() {
        return body;
    }

    /**
     * <code>true</code> when the backing table has at least one more row past this page (computed
     * by over-fetching one row, so it needs no <code>COUNT(*)</code>).
     *
     * @return the value, never null
     */
    public Boolean hasMore() {
        return body.hasMore();
    }

    /**
     * The {@code instances} property.
     *
     * @return the value, never null
     */
    public List<ObjectInstance> instances() {
        return body.instances();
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
     * The {@code object_type_id} property.
     *
     * @return the value, never null
     */
    public UUID objectTypeId() {
        return body.objectTypeId();
    }

    /**
     * The {@code offset} property.
     *
     * @return the value, never null
     */
    public Long offset() {
        return body.offset();
    }

    @Override
    public String toString() {
        return "OntologyObjectTypesInstancesRetrieveLinkAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
