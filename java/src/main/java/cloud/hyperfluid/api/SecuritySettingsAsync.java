// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DataDockSecuritySettingsResponse;
import cloud.hyperfluid.models.OrgSecuritySettingsResponse;
import cloud.hyperfluid.models.UpdateDataDockSecuritySettingsBody;
import cloud.hyperfluid.models.UpdateOrgSecuritySettingsBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code security.settings} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SecuritySettingsAsync {
    private final SecuritySettings sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SecuritySettingsAsync(SecuritySettings sync) {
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
     * Get datadock security settings.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DataDockSecuritySettingsResponse> getDataDockSecuritySettingsHandler(
            final UUID dataDockId) {
        return getDataDockSecuritySettingsHandler(dataDockId, RequestOptions.none());
    }

    /**
     * Get datadock security settings.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DataDockSecuritySettingsResponse> getDataDockSecuritySettingsHandler(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeGetDataDockSecuritySettingsHandler(dataDockId, requestOptions)
                .sendAsync();
    }

    /**
     * Update datadock security settings.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockSecuritySettingsBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<DataDockSecuritySettingsResponse>
            updateDataDockSecuritySettingsHandler(
                    final UUID dataDockId,
                    final UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody) {
        return updateDataDockSecuritySettingsHandler(
                dataDockId, updateDataDockSecuritySettingsBody, RequestOptions.none());
    }

    /**
     * Update datadock security settings.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockSecuritySettingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DataDockSecuritySettingsResponse>
            updateDataDockSecuritySettingsHandler(
                    final UUID dataDockId,
                    final UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
                    final RequestOptions requestOptions) {
        return sync.exchangeUpdateDataDockSecuritySettingsHandler(
                        dataDockId, updateDataDockSecuritySettingsBody, requestOptions)
                .sendAsync();
    }

    /**
     * Get organization security settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgSecuritySettingsResponse> getOrgSecuritySettingsHandler(
            final UUID organizationId) {
        return getOrgSecuritySettingsHandler(organizationId, RequestOptions.none());
    }

    /**
     * Get organization security settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgSecuritySettingsResponse> getOrgSecuritySettingsHandler(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeGetOrgSecuritySettingsHandler(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * Update organization security settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param updateOrgSecuritySettingsBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<OrgSecuritySettingsResponse> updateOrgSecuritySettingsHandler(
            final UUID organizationId,
            final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody) {
        return updateOrgSecuritySettingsHandler(
                organizationId, updateOrgSecuritySettingsBody, RequestOptions.none());
    }

    /**
     * Update organization security settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param updateOrgSecuritySettingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgSecuritySettingsResponse> updateOrgSecuritySettingsHandler(
            final UUID organizationId,
            final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrgSecuritySettingsHandler(
                        organizationId, updateOrgSecuritySettingsBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get datadock security settings.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockSecuritySettingsResponse>>
                getDataDockSecuritySettingsHandler(final UUID dataDockId) {
            return getDataDockSecuritySettingsHandler(dataDockId, RequestOptions.none());
        }

        /**
         * Get datadock security settings.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockSecuritySettingsResponse>>
                getDataDockSecuritySettingsHandler(
                        final UUID dataDockId, final RequestOptions requestOptions) {
            return sync.exchangeGetDataDockSecuritySettingsHandler(dataDockId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Update datadock security settings.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockSecuritySettingsBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockSecuritySettingsResponse>>
                updateDataDockSecuritySettingsHandler(
                        final UUID dataDockId,
                        final UpdateDataDockSecuritySettingsBody
                                updateDataDockSecuritySettingsBody) {
            return updateDataDockSecuritySettingsHandler(
                    dataDockId, updateDataDockSecuritySettingsBody, RequestOptions.none());
        }

        /**
         * Update datadock security settings.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockSecuritySettingsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DataDockSecuritySettingsResponse>>
                updateDataDockSecuritySettingsHandler(
                        final UUID dataDockId,
                        final UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateDataDockSecuritySettingsHandler(
                            dataDockId, updateDataDockSecuritySettingsBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get organization security settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgSecuritySettingsResponse>>
                getOrgSecuritySettingsHandler(final UUID organizationId) {
            return getOrgSecuritySettingsHandler(organizationId, RequestOptions.none());
        }

        /**
         * Get organization security settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgSecuritySettingsResponse>>
                getOrgSecuritySettingsHandler(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeGetOrgSecuritySettingsHandler(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Update organization security settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param updateOrgSecuritySettingsBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgSecuritySettingsResponse>>
                updateOrgSecuritySettingsHandler(
                        final UUID organizationId,
                        final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody) {
            return updateOrgSecuritySettingsHandler(
                    organizationId, updateOrgSecuritySettingsBody, RequestOptions.none());
        }

        /**
         * Update organization security settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param updateOrgSecuritySettingsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgSecuritySettingsResponse>>
                updateOrgSecuritySettingsHandler(
                        final UUID organizationId,
                        final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrgSecuritySettingsHandler(
                            organizationId, updateOrgSecuritySettingsBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
