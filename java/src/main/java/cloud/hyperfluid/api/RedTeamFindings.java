// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.RedTeamIdentityDetailResponse;
import cloud.hyperfluid.models.RedTeamIdentityResponse;
import cloud.hyperfluid.models.RedTeamOwnerValidationRequest;
import cloud.hyperfluid.models.RedTeamRunResponse;
import cloud.hyperfluid.models.RedTeamTriageEventResponse;
import cloud.hyperfluid.models.RedTeamTriageRequest;
import cloud.hyperfluid.models.RedTeamTriageState;
import cloud.hyperfluid.models.Verdict;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code red_team.findings} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class RedTeamFindings {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RedTeamFindings(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<RedTeamIdentityResponse> list(final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, RedTeamFindingsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<RedTeamIdentityResponse> list(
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
     * @return the response body
     */
    public List<RedTeamIdentityResponse> list(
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
     * @return the response body
     */
    public List<RedTeamIdentityResponse> list(
            final UUID organizationId,
            final UUID harborId,
            final RedTeamFindingsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<RedTeamIdentityResponse>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final RedTeamFindingsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("red-team/findings");
        UUID value1 = options.repositoryId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repository_id", Utils.serializeQueryParam(value1));
        }
        Verdict value2 = options.verdict().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("verdict", Utils.serializeQueryParam(value2));
        }
        RedTeamTriageState value3 = options.triageState().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("triage_state", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<RedTeamIdentityResponse>>() {});
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @return the response body
     */
    public RedTeamIdentityDetailResponse retrieve(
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
     * @return the response body
     */
    public RedTeamIdentityDetailResponse retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, identityId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RedTeamIdentityDetailResponse> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(identityId, "identity_id");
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
                        .addPathSegments("red-team/findings")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "identity_id",
                                        Utils.encodePathParam(
                                                "identity_id", identityId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(RedTeamIdentityDetailResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @return the response body
     */
    public List<RedTeamTriageEventResponse> listEvents(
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
     * @return the response body
     */
    public List<RedTeamTriageEventResponse> listEvents(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RequestOptions requestOptions) {
        return exchangeListEvents(organizationId, harborId, identityId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<RedTeamTriageEventResponse>> exchangeListEvents(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(identityId, "identity_id");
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
                        .addPathSegments("red-team/findings")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "identity_id",
                                        Utils.encodePathParam(
                                                "identity_id", identityId, "simple", false)))
                        .addPathSegments("events")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<RedTeamTriageEventResponse>>() {});
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @param redTeamOwnerValidationRequest the request body
     * @return the response body
     */
    public RedTeamIdentityResponse updateOwnerValidation(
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
     * @return the response body
     */
    public RedTeamIdentityResponse updateOwnerValidation(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RedTeamOwnerValidationRequest redTeamOwnerValidationRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateOwnerValidation(
                        organizationId,
                        harborId,
                        identityId,
                        redTeamOwnerValidationRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RedTeamIdentityResponse> exchangeUpdateOwnerValidation(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RedTeamOwnerValidationRequest redTeamOwnerValidationRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(identityId, "identity_id");
        Objects.requireNonNull(redTeamOwnerValidationRequest, "body");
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
                        .addPathSegments("red-team/findings")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "identity_id",
                                        Utils.encodePathParam(
                                                "identity_id", identityId, "simple", false)))
                        .addPathSegments("owner-validation")
                        .build();
        return client.call("PUT", url)
                .json(redTeamOwnerValidationRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(RedTeamIdentityResponse.class);
    }

    /**
     * Starts a re-test: a tracked, <code>quick</code> run scoped to the files the finding's latest
     * record names, with the repository's prior context. Needs <code>red_team:run</code> (checked
     * by the route) and <code>red_team:findings_read</code> (checked by the service, IDN-2).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @return the response body
     */
    public RedTeamRunResponse retest(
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
     * @return the response body
     */
    public RedTeamRunResponse retest(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RequestOptions requestOptions) {
        return exchangeRetest(organizationId, harborId, identityId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RedTeamRunResponse> exchangeRetest(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(identityId, "identity_id");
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
                        .addPathSegments("red-team/findings")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "identity_id",
                                        Utils.encodePathParam(
                                                "identity_id", identityId, "simple", false)))
                        .addPathSegments("retest")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(RedTeamRunResponse.class);
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param identityId the {@code identity_id} path parameter
     * @param redTeamTriageRequest the request body
     * @return the response body
     */
    public RedTeamIdentityResponse updateTriage(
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
     * @return the response body
     */
    public RedTeamIdentityResponse updateTriage(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RedTeamTriageRequest redTeamTriageRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateTriage(
                        organizationId, harborId, identityId, redTeamTriageRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RedTeamIdentityResponse> exchangeUpdateTriage(
            final UUID organizationId,
            final UUID harborId,
            final UUID identityId,
            final RedTeamTriageRequest redTeamTriageRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(identityId, "identity_id");
        Objects.requireNonNull(redTeamTriageRequest, "body");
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
                        .addPathSegments("red-team/findings")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "identity_id",
                                        Utils.encodePathParam(
                                                "identity_id", identityId, "simple", false)))
                        .addPathSegments("triage")
                        .build();
        return client.call("PUT", url)
                .json(redTeamTriageRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(RedTeamIdentityResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamIdentityResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamIdentityResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamIdentityResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamIdentityResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RedTeamFindingsListOptions options,
                final RequestOptions requestOptions) {
            return RedTeamFindings.this
                    .exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamIdentityDetailResponse> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamIdentityDetailResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RequestOptions requestOptions) {
            return RedTeamFindings.this
                    .exchangeRetrieve(organizationId, harborId, identityId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamTriageEventResponse>> listEvents(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamTriageEventResponse>> listEvents(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RequestOptions requestOptions) {
            return RedTeamFindings.this
                    .exchangeListEvents(organizationId, harborId, identityId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @param redTeamOwnerValidationRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamIdentityResponse> updateOwnerValidation(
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
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamIdentityResponse> updateOwnerValidation(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RedTeamOwnerValidationRequest redTeamOwnerValidationRequest,
                final RequestOptions requestOptions) {
            return RedTeamFindings.this
                    .exchangeUpdateOwnerValidation(
                            organizationId,
                            harborId,
                            identityId,
                            redTeamOwnerValidationRequest,
                            requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRunResponse> retest(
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
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRunResponse> retest(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RequestOptions requestOptions) {
            return RedTeamFindings.this
                    .exchangeRetest(organizationId, harborId, identityId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param identityId the {@code identity_id} path parameter
         * @param redTeamTriageRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamIdentityResponse> updateTriage(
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
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamIdentityResponse> updateTriage(
                final UUID organizationId,
                final UUID harborId,
                final UUID identityId,
                final RedTeamTriageRequest redTeamTriageRequest,
                final RequestOptions requestOptions) {
            return RedTeamFindings.this
                    .exchangeUpdateTriage(
                            organizationId,
                            harborId,
                            identityId,
                            redTeamTriageRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
