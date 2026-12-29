// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateNextflowCrdRequestBody;
import cloud.hyperfluid.models.NextflowCrdResponse;
import cloud.hyperfluid.models.NextflowDefaultsResponse;
import cloud.hyperfluid.models.NextflowResponse;
import cloud.hyperfluid.models.PatchNextflowCrdRequestBody;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code nextflow} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Nextflow {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final NextflowRuns runs;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Nextflow(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.runs = new NextflowRuns(client);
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
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public NextflowRuns runs() {
        return runs;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<NextflowResponse> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, NextflowListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<NextflowResponse> list(
            final UUID organizationId, final UUID harborId, final NextflowListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<NextflowResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, NextflowListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<NextflowResponse> list(
            final UUID organizationId,
            final UUID harborId,
            final NextflowListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<NextflowResponse>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final NextflowListOptions options,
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
                        .addPathSegments("nextflows");
        String value1 = options.slug().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("slug", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<NextflowResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createNextflowCrdRequestBody the request body
     * @return the response body
     */
    public NextflowResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateNextflowCrdRequestBody createNextflowCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createNextflowCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createNextflowCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public NextflowResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateNextflowCrdRequestBody createNextflowCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId, harborId, createNextflowCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<NextflowResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateNextflowCrdRequestBody createNextflowCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createNextflowCrdRequestBody, "body");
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
                        .addPathSegments("nextflows/crd")
                        .build();
        return client.call("POST", url)
                .json(createNextflowCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(NextflowResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public NextflowDefaultsResponse listDefaults(final UUID organizationId, final UUID harborId) {
        return listDefaults(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public NextflowDefaultsResponse listDefaults(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListDefaults(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<NextflowDefaultsResponse> exchangeListDefaults(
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
                        .addPathSegments("nextflows/defaults")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(NextflowDefaultsResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @return the response body
     */
    public NextflowResponse retrieve(final UUID organizationId, final UUID nextflowId) {
        return retrieve(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public NextflowResponse retrieve(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, nextflowId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<NextflowResponse> exchangeRetrieve(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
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
                        .addPathSegments("nextflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "nextflow_id",
                                        Utils.encodePathParam(
                                                "nextflow_id", nextflowId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(NextflowResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @return the response body
     */
    public NextflowCrdResponse retrieveCrd(final UUID organizationId, final UUID nextflowId) {
        return retrieveCrd(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public NextflowCrdResponse retrieveCrd(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        return exchangeRetrieveCrd(organizationId, nextflowId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<NextflowCrdResponse> exchangeRetrieveCrd(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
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
                        .addPathSegments("nextflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "nextflow_id",
                                        Utils.encodePathParam(
                                                "nextflow_id", nextflowId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(NextflowCrdResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID nextflowId) {
        deleteCrd(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, nextflowId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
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
                        .addPathSegments("nextflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "nextflow_id",
                                        Utils.encodePathParam(
                                                "nextflow_id", nextflowId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param patchNextflowCrdRequestBody the request body
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID nextflowId,
            final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody) {
        updateCrd(organizationId, nextflowId, patchNextflowCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param patchNextflowCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID nextflowId,
            final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateCrd(organizationId, nextflowId, patchNextflowCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateCrd(
            final UUID organizationId,
            final UUID nextflowId,
            final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
        Objects.requireNonNull(patchNextflowCrdRequestBody, "body");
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
                        .addPathSegments("nextflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "nextflow_id",
                                        Utils.encodePathParam(
                                                "nextflow_id", nextflowId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchNextflowCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public NextflowRuns.WithRawResponse runs() {
            return Nextflow.this.runs.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<NextflowResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId, harborId, NextflowListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<NextflowResponse>> list(
                final UUID organizationId, final UUID harborId, final NextflowListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<NextflowResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, NextflowListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<NextflowResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final NextflowListOptions options,
                final RequestOptions requestOptions) {
            return Nextflow.this
                    .exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createNextflowCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<NextflowResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateNextflowCrdRequestBody createNextflowCrdRequestBody) {
            return createCrd(
                    organizationId, harborId, createNextflowCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createNextflowCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<NextflowResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateNextflowCrdRequestBody createNextflowCrdRequestBody,
                final RequestOptions requestOptions) {
            return Nextflow.this
                    .exchangeCreateCrd(
                            organizationId, harborId, createNextflowCrdRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<NextflowDefaultsResponse> listDefaults(
                final UUID organizationId, final UUID harborId) {
            return listDefaults(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<NextflowDefaultsResponse> listDefaults(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Nextflow.this
                    .exchangeListDefaults(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<NextflowResponse> retrieve(
                final UUID organizationId, final UUID nextflowId) {
            return retrieve(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<NextflowResponse> retrieve(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return Nextflow.this
                    .exchangeRetrieve(organizationId, nextflowId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<NextflowCrdResponse> retrieveCrd(
                final UUID organizationId, final UUID nextflowId) {
            return retrieveCrd(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<NextflowCrdResponse> retrieveCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return Nextflow.this
                    .exchangeRetrieveCrd(organizationId, nextflowId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID nextflowId) {
            return deleteCrd(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return Nextflow.this
                    .exchangeDeleteCrd(organizationId, nextflowId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param patchNextflowCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody) {
            return updateCrd(
                    organizationId, nextflowId, patchNextflowCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param patchNextflowCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody,
                final RequestOptions requestOptions) {
            return Nextflow.this
                    .exchangeUpdateCrd(
                            organizationId, nextflowId, patchNextflowCrdRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
