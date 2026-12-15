// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ProductDraftSummary;
import cloud.hyperfluid.models.SaveProductDraftRequest;
import cloud.hyperfluid.models.SavedProductDraft;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.drafts} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilDraftsAsync {
    private final YggdrasilDrafts sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilDraftsAsync(YggdrasilDrafts sync) {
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
     * The caller's New products in progress in this catalog ("My apps"), newest saved first. A
     * draft an app was created from is not listed: the app is.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ProductDraftSummary>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The caller's New products in progress in this catalog ("My apps"), newest saved first. A
     * draft an app was created from is not listed: the app is.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ProductDraftSummary>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Starts a New product ("What do you need?"): a draft of the caller's, with its own id.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param saveProductDraftRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SavedProductDraft> create(
            final UUID organizationId,
            final UUID harborId,
            final SaveProductDraftRequest saveProductDraftRequest) {
        return create(organizationId, harborId, saveProductDraftRequest, RequestOptions.none());
    }

    /**
     * Starts a New product ("What do you need?"): a draft of the caller's, with its own id.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param saveProductDraftRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SavedProductDraft> create(
            final UUID organizationId,
            final UUID harborId,
            final SaveProductDraftRequest saveProductDraftRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, saveProductDraftRequest, requestOptions)
                .sendAsync();
    }

    /**
     * One of the caller's New products. A draft an app was created from is answered too, with the
     * app (<code>product_id</code>): its pages send on to the app's.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SavedProductDraft> retrieve(
            final UUID organizationId, final UUID harborId, final UUID draftId) {
        return retrieve(organizationId, harborId, draftId, RequestOptions.none());
    }

    /**
     * One of the caller's New products. A draft an app was created from is answered too, with the
     * app (<code>product_id</code>): its pages send on to the app's.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SavedProductDraft> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID draftId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, draftId, requestOptions).sendAsync();
    }

    /**
     * Saves one of the caller's New products in progress as it stands.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     * @param saveProductDraftRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SavedProductDraft> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID draftId,
            final SaveProductDraftRequest saveProductDraftRequest) {
        return update(
                organizationId, harborId, draftId, saveProductDraftRequest, RequestOptions.none());
    }

    /**
     * Saves one of the caller's New products in progress as it stands.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     * @param saveProductDraftRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SavedProductDraft> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID draftId,
            final SaveProductDraftRequest saveProductDraftRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, draftId, saveProductDraftRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Drops one of the caller's New products in progress (they left it). A draft an app was created
     * from stays.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final UUID draftId) {
        return delete(organizationId, harborId, draftId, RequestOptions.none());
    }

    /**
     * Drops one of the caller's New products in progress (they left it). A draft an app was created
     * from stays.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID draftId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, draftId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The caller's New products in progress in this catalog ("My apps"), newest saved first. A
         * draft an app was created from is not listed: the app is.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ProductDraftSummary>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The caller's New products in progress in this catalog ("My apps"), newest saved first. A
         * draft an app was created from is not listed: the app is.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ProductDraftSummary>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Starts a New product ("What do you need?"): a draft of the caller's, with its own id.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param saveProductDraftRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedProductDraft>> create(
                final UUID organizationId,
                final UUID harborId,
                final SaveProductDraftRequest saveProductDraftRequest) {
            return create(organizationId, harborId, saveProductDraftRequest, RequestOptions.none());
        }

        /**
         * Starts a New product ("What do you need?"): a draft of the caller's, with its own id.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param saveProductDraftRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedProductDraft>> create(
                final UUID organizationId,
                final UUID harborId,
                final SaveProductDraftRequest saveProductDraftRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, saveProductDraftRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * One of the caller's New products. A draft an app was created from is answered too, with
         * the app (<code>product_id</code>): its pages send on to the app's.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedProductDraft>> retrieve(
                final UUID organizationId, final UUID harborId, final UUID draftId) {
            return retrieve(organizationId, harborId, draftId, RequestOptions.none());
        }

        /**
         * One of the caller's New products. A draft an app was created from is answered too, with
         * the app (<code>product_id</code>): its pages send on to the app's.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedProductDraft>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID draftId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, draftId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Saves one of the caller's New products in progress as it stands.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @param saveProductDraftRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedProductDraft>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID draftId,
                final SaveProductDraftRequest saveProductDraftRequest) {
            return update(
                    organizationId,
                    harborId,
                    draftId,
                    saveProductDraftRequest,
                    RequestOptions.none());
        }

        /**
         * Saves one of the caller's New products in progress as it stands.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @param saveProductDraftRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedProductDraft>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID draftId,
                final SaveProductDraftRequest saveProductDraftRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            draftId,
                            saveProductDraftRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Drops one of the caller's New products in progress (they left it). A draft an app was
         * created from stays.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final UUID draftId) {
            return delete(organizationId, harborId, draftId, RequestOptions.none());
        }

        /**
         * Drops one of the caller's New products in progress (they left it). A draft an app was
         * created from stays.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID draftId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, draftId, requestOptions)
                    .sendRawAsync();
        }
    }
}
