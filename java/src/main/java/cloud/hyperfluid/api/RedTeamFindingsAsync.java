// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RedTeamIdentityDetailResponse;
import cloud.hyperfluid.models.RedTeamIdentityResponse;
import cloud.hyperfluid.models.RedTeamOwnerValidationRequest;
import cloud.hyperfluid.models.RedTeamRunResponse;
import cloud.hyperfluid.models.RedTeamTriageEventResponse;
import cloud.hyperfluid.models.RedTeamTriageRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code red_team.findings} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RedTeamFindingsAsync {
    private final RedTeamFindings sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RedTeamFindingsAsync(RedTeamFindings sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamIdentityResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, RedTeamFindingsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamIdentityResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final RedTeamFindingsListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamIdentityResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, RedTeamFindingsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamIdentityResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final RedTeamFindingsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamIdentityDetailResponse> retrieve(
            final UUID organizationId, final UUID harborId, final UUID identityId) {
        return retrieve(organizationId, harborId, identityId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamIdentityDetailResponse> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, identityId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamTriageEventResponse>> listEvents(
            final UUID organizationId, final UUID harborId, final UUID identityId) {
        return listEvents(organizationId, harborId, identityId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamTriageEventResponse>> listEvents(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RequestOptions requestOptions) {
        return sync.exchangeListEvents(organizationId, harborId, identityId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @param redTeamOwnerValidationRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamIdentityResponse> updateOwnerValidation(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RedTeamOwnerValidationRequest redTeamOwnerValidationRequest) {
        return updateOwnerValidation(
                organizationId,
                harborId,
                identityId,
                redTeamOwnerValidationRequest,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @param redTeamOwnerValidationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamIdentityResponse> updateOwnerValidation(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RedTeamOwnerValidationRequest redTeamOwnerValidationRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOwnerValidation(
                        organizationId,
                        harborId,
                        identityId,
                        redTeamOwnerValidationRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * Starts a re-test: a tracked, <code>quick</code> run scoped to the files the finding's latest
     * record names, with the repository's prior context. Needs <code>red_team:run</code> (checked
     * by the route) and <code>red_team:findings_read</code> (checked by the service, IDN-2).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRunResponse> retest(
            final UUID organizationId, final UUID harborId, final UUID identityId) {
        return retest(organizationId, harborId, identityId, RequestOptions.none());
    }

    /**
     * Starts a re-test: a tracked, <code>quick</code> run scoped to the files the finding's latest
     * record names, with the repository's prior context. Needs <code>red_team:run</code> (checked
     * by the route) and <code>red_team:findings_read</code> (checked by the service, IDN-2).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRunResponse> retest(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetest(organizationId, harborId, identityId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @param redTeamTriageRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamIdentityResponse> updateTriage(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RedTeamTriageRequest redTeamTriageRequest) {
        return updateTriage(
                organizationId, harborId, identityId, redTeamTriageRequest, RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @param redTeamTriageRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamIdentityResponse> updateTriage(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RedTeamTriageRequest redTeamTriageRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateTriage(
                        organizationId, harborId, identityId, redTeamTriageRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamIdentityResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    RedTeamFindingsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamIdentityResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RedTeamFindingsListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamIdentityResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(
                    organizationId, harborId, RedTeamFindingsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamIdentityResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RedTeamFindingsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamIdentityDetailResponse>> retrieve(
                final UUID organizationId, final UUID harborId, final UUID identityId) {
            return retrieve(organizationId, harborId, identityId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamIdentityDetailResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, identityId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamTriageEventResponse>>> listEvents(
                final UUID organizationId, final UUID harborId, final UUID identityId) {
            return listEvents(organizationId, harborId, identityId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamTriageEventResponse>>> listEvents(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RequestOptions requestOptions) {
            return sync.exchangeListEvents(organizationId, harborId, identityId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @param redTeamOwnerValidationRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamIdentityResponse>> updateOwnerValidation(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RedTeamOwnerValidationRequest redTeamOwnerValidationRequest) {
            return updateOwnerValidation(
                    organizationId,
                    harborId,
                    identityId,
                    redTeamOwnerValidationRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @param redTeamOwnerValidationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamIdentityResponse>> updateOwnerValidation(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RedTeamOwnerValidationRequest redTeamOwnerValidationRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOwnerValidation(
                            organizationId,
                            harborId,
                            identityId,
                            redTeamOwnerValidationRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Starts a re-test: a tracked, <code>quick</code> run scoped to the files the finding's
         * latest record names, with the repository's prior context. Needs <code>red_team:run</code>
         * (checked by the route) and <code>red_team:findings_read</code> (checked by the service,
         * IDN-2).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRunResponse>> retest(
                final UUID organizationId, final UUID harborId, final UUID identityId) {
            return retest(organizationId, harborId, identityId, RequestOptions.none());
        }

        /**
         * Starts a re-test: a tracked, <code>quick</code> run scoped to the files the finding's
         * latest record names, with the repository's prior context. Needs <code>red_team:run</code>
         * (checked by the route) and <code>red_team:findings_read</code> (checked by the service,
         * IDN-2).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRunResponse>> retest(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetest(organizationId, harborId, identityId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @param redTeamTriageRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamIdentityResponse>> updateTriage(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RedTeamTriageRequest redTeamTriageRequest) {
            return updateTriage(
                    organizationId,
                    harborId,
                    identityId,
                    redTeamTriageRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @param redTeamTriageRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamIdentityResponse>> updateTriage(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RedTeamTriageRequest redTeamTriageRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateTriage(
                            organizationId,
                            harborId,
                            identityId,
                            redTeamTriageRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
