// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateDomainVerificationRequestBody;
import cloud.hyperfluid.models.DomainVerificationResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code domain_verifications} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class DomainVerifications {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DomainVerifications(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/domains}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<DomainVerificationResponse> listOrganizationDomains(final UUID organizationId) {
        return listOrganizationDomains(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/domains}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DomainVerificationResponse> listOrganizationDomains(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationDomains(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DomainVerificationResponse>> exchangeListOrganizationDomains(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("domains")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<DomainVerificationResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/domains}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createDomainVerificationRequestBody the request body
     * @return the response body
     */
    public DomainVerificationResponse createOrganizationDomain(
            final UUID organizationId,
            final CreateDomainVerificationRequestBody createDomainVerificationRequestBody) {
        return createOrganizationDomain(
                organizationId, createDomainVerificationRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/domains}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createDomainVerificationRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DomainVerificationResponse createOrganizationDomain(
            final UUID organizationId,
            final CreateDomainVerificationRequestBody createDomainVerificationRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationDomain(
                        organizationId, createDomainVerificationRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DomainVerificationResponse> exchangeCreateOrganizationDomain(
            final UUID organizationId,
            final CreateDomainVerificationRequestBody createDomainVerificationRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createDomainVerificationRequestBody, "body");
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
                        .addPathSegments("domains")
                        .build();
        return client.call("POST", url)
                .json(createDomainVerificationRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(DomainVerificationResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/domains/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public DomainVerificationResponse retrieveOrganizationDomain(
            final UUID organizationId, final UUID id) {
        return retrieveOrganizationDomain(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/domains/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DomainVerificationResponse retrieveOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationDomain(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DomainVerificationResponse> exchangeRetrieveOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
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
                        .addPathSegments("domains")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(DomainVerificationResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/domains/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     */
    public void deleteOrganizationDomain(final UUID organizationId, final UUID id) {
        deleteOrganizationDomain(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/domains/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationDomain(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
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
                        .addPathSegments("domains")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public DomainVerificationResponse rotateTokenOrganizationDomain(
            final UUID organizationId, final UUID id) {
        return rotateTokenOrganizationDomain(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DomainVerificationResponse rotateTokenOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeRotateTokenOrganizationDomain(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DomainVerificationResponse> exchangeRotateTokenOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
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
                        .addPathSegments("domains")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("rotate-token")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(DomainVerificationResponse.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public DomainVerificationResponse verifyNowOrganizationDomain(
            final UUID organizationId, final UUID id) {
        return verifyNowOrganizationDomain(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DomainVerificationResponse verifyNowOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeVerifyNowOrganizationDomain(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DomainVerificationResponse> exchangeVerifyNowOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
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
                        .addPathSegments("domains")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("verify-now")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(DomainVerificationResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/domains}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DomainVerificationResponse>> listOrganizationDomains(
                final UUID organizationId) {
            return listOrganizationDomains(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/domains}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DomainVerificationResponse>> listOrganizationDomains(
                final UUID organizationId, final RequestOptions requestOptions) {
            return DomainVerifications.this
                    .exchangeListOrganizationDomains(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/domains}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createDomainVerificationRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<DomainVerificationResponse> createOrganizationDomain(
                final UUID organizationId,
                final CreateDomainVerificationRequestBody createDomainVerificationRequestBody) {
            return createOrganizationDomain(
                    organizationId, createDomainVerificationRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/domains}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createDomainVerificationRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DomainVerificationResponse> createOrganizationDomain(
                final UUID organizationId,
                final CreateDomainVerificationRequestBody createDomainVerificationRequestBody,
                final RequestOptions requestOptions) {
            return DomainVerifications.this
                    .exchangeCreateOrganizationDomain(
                            organizationId, createDomainVerificationRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/domains/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DomainVerificationResponse> retrieveOrganizationDomain(
                final UUID organizationId, final UUID id) {
            return retrieveOrganizationDomain(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/domains/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DomainVerificationResponse> retrieveOrganizationDomain(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return DomainVerifications.this
                    .exchangeRetrieveOrganizationDomain(organizationId, id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/domains/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationDomain(
                final UUID organizationId, final UUID id) {
            return deleteOrganizationDomain(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/domains/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationDomain(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return DomainVerifications.this
                    .exchangeDeleteOrganizationDomain(organizationId, id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DomainVerificationResponse> rotateTokenOrganizationDomain(
                final UUID organizationId, final UUID id) {
            return rotateTokenOrganizationDomain(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DomainVerificationResponse> rotateTokenOrganizationDomain(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return DomainVerifications.this
                    .exchangeRotateTokenOrganizationDomain(organizationId, id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DomainVerificationResponse> verifyNowOrganizationDomain(
                final UUID organizationId, final UUID id) {
            return verifyNowOrganizationDomain(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DomainVerificationResponse> verifyNowOrganizationDomain(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return DomainVerifications.this
                    .exchangeVerifyNowOrganizationDomain(organizationId, id, requestOptions)
                    .sendRaw();
        }
    }
}
