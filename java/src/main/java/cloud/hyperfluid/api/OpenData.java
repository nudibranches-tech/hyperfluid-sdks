// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.CreateConnectorIngestRequest;
import cloud.hyperfluid.models.ListConnectorsResponse;
import cloud.hyperfluid.models.OpenDataCatalogResponse;
import cloud.hyperfluid.models.PipelineResponseData;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code open_data} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class OpenData {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OpenData(HyperfluidHttpClient client) {
        this.client = client;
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
     * @return the response body
     */
    public OpenDataCatalogResponse retrieveCatalog() {
        return retrieveCatalog(RequestOptions.none());
    }

    /**
     * Returns the open data catalog. No auth required — this endpoint only returns static public
     * dataset metadata (names, descriptions, column schemas, public URLs). Same pattern as <code>
     * handle_get_console_config</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OpenDataCatalogResponse retrieveCatalog(final RequestOptions requestOptions) {
        return exchangeRetrieveCatalog(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OpenDataCatalogResponse> exchangeRetrieveCatalog(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/open-data/catalog").build();
        return client.withSecurity(List.of())
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(OpenDataCatalogResponse.class);
    }

    /**
     * Returns all registered opendata connectors with their params JSON Schema. No auth required —
     * this is static public metadata.
     *
     * @return the response body
     */
    public ListConnectorsResponse listConnectors() {
        return listConnectors(RequestOptions.none());
    }

    /**
     * Returns all registered opendata connectors with their params JSON Schema. No auth required —
     * this is static public metadata.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListConnectorsResponse listConnectors(final RequestOptions requestOptions) {
        return exchangeListConnectors(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ListConnectorsResponse> exchangeListConnectors(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/opendata/connectors").build();
        return client.withSecurity(List.of())
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(ListConnectorsResponse.class);
    }

    /**
     * Triggers an opendata connector ingestion by creating a Pipeline CRD. The connector identified
     * by <code>connector_slug</code> fetches data and writes a Parquet object to the per-org Ceph
     * RGW bucket resolved from <code>data_container_id</code>. Requires org-editor role on the
     * pipeline's org.
     *
     * @param createConnectorIngestRequest the request body
     * @return the response body
     */
    public PipelineResponseData createIngestion(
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
     * @return the response body
     */
    public PipelineResponseData createIngestion(
            final CreateConnectorIngestRequest createConnectorIngestRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateIngestion(createConnectorIngestRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PipelineResponseData> exchangeCreateIngestion(
            final CreateConnectorIngestRequest createConnectorIngestRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(createConnectorIngestRequest, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/opendata/ingestions").build();
        return client.call("POST", url)
                .json(createConnectorIngestRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returning(PipelineResponseData.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Returns the open data catalog. No auth required — this endpoint only returns static
         * public dataset metadata (names, descriptions, column schemas, public URLs). Same pattern
         * as <code>handle_get_console_config</code>.
         *
         * @return the status, headers and body
         */
        public ApiResponse<OpenDataCatalogResponse> retrieveCatalog() {
            return retrieveCatalog(RequestOptions.none());
        }

        /**
         * Returns the open data catalog. No auth required — this endpoint only returns static
         * public dataset metadata (names, descriptions, column schemas, public URLs). Same pattern
         * as <code>handle_get_console_config</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OpenDataCatalogResponse> retrieveCatalog(
                final RequestOptions requestOptions) {
            return OpenData.this.exchangeRetrieveCatalog(requestOptions).sendRaw();
        }

        /**
         * Returns all registered opendata connectors with their params JSON Schema. No auth
         * required — this is static public metadata.
         *
         * @return the status, headers and body
         */
        public ApiResponse<ListConnectorsResponse> listConnectors() {
            return listConnectors(RequestOptions.none());
        }

        /**
         * Returns all registered opendata connectors with their params JSON Schema. No auth
         * required — this is static public metadata.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListConnectorsResponse> listConnectors(
                final RequestOptions requestOptions) {
            return OpenData.this.exchangeListConnectors(requestOptions).sendRaw();
        }

        /**
         * Triggers an opendata connector ingestion by creating a Pipeline CRD. The connector
         * identified by <code>connector_slug</code> fetches data and writes a Parquet object to the
         * per-org Ceph RGW bucket resolved from <code>data_container_id</code>. Requires org-editor
         * role on the pipeline's org.
         *
         * @param createConnectorIngestRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<PipelineResponseData> createIngestion(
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
         * @return the status, headers and body
         */
        public ApiResponse<PipelineResponseData> createIngestion(
                final CreateConnectorIngestRequest createConnectorIngestRequest,
                final RequestOptions requestOptions) {
            return OpenData.this
                    .exchangeCreateIngestion(createConnectorIngestRequest, requestOptions)
                    .sendRaw();
        }
    }
}
