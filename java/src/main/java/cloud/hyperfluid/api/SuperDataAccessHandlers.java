// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.EffectiveDataAccessResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code super_data_access_handlers} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class SuperDataAccessHandlers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SuperDataAccessHandlers(HyperfluidHttpClient client) {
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
     * What the caller may do on a table, and why not where they may not.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalog the {@code catalog} required parameter
     * @param schema the {@code schema} required parameter
     * @param table the {@code table} required parameter
     * @return the response body
     */
    public EffectiveDataAccessResponse retrieveOrgDataDockDataAccessEffective(
            final UUID organizationId,
            final UUID dataDockId,
            final String catalog,
            final String schema,
            final String table) {
        return retrieveOrgDataDockDataAccessEffective(
                organizationId, dataDockId, catalog, schema, table, RequestOptions.none());
    }

    /**
     * What the caller may do on a table, and why not where they may not.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalog the {@code catalog} required parameter
     * @param schema the {@code schema} required parameter
     * @param table the {@code table} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EffectiveDataAccessResponse retrieveOrgDataDockDataAccessEffective(
            final UUID organizationId,
            final UUID dataDockId,
            final String catalog,
            final String schema,
            final String table,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrgDataDockDataAccessEffective(
                        organizationId, dataDockId, catalog, schema, table, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EffectiveDataAccessResponse>
            exchangeRetrieveOrgDataDockDataAccessEffective(
                    final UUID organizationId,
                    final UUID dataDockId,
                    final String catalog,
                    final String schema,
                    final String table,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(catalog, "catalog");
        Objects.requireNonNull(schema, "schema");
        Objects.requireNonNull(table, "table");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("data-access/effective");
        url.addQueryParameter("catalog", catalog);
        url.addQueryParameter("schema", schema);
        url.addQueryParameter("table", table);
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(EffectiveDataAccessResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * What the caller may do on a table, and why not where they may not.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalog the {@code catalog} required parameter
         * @param schema the {@code schema} required parameter
         * @param table the {@code table} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<EffectiveDataAccessResponse> retrieveOrgDataDockDataAccessEffective(
                final UUID organizationId,
                final UUID dataDockId,
                final String catalog,
                final String schema,
                final String table) {
            return retrieveOrgDataDockDataAccessEffective(
                    organizationId, dataDockId, catalog, schema, table, RequestOptions.none());
        }

        /**
         * What the caller may do on a table, and why not where they may not.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalog the {@code catalog} required parameter
         * @param schema the {@code schema} required parameter
         * @param table the {@code table} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EffectiveDataAccessResponse> retrieveOrgDataDockDataAccessEffective(
                final UUID organizationId,
                final UUID dataDockId,
                final String catalog,
                final String schema,
                final String table,
                final RequestOptions requestOptions) {
            return SuperDataAccessHandlers.this
                    .exchangeRetrieveOrgDataDockDataAccessEffective(
                            organizationId, dataDockId, catalog, schema, table, requestOptions)
                    .sendRaw();
        }
    }
}
