// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateVirtualMachineCrdRequestBody;
import cloud.hyperfluid.models.PatchVirtualMachineCrdRequestBody;
import cloud.hyperfluid.models.ReleaseRootDiskRequestBody;
import cloud.hyperfluid.models.ReleaseRootDiskResponse;
import cloud.hyperfluid.models.RestartVirtualMachineResponse;
import cloud.hyperfluid.models.SortDir;
import cloud.hyperfluid.models.TagOptions;
import cloud.hyperfluid.models.VirtualMachineImageCatalog;
import cloud.hyperfluid.models.VirtualMachineResponse;
import cloud.hyperfluid.models.VirtualMachineSort;
import cloud.hyperfluid.models.VirtualMachinesPage;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code virtual_machines} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class VirtualMachines {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final VirtualMachinesDisks disks;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public VirtualMachines(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.disks = new VirtualMachinesDisks(client);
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
     * The {@code disks} operations.
     *
     * @return the operations
     */
    public VirtualMachinesDisks disks() {
        return disks;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public VirtualMachinesListPage list(final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, VirtualMachinesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public VirtualMachinesListPage list(
            final UUID organizationId,
            final UUID harborId,
            final VirtualMachinesListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public VirtualMachinesListPage list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, VirtualMachinesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public VirtualMachinesListPage list(
            final UUID organizationId,
            final UUID harborId,
            final VirtualMachinesListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(organizationId, harborId, options, requestOptions).send(),
                organizationId,
                harborId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<VirtualMachinesPage> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final VirtualMachinesListOptions options,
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
                        .addPathSegments("virtual-machines");
        Long value1 = options.page().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.search().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("search", value3);
        }
        VirtualMachineSort value4 = options.sort().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value4));
        }
        SortDir value5 = options.dir().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value5));
        }
        List<String> value6 = options.tags().orElse(null);
        if (value6 != null) {
            Utils.addExplodedQueryParameter(url, "tags", value6);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(VirtualMachinesPage.class);
    }

    private VirtualMachinesListPage pageOfList(
            VirtualMachinesPage response,
            final UUID organizationId,
            final UUID harborId,
            final VirtualMachinesListOptions options,
            final RequestOptions requestOptions) {
        List<VirtualMachineResponse> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.page().orElse(0L));
        return new VirtualMachinesListPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        organizationId,
                                        harborId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<VirtualMachineResponse> itemsOfList(VirtualMachinesPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfList(
            VirtualMachinesPage response, List<VirtualMachineResponse> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createVirtualMachineCrdRequestBody the request body
     * @return the response body
     */
    public VirtualMachineResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateVirtualMachineCrdRequestBody createVirtualMachineCrdRequestBody) {
        return createCrd(
                organizationId,
                harborId,
                createVirtualMachineCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createVirtualMachineCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VirtualMachineResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateVirtualMachineCrdRequestBody createVirtualMachineCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId,
                        harborId,
                        createVirtualMachineCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VirtualMachineResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateVirtualMachineCrdRequestBody createVirtualMachineCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createVirtualMachineCrdRequestBody, "body");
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
                        .addPathSegments("virtual-machines/crd")
                        .build();
        return client.call("POST", url)
                .json(createVirtualMachineCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(VirtualMachineResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public VirtualMachineImageCatalog retrieveImageCatalog(
            final UUID organizationId, final UUID harborId) {
        return retrieveImageCatalog(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VirtualMachineImageCatalog retrieveImageCatalog(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveImageCatalog(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<VirtualMachineImageCatalog> exchangeRetrieveImageCatalog(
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
                        .addPathSegments("virtual-machines/image-catalog")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(VirtualMachineImageCatalog.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public TagOptions listTags(final UUID organizationId, final UUID harborId) {
        return listTags(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TagOptions listTags(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListTags(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<TagOptions> exchangeListTags(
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
                        .addPathSegments("virtual-machines/tags")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(TagOptions.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public VirtualMachineResponse retrieve(final UUID organizationId, final UUID instanceId) {
        return retrieve(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VirtualMachineResponse retrieve(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<VirtualMachineResponse> exchangeRetrieve(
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(VirtualMachineResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID instanceId) {
        deleteCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500", "503")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchVirtualMachineCrdRequestBody the request body
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchVirtualMachineCrdRequestBody patchVirtualMachineCrdRequestBody) {
        updateCrd(
                organizationId,
                instanceId,
                patchVirtualMachineCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchVirtualMachineCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchVirtualMachineCrdRequestBody patchVirtualMachineCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateCrd(
                        organizationId,
                        instanceId,
                        patchVirtualMachineCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchVirtualMachineCrdRequestBody patchVirtualMachineCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(patchVirtualMachineCrdRequestBody, "body");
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchVirtualMachineCrdRequestBody)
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

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public VirtualMachineImageCatalog retrieveMediaCatalog(
            final UUID organizationId, final UUID instanceId) {
        return retrieveMediaCatalog(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VirtualMachineImageCatalog retrieveMediaCatalog(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeRetrieveMediaCatalog(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<VirtualMachineImageCatalog> exchangeRetrieveMediaCatalog(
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("media-catalog")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(VirtualMachineImageCatalog.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     */
    public void deletePendingChanges(final UUID organizationId, final UUID instanceId) {
        deletePendingChanges(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deletePendingChanges(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        exchangeDeletePendingChanges(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeletePendingChanges(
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("pending-changes")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public RestartVirtualMachineResponse restart(final UUID organizationId, final UUID instanceId) {
        return restart(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RestartVirtualMachineResponse restart(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeRestart(organizationId, instanceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RestartVirtualMachineResponse> exchangeRestart(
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("restart")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returning(RestartVirtualMachineResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param releaseRootDiskRequestBody the request body
     * @return the response body
     */
    public ReleaseRootDiskResponse rootDiskRelease(
            final UUID organizationId,
            final UUID instanceId,
            final ReleaseRootDiskRequestBody releaseRootDiskRequestBody) {
        return rootDiskRelease(
                organizationId, instanceId, releaseRootDiskRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param releaseRootDiskRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ReleaseRootDiskResponse rootDiskRelease(
            final UUID organizationId,
            final UUID instanceId,
            final ReleaseRootDiskRequestBody releaseRootDiskRequestBody,
            final RequestOptions requestOptions) {
        return exchangeRootDiskRelease(
                        organizationId, instanceId, releaseRootDiskRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ReleaseRootDiskResponse> exchangeRootDiskRelease(
            final UUID organizationId,
            final UUID instanceId,
            final ReleaseRootDiskRequestBody releaseRootDiskRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(releaseRootDiskRequestBody, "body");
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
                        .addPathSegments("virtual-machines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("root-disk/release")
                        .build();
        return client.call("POST", url)
                .json(releaseRootDiskRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(ReleaseRootDiskResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code disks} operations.
         *
         * @return the operations
         */
        public VirtualMachinesDisks.WithRawResponse disks() {
            return VirtualMachines.this.disks.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<VirtualMachinesListPage> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    VirtualMachinesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<VirtualMachinesListPage> list(
                final UUID organizationId,
                final UUID harborId,
                final VirtualMachinesListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<VirtualMachinesListPage> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(
                    organizationId, harborId, VirtualMachinesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<VirtualMachinesListPage> list(
                final UUID organizationId,
                final UUID harborId,
                final VirtualMachinesListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<VirtualMachinesPage> response =
                    exchangeList(organizationId, harborId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), organizationId, harborId, options, requestOptions));
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createVirtualMachineCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateVirtualMachineCrdRequestBody createVirtualMachineCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createVirtualMachineCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createVirtualMachineCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateVirtualMachineCrdRequestBody createVirtualMachineCrdRequestBody,
                final RequestOptions requestOptions) {
            return VirtualMachines.this
                    .exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createVirtualMachineCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineImageCatalog> retrieveImageCatalog(
                final UUID organizationId, final UUID harborId) {
            return retrieveImageCatalog(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/image-catalog}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineImageCatalog> retrieveImageCatalog(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return VirtualMachines.this
                    .exchangeRetrieveImageCatalog(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listTags(final UUID organizationId, final UUID harborId) {
            return listTags(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-machines/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listTags(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return VirtualMachines.this
                    .exchangeListTags(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineResponse> retrieve(
                final UUID organizationId, final UUID instanceId) {
            return retrieve(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineResponse> retrieve(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return VirtualMachines.this
                    .exchangeRetrieve(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID instanceId) {
            return deleteCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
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
            return VirtualMachines.this
                    .exchangeDeleteCrd(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchVirtualMachineCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchVirtualMachineCrdRequestBody patchVirtualMachineCrdRequestBody) {
            return updateCrd(
                    organizationId,
                    instanceId,
                    patchVirtualMachineCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchVirtualMachineCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchVirtualMachineCrdRequestBody patchVirtualMachineCrdRequestBody,
                final RequestOptions requestOptions) {
            return VirtualMachines.this
                    .exchangeUpdateCrd(
                            organizationId,
                            instanceId,
                            patchVirtualMachineCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineImageCatalog> retrieveMediaCatalog(
                final UUID organizationId, final UUID instanceId) {
            return retrieveMediaCatalog(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/media-catalog}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VirtualMachineImageCatalog> retrieveMediaCatalog(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return VirtualMachines.this
                    .exchangeRetrieveMediaCatalog(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deletePendingChanges(
                final UUID organizationId, final UUID instanceId) {
            return deletePendingChanges(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/pending-changes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deletePendingChanges(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return VirtualMachines.this
                    .exchangeDeletePendingChanges(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RestartVirtualMachineResponse> restart(
                final UUID organizationId, final UUID instanceId) {
            return restart(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RestartVirtualMachineResponse> restart(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return VirtualMachines.this
                    .exchangeRestart(organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param releaseRootDiskRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseRootDiskResponse> rootDiskRelease(
                final UUID organizationId,
                final UUID instanceId,
                final ReleaseRootDiskRequestBody releaseRootDiskRequestBody) {
            return rootDiskRelease(
                    organizationId, instanceId, releaseRootDiskRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/root-disk/release}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param releaseRootDiskRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseRootDiskResponse> rootDiskRelease(
                final UUID organizationId,
                final UUID instanceId,
                final ReleaseRootDiskRequestBody releaseRootDiskRequestBody,
                final RequestOptions requestOptions) {
            return VirtualMachines.this
                    .exchangeRootDiskRelease(
                            organizationId, instanceId, releaseRootDiskRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
