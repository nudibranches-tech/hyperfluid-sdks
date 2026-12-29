// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AddEgressItemRequest;
import cloud.hyperfluid.models.EgressItemDto;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code egress.lists.items} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class EgressListsItemsAsync {
    private final EgressListsItems sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public EgressListsItemsAsync(EgressListsItems sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * Add one item to a list ("Add to a list" from a dropped flow): one destination with exactly
     * one port entry. Another port of a destination already in the list is another item; an item
     * the list holds is left as is.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param addEgressItemRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EgressItemDto> create(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final AddEgressItemRequest addEgressItemRequest) {
        return create(
                organizationId, harborId, listName, addEgressItemRequest, RequestOptions.none());
    }

    /**
     * Add one item to a list ("Add to a list" from a dropped flow): one destination with exactly
     * one port entry. Another port of a destination already in the list is another item; an item
     * the list holds is left as is.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param addEgressItemRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EgressItemDto> create(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final AddEgressItemRequest addEgressItemRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, listName, addEgressItemRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Remove one destination from a list.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey) {
        return delete(organizationId, harborId, listName, itemKey, RequestOptions.none());
    }

    /**
     * Remove one destination from a list.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, listName, itemKey, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Add one item to a list ("Add to a list" from a dropped flow): one destination with
         * exactly one port entry. Another port of a destination already in the list is another
         * item; an item the list holds is left as is.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param addEgressItemRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressItemDto>> create(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final AddEgressItemRequest addEgressItemRequest) {
            return create(
                    organizationId,
                    harborId,
                    listName,
                    addEgressItemRequest,
                    RequestOptions.none());
        }

        /**
         * Add one item to a list ("Add to a list" from a dropped flow): one destination with
         * exactly one port entry. Another port of a destination already in the list is another
         * item; an item the list holds is left as is.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param addEgressItemRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressItemDto>> create(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final AddEgressItemRequest addEgressItemRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId,
                            harborId,
                            listName,
                            addEgressItemRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Remove one destination from a list.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey) {
            return delete(organizationId, harborId, listName, itemKey, RequestOptions.none());
        }

        /**
         * Remove one destination from a list.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, listName, itemKey, requestOptions)
                    .sendRawAsync();
        }
    }
}
