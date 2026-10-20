// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.InstancePage;
import cloud.hyperfluid.models.ObjectInstance;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ontology.object_types.instances} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OntologyObjectTypesInstancesAsync {
    private final OntologyObjectTypesInstances sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OntologyObjectTypesInstancesAsync(OntologyObjectTypesInstances sync) {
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
     * A page of an object type's instances (real rows of its backing table).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<OntologyObjectTypesInstancesListAsyncPage> list(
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
     * @return the page, once received
     */
    public CompletableFuture<OntologyObjectTypesInstancesListAsyncPage> list(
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
     * @return the page, once received
     */
    public CompletableFuture<OntologyObjectTypesInstancesListAsyncPage> list(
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
     * @return the page, once received
     */
    public CompletableFuture<OntologyObjectTypesInstancesListAsyncPage> list(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyObjectTypesInstancesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, objectTypeId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfList(
                                        response,
                                        organizationId,
                                        objectTypeId,
                                        options,
                                        requestOptions));
    }

    private OntologyObjectTypesInstancesListAsyncPage pageOfList(
            InstancePage response,
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyObjectTypesInstancesListOptions options,
            final RequestOptions requestOptions) {
        List<ObjectInstance> items = OntologyObjectTypesInstances.itemsOfList(response);
        Long next =
                OntologyObjectTypesInstances.nextOfList(
                        response, items, options.offset().orElse(0L));
        return new OntologyObjectTypesInstancesListAsyncPage(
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

    /**
     * One instance by its primary-key value.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ObjectInstance> retrieve(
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
     * @return the response body, once received
     */
    public CompletableFuture<ObjectInstance> retrieve(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, objectTypeId, primaryKey, requestOptions)
                .sendAsync();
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
     * @return the page, once received
     */
    public CompletableFuture<OntologyObjectTypesInstancesRetrieveLinkAsyncPage> retrieveLink(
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
     * @return the page, once received
     */
    public CompletableFuture<OntologyObjectTypesInstancesRetrieveLinkAsyncPage> retrieveLink(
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
     * @return the page, once received
     */
    public CompletableFuture<OntologyObjectTypesInstancesRetrieveLinkAsyncPage> retrieveLink(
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
     * @return the page, once received
     */
    public CompletableFuture<OntologyObjectTypesInstancesRetrieveLinkAsyncPage> retrieveLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyObjectTypesInstancesRetrieveLinkOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveLink(
                        organizationId,
                        objectTypeId,
                        primaryKey,
                        linkTypeId,
                        options,
                        requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfRetrieveLink(
                                        response,
                                        organizationId,
                                        objectTypeId,
                                        primaryKey,
                                        linkTypeId,
                                        options,
                                        requestOptions));
    }

    private OntologyObjectTypesInstancesRetrieveLinkAsyncPage pageOfRetrieveLink(
            InstancePage response,
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyObjectTypesInstancesRetrieveLinkOptions options,
            final RequestOptions requestOptions) {
        List<ObjectInstance> items = OntologyObjectTypesInstances.itemsOfRetrieveLink(response);
        Long next =
                OntologyObjectTypesInstances.nextOfRetrieveLink(
                        response, items, options.offset().orElse(0L));
        return new OntologyObjectTypesInstancesRetrieveLinkAsyncPage(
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * A page of an object type's instances (real rows of its backing table).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OntologyObjectTypesInstancesListAsyncPage>> list(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OntologyObjectTypesInstancesListAsyncPage>> list(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OntologyObjectTypesInstancesListAsyncPage>> list(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OntologyObjectTypesInstancesListAsyncPage>> list(
                final UUID organizationId,
                final UUID objectTypeId,
                final OntologyObjectTypesInstancesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, objectTypeId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    organizationId,
                                                    objectTypeId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * One instance by its primary-key value.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectInstance>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectInstance>> retrieve(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, objectTypeId, primaryKey, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OntologyObjectTypesInstancesRetrieveLinkAsyncPage>>
                retrieveLink(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OntologyObjectTypesInstancesRetrieveLinkAsyncPage>>
                retrieveLink(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OntologyObjectTypesInstancesRetrieveLinkAsyncPage>>
                retrieveLink(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OntologyObjectTypesInstancesRetrieveLinkAsyncPage>>
                retrieveLink(
                        final UUID organizationId,
                        final UUID objectTypeId,
                        final String primaryKey,
                        final UUID linkTypeId,
                        final OntologyObjectTypesInstancesRetrieveLinkOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveLink(
                            organizationId,
                            objectTypeId,
                            primaryKey,
                            linkTypeId,
                            options,
                            requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfRetrieveLink(
                                                    response.body(),
                                                    organizationId,
                                                    objectTypeId,
                                                    primaryKey,
                                                    linkTypeId,
                                                    options,
                                                    requestOptions)));
        }
    }
}
