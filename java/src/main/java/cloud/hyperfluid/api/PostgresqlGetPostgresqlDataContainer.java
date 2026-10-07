// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PostgresqlConnectorDetail;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code postgresql_get_postgresql_data_container} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class PostgresqlGetPostgresqlDataContainer {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public PostgresqlGetPostgresqlDataContainer(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/data-containers/postgresql/{data_container_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public PostgresqlConnectorDetail retrieveDataContainerPostgresql(final UUID dataContainerId) {
        return retrieveDataContainerPostgresql(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/postgresql/{data_container_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PostgresqlConnectorDetail retrieveDataContainerPostgresql(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeRetrieveDataContainerPostgresql(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PostgresqlConnectorDetail>
            exchangeRetrieveDataContainerPostgresql(
                    final UUID dataContainerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers/postgresql")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(PostgresqlConnectorDetail.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-containers/postgresql/{data_container_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PostgresqlConnectorDetail> retrieveDataContainerPostgresql(
                final UUID dataContainerId) {
            return retrieveDataContainerPostgresql(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/postgresql/{data_container_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PostgresqlConnectorDetail> retrieveDataContainerPostgresql(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return PostgresqlGetPostgresqlDataContainer.this
                    .exchangeRetrieveDataContainerPostgresql(dataContainerId, requestOptions)
                    .sendRaw();
        }
    }
}
