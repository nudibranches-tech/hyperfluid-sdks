// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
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

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code security} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Security {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Security(HyperfluidHttpClient client) {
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
     * Get a context provider by ID.
     *
     * @param providerId the {@code provider_id} path parameter
     * @return the response body
     */
    public ContextProviderResponse retrieveContextProvider(final UUID providerId) {
        return retrieveContextProvider(providerId, RequestOptions.none());
    }

    /**
     * Get a context provider by ID.
     *
     * @param providerId the {@code provider_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ContextProviderResponse retrieveContextProvider(
            final UUID providerId, final RequestOptions requestOptions) {
        return exchangeRetrieveContextProvider(providerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ContextProviderResponse> exchangeRetrieveContextProvider(
            final UUID providerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(providerId, "provider_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/context-providers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "provider_id",
                                        Utils.encodePathParam(
                                                "provider_id", providerId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ContextProviderResponse.class);
    }

    /**
     * Update a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     * @param updateContextProviderBody the request body
     * @return the response body
     */
    public ContextProviderResponse updateContextProvider(
            final UUID providerId, final UpdateContextProviderBody updateContextProviderBody) {
        return updateContextProvider(providerId, updateContextProviderBody, RequestOptions.none());
    }

    /**
     * Update a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     * @param updateContextProviderBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ContextProviderResponse updateContextProvider(
            final UUID providerId,
            final UpdateContextProviderBody updateContextProviderBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateContextProvider(providerId, updateContextProviderBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ContextProviderResponse> exchangeUpdateContextProvider(
            final UUID providerId,
            final UpdateContextProviderBody updateContextProviderBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(providerId, "provider_id");
        Objects.requireNonNull(updateContextProviderBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/context-providers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "provider_id",
                                        Utils.encodePathParam(
                                                "provider_id", providerId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(updateContextProviderBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(ContextProviderResponse.class);
    }

    /**
     * Delete a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     */
    public void deleteContextProvider(final UUID providerId) {
        deleteContextProvider(providerId, RequestOptions.none());
    }

    /**
     * Delete a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteContextProvider(final UUID providerId, final RequestOptions requestOptions) {
        exchangeDeleteContextProvider(providerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteContextProvider(
            final UUID providerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(providerId, "provider_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/context-providers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "provider_id",
                                        Utils.encodePathParam(
                                                "provider_id", providerId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Trigger a manual sync for a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     */
    public void syncContextProvider(final UUID providerId) {
        syncContextProvider(providerId, RequestOptions.none());
    }

    /**
     * Trigger a manual sync for a context provider.
     *
     * @param providerId the {@code provider_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void syncContextProvider(final UUID providerId, final RequestOptions requestOptions) {
        exchangeSyncContextProvider(providerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeSyncContextProvider(
            final UUID providerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(providerId, "provider_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/context-providers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "provider_id",
                                        Utils.encodePathParam(
                                                "provider_id", providerId, "simple", false)))
                        .addPathSegments("sync")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Get a contextual restriction by ID.
     *
     * @param restrictionId the {@code restriction_id} path parameter
     * @return the response body
     */
    public ContextualRestrictionResponse retrieveContextualRestriction(final UUID restrictionId) {
        return retrieveContextualRestriction(restrictionId, RequestOptions.none());
    }

    /**
     * Get a contextual restriction by ID.
     *
     * @param restrictionId the {@code restriction_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ContextualRestrictionResponse retrieveContextualRestriction(
            final UUID restrictionId, final RequestOptions requestOptions) {
        return exchangeRetrieveContextualRestriction(restrictionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ContextualRestrictionResponse>
            exchangeRetrieveContextualRestriction(
                    final UUID restrictionId, final RequestOptions requestOptions) {
        Objects.requireNonNull(restrictionId, "restriction_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/contextual-restrictions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "restriction_id",
                                        Utils.encodePathParam(
                                                "restriction_id", restrictionId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ContextualRestrictionResponse.class);
    }

    /**
     * Update a contextual restriction.
     *
     * @param restrictionId the {@code restriction_id} path parameter
     * @param updateContextualRestrictionBody the request body
     * @return the response body
     */
    public ContextualRestrictionResponse updateContextualRestriction(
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
     * @return the response body
     */
    public ContextualRestrictionResponse updateContextualRestriction(
            final UUID restrictionId,
            final UpdateContextualRestrictionBody updateContextualRestrictionBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateContextualRestriction(
                        restrictionId, updateContextualRestrictionBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ContextualRestrictionResponse>
            exchangeUpdateContextualRestriction(
                    final UUID restrictionId,
                    final UpdateContextualRestrictionBody updateContextualRestrictionBody,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(restrictionId, "restriction_id");
        Objects.requireNonNull(updateContextualRestrictionBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/contextual-restrictions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "restriction_id",
                                        Utils.encodePathParam(
                                                "restriction_id", restrictionId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(updateContextualRestrictionBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(ContextualRestrictionResponse.class);
    }

    /**
     * Delete a contextual restriction.
     *
     * @param restrictionId the {@code restriction_id} path parameter
     */
    public void deleteContextualRestriction(final UUID restrictionId) {
        deleteContextualRestriction(restrictionId, RequestOptions.none());
    }

    /**
     * Delete a contextual restriction.
     *
     * @param restrictionId the {@code restriction_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteContextualRestriction(
            final UUID restrictionId, final RequestOptions requestOptions) {
        exchangeDeleteContextualRestriction(restrictionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteContextualRestriction(
            final UUID restrictionId, final RequestOptions requestOptions) {
        Objects.requireNonNull(restrictionId, "restriction_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/contextual-restrictions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "restriction_id",
                                        Utils.encodePathParam(
                                                "restriction_id", restrictionId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Get datadock security settings.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public DataDockSecuritySettingsResponse getDataDockSecuritySettingsHandler(
            final UUID dataDockId) {
        return getDataDockSecuritySettingsHandler(dataDockId, RequestOptions.none());
    }

    /**
     * Get datadock security settings.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DataDockSecuritySettingsResponse getDataDockSecuritySettingsHandler(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return exchangeGetDataDockSecuritySettingsHandler(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DataDockSecuritySettingsResponse>
            exchangeGetDataDockSecuritySettingsHandler(
                    final UUID dataDockId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("security/settings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(DataDockSecuritySettingsResponse.class);
    }

    /**
     * Update datadock security settings.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockSecuritySettingsBody the request body
     * @return the response body
     */
    public DataDockSecuritySettingsResponse updateDataDockSecuritySettingsHandler(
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
     * @return the response body
     */
    public DataDockSecuritySettingsResponse updateDataDockSecuritySettingsHandler(
            final UUID dataDockId,
            final UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateDataDockSecuritySettingsHandler(
                        dataDockId, updateDataDockSecuritySettingsBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DataDockSecuritySettingsResponse>
            exchangeUpdateDataDockSecuritySettingsHandler(
                    final UUID dataDockId,
                    final UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(updateDataDockSecuritySettingsBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("security/settings")
                        .build();
        return client.call("PUT", url)
                .json(updateDataDockSecuritySettingsBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(DataDockSecuritySettingsResponse.class);
    }

    /**
     * List context providers for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ListContextProvidersResponse listOrgContextProviders(final UUID organizationId) {
        return listOrgContextProviders(organizationId, RequestOptions.none());
    }

    /**
     * List context providers for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListContextProvidersResponse listOrgContextProviders(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrgContextProviders(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ListContextProvidersResponse> exchangeListOrgContextProviders(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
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
                        .addPathSegments("context-providers")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ListContextProvidersResponse.class);
    }

    /**
     * Create a new context provider.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createContextProviderBody the request body
     * @return the response body
     */
    public ContextProviderResponse createOrgContextProvider(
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
     * @return the response body
     */
    public ContextProviderResponse createOrgContextProvider(
            final UUID organizationId,
            final CreateContextProviderBody createContextProviderBody,
            final RequestOptions requestOptions) {
        return exchangeCreateOrgContextProvider(
                        organizationId, createContextProviderBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ContextProviderResponse> exchangeCreateOrgContextProvider(
            final UUID organizationId,
            final CreateContextProviderBody createContextProviderBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createContextProviderBody, "body");
        HttpUrl url =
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
                        .addPathSegments("context-providers")
                        .build();
        return client.call("POST", url)
                .json(createContextProviderBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(ContextProviderResponse.class);
    }

    /**
     * List contextual restrictions for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ListContextualRestrictionsResponse listOrgContextualRestrictions(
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
     * @return the response body
     */
    public ListContextualRestrictionsResponse listOrgContextualRestrictions(
            final UUID organizationId, final SecurityListOrgContextualRestrictionsOptions options) {
        return listOrgContextualRestrictions(organizationId, options, RequestOptions.none());
    }

    /**
     * List contextual restrictions for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListContextualRestrictionsResponse listOrgContextualRestrictions(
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
     * @return the response body
     */
    public ListContextualRestrictionsResponse listOrgContextualRestrictions(
            final UUID organizationId,
            final SecurityListOrgContextualRestrictionsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListOrgContextualRestrictions(organizationId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ListContextualRestrictionsResponse>
            exchangeListOrgContextualRestrictions(
                    final UUID organizationId,
                    final SecurityListOrgContextualRestrictionsOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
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
                        .addPathSegments("contextual-restrictions");
        UUID value1 = options.dataDockId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("data_dock_id", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ListContextualRestrictionsResponse.class);
    }

    /**
     * Create a new contextual restriction.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createContextualRestrictionBody the request body
     * @return the response body
     */
    public ContextualRestrictionResponse createOrgContextualRestriction(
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
     * @return the response body
     */
    public ContextualRestrictionResponse createOrgContextualRestriction(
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
     * @return the response body
     */
    public ContextualRestrictionResponse createOrgContextualRestriction(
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
     * @return the response body
     */
    public ContextualRestrictionResponse createOrgContextualRestriction(
            final UUID organizationId,
            final CreateContextualRestrictionBody createContextualRestrictionBody,
            final SecurityCreateOrgContextualRestrictionOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreateOrgContextualRestriction(
                        organizationId, createContextualRestrictionBody, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ContextualRestrictionResponse>
            exchangeCreateOrgContextualRestriction(
                    final UUID organizationId,
                    final CreateContextualRestrictionBody createContextualRestrictionBody,
                    final SecurityCreateOrgContextualRestrictionOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createContextualRestrictionBody, "body");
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
                        .addPathSegments("contextual-restrictions");
        UUID value1 = options.dataDockId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("data_dock_id", Utils.serializeQueryParam(value1));
        }
        return client.call("POST", url.build())
                .json(createContextualRestrictionBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(ContextualRestrictionResponse.class);
    }

    /**
     * Get effective security settings (org + datadock combined).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public EffectiveSecuritySettingsResponse retrieveEffective(
            final UUID organizationId, final UUID dataDockId) {
        return retrieveEffective(organizationId, dataDockId, RequestOptions.none());
    }

    /**
     * Get effective security settings (org + datadock combined).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EffectiveSecuritySettingsResponse retrieveEffective(
            final UUID organizationId, final UUID dataDockId, final RequestOptions requestOptions) {
        return exchangeRetrieveEffective(organizationId, dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EffectiveSecuritySettingsResponse> exchangeRetrieveEffective(
            final UUID organizationId, final UUID dataDockId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(dataDockId, "data_dock_id");
        HttpUrl url =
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
                        .addPathSegments("security/effective")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(EffectiveSecuritySettingsResponse.class);
    }

    /**
     * Get organization security settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgSecuritySettingsResponse getOrgSecuritySettingsHandler(final UUID organizationId) {
        return getOrgSecuritySettingsHandler(organizationId, RequestOptions.none());
    }

    /**
     * Get organization security settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgSecuritySettingsResponse getOrgSecuritySettingsHandler(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeGetOrgSecuritySettingsHandler(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgSecuritySettingsResponse>
            exchangeGetOrgSecuritySettingsHandler(
                    final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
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
                        .addPathSegments("security/settings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(OrgSecuritySettingsResponse.class);
    }

    /**
     * Update organization security settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param updateOrgSecuritySettingsBody the request body
     * @return the response body
     */
    public OrgSecuritySettingsResponse updateOrgSecuritySettingsHandler(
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
     * @return the response body
     */
    public OrgSecuritySettingsResponse updateOrgSecuritySettingsHandler(
            final UUID organizationId,
            final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrgSecuritySettingsHandler(
                        organizationId, updateOrgSecuritySettingsBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OrgSecuritySettingsResponse>
            exchangeUpdateOrgSecuritySettingsHandler(
                    final UUID organizationId,
                    final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(updateOrgSecuritySettingsBody, "body");
        HttpUrl url =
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
                        .addPathSegments("security/settings")
                        .build();
        return client.call("PUT", url)
                .json(updateOrgSecuritySettingsBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(OrgSecuritySettingsResponse.class);
    }

    /**
     * Get aggregated user context.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @return the response body
     */
    public UserContextResponse retrieveOrgUserContext(
            final UUID organizationId, final String userId) {
        return retrieveOrgUserContext(organizationId, userId, RequestOptions.none());
    }

    /**
     * Get aggregated user context.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param userId the {@code user_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public UserContextResponse retrieveOrgUserContext(
            final UUID organizationId, final String userId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrgUserContext(organizationId, userId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<UserContextResponse> exchangeRetrieveOrgUserContext(
            final UUID organizationId, final String userId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(userId, "user_id");
        HttpUrl url =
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
                        .addPathSegments("users")
                        .addPathSegment(Utils.pathSegment("user_id", userId))
                        .addPathSegments("context")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(UserContextResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get a context provider by ID.
         *
         * @param providerId the {@code provider_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ContextProviderResponse> retrieveContextProvider(final UUID providerId) {
            return retrieveContextProvider(providerId, RequestOptions.none());
        }

        /**
         * Get a context provider by ID.
         *
         * @param providerId the {@code provider_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ContextProviderResponse> retrieveContextProvider(
                final UUID providerId, final RequestOptions requestOptions) {
            return Security.this
                    .exchangeRetrieveContextProvider(providerId, requestOptions)
                    .sendRaw();
        }

        /**
         * Update a context provider.
         *
         * @param providerId the {@code provider_id} path parameter
         * @param updateContextProviderBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ContextProviderResponse> updateContextProvider(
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
         * @return the status, headers and body
         */
        public ApiResponse<ContextProviderResponse> updateContextProvider(
                final UUID providerId,
                final UpdateContextProviderBody updateContextProviderBody,
                final RequestOptions requestOptions) {
            return Security.this
                    .exchangeUpdateContextProvider(
                            providerId, updateContextProviderBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a context provider.
         *
         * @param providerId the {@code provider_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteContextProvider(final UUID providerId) {
            return deleteContextProvider(providerId, RequestOptions.none());
        }

        /**
         * Delete a context provider.
         *
         * @param providerId the {@code provider_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteContextProvider(
                final UUID providerId, final RequestOptions requestOptions) {
            return Security.this
                    .exchangeDeleteContextProvider(providerId, requestOptions)
                    .sendRaw();
        }

        /**
         * Trigger a manual sync for a context provider.
         *
         * @param providerId the {@code provider_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> syncContextProvider(final UUID providerId) {
            return syncContextProvider(providerId, RequestOptions.none());
        }

        /**
         * Trigger a manual sync for a context provider.
         *
         * @param providerId the {@code provider_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> syncContextProvider(
                final UUID providerId, final RequestOptions requestOptions) {
            return Security.this.exchangeSyncContextProvider(providerId, requestOptions).sendRaw();
        }

        /**
         * Get a contextual restriction by ID.
         *
         * @param restrictionId the {@code restriction_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ContextualRestrictionResponse> retrieveContextualRestriction(
                final UUID restrictionId) {
            return retrieveContextualRestriction(restrictionId, RequestOptions.none());
        }

        /**
         * Get a contextual restriction by ID.
         *
         * @param restrictionId the {@code restriction_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ContextualRestrictionResponse> retrieveContextualRestriction(
                final UUID restrictionId, final RequestOptions requestOptions) {
            return Security.this
                    .exchangeRetrieveContextualRestriction(restrictionId, requestOptions)
                    .sendRaw();
        }

        /**
         * Update a contextual restriction.
         *
         * @param restrictionId the {@code restriction_id} path parameter
         * @param updateContextualRestrictionBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ContextualRestrictionResponse> updateContextualRestriction(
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
         * @return the status, headers and body
         */
        public ApiResponse<ContextualRestrictionResponse> updateContextualRestriction(
                final UUID restrictionId,
                final UpdateContextualRestrictionBody updateContextualRestrictionBody,
                final RequestOptions requestOptions) {
            return Security.this
                    .exchangeUpdateContextualRestriction(
                            restrictionId, updateContextualRestrictionBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a contextual restriction.
         *
         * @param restrictionId the {@code restriction_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteContextualRestriction(final UUID restrictionId) {
            return deleteContextualRestriction(restrictionId, RequestOptions.none());
        }

        /**
         * Delete a contextual restriction.
         *
         * @param restrictionId the {@code restriction_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteContextualRestriction(
                final UUID restrictionId, final RequestOptions requestOptions) {
            return Security.this
                    .exchangeDeleteContextualRestriction(restrictionId, requestOptions)
                    .sendRaw();
        }

        /**
         * Get datadock security settings.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DataDockSecuritySettingsResponse> getDataDockSecuritySettingsHandler(
                final UUID dataDockId) {
            return getDataDockSecuritySettingsHandler(dataDockId, RequestOptions.none());
        }

        /**
         * Get datadock security settings.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DataDockSecuritySettingsResponse> getDataDockSecuritySettingsHandler(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return Security.this
                    .exchangeGetDataDockSecuritySettingsHandler(dataDockId, requestOptions)
                    .sendRaw();
        }

        /**
         * Update datadock security settings.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockSecuritySettingsBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<DataDockSecuritySettingsResponse> updateDataDockSecuritySettingsHandler(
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
         * @return the status, headers and body
         */
        public ApiResponse<DataDockSecuritySettingsResponse> updateDataDockSecuritySettingsHandler(
                final UUID dataDockId,
                final UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
                final RequestOptions requestOptions) {
            return Security.this
                    .exchangeUpdateDataDockSecuritySettingsHandler(
                            dataDockId, updateDataDockSecuritySettingsBody, requestOptions)
                    .sendRaw();
        }

        /**
         * List context providers for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ListContextProvidersResponse> listOrgContextProviders(
                final UUID organizationId) {
            return listOrgContextProviders(organizationId, RequestOptions.none());
        }

        /**
         * List context providers for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListContextProvidersResponse> listOrgContextProviders(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Security.this
                    .exchangeListOrgContextProviders(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Create a new context provider.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createContextProviderBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ContextProviderResponse> createOrgContextProvider(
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
         * @return the status, headers and body
         */
        public ApiResponse<ContextProviderResponse> createOrgContextProvider(
                final UUID organizationId,
                final CreateContextProviderBody createContextProviderBody,
                final RequestOptions requestOptions) {
            return Security.this
                    .exchangeCreateOrgContextProvider(
                            organizationId, createContextProviderBody, requestOptions)
                    .sendRaw();
        }

        /**
         * List contextual restrictions for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ListContextualRestrictionsResponse> listOrgContextualRestrictions(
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
         * @return the status, headers and body
         */
        public ApiResponse<ListContextualRestrictionsResponse> listOrgContextualRestrictions(
                final UUID organizationId,
                final SecurityListOrgContextualRestrictionsOptions options) {
            return listOrgContextualRestrictions(organizationId, options, RequestOptions.none());
        }

        /**
         * List contextual restrictions for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListContextualRestrictionsResponse> listOrgContextualRestrictions(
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
         * @return the status, headers and body
         */
        public ApiResponse<ListContextualRestrictionsResponse> listOrgContextualRestrictions(
                final UUID organizationId,
                final SecurityListOrgContextualRestrictionsOptions options,
                final RequestOptions requestOptions) {
            return Security.this
                    .exchangeListOrgContextualRestrictions(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Create a new contextual restriction.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createContextualRestrictionBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ContextualRestrictionResponse> createOrgContextualRestriction(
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
         * @return the status, headers and body
         */
        public ApiResponse<ContextualRestrictionResponse> createOrgContextualRestriction(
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
         * @return the status, headers and body
         */
        public ApiResponse<ContextualRestrictionResponse> createOrgContextualRestriction(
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
         * @return the status, headers and body
         */
        public ApiResponse<ContextualRestrictionResponse> createOrgContextualRestriction(
                final UUID organizationId,
                final CreateContextualRestrictionBody createContextualRestrictionBody,
                final SecurityCreateOrgContextualRestrictionOptions options,
                final RequestOptions requestOptions) {
            return Security.this
                    .exchangeCreateOrgContextualRestriction(
                            organizationId,
                            createContextualRestrictionBody,
                            options,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Get effective security settings (org + datadock combined).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EffectiveSecuritySettingsResponse> retrieveEffective(
                final UUID organizationId, final UUID dataDockId) {
            return retrieveEffective(organizationId, dataDockId, RequestOptions.none());
        }

        /**
         * Get effective security settings (org + datadock combined).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EffectiveSecuritySettingsResponse> retrieveEffective(
                final UUID organizationId,
                final UUID dataDockId,
                final RequestOptions requestOptions) {
            return Security.this
                    .exchangeRetrieveEffective(organizationId, dataDockId, requestOptions)
                    .sendRaw();
        }

        /**
         * Get organization security settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgSecuritySettingsResponse> getOrgSecuritySettingsHandler(
                final UUID organizationId) {
            return getOrgSecuritySettingsHandler(organizationId, RequestOptions.none());
        }

        /**
         * Get organization security settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgSecuritySettingsResponse> getOrgSecuritySettingsHandler(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Security.this
                    .exchangeGetOrgSecuritySettingsHandler(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Update organization security settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param updateOrgSecuritySettingsBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<OrgSecuritySettingsResponse> updateOrgSecuritySettingsHandler(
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
         * @return the status, headers and body
         */
        public ApiResponse<OrgSecuritySettingsResponse> updateOrgSecuritySettingsHandler(
                final UUID organizationId,
                final UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
                final RequestOptions requestOptions) {
            return Security.this
                    .exchangeUpdateOrgSecuritySettingsHandler(
                            organizationId, updateOrgSecuritySettingsBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Get aggregated user context.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<UserContextResponse> retrieveOrgUserContext(
                final UUID organizationId, final String userId) {
            return retrieveOrgUserContext(organizationId, userId, RequestOptions.none());
        }

        /**
         * Get aggregated user context.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param userId the {@code user_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<UserContextResponse> retrieveOrgUserContext(
                final UUID organizationId,
                final String userId,
                final RequestOptions requestOptions) {
            return Security.this
                    .exchangeRetrieveOrgUserContext(organizationId, userId, requestOptions)
                    .sendRaw();
        }
    }
}
