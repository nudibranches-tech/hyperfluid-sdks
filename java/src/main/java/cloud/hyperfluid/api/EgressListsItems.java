// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AddEgressItemRequest;
import cloud.hyperfluid.models.EgressItemDto;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code egress.lists.items} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class EgressListsItems {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public EgressListsItems(HyperfluidHttpClient client) {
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
     * Add one item to a list ("Add to a list" from a dropped flow): one destination with exactly
     * one port entry. Another port of a destination already in the list is another item; an item
     * the list holds is left as is.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param addEgressItemRequest the request body
     * @return the response body
     */
    public EgressItemDto create(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final AddEgressItemRequest addEgressItemRequest) {
        return create(
                organizationId, harborId, listName, addEgressItemRequest, RequestOptions.none());
    }

    /**
     * Add one item to a list ("Add to a list" from a dropped flow): one destination with exactly
     * one port entry. Another port of a destination already in the list is another item; an item
     * the list holds is left as is.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param addEgressItemRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressItemDto create(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final AddEgressItemRequest addEgressItemRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId, harborId, listName, addEgressItemRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EgressItemDto> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final AddEgressItemRequest addEgressItemRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(listName, "list_name");
        Objects.requireNonNull(addEgressItemRequest, "body");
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
                        .addPathSegments("items")
                        .build();
        return client.call("POST", url)
                .json(addEgressItemRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(EgressItemDto.class);
    }

    /**
     * Remove one destination from a list.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey) {
        delete(organizationId, harborId, listName, itemKey, RequestOptions.none());
    }

    /**
     * Remove one destination from a list.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, listName, itemKey, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(listName, "list_name");
        Objects.requireNonNull(itemKey, "item_key");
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
                        .addPathSegments("items")
                        .addPathSegment(Utils.pathSegment("item_key", itemKey))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Add one item to a list ("Add to a list" from a dropped flow): one destination with
         * exactly one port entry. Another port of a destination already in the list is another
         * item; an item the list holds is left as is.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param addEgressItemRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<EgressItemDto> create(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final AddEgressItemRequest addEgressItemRequest) {
            return create(
                    organizationId,
                    harborId,
                    listName,
                    addEgressItemRequest,
                    RequestOptions.none());
        }

        /**
         * Add one item to a list ("Add to a list" from a dropped flow): one destination with
         * exactly one port entry. Another port of a destination already in the list is another
         * item; an item the list holds is left as is.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param addEgressItemRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressItemDto> create(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final AddEgressItemRequest addEgressItemRequest,
                final RequestOptions requestOptions) {
            return EgressListsItems.this
                    .exchangeCreate(
                            organizationId,
                            harborId,
                            listName,
                            addEgressItemRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Remove one destination from a list.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey) {
            return delete(organizationId, harborId, listName, itemKey, RequestOptions.none());
        }

        /**
         * Remove one destination from a list.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey,
                final RequestOptions requestOptions) {
            return EgressListsItems.this
                    .exchangeDelete(organizationId, harborId, listName, itemKey, requestOptions)
                    .sendRaw();
        }
    }
}
