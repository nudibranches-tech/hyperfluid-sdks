// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateDomainVerificationRequestBody;
import cloud.hyperfluid.models.DomainVerificationResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code domain_verifications} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DomainVerificationsAsync {
    private final DomainVerifications sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DomainVerificationsAsync(DomainVerifications sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/domains}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<DomainVerificationResponse>> listOrganizationDomains(
            final UUID organizationId) {
        return listOrganizationDomains(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/domains}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DomainVerificationResponse>> listOrganizationDomains(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationDomains(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/domains}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createDomainVerificationRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<DomainVerificationResponse> createOrganizationDomain(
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
     * @return the response body, once received
     */
    public CompletableFuture<DomainVerificationResponse> createOrganizationDomain(
            final UUID organizationId,
            final CreateDomainVerificationRequestBody createDomainVerificationRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationDomain(
                        organizationId, createDomainVerificationRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/domains/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DomainVerificationResponse> retrieveOrganizationDomain(
            final UUID organizationId, final UUID id) {
        return retrieveOrganizationDomain(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/domains/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DomainVerificationResponse> retrieveOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationDomain(organizationId, id, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/domains/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationDomain(
            final UUID organizationId, final UUID id) {
        return deleteOrganizationDomain(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/domains/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationDomain(organizationId, id, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DomainVerificationResponse> rotateTokenOrganizationDomain(
            final UUID organizationId, final UUID id) {
        return rotateTokenOrganizationDomain(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DomainVerificationResponse> rotateTokenOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeRotateTokenOrganizationDomain(organizationId, id, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DomainVerificationResponse> verifyNowOrganizationDomain(
            final UUID organizationId, final UUID id) {
        return verifyNowOrganizationDomain(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DomainVerificationResponse> verifyNowOrganizationDomain(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeVerifyNowOrganizationDomain(organizationId, id, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/domains}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DomainVerificationResponse>>>
                listOrganizationDomains(final UUID organizationId) {
            return listOrganizationDomains(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/domains}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DomainVerificationResponse>>>
                listOrganizationDomains(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationDomains(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/domains}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createDomainVerificationRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DomainVerificationResponse>> createOrganizationDomain(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DomainVerificationResponse>> createOrganizationDomain(
                final UUID organizationId,
                final CreateDomainVerificationRequestBody createDomainVerificationRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationDomain(
                            organizationId, createDomainVerificationRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/domains/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DomainVerificationResponse>>
                retrieveOrganizationDomain(final UUID organizationId, final UUID id) {
            return retrieveOrganizationDomain(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/domains/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DomainVerificationResponse>>
                retrieveOrganizationDomain(
                        final UUID organizationId,
                        final UUID id,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationDomain(organizationId, id, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/domains/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationDomain(
                final UUID organizationId, final UUID id) {
            return deleteOrganizationDomain(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/domains/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationDomain(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationDomain(organizationId, id, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DomainVerificationResponse>>
                rotateTokenOrganizationDomain(final UUID organizationId, final UUID id) {
            return rotateTokenOrganizationDomain(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DomainVerificationResponse>>
                rotateTokenOrganizationDomain(
                        final UUID organizationId,
                        final UUID id,
                        final RequestOptions requestOptions) {
            return sync.exchangeRotateTokenOrganizationDomain(organizationId, id, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DomainVerificationResponse>>
                verifyNowOrganizationDomain(final UUID organizationId, final UUID id) {
            return verifyNowOrganizationDomain(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DomainVerificationResponse>>
                verifyNowOrganizationDomain(
                        final UUID organizationId,
                        final UUID id,
                        final RequestOptions requestOptions) {
            return sync.exchangeVerifyNowOrganizationDomain(organizationId, id, requestOptions)
                    .sendRawAsync();
        }
    }
}
