// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.HarborBudgetResponse;
import cloud.hyperfluid.models.HarborBudgetsResponse;
import cloud.hyperfluid.models.HarborStorageBudget;
import cloud.hyperfluid.models.StorageLimitMatrix;
import cloud.hyperfluid.models.VolumeBackendListing;
import cloud.hyperfluid.models.VolumeProduct;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code volume_backends} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class VolumeBackends {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public VolumeBackends(HyperfluidHttpClient client) {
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
     * The storage budget of one harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public HarborBudgetResponse retrieveOrganizationHarborStorageBudget(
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
     * @return the response body
     */
    public HarborBudgetResponse retrieveOrganizationHarborStorageBudget(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationHarborStorageBudget(
                        organizationId, harborId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<HarborBudgetResponse>
            exchangeRetrieveOrganizationHarborStorageBudget(
                    final UUID organizationId,
                    final UUID harborId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("storage-budget")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(HarborBudgetResponse.class);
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
     * @return the response body
     */
    public HarborBudgetResponse updateOrganizationHarborStorageBudget(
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
     * @return the response body
     */
    public HarborBudgetResponse updateOrganizationHarborStorageBudget(
            final UUID organizationId,
            final UUID harborId,
            final HarborStorageBudget harborStorageBudget,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationHarborStorageBudget(
                        organizationId, harborId, harborStorageBudget, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<HarborBudgetResponse>
            exchangeUpdateOrganizationHarborStorageBudget(
                    final UUID organizationId,
                    final UUID harborId,
                    final HarborStorageBudget harborStorageBudget,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(harborStorageBudget, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("storage-budget")
                        .build();
        return client.call("PUT", url)
                .json(harborStorageBudget)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "422", "500")
                .options(requestOptions)
                .returning(HarborBudgetResponse.class);
    }

    /**
     * Remove the storage budget of a harbor: it shares the organization's limits again. Volumes
     * already there are untouched.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     */
    public void deleteOrganizationHarborStorageBudget(
            final UUID organizationId, final UUID harborId) {
        deleteOrganizationHarborStorageBudget(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Remove the storage budget of a harbor: it shares the organization's limits again. Volumes
     * already there are untouched.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationHarborStorageBudget(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationHarborStorageBudget(organizationId, harborId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationHarborStorageBudget(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("storage-budget")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Every storage budget of the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public HarborBudgetsResponse listOrganizationStorageBudgets(final UUID organizationId) {
        return listOrganizationStorageBudgets(organizationId, RequestOptions.none());
    }

    /**
     * Every storage budget of the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HarborBudgetsResponse listOrganizationStorageBudgets(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationStorageBudgets(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<HarborBudgetsResponse> exchangeListOrganizationStorageBudgets(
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
                        .addPathSegments("storage-budgets")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(HarborBudgetsResponse.class);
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
     * @return the response body
     */
    public StorageLimitMatrix listOrganizationStorageLimits(final UUID organizationId) {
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
     * @return the response body
     */
    public StorageLimitMatrix listOrganizationStorageLimits(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationStorageLimits(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<StorageLimitMatrix> exchangeListOrganizationStorageLimits(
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
                        .addPathSegments("storage-limits")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(StorageLimitMatrix.class);
    }

    /**
     * The volume backends the organization may use.
     *
     * <p>Backends that are not <code>Ready</code> are listed with <code>ready: false</code>; a
     * create naming one is refused. Under the <code>Off</code> catalogue mode the list is the same
     * and <code>default</code> is <code>null</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public VolumeBackendListing list(final UUID organizationId) {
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
     * @return the response body
     */
    public VolumeBackendListing list(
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
     * @return the response body
     */
    public VolumeBackendListing list(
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
     * @return the response body
     */
    public VolumeBackendListing list(
            final UUID organizationId,
            final VolumeBackendsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<VolumeBackendListing> exchangeList(
            final UUID organizationId,
            final VolumeBackendsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("volume-backends");
        UUID value1 = options.harbor().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("harbor", Utils.serializeQueryParam(value1));
        }
        VolumeProduct value2 = options.product().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("product", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(VolumeBackendListing.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The storage budget of one harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<HarborBudgetResponse> retrieveOrganizationHarborStorageBudget(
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
         * @return the status, headers and body
         */
        public ApiResponse<HarborBudgetResponse> retrieveOrganizationHarborStorageBudget(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return VolumeBackends.this
                    .exchangeRetrieveOrganizationHarborStorageBudget(
                            organizationId, harborId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<HarborBudgetResponse> updateOrganizationHarborStorageBudget(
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
         * @return the status, headers and body
         */
        public ApiResponse<HarborBudgetResponse> updateOrganizationHarborStorageBudget(
                final UUID organizationId,
                final UUID harborId,
                final HarborStorageBudget harborStorageBudget,
                final RequestOptions requestOptions) {
            return VolumeBackends.this
                    .exchangeUpdateOrganizationHarborStorageBudget(
                            organizationId, harborId, harborStorageBudget, requestOptions)
                    .sendRaw();
        }

        /**
         * Remove the storage budget of a harbor: it shares the organization's limits again. Volumes
         * already there are untouched.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationHarborStorageBudget(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationHarborStorageBudget(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return VolumeBackends.this
                    .exchangeDeleteOrganizationHarborStorageBudget(
                            organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Every storage budget of the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<HarborBudgetsResponse> listOrganizationStorageBudgets(
                final UUID organizationId) {
            return listOrganizationStorageBudgets(organizationId, RequestOptions.none());
        }

        /**
         * Every storage budget of the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HarborBudgetsResponse> listOrganizationStorageBudgets(
                final UUID organizationId, final RequestOptions requestOptions) {
            return VolumeBackends.this
                    .exchangeListOrganizationStorageBudgets(organizationId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<StorageLimitMatrix> listOrganizationStorageLimits(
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
         * @return the status, headers and body
         */
        public ApiResponse<StorageLimitMatrix> listOrganizationStorageLimits(
                final UUID organizationId, final RequestOptions requestOptions) {
            return VolumeBackends.this
                    .exchangeListOrganizationStorageLimits(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * The volume backends the organization may use.
         *
         * <p>Backends that are not <code>Ready</code> are listed with <code>ready: false</code>; a
         * create naming one is refused. Under the <code>Off</code> catalogue mode the list is the
         * same and <code>default</code> is <code>null</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VolumeBackendListing> list(final UUID organizationId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<VolumeBackendListing> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<VolumeBackendListing> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<VolumeBackendListing> list(
                final UUID organizationId,
                final VolumeBackendsListOptions options,
                final RequestOptions requestOptions) {
            return VolumeBackends.this
                    .exchangeList(organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
