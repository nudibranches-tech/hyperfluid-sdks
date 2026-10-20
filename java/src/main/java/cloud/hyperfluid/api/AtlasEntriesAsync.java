// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AtlasEntry;
import cloud.hyperfluid.models.AtlasProcedureRevision;
import cloud.hyperfluid.models.AtlasSaveEntry;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code atlas.entries} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AtlasEntriesAsync {
    private final AtlasEntries sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AtlasEntriesAsync(AtlasEntries sync) {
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
     * {@code PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param atlasSaveEntry the request body
     * @return the response body, once received
     */
    public CompletableFuture<AtlasEntry> update(
            final UUID organizationId, final UUID entryId, final AtlasSaveEntry atlasSaveEntry) {
        return update(organizationId, entryId, atlasSaveEntry, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param atlasSaveEntry the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AtlasEntry> update(
            final UUID organizationId,
            final UUID entryId,
            final AtlasSaveEntry atlasSaveEntry,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, entryId, atlasSaveEntry, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param revision the {@code revision} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID entryId, final Long revision) {
        return delete(organizationId, entryId, revision, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param revision the {@code revision} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID entryId,
            final Long revision,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, entryId, revision, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AtlasProcedureRevision>> listHistory(
            final UUID organizationId, final UUID entryId) {
        return listHistory(
                organizationId,
                entryId,
                AtlasEntriesListHistoryOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<AtlasProcedureRevision>> listHistory(
            final UUID organizationId,
            final UUID entryId,
            final AtlasEntriesListHistoryOptions options) {
        return listHistory(organizationId, entryId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AtlasProcedureRevision>> listHistory(
            final UUID organizationId, final UUID entryId, final RequestOptions requestOptions) {
        return listHistory(
                organizationId, entryId, AtlasEntriesListHistoryOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AtlasProcedureRevision>> listHistory(
            final UUID organizationId,
            final UUID entryId,
            final AtlasEntriesListHistoryOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHistory(organizationId, entryId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param atlasSaveEntry the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasEntry>> update(
                final UUID organizationId,
                final UUID entryId,
                final AtlasSaveEntry atlasSaveEntry) {
            return update(organizationId, entryId, atlasSaveEntry, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param atlasSaveEntry the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AtlasEntry>> update(
                final UUID organizationId,
                final UUID entryId,
                final AtlasSaveEntry atlasSaveEntry,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, entryId, atlasSaveEntry, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param revision the {@code revision} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID entryId, final Long revision) {
            return delete(organizationId, entryId, revision, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param revision the {@code revision} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID entryId,
                final Long revision,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, entryId, revision, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AtlasProcedureRevision>>> listHistory(
                final UUID organizationId, final UUID entryId) {
            return listHistory(
                    organizationId,
                    entryId,
                    AtlasEntriesListHistoryOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AtlasProcedureRevision>>> listHistory(
                final UUID organizationId,
                final UUID entryId,
                final AtlasEntriesListHistoryOptions options) {
            return listHistory(organizationId, entryId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AtlasProcedureRevision>>> listHistory(
                final UUID organizationId,
                final UUID entryId,
                final RequestOptions requestOptions) {
            return listHistory(
                    organizationId, entryId, AtlasEntriesListHistoryOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AtlasProcedureRevision>>> listHistory(
                final UUID organizationId,
                final UUID entryId,
                final AtlasEntriesListHistoryOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListHistory(organizationId, entryId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
