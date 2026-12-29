// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateEgressListRequest;
import cloud.hyperfluid.models.EgressListDto;
import cloud.hyperfluid.models.EgressListImpactResponse;
import cloud.hyperfluid.models.UpdateEgressListRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code egress.lists} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class EgressListsAsync {
    private final EgressLists sync;
    private final WithRawResponse withRawResponse;

    private final EgressListsItemsAsync items;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public EgressListsAsync(EgressLists sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.items = new EgressListsItemsAsync(sync.items());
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
     * The {@code items} operations.
     *
     * @return the operations
     */
    public EgressListsItemsAsync items() {
        return items;
    }

    /**
     * The environment's egress lists, each with its items' status and who attaches it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<EgressListDto>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The environment's egress lists, each with its items' status and who attaches it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<EgressListDto>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Create an egress list. Each item is proposed until the organization's list holds it; with
     * <code>accept: true</code> a reviewer accepts what the platform offers in the same step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createEgressListRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EgressListDto> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateEgressListRequest createEgressListRequest) {
        return create(organizationId, harborId, createEgressListRequest, RequestOptions.none());
    }

    /**
     * Create an egress list. Each item is proposed until the organization's list holds it; with
     * <code>accept: true</code> a reviewer accepts what the platform offers in the same step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createEgressListRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EgressListDto> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateEgressListRequest createEgressListRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, createEgressListRequest, requestOptions)
                .sendAsync();
    }

    /**
     * One egress list.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EgressListDto> retrieve(
            final UUID organizationId, final UUID harborId, final String listName) {
        return retrieve(organizationId, harborId, listName, RequestOptions.none());
    }

    /**
     * One egress list.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EgressListDto> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, listName, requestOptions)
                .sendAsync();
    }

    /**
     * Replace a list's items and texts. An edited item is a new item: a refusal of the old one no
     * longer applies, and it is proposed again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param updateEgressListRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EgressListDto> update(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final UpdateEgressListRequest updateEgressListRequest) {
        return update(
                organizationId, harborId, listName, updateEgressListRequest, RequestOptions.none());
    }

    /**
     * Replace a list's items and texts. An edited item is a new item: a refusal of the old one no
     * longer applies, and it is proposed again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param updateEgressListRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EgressListDto> update(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final UpdateEgressListRequest updateEgressListRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, listName, updateEgressListRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Delete a list nothing attaches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final String listName) {
        return delete(organizationId, harborId, listName, RequestOptions.none());
    }

    /**
     * Delete a list nothing attaches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, listName, requestOptions).sendAsync();
    }

    /**
     * What saving the list touches: every resource that attaches it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EgressListImpactResponse> retrieveImpact(
            final UUID organizationId, final UUID harborId, final String listName) {
        return retrieveImpact(organizationId, harborId, listName, RequestOptions.none());
    }

    /**
     * What saving the list touches: every resource that attaches it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EgressListImpactResponse> retrieveImpact(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveImpact(organizationId, harborId, listName, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code items} operations.
         *
         * @return the operations
         */
        public EgressListsItemsAsync.WithRawResponse items() {
            return EgressListsAsync.this.items.withRawResponse();
        }

        /**
         * The environment's egress lists, each with its items' status and who attaches it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EgressListDto>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The environment's egress lists, each with its items' status and who attaches it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EgressListDto>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Create an egress list. Each item is proposed until the organization's list holds it; with
         * <code>accept: true</code> a reviewer accepts what the platform offers in the same step.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createEgressListRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressListDto>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateEgressListRequest createEgressListRequest) {
            return create(organizationId, harborId, createEgressListRequest, RequestOptions.none());
        }

        /**
         * Create an egress list. Each item is proposed until the organization's list holds it; with
         * <code>accept: true</code> a reviewer accepts what the platform offers in the same step.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createEgressListRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressListDto>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateEgressListRequest createEgressListRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, createEgressListRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * One egress list.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressListDto>> retrieve(
                final UUID organizationId, final UUID harborId, final String listName) {
            return retrieve(organizationId, harborId, listName, RequestOptions.none());
        }

        /**
         * One egress list.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressListDto>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, listName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Replace a list's items and texts. An edited item is a new item: a refusal of the old one
         * no longer applies, and it is proposed again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param updateEgressListRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressListDto>> update(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final UpdateEgressListRequest updateEgressListRequest) {
            return update(
                    organizationId,
                    harborId,
                    listName,
                    updateEgressListRequest,
                    RequestOptions.none());
        }

        /**
         * Replace a list's items and texts. An edited item is a new item: a refusal of the old one
         * no longer applies, and it is proposed again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param updateEgressListRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressListDto>> update(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final UpdateEgressListRequest updateEgressListRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            listName,
                            updateEgressListRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a list nothing attaches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final String listName) {
            return delete(organizationId, harborId, listName, RequestOptions.none());
        }

        /**
         * Delete a list nothing attaches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, listName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * What saving the list touches: every resource that attaches it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressListImpactResponse>> retrieveImpact(
                final UUID organizationId, final UUID harborId, final String listName) {
            return retrieveImpact(organizationId, harborId, listName, RequestOptions.none());
        }

        /**
         * What saving the list touches: every resource that attaches it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressListImpactResponse>> retrieveImpact(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveImpact(organizationId, harborId, listName, requestOptions)
                    .sendRawAsync();
        }
    }
}
