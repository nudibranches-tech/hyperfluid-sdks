// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DataDockSearchRequest;
import cloud.hyperfluid.models.DataDockSearchResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code super_search_handlers} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class SuperSearchHandlers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SuperSearchHandlers(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/data-docks/{data_dock_id}/search}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param dataDockSearchRequest the request body
     * @return the response body
     */
    public DataDockSearchResponse searchDataDock(
            final UUID dataDockId, final DataDockSearchRequest dataDockSearchRequest) {
        return searchDataDock(dataDockId, dataDockSearchRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/search}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param dataDockSearchRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DataDockSearchResponse searchDataDock(
            final UUID dataDockId,
            final DataDockSearchRequest dataDockSearchRequest,
            final RequestOptions requestOptions) {
        return exchangeSearchDataDock(dataDockId, dataDockSearchRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DataDockSearchResponse> exchangeSearchDataDock(
            final UUID dataDockId,
            final DataDockSearchRequest dataDockSearchRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(dataDockSearchRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("search")
                        .build();
        return client.call("POST", url)
                .json(dataDockSearchRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returning(DataDockSearchResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/search}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param dataDockSearchRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DataDockSearchResponse> searchDataDock(
                final UUID dataDockId, final DataDockSearchRequest dataDockSearchRequest) {
            return searchDataDock(dataDockId, dataDockSearchRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/search}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param dataDockSearchRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DataDockSearchResponse> searchDataDock(
                final UUID dataDockId,
                final DataDockSearchRequest dataDockSearchRequest,
                final RequestOptions requestOptions) {
            return SuperSearchHandlers.this
                    .exchangeSearchDataDock(dataDockId, dataDockSearchRequest, requestOptions)
                    .sendRaw();
        }
    }
}
