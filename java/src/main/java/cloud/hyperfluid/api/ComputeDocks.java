// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ComputeDockCrdSpecResponse;
import cloud.hyperfluid.models.ComputeDockResponse;
import cloud.hyperfluid.models.CreateComputeDockCrdRequestBody;
import cloud.hyperfluid.models.PatchComputeDockCrdRequestBody;
import cloud.hyperfluid.models.PatchComputeDockCrdResponse;
import cloud.hyperfluid.models.SignComputeDockSshKeyRequest;
import cloud.hyperfluid.models.SignComputeDockSshKeyResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code compute_docks} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class ComputeDocks {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ComputeDocks(HyperfluidHttpClient client) {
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
     * {@code POST
     * /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param signComputeDockSshKeyRequest the request body
     * @return the response body
     */
    public SignComputeDockSshKeyResponse sshSign(
            final UUID organizationId,
            final UUID computeDockId,
            final SignComputeDockSshKeyRequest signComputeDockSshKeyRequest) {
        return sshSign(
                organizationId, computeDockId, signComputeDockSshKeyRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param signComputeDockSshKeyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SignComputeDockSshKeyResponse sshSign(
            final UUID organizationId,
            final UUID computeDockId,
            final SignComputeDockSshKeyRequest signComputeDockSshKeyRequest,
            final RequestOptions requestOptions) {
        return exchangeSshSign(
                        organizationId, computeDockId, signComputeDockSshKeyRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SignComputeDockSshKeyResponse> exchangeSshSign(
            final UUID organizationId,
            final UUID computeDockId,
            final SignComputeDockSshKeyRequest signComputeDockSshKeyRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(computeDockId, "compute_dock_id");
        Objects.requireNonNull(signComputeDockSshKeyRequest, "body");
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
                        .addPathSegments("compute-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "compute_dock_id",
                                        Utils.encodePathParam(
                                                "compute_dock_id", computeDockId, "simple", false)))
                        .addPathSegments("ssh/sign")
                        .build();
        return client.call("POST", url)
                .json(signComputeDockSshKeyRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "500")
                .options(requestOptions)
                .returning(SignComputeDockSshKeyResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public ComputeDockResponse retrieve(final UUID organizationId, final UUID instanceId) {
        return retrieve(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ComputeDockResponse retrieve(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ComputeDockResponse> exchangeRetrieve(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("compute-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ComputeDockResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public ComputeDockCrdSpecResponse retrieveCrd(
            final UUID organizationId, final UUID instanceId) {
        return retrieveCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ComputeDockCrdSpecResponse retrieveCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeRetrieveCrd(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ComputeDockCrdSpecResponse> exchangeRetrieveCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("compute-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ComputeDockCrdSpecResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID instanceId) {
        deleteCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("compute-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchComputeDockCrdRequestBody the request body
     * @return the response body
     */
    public PatchComputeDockCrdResponse updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchComputeDockCrdRequestBody patchComputeDockCrdRequestBody) {
        return updateCrd(
                organizationId, instanceId, patchComputeDockCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchComputeDockCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PatchComputeDockCrdResponse updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchComputeDockCrdRequestBody patchComputeDockCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateCrd(
                        organizationId, instanceId, patchComputeDockCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PatchComputeDockCrdResponse> exchangeUpdateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchComputeDockCrdRequestBody patchComputeDockCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(patchComputeDockCrdRequestBody, "body");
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
                        .addPathSegments("compute-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchComputeDockCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(PatchComputeDockCrdResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<ComputeDockResponse> list(final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, ComputeDocksListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<ComputeDockResponse> list(
            final UUID organizationId, final UUID harborId, final ComputeDocksListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ComputeDockResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, ComputeDocksListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ComputeDockResponse> list(
            final UUID organizationId,
            final UUID harborId,
            final ComputeDocksListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ComputeDockResponse>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final ComputeDocksListOptions options,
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
                        .addPathSegments("compute-docks");
        String value1 = options.slug().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("slug", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<ComputeDockResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createComputeDockCrdRequestBody the request body
     * @return the response body
     */
    public ComputeDockResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateComputeDockCrdRequestBody createComputeDockCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createComputeDockCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createComputeDockCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ComputeDockResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateComputeDockCrdRequestBody createComputeDockCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId, harborId, createComputeDockCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ComputeDockResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateComputeDockCrdRequestBody createComputeDockCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createComputeDockCrdRequestBody, "body");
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
                        .addPathSegments("compute-docks/crd")
                        .build();
        return client.call("POST", url)
                .json(createComputeDockCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(ComputeDockResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param signComputeDockSshKeyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SignComputeDockSshKeyResponse> sshSign(
                final UUID organizationId,
                final UUID computeDockId,
                final SignComputeDockSshKeyRequest signComputeDockSshKeyRequest) {
            return sshSign(
                    organizationId,
                    computeDockId,
                    signComputeDockSshKeyRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param signComputeDockSshKeyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SignComputeDockSshKeyResponse> sshSign(
                final UUID organizationId,
                final UUID computeDockId,
                final SignComputeDockSshKeyRequest signComputeDockSshKeyRequest,
                final RequestOptions requestOptions) {
            return ComputeDocks.this
                    .exchangeSshSign(
                            organizationId,
                            computeDockId,
                            signComputeDockSshKeyRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ComputeDockResponse> retrieve(
                final UUID organizationId, final UUID instanceId) {
            return retrieve(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ComputeDockResponse> retrieve(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return ComputeDocks.this
                    .exchangeRetrieve(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ComputeDockCrdSpecResponse> retrieveCrd(
                final UUID organizationId, final UUID instanceId) {
            return retrieveCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ComputeDockCrdSpecResponse> retrieveCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return ComputeDocks.this
                    .exchangeRetrieveCrd(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID instanceId) {
            return deleteCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return ComputeDocks.this
                    .exchangeDeleteCrd(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchComputeDockCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<PatchComputeDockCrdResponse> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchComputeDockCrdRequestBody patchComputeDockCrdRequestBody) {
            return updateCrd(
                    organizationId,
                    instanceId,
                    patchComputeDockCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchComputeDockCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PatchComputeDockCrdResponse> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchComputeDockCrdRequestBody patchComputeDockCrdRequestBody,
                final RequestOptions requestOptions) {
            return ComputeDocks.this
                    .exchangeUpdateCrd(
                            organizationId,
                            instanceId,
                            patchComputeDockCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ComputeDockResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    ComputeDocksListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<ComputeDockResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final ComputeDocksListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ComputeDockResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, ComputeDocksListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ComputeDockResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final ComputeDocksListOptions options,
                final RequestOptions requestOptions) {
            return ComputeDocks.this
                    .exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createComputeDockCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ComputeDockResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateComputeDockCrdRequestBody createComputeDockCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createComputeDockCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createComputeDockCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ComputeDockResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateComputeDockCrdRequestBody createComputeDockCrdRequestBody,
                final RequestOptions requestOptions) {
            return ComputeDocks.this
                    .exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createComputeDockCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
