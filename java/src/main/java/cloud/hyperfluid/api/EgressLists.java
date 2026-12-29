// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateEgressListRequest;
import cloud.hyperfluid.models.EgressListDto;
import cloud.hyperfluid.models.EgressListImpactResponse;
import cloud.hyperfluid.models.UpdateEgressListRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code egress.lists} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class EgressLists {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final EgressListsItems items;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public EgressLists(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.items = new EgressListsItems(client);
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
     * The {@code items} operations.
     *
     * @return the operations
     */
    public EgressListsItems items() {
        return items;
    }

    /**
     * The environment's egress lists, each with its items' status and who attaches it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<EgressListDto> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The environment's egress lists, each with its items' status and who attaches it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<EgressListDto> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<EgressListDto>> exchangeList(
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
                        .addPathSegments("egress/lists")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<EgressListDto>>() {});
    }

    /**
     * Create an egress list. Each item is proposed until the organization's list holds it; with
     * <code>accept: true</code> a reviewer accepts what the platform offers in the same step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createEgressListRequest the request body
     * @return the response body
     */
    public EgressListDto create(
            final UUID organizationId,
            final UUID harborId,
            final CreateEgressListRequest createEgressListRequest) {
        return create(organizationId, harborId, createEgressListRequest, RequestOptions.none());
    }

    /**
     * Create an egress list. Each item is proposed until the organization's list holds it; with
     * <code>accept: true</code> a reviewer accepts what the platform offers in the same step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createEgressListRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressListDto create(
            final UUID organizationId,
            final UUID harborId,
            final CreateEgressListRequest createEgressListRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, createEgressListRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EgressListDto> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final CreateEgressListRequest createEgressListRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createEgressListRequest, "body");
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
                        .addPathSegments("egress/lists")
                        .build();
        return client.call("POST", url)
                .json(createEgressListRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(EgressListDto.class);
    }

    /**
     * One egress list.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @return the response body
     */
    public EgressListDto retrieve(
            final UUID organizationId, final UUID harborId, final String listName) {
        return retrieve(organizationId, harborId, listName, RequestOptions.none());
    }

    /**
     * One egress list.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressListDto retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, listName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EgressListDto> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(listName, "list_name");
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
                        .addPathSegments("egress/lists")
                        .addPathSegment(Utils.pathSegment("list_name", listName))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(EgressListDto.class);
    }

    /**
     * Replace a list's items and texts. An edited item is a new item: a refusal of the old one no
     * longer applies, and it is proposed again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param updateEgressListRequest the request body
     * @return the response body
     */
    public EgressListDto update(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final UpdateEgressListRequest updateEgressListRequest) {
        return update(
                organizationId, harborId, listName, updateEgressListRequest, RequestOptions.none());
    }

    /**
     * Replace a list's items and texts. An edited item is a new item: a refusal of the old one no
     * longer applies, and it is proposed again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param updateEgressListRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressListDto update(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final UpdateEgressListRequest updateEgressListRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId, harborId, listName, updateEgressListRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EgressListDto> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final UpdateEgressListRequest updateEgressListRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(listName, "list_name");
        Objects.requireNonNull(updateEgressListRequest, "body");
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
                        .addPathSegments("egress/lists")
                        .addPathSegment(Utils.pathSegment("list_name", listName))
                        .build();
        return client.call("PUT", url)
                .json(updateEgressListRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(EgressListDto.class);
    }

    /**
     * Delete a list nothing attaches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final String listName) {
        delete(organizationId, harborId, listName, RequestOptions.none());
    }

    /**
     * Delete a list nothing attaches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, listName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(listName, "list_name");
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
                        .addPathSegments("egress/lists")
                        .addPathSegment(Utils.pathSegment("list_name", listName))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * What saving the list touches: every resource that attaches it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @return the response body
     */
    public EgressListImpactResponse retrieveImpact(
            final UUID organizationId, final UUID harborId, final String listName) {
        return retrieveImpact(organizationId, harborId, listName, RequestOptions.none());
    }

    /**
     * What saving the list touches: every resource that attaches it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressListImpactResponse retrieveImpact(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final RequestOptions requestOptions) {
        return exchangeRetrieveImpact(organizationId, harborId, listName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EgressListImpactResponse> exchangeRetrieveImpact(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(listName, "list_name");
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
                        .addPathSegments("egress/lists")
                        .addPathSegment(Utils.pathSegment("list_name", listName))
                        .addPathSegments("impact")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(EgressListImpactResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code items} operations.
         *
         * @return the operations
         */
        public EgressListsItems.WithRawResponse items() {
            return EgressLists.this.items.withRawResponse();
        }

        /**
         * The environment's egress lists, each with its items' status and who attaches it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<EgressListDto>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The environment's egress lists, each with its items' status and who attaches it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<EgressListDto>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return EgressLists.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Create an egress list. Each item is proposed until the organization's list holds it; with
         * <code>accept: true</code> a reviewer accepts what the platform offers in the same step.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createEgressListRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<EgressListDto> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateEgressListRequest createEgressListRequest) {
            return create(organizationId, harborId, createEgressListRequest, RequestOptions.none());
        }

        /**
         * Create an egress list. Each item is proposed until the organization's list holds it; with
         * <code>accept: true</code> a reviewer accepts what the platform offers in the same step.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createEgressListRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressListDto> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateEgressListRequest createEgressListRequest,
                final RequestOptions requestOptions) {
            return EgressLists.this
                    .exchangeCreate(
                            organizationId, harborId, createEgressListRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * One egress list.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EgressListDto> retrieve(
                final UUID organizationId, final UUID harborId, final String listName) {
            return retrieve(organizationId, harborId, listName, RequestOptions.none());
        }

        /**
         * One egress list.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressListDto> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final RequestOptions requestOptions) {
            return EgressLists.this
                    .exchangeRetrieve(organizationId, harborId, listName, requestOptions)
                    .sendRaw();
        }

        /**
         * Replace a list's items and texts. An edited item is a new item: a refusal of the old one
         * no longer applies, and it is proposed again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param updateEgressListRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<EgressListDto> update(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final UpdateEgressListRequest updateEgressListRequest) {
            return update(
                    organizationId,
                    harborId,
                    listName,
                    updateEgressListRequest,
                    RequestOptions.none());
        }

        /**
         * Replace a list's items and texts. An edited item is a new item: a refusal of the old one
         * no longer applies, and it is proposed again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param updateEgressListRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressListDto> update(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final UpdateEgressListRequest updateEgressListRequest,
                final RequestOptions requestOptions) {
            return EgressLists.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            listName,
                            updateEgressListRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a list nothing attaches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID harborId, final String listName) {
            return delete(organizationId, harborId, listName, RequestOptions.none());
        }

        /**
         * Delete a list nothing attaches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final RequestOptions requestOptions) {
            return EgressLists.this
                    .exchangeDelete(organizationId, harborId, listName, requestOptions)
                    .sendRaw();
        }

        /**
         * What saving the list touches: every resource that attaches it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EgressListImpactResponse> retrieveImpact(
                final UUID organizationId, final UUID harborId, final String listName) {
            return retrieveImpact(organizationId, harborId, listName, RequestOptions.none());
        }

        /**
         * What saving the list touches: every resource that attaches it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressListImpactResponse> retrieveImpact(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final RequestOptions requestOptions) {
            return EgressLists.this
                    .exchangeRetrieveImpact(organizationId, harborId, listName, requestOptions)
                    .sendRaw();
        }
    }
}
