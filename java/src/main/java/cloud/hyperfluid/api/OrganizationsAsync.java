// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CheckOrganizationNameAvailabilityResponseData;
import cloud.hyperfluid.models.CreateOrganizationRequestBody;
import cloud.hyperfluid.models.Org;
import cloud.hyperfluid.models.OrganizationOverviewResponse;
import cloud.hyperfluid.models.SetOrganizationLogsRetentionRequestBody;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code organizations} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OrganizationsAsync {
    private final Organizations sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OrganizationsAsync(Organizations sync) {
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
     * {@code GET /api/v1/organizations}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<List<Org>> list() {
        return list(OrganizationsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations}.
     *
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<Org>> list(final OrganizationsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Org>> list(final RequestOptions requestOptions) {
        return list(OrganizationsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations}.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Org>> list(
            final OrganizationsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/crd}.
     *
     * @param createOrganizationRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> createCrd(
            final CreateOrganizationRequestBody createOrganizationRequestBody) {
        return createCrd(createOrganizationRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/crd}.
     *
     * @param createOrganizationRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> createCrd(
            final CreateOrganizationRequestBody createOrganizationRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(createOrganizationRequestBody, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/name-availability}.
     *
     * @param slug the {@code slug} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<CheckOrganizationNameAvailabilityResponseData> checkNameAvailability(
            final String slug) {
        return checkNameAvailability(slug, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/name-availability}.
     *
     * @param slug the {@code slug} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CheckOrganizationNameAvailabilityResponseData> checkNameAvailability(
            final String slug, final RequestOptions requestOptions) {
        return sync.exchangeCheckNameAvailability(slug, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Org> retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Org> retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId) {
        return deleteCrd(organizationId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, requestOptions).sendAsync();
    }

    /**
     * Set (or clear) the org's per-org logs retention (ADR-0020).
     *
     * <p>This is a query-time visibility clamp: the console never surfaces logs older than <code>
     * logs_retention_days</code> to the org's members. Disk retention stays global (30d) —
     * VictoriaLogs OSS has no per-tenant disk retention. <code>null</code> clears the clamp; a
     * value must be within <code>1..=30</code>.
     *
     * <p>Gated by <code>Permission::OrganizationUpdate</code> ("Change organization settings") —
     * the same permission any org-settings mutation requires — plus the org member guard, mirroring
     * the org detail route's scope.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrganizationLogsRetentionRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Org> updateLogsRetention(
            final UUID organizationId,
            final SetOrganizationLogsRetentionRequestBody setOrganizationLogsRetentionRequestBody) {
        return updateLogsRetention(
                organizationId, setOrganizationLogsRetentionRequestBody, RequestOptions.none());
    }

    /**
     * Set (or clear) the org's per-org logs retention (ADR-0020).
     *
     * <p>This is a query-time visibility clamp: the console never surfaces logs older than <code>
     * logs_retention_days</code> to the org's members. Disk retention stays global (30d) —
     * VictoriaLogs OSS has no per-tenant disk retention. <code>null</code> clears the clamp; a
     * value must be within <code>1..=30</code>.
     *
     * <p>Gated by <code>Permission::OrganizationUpdate</code> ("Change organization settings") —
     * the same permission any org-settings mutation requires — plus the org member guard, mirroring
     * the org detail route's scope.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrganizationLogsRetentionRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Org> updateLogsRetention(
            final UUID organizationId,
            final SetOrganizationLogsRetentionRequestBody setOrganizationLogsRetentionRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateLogsRetention(
                        organizationId, setOrganizationLogsRetentionRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationOverviewResponse> retrieveOverview(
            final UUID organizationId) {
        return retrieveOverview(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationOverviewResponse> retrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOverview(organizationId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Org>>> list() {
            return list(OrganizationsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations}.
         *
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Org>>> list(
                final OrganizationsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Org>>> list(final RequestOptions requestOptions) {
            return list(OrganizationsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations}.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Org>>> list(
                final OrganizationsListOptions options, final RequestOptions requestOptions) {
            return sync.exchangeList(options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/crd}.
         *
         * @param createOrganizationRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createCrd(
                final CreateOrganizationRequestBody createOrganizationRequestBody) {
            return createCrd(createOrganizationRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/crd}.
         *
         * @param createOrganizationRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createCrd(
                final CreateOrganizationRequestBody createOrganizationRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(createOrganizationRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/name-availability}.
         *
         * @param slug the {@code slug} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckOrganizationNameAvailabilityResponseData>>
                checkNameAvailability(final String slug) {
            return checkNameAvailability(slug, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/name-availability}.
         *
         * @param slug the {@code slug} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckOrganizationNameAvailabilityResponseData>>
                checkNameAvailability(final String slug, final RequestOptions requestOptions) {
            return sync.exchangeCheckNameAvailability(slug, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Org>> retrieve(final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Org>> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(final UUID organizationId) {
            return deleteCrd(organizationId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * Set (or clear) the org's per-org logs retention (ADR-0020).
         *
         * <p>This is a query-time visibility clamp: the console never surfaces logs older than
         * <code>logs_retention_days</code> to the org's members. Disk retention stays global (30d)
         * — VictoriaLogs OSS has no per-tenant disk retention. <code>null</code> clears the clamp;
         * a value must be within <code>1..=30</code>.
         *
         * <p>Gated by <code>Permission::OrganizationUpdate</code> ("Change organization settings")
         * — the same permission any org-settings mutation requires — plus the org member guard,
         * mirroring the org detail route's scope.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrganizationLogsRetentionRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Org>> updateLogsRetention(
                final UUID organizationId,
                final SetOrganizationLogsRetentionRequestBody
                        setOrganizationLogsRetentionRequestBody) {
            return updateLogsRetention(
                    organizationId, setOrganizationLogsRetentionRequestBody, RequestOptions.none());
        }

        /**
         * Set (or clear) the org's per-org logs retention (ADR-0020).
         *
         * <p>This is a query-time visibility clamp: the console never surfaces logs older than
         * <code>logs_retention_days</code> to the org's members. Disk retention stays global (30d)
         * — VictoriaLogs OSS has no per-tenant disk retention. <code>null</code> clears the clamp;
         * a value must be within <code>1..=30</code>.
         *
         * <p>Gated by <code>Permission::OrganizationUpdate</code> ("Change organization settings")
         * — the same permission any org-settings mutation requires — plus the org member guard,
         * mirroring the org detail route's scope.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrganizationLogsRetentionRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Org>> updateLogsRetention(
                final UUID organizationId,
                final SetOrganizationLogsRetentionRequestBody
                        setOrganizationLogsRetentionRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateLogsRetention(
                            organizationId, setOrganizationLogsRetentionRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationOverviewResponse>> retrieveOverview(
                final UUID organizationId) {
            return retrieveOverview(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationOverviewResponse>> retrieveOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOverview(organizationId, requestOptions).sendRawAsync();
        }
    }
}
