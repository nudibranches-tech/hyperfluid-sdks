// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.HarborBudgetResponse;
import cloud.hyperfluid.models.HarborBudgetsResponse;
import cloud.hyperfluid.models.HarborStorageBudget;
import cloud.hyperfluid.models.StorageLimitMatrix;
import cloud.hyperfluid.models.VolumeBackendListing;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code volume_backends} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class VolumeBackendsAsync {
    private final VolumeBackends sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public VolumeBackendsAsync(VolumeBackends sync) {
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
     * The storage budget of one harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<HarborBudgetResponse> retrieveOrganizationHarborStorageBudget(
            final UUID organizationId, final UUID harborId) {
        return retrieveOrganizationHarborStorageBudget(
                organizationId, harborId, RequestOptions.none());
    }

    /**
     * The storage budget of one harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HarborBudgetResponse> retrieveOrganizationHarborStorageBudget(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationHarborStorageBudget(
                        organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * Set the storage budget of a harbor, replacing any previous one.
     *
     * <p>Each cell must be at most the organization's effective limit at the same level (an absent
     * or unlimited organization level allows any budget); budgets may add up to more than the
     * organization's limit. <code>-1</code> is unlimited. The budget bounds the harbor in the
     * locked admission of every create and, through the operator, as a per-class <code>
     * ResourceQuota</code> in the harbor namespace.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param harborStorageBudget the request body
     * @return the response body, once received
     */
    public CompletableFuture<HarborBudgetResponse> updateOrganizationHarborStorageBudget(
            final UUID organizationId,
            final UUID harborId,
            final HarborStorageBudget harborStorageBudget) {
        return updateOrganizationHarborStorageBudget(
                organizationId, harborId, harborStorageBudget, RequestOptions.none());
    }

    /**
     * Set the storage budget of a harbor, replacing any previous one.
     *
     * <p>Each cell must be at most the organization's effective limit at the same level (an absent
     * or unlimited organization level allows any budget); budgets may add up to more than the
     * organization's limit. <code>-1</code> is unlimited. The budget bounds the harbor in the
     * locked admission of every create and, through the operator, as a per-class <code>
     * ResourceQuota</code> in the harbor namespace.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param harborStorageBudget the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HarborBudgetResponse> updateOrganizationHarborStorageBudget(
            final UUID organizationId,
            final UUID harborId,
            final HarborStorageBudget harborStorageBudget,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationHarborStorageBudget(
                        organizationId, harborId, harborStorageBudget, requestOptions)
                .sendAsync();
    }

    /**
     * Remove the storage budget of a harbor: it shares the organization's limits again. Volumes
     * already there are untouched.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationHarborStorageBudget(
            final UUID organizationId, final UUID harborId) {
        return deleteOrganizationHarborStorageBudget(
                organizationId, harborId, RequestOptions.none());
    }

    /**
     * Remove the storage budget of a harbor: it shares the organization's limits again. Volumes
     * already there are untouched.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationHarborStorageBudget(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationHarborStorageBudget(
                        organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * Every storage budget of the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<HarborBudgetsResponse> listOrganizationStorageBudgets(
            final UUID organizationId) {
        return listOrganizationStorageBudgets(organizationId, RequestOptions.none());
    }

    /**
     * Every storage budget of the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HarborBudgetsResponse> listOrganizationStorageBudgets(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationStorageBudgets(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * The organization's granular storage limits, usage and harbor budgets.
     *
     * <p>One cell per backend, per counted product and per (backend, product) pair that has a limit
     * or a volume, plus <code>max_volume_gb</code> and <code>max_volumes</code>. A cell over its
     * limit (a limit lowered below what is in use) is flagged <code>over_limit</code>: nothing is
     * deleted, the cell just cannot grow.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<StorageLimitMatrix> listOrganizationStorageLimits(
            final UUID organizationId) {
        return listOrganizationStorageLimits(organizationId, RequestOptions.none());
    }

    /**
     * The organization's granular storage limits, usage and harbor budgets.
     *
     * <p>One cell per backend, per counted product and per (backend, product) pair that has a limit
     * or a volume, plus <code>max_volume_gb</code> and <code>max_volumes</code>. A cell over its
     * limit (a limit lowered below what is in use) is flagged <code>over_limit</code>: nothing is
     * deleted, the cell just cannot grow.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<StorageLimitMatrix> listOrganizationStorageLimits(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationStorageLimits(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * The volume backends the organization may use.
     *
     * <p>Backends that are not <code>Ready</code> are listed with <code>ready: false</code>; a
     * create naming one is refused. Under the <code>Off</code> catalogue mode the list is the same
     * and <code>default</code> is <code>null</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VolumeBackendListing> list(final UUID organizationId) {
        return list(organizationId, VolumeBackendsListOptions.none(), RequestOptions.none());
    }

    /**
     * The volume backends the organization may use.
     *
     * <p>Backends that are not <code>Ready</code> are listed with <code>ready: false</code>; a
     * create naming one is refused. Under the <code>Off</code> catalogue mode the list is the same
     * and <code>default</code> is <code>null</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<VolumeBackendListing> list(
            final UUID organizationId, final VolumeBackendsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * The volume backends the organization may use.
     *
     * <p>Backends that are not <code>Ready</code> are listed with <code>ready: false</code>; a
     * create naming one is refused. Under the <code>Off</code> catalogue mode the list is the same
     * and <code>default</code> is <code>null</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VolumeBackendListing> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, VolumeBackendsListOptions.none(), requestOptions);
    }

    /**
     * The volume backends the organization may use.
     *
     * <p>Backends that are not <code>Ready</code> are listed with <code>ready: false</code>; a
     * create naming one is refused. Under the <code>Off</code> catalogue mode the list is the same
     * and <code>default</code> is <code>null</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VolumeBackendListing> list(
            final UUID organizationId,
            final VolumeBackendsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The storage budget of one harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborBudgetResponse>>
                retrieveOrganizationHarborStorageBudget(
                        final UUID organizationId, final UUID harborId) {
            return retrieveOrganizationHarborStorageBudget(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * The storage budget of one harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborBudgetResponse>>
                retrieveOrganizationHarborStorageBudget(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationHarborStorageBudget(
                            organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Set the storage budget of a harbor, replacing any previous one.
         *
         * <p>Each cell must be at most the organization's effective limit at the same level (an
         * absent or unlimited organization level allows any budget); budgets may add up to more
         * than the organization's limit. <code>-1</code> is unlimited. The budget bounds the harbor
         * in the locked admission of every create and, through the operator, as a per-class <code>
         * ResourceQuota</code> in the harbor namespace.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param harborStorageBudget the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborBudgetResponse>>
                updateOrganizationHarborStorageBudget(
                        final UUID organizationId,
                        final UUID harborId,
                        final HarborStorageBudget harborStorageBudget) {
            return updateOrganizationHarborStorageBudget(
                    organizationId, harborId, harborStorageBudget, RequestOptions.none());
        }

        /**
         * Set the storage budget of a harbor, replacing any previous one.
         *
         * <p>Each cell must be at most the organization's effective limit at the same level (an
         * absent or unlimited organization level allows any budget); budgets may add up to more
         * than the organization's limit. <code>-1</code> is unlimited. The budget bounds the harbor
         * in the locked admission of every create and, through the operator, as a per-class <code>
         * ResourceQuota</code> in the harbor namespace.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param harborStorageBudget the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborBudgetResponse>>
                updateOrganizationHarborStorageBudget(
                        final UUID organizationId,
                        final UUID harborId,
                        final HarborStorageBudget harborStorageBudget,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationHarborStorageBudget(
                            organizationId, harborId, harborStorageBudget, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Remove the storage budget of a harbor: it shares the organization's limits again. Volumes
         * already there are untouched.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationHarborStorageBudget(
                final UUID organizationId, final UUID harborId) {
            return deleteOrganizationHarborStorageBudget(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * Remove the storage budget of a harbor: it shares the organization's limits again. Volumes
         * already there are untouched.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationHarborStorageBudget(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationHarborStorageBudget(
                            organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Every storage budget of the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborBudgetsResponse>> listOrganizationStorageBudgets(
                final UUID organizationId) {
            return listOrganizationStorageBudgets(organizationId, RequestOptions.none());
        }

        /**
         * Every storage budget of the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborBudgetsResponse>> listOrganizationStorageBudgets(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationStorageBudgets(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The organization's granular storage limits, usage and harbor budgets.
         *
         * <p>One cell per backend, per counted product and per (backend, product) pair that has a
         * limit or a volume, plus <code>max_volume_gb</code> and <code>max_volumes</code>. A cell
         * over its limit (a limit lowered below what is in use) is flagged <code>over_limit</code>:
         * nothing is deleted, the cell just cannot grow.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StorageLimitMatrix>> listOrganizationStorageLimits(
                final UUID organizationId) {
            return listOrganizationStorageLimits(organizationId, RequestOptions.none());
        }

        /**
         * The organization's granular storage limits, usage and harbor budgets.
         *
         * <p>One cell per backend, per counted product and per (backend, product) pair that has a
         * limit or a volume, plus <code>max_volume_gb</code> and <code>max_volumes</code>. A cell
         * over its limit (a limit lowered below what is in use) is flagged <code>over_limit</code>:
         * nothing is deleted, the cell just cannot grow.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StorageLimitMatrix>> listOrganizationStorageLimits(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationStorageLimits(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The volume backends the organization may use.
         *
         * <p>Backends that are not <code>Ready</code> are listed with <code>ready: false</code>; a
         * create naming one is refused. Under the <code>Off</code> catalogue mode the list is the
         * same and <code>default</code> is <code>null</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeBackendListing>> list(
                final UUID organizationId) {
            return list(organizationId, VolumeBackendsListOptions.none(), RequestOptions.none());
        }

        /**
         * The volume backends the organization may use.
         *
         * <p>Backends that are not <code>Ready</code> are listed with <code>ready: false</code>; a
         * create naming one is refused. Under the <code>Off</code> catalogue mode the list is the
         * same and <code>default</code> is <code>null</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeBackendListing>> list(
                final UUID organizationId, final VolumeBackendsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * The volume backends the organization may use.
         *
         * <p>Backends that are not <code>Ready</code> are listed with <code>ready: false</code>; a
         * create naming one is refused. Under the <code>Off</code> catalogue mode the list is the
         * same and <code>default</code> is <code>null</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeBackendListing>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, VolumeBackendsListOptions.none(), requestOptions);
        }

        /**
         * The volume backends the organization may use.
         *
         * <p>Backends that are not <code>Ready</code> are listed with <code>ready: false</code>; a
         * create naming one is refused. Under the <code>Off</code> catalogue mode the list is the
         * same and <code>default</code> is <code>null</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeBackendListing>> list(
                final UUID organizationId,
                final VolumeBackendsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
        }
    }
}
