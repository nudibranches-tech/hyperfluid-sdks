// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateLinkTypeRequest;
import cloud.hyperfluid.models.LinkType;
import cloud.hyperfluid.models.UpdateLinkTypeRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ontology.link_types} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OntologyLinkTypesAsync {
    private final OntologyLinkTypes sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OntologyLinkTypesAsync(OntologyLinkTypes sync) {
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
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<LinkType>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<LinkType>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createLinkTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> create(
            final UUID organizationId, final CreateLinkTypeRequest createLinkTypeRequest) {
        return create(organizationId, createLinkTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createLinkTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> create(
            final UUID organizationId,
            final CreateLinkTypeRequest createLinkTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createLinkTypeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> retrieve(final UUID organizationId, final UUID linkTypeId) {
        return retrieve(organizationId, linkTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> retrieve(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, linkTypeId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID linkTypeId) {
        return delete(organizationId, linkTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, linkTypeId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param updateLinkTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> update(
            final UUID organizationId,
            final UUID linkTypeId,
            final UpdateLinkTypeRequest updateLinkTypeRequest) {
        return update(organizationId, linkTypeId, updateLinkTypeRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param updateLinkTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> update(
            final UUID organizationId,
            final UUID linkTypeId,
            final UpdateLinkTypeRequest updateLinkTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, linkTypeId, updateLinkTypeRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<LinkType>>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<LinkType>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createLinkTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> create(
                final UUID organizationId, final CreateLinkTypeRequest createLinkTypeRequest) {
            return create(organizationId, createLinkTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createLinkTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> create(
                final UUID organizationId,
                final CreateLinkTypeRequest createLinkTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, createLinkTypeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> retrieve(
                final UUID organizationId, final UUID linkTypeId) {
            return retrieve(organizationId, linkTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> retrieve(
                final UUID organizationId,
                final UUID linkTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, linkTypeId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID linkTypeId) {
            return delete(organizationId, linkTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID linkTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, linkTypeId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param updateLinkTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> update(
                final UUID organizationId,
                final UUID linkTypeId,
                final UpdateLinkTypeRequest updateLinkTypeRequest) {
            return update(organizationId, linkTypeId, updateLinkTypeRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param updateLinkTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> update(
                final UUID organizationId,
                final UUID linkTypeId,
                final UpdateLinkTypeRequest updateLinkTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, linkTypeId, updateLinkTypeRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
