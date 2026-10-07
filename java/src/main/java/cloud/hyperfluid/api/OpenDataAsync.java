// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateConnectorIngestRequest;
import cloud.hyperfluid.models.ListConnectorsResponse;
import cloud.hyperfluid.models.OpenDataCatalogResponse;
import cloud.hyperfluid.models.PipelineResponseData;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code open_data} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OpenDataAsync {
    private final OpenData sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OpenDataAsync(OpenData sync) {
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
     * Returns the open data catalog. No auth required — this endpoint only returns static public
     * dataset metadata (names, descriptions, column schemas, public URLs). Same pattern as <code>
     * handle_get_console_config</code>.
     *
     * @return the response body, once received
     */
    public CompletableFuture<OpenDataCatalogResponse> retrieveCatalog() {
        return retrieveCatalog(RequestOptions.none());
    }

    /**
     * Returns the open data catalog. No auth required — this endpoint only returns static public
     * dataset metadata (names, descriptions, column schemas, public URLs). Same pattern as <code>
     * handle_get_console_config</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OpenDataCatalogResponse> retrieveCatalog(
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCatalog(requestOptions).sendAsync();
    }

    /**
     * Returns all registered opendata connectors with their params JSON Schema. No auth required —
     * this is static public metadata.
     *
     * @return the response body, once received
     */
    public CompletableFuture<ListConnectorsResponse> listConnectors() {
        return listConnectors(RequestOptions.none());
    }

    /**
     * Returns all registered opendata connectors with their params JSON Schema. No auth required —
     * this is static public metadata.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListConnectorsResponse> listConnectors(
            final RequestOptions requestOptions) {
        return sync.exchangeListConnectors(requestOptions).sendAsync();
    }

    /**
     * Triggers an opendata connector ingestion by creating a Pipeline CRD. The connector identified
     * by <code>connector_slug</code> fetches data and writes a Parquet object to the per-org Ceph
     * RGW bucket resolved from <code>data_container_id</code>. Requires org-editor role on the
     * pipeline's org.
     *
     * @param createConnectorIngestRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PipelineResponseData> createIngestion(
            final CreateConnectorIngestRequest createConnectorIngestRequest) {
        return createIngestion(createConnectorIngestRequest, RequestOptions.none());
    }

    /**
     * Triggers an opendata connector ingestion by creating a Pipeline CRD. The connector identified
     * by <code>connector_slug</code> fetches data and writes a Parquet object to the per-org Ceph
     * RGW bucket resolved from <code>data_container_id</code>. Requires org-editor role on the
     * pipeline's org.
     *
     * @param createConnectorIngestRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelineResponseData> createIngestion(
            final CreateConnectorIngestRequest createConnectorIngestRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateIngestion(createConnectorIngestRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Returns the open data catalog. No auth required — this endpoint only returns static
         * public dataset metadata (names, descriptions, column schemas, public URLs). Same pattern
         * as <code>handle_get_console_config</code>.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OpenDataCatalogResponse>> retrieveCatalog() {
            return retrieveCatalog(RequestOptions.none());
        }

        /**
         * Returns the open data catalog. No auth required — this endpoint only returns static
         * public dataset metadata (names, descriptions, column schemas, public URLs). Same pattern
         * as <code>handle_get_console_config</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OpenDataCatalogResponse>> retrieveCatalog(
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCatalog(requestOptions).sendRawAsync();
        }

        /**
         * Returns all registered opendata connectors with their params JSON Schema. No auth
         * required — this is static public metadata.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListConnectorsResponse>> listConnectors() {
            return listConnectors(RequestOptions.none());
        }

        /**
         * Returns all registered opendata connectors with their params JSON Schema. No auth
         * required — this is static public metadata.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListConnectorsResponse>> listConnectors(
                final RequestOptions requestOptions) {
            return sync.exchangeListConnectors(requestOptions).sendRawAsync();
        }

        /**
         * Triggers an opendata connector ingestion by creating a Pipeline CRD. The connector
         * identified by <code>connector_slug</code> fetches data and writes a Parquet object to the
         * per-org Ceph RGW bucket resolved from <code>data_container_id</code>. Requires org-editor
         * role on the pipeline's org.
         *
         * @param createConnectorIngestRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineResponseData>> createIngestion(
                final CreateConnectorIngestRequest createConnectorIngestRequest) {
            return createIngestion(createConnectorIngestRequest, RequestOptions.none());
        }

        /**
         * Triggers an opendata connector ingestion by creating a Pipeline CRD. The connector
         * identified by <code>connector_slug</code> fetches data and writes a Parquet object to the
         * per-org Ceph RGW bucket resolved from <code>data_container_id</code>. Requires org-editor
         * role on the pipeline's org.
         *
         * @param createConnectorIngestRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineResponseData>> createIngestion(
                final CreateConnectorIngestRequest createConnectorIngestRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateIngestion(createConnectorIngestRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
