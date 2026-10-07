// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ContextProviderResponse;
import cloud.hyperfluid.models.ContextualRestrictionResponse;
import cloud.hyperfluid.models.CreateContextProviderBody;
import cloud.hyperfluid.models.CreateContextualRestrictionBody;
import cloud.hyperfluid.models.DataDockSecuritySettingsResponse;
import cloud.hyperfluid.models.EffectiveSecuritySettingsResponse;
import cloud.hyperfluid.models.ListContextProvidersResponse;
import cloud.hyperfluid.models.ListContextualRestrictionsResponse;
import cloud.hyperfluid.models.OrgSecuritySettingsResponse;
import cloud.hyperfluid.models.UpdateContextProviderBody;
import cloud.hyperfluid.models.UpdateContextualRestrictionBody;
import cloud.hyperfluid.models.UpdateDataDockSecuritySettingsBody;
import cloud.hyperfluid.models.UpdateOrgSecuritySettingsBody;
import cloud.hyperfluid.models.UserContextResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code security} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SecurityAsync {
    private final Security sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SecurityAsync(Security sync) {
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
     * Get a context provider by ID.
     *
     * @param providerId the {@code provider_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ContextProviderResponse> retrieveContextProvider(
            final UUID providerId) {
        return retrieveContextProvider(providerId, RequestOptions.none());
    }

    /**
     * Get a context provider by ID.
     *
     * @param providerId the {@code provider_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContextProviderResponse> retrieveContextProvider(
            final UUID providerId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveContextProvider(providerId, requestOptions).sendAsync();
    }

    /**
     * Update a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     * @param updateContextProviderBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ContextProviderResponse> updateContextProvider(
            final UUID providerId, final UpdateContextProviderBody updateContextProviderBody) {
        return updateContextProvider(providerId, updateContextProviderBody, RequestOptions.none());
    }

    /**
     * Update a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     * @param updateContextProviderBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContextProviderResponse> updateContextProvider(
            final UUID providerId,
            final UpdateContextProviderBody updateContextProviderBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateContextProvider(
                        providerId, updateContextProviderBody, requestOptions)
                .sendAsync();
    }

    /**
     * Delete a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteContextProvider(final UUID providerId) {
        return deleteContextProvider(providerId, RequestOptions.none());
    }

    /**
     * Delete a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteContextProvider(
            final UUID providerId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteContextProvider(providerId, requestOptions).sendAsync();
    }

    /**
     * Trigger a manual sync for a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> syncContextProvider(final UUID providerId) {
        return syncContextProvider(providerId, RequestOptions.none());
    }

    /**
     * Trigger a manual sync for a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> syncContextProvider(
            final UUID providerId, final RequestOptions requestOptions) {
        return sync.exchangeSyncContextProvider(providerId, requestOptions).sendAsync();
    }

    /**
     * Get a contextual restriction by ID.
     *
     * @param restrictionId the {@code restriction_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ContextualRestrictionResponse> retrieveContextualRestriction(
            final UUID restrictionId) {
        return retrieveContextualRestriction(restrictionId, RequestOptions.none());
    }

    /**
     * Get a contextual restriction by ID.
     *
     * @param restrictionId the {@code restriction_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContextualRestrictionResponse> retrieveContextualRestriction(
            final UUID restrictionId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveContextualRestriction(restrictionId, requestOptions)
                .sendAsync();
    }

    /**
     * Update a contextual restriction.
     *
     * @param restrictionId the {@code restriction_id} path parameter
     * @param updateContextualRestrictionBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ContextualRestrictionResponse> updateContextualRestriction(
            final UUID restrictionId,
            final UpdateContextualRestrictionBody updateContextualRestrictionBody) {
        return updateContextualRestriction(
                restrictionId, updateContextualRestrictionBody, RequestOptions.none());
    }

    /**
     * Update a contextual restriction.
     *
     * @param restrictionId the {@code restriction_id} path parameter
     * @param updateContextualRestrictionBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContextualRestrictionResponse> updateContextualRestriction(
            final UUID restrictionId,
            final UpdateContextualRestrictionBody updateContextualRestrictionBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateContextualRestriction(
                        restrictionId, updateContextualRestrictionBody, requestOptions)
                .sendAsync();
    }

    /**
     * Delete a contextual restriction.
     *
     * @param restrictionId the {@code restriction_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteContextualRestriction(final UUID restrictionId) {
        return deleteContextualRestriction(restrictionId, RequestOptions.none());
    }

    /**
     * Delete a contextual restriction.
     *
     * @param restrictionId the {@code restriction_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteContextualRestriction(
            final UUID restrictionId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteContextualRestriction(restrictionId, requestOptions).sendAsync();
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
     * List context providers for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ListContextProvidersResponse> listOrgContextProviders(
            final UUID organizationId) {
        return listOrgContextProviders(organizationId, RequestOptions.none());
    }

    /**
     * List context providers for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListContextProvidersResponse> listOrgContextProviders(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrgContextProviders(organizationId, requestOptions).sendAsync();
    }

    /**
     * Create a new context provider.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createContextProviderBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ContextProviderResponse> createOrgContextProvider(
            final UUID organizationId, final CreateContextProviderBody createContextProviderBody) {
        return createOrgContextProvider(
                organizationId, createContextProviderBody, RequestOptions.none());
    }

    /**
     * Create a new context provider.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createContextProviderBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContextProviderResponse> createOrgContextProvider(
            final UUID organizationId,
            final CreateContextProviderBody createContextProviderBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrgContextProvider(
                        organizationId, createContextProviderBody, requestOptions)
                .sendAsync();
    }

    /**
     * List contextual restrictions for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ListContextualRestrictionsResponse> listOrgContextualRestrictions(
            final UUID organizationId) {
        return listOrgContextualRestrictions(
                organizationId,
                SecurityListOrgContextualRestrictionsOptions.none(),
                RequestOptions.none());
    }

    /**
     * List contextual restrictions for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ListContextualRestrictionsResponse> listOrgContextualRestrictions(
            final UUID organizationId, final SecurityListOrgContextualRestrictionsOptions options) {
        return listOrgContextualRestrictions(organizationId, options, RequestOptions.none());
    }

    /**
     * List contextual restrictions for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListContextualRestrictionsResponse> listOrgContextualRestrictions(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listOrgContextualRestrictions(
                organizationId,
                SecurityListOrgContextualRestrictionsOptions.none(),
                requestOptions);
    }

    /**
     * List contextual restrictions for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListContextualRestrictionsResponse> listOrgContextualRestrictions(
            final UUID organizationId,
            final SecurityListOrgContextualRestrictionsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrgContextualRestrictions(organizationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Create a new contextual restriction.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createContextualRestrictionBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ContextualRestrictionResponse> createOrgContextualRestriction(
            final UUID organizationId,
            final CreateContextualRestrictionBody createContextualRestrictionBody) {
        return createOrgContextualRestriction(
                organizationId,
                createContextualRestrictionBody,
                SecurityCreateOrgContextualRestrictionOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a new contextual restriction.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createContextualRestrictionBody the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ContextualRestrictionResponse> createOrgContextualRestriction(
            final UUID organizationId,
            final CreateContextualRestrictionBody createContextualRestrictionBody,
            final SecurityCreateOrgContextualRestrictionOptions options) {
        return createOrgContextualRestriction(
                organizationId, createContextualRestrictionBody, options, RequestOptions.none());
    }

    /**
     * Create a new contextual restriction.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createContextualRestrictionBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContextualRestrictionResponse> createOrgContextualRestriction(
            final UUID organizationId,
            final CreateContextualRestrictionBody createContextualRestrictionBody,
            final RequestOptions requestOptions) {
        return createOrgContextualRestriction(
                organizationId,
                createContextualRestrictionBody,
                SecurityCreateOrgContextualRestrictionOptions.none(),
                requestOptions);
    }

    /**
     * Create a new contextual restriction.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createContextualRestrictionBody the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContextualRestrictionResponse> createOrgContextualRestriction(
            final UUID organizationId,
            final CreateContextualRestrictionBody createContextualRestrictionBody,
            final SecurityCreateOrgContextualRestrictionOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrgContextualRestriction(
                        organizationId, createContextualRestrictionBody, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get effective security settings (org + datadock combined).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EffectiveSecuritySettingsResponse> retrieveEffective(
            final UUID organizationId, final UUID dataDockId) {
        return retrieveEffective(organizationId, dataDockId, RequestOptions.none());
    }

    /**
     * Get effective security settings (org + datadock combined).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EffectiveSecuritySettingsResponse> retrieveEffective(
            final UUID organizationId, final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveEffective(organizationId, dataDockId, requestOptions)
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

    /**
     * Get aggregated user context.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<UserContextResponse> retrieveOrgUserContext(
            final UUID organizationId, final String userId) {
        return retrieveOrgUserContext(organizationId, userId, RequestOptions.none());
    }

    /**
     * Get aggregated user context.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UserContextResponse> retrieveOrgUserContext(
            final UUID organizationId, final String userId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrgUserContext(organizationId, userId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get a context provider by ID.
         *
         * @param providerId the {@code provider_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextProviderResponse>> retrieveContextProvider(
                final UUID providerId) {
            return retrieveContextProvider(providerId, RequestOptions.none());
        }

        /**
         * Get a context provider by ID.
         *
         * @param providerId the {@code provider_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextProviderResponse>> retrieveContextProvider(
                final UUID providerId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveContextProvider(providerId, requestOptions).sendRawAsync();
        }

        /**
         * Update a context provider.
         *
         * @param providerId the {@code provider_id} path parameter
         * @param updateContextProviderBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextProviderResponse>> updateContextProvider(
                final UUID providerId, final UpdateContextProviderBody updateContextProviderBody) {
            return updateContextProvider(
                    providerId, updateContextProviderBody, RequestOptions.none());
        }

        /**
         * Update a context provider.
         *
         * @param providerId the {@code provider_id} path parameter
         * @param updateContextProviderBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextProviderResponse>> updateContextProvider(
                final UUID providerId,
                final UpdateContextProviderBody updateContextProviderBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateContextProvider(
                            providerId, updateContextProviderBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a context provider.
         *
         * @param providerId the {@code provider_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteContextProvider(final UUID providerId) {
            return deleteContextProvider(providerId, RequestOptions.none());
        }

        /**
         * Delete a context provider.
         *
         * @param providerId the {@code provider_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteContextProvider(
                final UUID providerId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteContextProvider(providerId, requestOptions).sendRawAsync();
        }

        /**
         * Trigger a manual sync for a context provider.
         *
         * @param providerId the {@code provider_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> syncContextProvider(final UUID providerId) {
            return syncContextProvider(providerId, RequestOptions.none());
        }

        /**
         * Trigger a manual sync for a context provider.
         *
         * @param providerId the {@code provider_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> syncContextProvider(
                final UUID providerId, final RequestOptions requestOptions) {
            return sync.exchangeSyncContextProvider(providerId, requestOptions).sendRawAsync();
        }

        /**
         * Get a contextual restriction by ID.
         *
         * @param restrictionId the {@code restriction_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextualRestrictionResponse>>
                retrieveContextualRestriction(final UUID restrictionId) {
            return retrieveContextualRestriction(restrictionId, RequestOptions.none());
        }

        /**
         * Get a contextual restriction by ID.
         *
         * @param restrictionId the {@code restriction_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextualRestrictionResponse>>
                retrieveContextualRestriction(
                        final UUID restrictionId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveContextualRestriction(restrictionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Update a contextual restriction.
         *
         * @param restrictionId the {@code restriction_id} path parameter
         * @param updateContextualRestrictionBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextualRestrictionResponse>>
                updateContextualRestriction(
                        final UUID restrictionId,
                        final UpdateContextualRestrictionBody updateContextualRestrictionBody) {
            return updateContextualRestriction(
                    restrictionId, updateContextualRestrictionBody, RequestOptions.none());
        }

        /**
         * Update a contextual restriction.
         *
         * @param restrictionId the {@code restriction_id} path parameter
         * @param updateContextualRestrictionBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextualRestrictionResponse>>
                updateContextualRestriction(
                        final UUID restrictionId,
                        final UpdateContextualRestrictionBody updateContextualRestrictionBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateContextualRestriction(
                            restrictionId, updateContextualRestrictionBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a contextual restriction.
         *
         * @param restrictionId the {@code restriction_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteContextualRestriction(
                final UUID restrictionId) {
            return deleteContextualRestriction(restrictionId, RequestOptions.none());
        }

        /**
         * Delete a contextual restriction.
         *
         * @param restrictionId the {@code restriction_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteContextualRestriction(
                final UUID restrictionId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteContextualRestriction(restrictionId, requestOptions)
                    .sendRawAsync();
        }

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
         * List context providers for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListContextProvidersResponse>> listOrgContextProviders(
                final UUID organizationId) {
            return listOrgContextProviders(organizationId, RequestOptions.none());
        }

        /**
         * List context providers for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListContextProvidersResponse>> listOrgContextProviders(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrgContextProviders(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Create a new context provider.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createContextProviderBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextProviderResponse>> createOrgContextProvider(
                final UUID organizationId,
                final CreateContextProviderBody createContextProviderBody) {
            return createOrgContextProvider(
                    organizationId, createContextProviderBody, RequestOptions.none());
        }

        /**
         * Create a new context provider.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createContextProviderBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextProviderResponse>> createOrgContextProvider(
                final UUID organizationId,
                final CreateContextProviderBody createContextProviderBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrgContextProvider(
                            organizationId, createContextProviderBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * List contextual restrictions for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListContextualRestrictionsResponse>>
                listOrgContextualRestrictions(final UUID organizationId) {
            return listOrgContextualRestrictions(
                    organizationId,
                    SecurityListOrgContextualRestrictionsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * List contextual restrictions for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListContextualRestrictionsResponse>>
                listOrgContextualRestrictions(
                        final UUID organizationId,
                        final SecurityListOrgContextualRestrictionsOptions options) {
            return listOrgContextualRestrictions(organizationId, options, RequestOptions.none());
        }

        /**
         * List contextual restrictions for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListContextualRestrictionsResponse>>
                listOrgContextualRestrictions(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return listOrgContextualRestrictions(
                    organizationId,
                    SecurityListOrgContextualRestrictionsOptions.none(),
                    requestOptions);
        }

        /**
         * List contextual restrictions for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListContextualRestrictionsResponse>>
                listOrgContextualRestrictions(
                        final UUID organizationId,
                        final SecurityListOrgContextualRestrictionsOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrgContextualRestrictions(
                            organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Create a new contextual restriction.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createContextualRestrictionBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextualRestrictionResponse>>
                createOrgContextualRestriction(
                        final UUID organizationId,
                        final CreateContextualRestrictionBody createContextualRestrictionBody) {
            return createOrgContextualRestriction(
                    organizationId,
                    createContextualRestrictionBody,
                    SecurityCreateOrgContextualRestrictionOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a new contextual restriction.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createContextualRestrictionBody the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextualRestrictionResponse>>
                createOrgContextualRestriction(
                        final UUID organizationId,
                        final CreateContextualRestrictionBody createContextualRestrictionBody,
                        final SecurityCreateOrgContextualRestrictionOptions options) {
            return createOrgContextualRestriction(
                    organizationId,
                    createContextualRestrictionBody,
                    options,
                    RequestOptions.none());
        }

        /**
         * Create a new contextual restriction.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createContextualRestrictionBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextualRestrictionResponse>>
                createOrgContextualRestriction(
                        final UUID organizationId,
                        final CreateContextualRestrictionBody createContextualRestrictionBody,
                        final RequestOptions requestOptions) {
            return createOrgContextualRestriction(
                    organizationId,
                    createContextualRestrictionBody,
                    SecurityCreateOrgContextualRestrictionOptions.none(),
                    requestOptions);
        }

        /**
         * Create a new contextual restriction.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createContextualRestrictionBody the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContextualRestrictionResponse>>
                createOrgContextualRestriction(
                        final UUID organizationId,
                        final CreateContextualRestrictionBody createContextualRestrictionBody,
                        final SecurityCreateOrgContextualRestrictionOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateOrgContextualRestriction(
                            organizationId,
                            createContextualRestrictionBody,
                            options,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get effective security settings (org + datadock combined).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EffectiveSecuritySettingsResponse>> retrieveEffective(
                final UUID organizationId, final UUID dataDockId) {
            return retrieveEffective(organizationId, dataDockId, RequestOptions.none());
        }

        /**
         * Get effective security settings (org + datadock combined).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EffectiveSecuritySettingsResponse>> retrieveEffective(
                final UUID organizationId,
                final UUID dataDockId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveEffective(organizationId, dataDockId, requestOptions)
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

        /**
         * Get aggregated user context.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserContextResponse>> retrieveOrgUserContext(
                final UUID organizationId, final String userId) {
            return retrieveOrgUserContext(organizationId, userId, RequestOptions.none());
        }

        /**
         * Get aggregated user context.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UserContextResponse>> retrieveOrgUserContext(
                final UUID organizationId,
                final String userId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrgUserContext(organizationId, userId, requestOptions)
                    .sendRawAsync();
        }
    }
}
