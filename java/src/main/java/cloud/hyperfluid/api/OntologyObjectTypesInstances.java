// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.InstancePage;
import cloud.hyperfluid.models.ObjectInstance;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code ontology.object_types.instances} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class OntologyObjectTypesInstances {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OntologyObjectTypesInstances(HyperfluidHttpClient client) {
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
     * A page of an object type's instances (real rows of its backing table).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public OntologyObjectTypesInstancesListPage list(
            final UUID organizationId, final UUID objectTypeId) {
        return list(
                organizationId,
                objectTypeId,
                OntologyObjectTypesInstancesListOptions.none(),
                RequestOptions.none());
    }

    /**
     * A page of an object type's instances (real rows of its backing table).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public OntologyObjectTypesInstancesListPage list(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyObjectTypesInstancesListOptions options) {
        return list(organizationId, objectTypeId, options, RequestOptions.none());
    }

    /**
     * A page of an object type's instances (real rows of its backing table).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public OntologyObjectTypesInstancesListPage list(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        return list(
                organizationId,
                objectTypeId,
                OntologyObjectTypesInstancesListOptions.none(),
                requestOptions);
    }

    /**
     * A page of an object type's instances (real rows of its backing table).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public OntologyObjectTypesInstancesListPage list(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyObjectTypesInstancesListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(organizationId, objectTypeId, options, requestOptions).send(),
                organizationId,
                objectTypeId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<InstancePage> exchangeList(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyObjectTypesInstancesListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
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
                        .addPathSegments("ontology/object-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "object_type_id",
                                        Utils.encodePathParam(
                                                "object_type_id", objectTypeId, "simple", false)))
                        .addPathSegments("instances");
        Long value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.offset().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(InstancePage.class);
    }

    private OntologyObjectTypesInstancesListPage pageOfList(
            InstancePage response,
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyObjectTypesInstancesListOptions options,
            final RequestOptions requestOptions) {
        List<ObjectInstance> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.offset().orElse(0L));
        return new OntologyObjectTypesInstancesListPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        organizationId,
                                        objectTypeId,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    static List<ObjectInstance> itemsOfList(InstancePage response) {
        return Utils.optional(response.instances()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfList(InstancePage response, List<ObjectInstance> items, Long current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        Long next = current + items.size();
        return next;
    }

    /**
     * One instance by its primary-key value.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @return the response body
     */
    public ObjectInstance retrieve(
            final UUID organizationId, final UUID objectTypeId, final String primaryKey) {
        return retrieve(organizationId, objectTypeId, primaryKey, RequestOptions.none());
    }

    /**
     * One instance by its primary-key value.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ObjectInstance retrieve(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, objectTypeId, primaryKey, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ObjectInstance> exchangeRetrieve(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
        Objects.requireNonNull(primaryKey, "primary_key");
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
                        .addPathSegments("ontology/object-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "object_type_id",
                                        Utils.encodePathParam(
                                                "object_type_id", objectTypeId, "simple", false)))
                        .addPathSegments("instances")
                        .addPathSegment(Utils.pathSegment("primary_key", primaryKey))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(ObjectInstance.class);
    }

    /**
     * Instances reachable from one instance across a link type — the graph traversal (e.g. a
     * patient's encounters). Resolves the link direction, reads the join value off the source
     * instance, then queries the other side.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public OntologyObjectTypesInstancesRetrieveLinkPage retrieveLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId) {
        return retrieveLink(
                organizationId,
                objectTypeId,
                primaryKey,
                linkTypeId,
                OntologyObjectTypesInstancesRetrieveLinkOptions.none(),
                RequestOptions.none());
    }

    /**
     * Instances reachable from one instance across a link type — the graph traversal (e.g. a
     * patient's encounters). Resolves the link direction, reads the join value off the source
     * instance, then queries the other side.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public OntologyObjectTypesInstancesRetrieveLinkPage retrieveLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyObjectTypesInstancesRetrieveLinkOptions options) {
        return retrieveLink(
                organizationId,
                objectTypeId,
                primaryKey,
                linkTypeId,
                options,
                RequestOptions.none());
    }

    /**
     * Instances reachable from one instance across a link type — the graph traversal (e.g. a
     * patient's encounters). Resolves the link direction, reads the join value off the source
     * instance, then queries the other side.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public OntologyObjectTypesInstancesRetrieveLinkPage retrieveLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final RequestOptions requestOptions) {
        return retrieveLink(
                organizationId,
                objectTypeId,
                primaryKey,
                linkTypeId,
                OntologyObjectTypesInstancesRetrieveLinkOptions.none(),
                requestOptions);
    }

    /**
     * Instances reachable from one instance across a link type — the graph traversal (e.g. a
     * patient's encounters). Resolves the link direction, reads the join value off the source
     * instance, then queries the other side.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public OntologyObjectTypesInstancesRetrieveLinkPage retrieveLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyObjectTypesInstancesRetrieveLinkOptions options,
            final RequestOptions requestOptions) {
        return pageOfRetrieveLink(
                exchangeRetrieveLink(
                                organizationId,
                                objectTypeId,
                                primaryKey,
                                linkTypeId,
                                options,
                                requestOptions)
                        .send(),
                organizationId,
                objectTypeId,
                primaryKey,
                linkTypeId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<InstancePage> exchangeRetrieveLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyObjectTypesInstancesRetrieveLinkOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
        Objects.requireNonNull(primaryKey, "primary_key");
        Objects.requireNonNull(linkTypeId, "link_type_id");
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
                        .addPathSegments("ontology/object-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "object_type_id",
                                        Utils.encodePathParam(
                                                "object_type_id", objectTypeId, "simple", false)))
                        .addPathSegments("instances")
                        .addPathSegment(Utils.pathSegment("primary_key", primaryKey))
                        .addPathSegments("links")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "link_type_id",
                                        Utils.encodePathParam(
                                                "link_type_id", linkTypeId, "simple", false)));
        Long value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.offset().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(InstancePage.class);
    }

    private OntologyObjectTypesInstancesRetrieveLinkPage pageOfRetrieveLink(
            InstancePage response,
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyObjectTypesInstancesRetrieveLinkOptions options,
            final RequestOptions requestOptions) {
        List<ObjectInstance> items = itemsOfRetrieveLink(response);
        Long next = nextOfRetrieveLink(response, items, options.offset().orElse(0L));
        return new OntologyObjectTypesInstancesRetrieveLinkPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                retrieveLink(
                                        organizationId,
                                        objectTypeId,
                                        primaryKey,
                                        linkTypeId,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    static List<ObjectInstance> itemsOfRetrieveLink(InstancePage response) {
        return Utils.optional(response.instances()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfRetrieveLink(
            InstancePage response, List<ObjectInstance> items, Long current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        Long next = current + items.size();
        return next;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * A page of an object type's instances (real rows of its backing table).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<OntologyObjectTypesInstancesListPage> list(
                final UUID organizationId, final UUID objectTypeId) {
            return list(
                    organizationId,
                    objectTypeId,
                    OntologyObjectTypesInstancesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * A page of an object type's instances (real rows of its backing table).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<OntologyObjectTypesInstancesListPage> list(
                final UUID organizationId,
                final UUID objectTypeId,
                final OntologyObjectTypesInstancesListOptions options) {
            return list(organizationId, objectTypeId, options, RequestOptions.none());
        }

        /**
         * A page of an object type's instances (real rows of its backing table).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<OntologyObjectTypesInstancesListPage> list(
                final UUID organizationId,
                final UUID objectTypeId,
                final RequestOptions requestOptions) {
            return list(
                    organizationId,
                    objectTypeId,
                    OntologyObjectTypesInstancesListOptions.none(),
                    requestOptions);
        }

        /**
         * A page of an object type's instances (real rows of its backing table).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<OntologyObjectTypesInstancesListPage> list(
                final UUID organizationId,
                final UUID objectTypeId,
                final OntologyObjectTypesInstancesListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<InstancePage> response =
                    exchangeList(organizationId, objectTypeId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(
                            response.body(),
                            organizationId,
                            objectTypeId,
                            options,
                            requestOptions));
        }

        /**
         * One instance by its primary-key value.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ObjectInstance> retrieve(
                final UUID organizationId, final UUID objectTypeId, final String primaryKey) {
            return retrieve(organizationId, objectTypeId, primaryKey, RequestOptions.none());
        }

        /**
         * One instance by its primary-key value.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ObjectInstance> retrieve(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final RequestOptions requestOptions) {
            return OntologyObjectTypesInstances.this
                    .exchangeRetrieve(organizationId, objectTypeId, primaryKey, requestOptions)
                    .sendRaw();
        }

        /**
         * Instances reachable from one instance across a link type — the graph traversal (e.g. a
         * patient's encounters). Resolves the link direction, reads the join value off the source
         * instance, then queries the other side.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<OntologyObjectTypesInstancesRetrieveLinkPage> retrieveLink(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final UUID linkTypeId) {
            return retrieveLink(
                    organizationId,
                    objectTypeId,
                    primaryKey,
                    linkTypeId,
                    OntologyObjectTypesInstancesRetrieveLinkOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Instances reachable from one instance across a link type — the graph traversal (e.g. a
         * patient's encounters). Resolves the link direction, reads the join value off the source
         * instance, then queries the other side.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<OntologyObjectTypesInstancesRetrieveLinkPage> retrieveLink(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final UUID linkTypeId,
                final OntologyObjectTypesInstancesRetrieveLinkOptions options) {
            return retrieveLink(
                    organizationId,
                    objectTypeId,
                    primaryKey,
                    linkTypeId,
                    options,
                    RequestOptions.none());
        }

        /**
         * Instances reachable from one instance across a link type — the graph traversal (e.g. a
         * patient's encounters). Resolves the link direction, reads the join value off the source
         * instance, then queries the other side.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<OntologyObjectTypesInstancesRetrieveLinkPage> retrieveLink(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final UUID linkTypeId,
                final RequestOptions requestOptions) {
            return retrieveLink(
                    organizationId,
                    objectTypeId,
                    primaryKey,
                    linkTypeId,
                    OntologyObjectTypesInstancesRetrieveLinkOptions.none(),
                    requestOptions);
        }

        /**
         * Instances reachable from one instance across a link type — the graph traversal (e.g. a
         * patient's encounters). Resolves the link direction, reads the join value off the source
         * instance, then queries the other side.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<OntologyObjectTypesInstancesRetrieveLinkPage> retrieveLink(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final UUID linkTypeId,
                final OntologyObjectTypesInstancesRetrieveLinkOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<InstancePage> response =
                    exchangeRetrieveLink(
                                    organizationId,
                                    objectTypeId,
                                    primaryKey,
                                    linkTypeId,
                                    options,
                                    requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfRetrieveLink(
                            response.body(),
                            organizationId,
                            objectTypeId,
                            primaryKey,
                            linkTypeId,
                            options,
                            requestOptions));
        }
    }
}
