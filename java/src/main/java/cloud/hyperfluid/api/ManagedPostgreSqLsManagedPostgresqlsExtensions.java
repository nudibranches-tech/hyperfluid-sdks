// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ManagedPostgresqlExtensionsResponse;
import cloud.hyperfluid.models.SetManagedPostgresqlExtensionsRequestBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code managed_postgre_sq_ls.managed_postgresqls.extensions} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class ManagedPostgreSqLsManagedPostgresqlsExtensions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ManagedPostgreSqLsManagedPostgresqlsExtensions(HyperfluidHttpClient client) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public ManagedPostgresqlExtensionsResponse list(
            final UUID organizationId, final UUID instanceId) {
        return list(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedPostgresqlExtensionsResponse list(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlExtensionsResponse> exchangeList(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("extensions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlExtensionsResponse.class);
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param setManagedPostgresqlExtensionsRequestBody the request body
     */
    public void update(
            final UUID organizationId,
            final UUID instanceId,
            final SetManagedPostgresqlExtensionsRequestBody
                    setManagedPostgresqlExtensionsRequestBody) {
        update(
                organizationId,
                instanceId,
                setManagedPostgresqlExtensionsRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param setManagedPostgresqlExtensionsRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void update(
            final UUID organizationId,
            final UUID instanceId,
            final SetManagedPostgresqlExtensionsRequestBody
                    setManagedPostgresqlExtensionsRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdate(
                        organizationId,
                        instanceId,
                        setManagedPostgresqlExtensionsRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdate(
            final UUID organizationId,
            final UUID instanceId,
            final SetManagedPostgresqlExtensionsRequestBody
                    setManagedPostgresqlExtensionsRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(setManagedPostgresqlExtensionsRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("extensions")
                        .build();
        return client.call("PUT", url)
                .json(setManagedPostgresqlExtensionsRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlExtensionsResponse> list(
                final UUID organizationId, final UUID instanceId) {
            return list(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlExtensionsResponse> list(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqLsManagedPostgresqlsExtensions.this
                    .exchangeList(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param setManagedPostgresqlExtensionsRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
                final UUID organizationId,
                final UUID instanceId,
                final SetManagedPostgresqlExtensionsRequestBody
                        setManagedPostgresqlExtensionsRequestBody) {
            return update(
                    organizationId,
                    instanceId,
                    setManagedPostgresqlExtensionsRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param setManagedPostgresqlExtensionsRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
                final UUID organizationId,
                final UUID instanceId,
                final SetManagedPostgresqlExtensionsRequestBody
                        setManagedPostgresqlExtensionsRequestBody,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqLsManagedPostgresqlsExtensions.this
                    .exchangeUpdate(
                            organizationId,
                            instanceId,
                            setManagedPostgresqlExtensionsRequestBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
