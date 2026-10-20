// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateObjectTypeRequest;
import cloud.hyperfluid.models.CreatePropertyDefinitionRequest;
import cloud.hyperfluid.models.ObjectType;
import cloud.hyperfluid.models.ObjectTypeWithProperties;
import cloud.hyperfluid.models.PropertyDefinition;
import cloud.hyperfluid.models.UpdateObjectTypeRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ontology.object_types} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OntologyObjectTypesAsync {
    private final OntologyObjectTypes sync;
    private final WithRawResponse withRawResponse;

    private final OntologyObjectTypesInstancesAsync instances;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OntologyObjectTypesAsync(OntologyObjectTypes sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.instances = new OntologyObjectTypesInstancesAsync(sync.instances());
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
     * The {@code instances} operations.
     *
     * @return the operations
     */
    public OntologyObjectTypesInstancesAsync instances() {
        return instances;
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ObjectType>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ObjectType>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createObjectTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ObjectType> create(
            final UUID organizationId, final CreateObjectTypeRequest createObjectTypeRequest) {
        return create(organizationId, createObjectTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createObjectTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ObjectType> create(
            final UUID organizationId,
            final CreateObjectTypeRequest createObjectTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createObjectTypeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ObjectTypeWithProperties> retrieve(
            final UUID organizationId, final UUID objectTypeId) {
        return retrieve(organizationId, objectTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ObjectTypeWithProperties> retrieve(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, objectTypeId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID objectTypeId) {
        return delete(organizationId, objectTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, objectTypeId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param updateObjectTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ObjectType> update(
            final UUID organizationId,
            final UUID objectTypeId,
            final UpdateObjectTypeRequest updateObjectTypeRequest) {
        return update(organizationId, objectTypeId, updateObjectTypeRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param updateObjectTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ObjectType> update(
            final UUID organizationId,
            final UUID objectTypeId,
            final UpdateObjectTypeRequest updateObjectTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, objectTypeId, updateObjectTypeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param createPropertyDefinitionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PropertyDefinition> createProperty(
            final UUID organizationId,
            final UUID objectTypeId,
            final CreatePropertyDefinitionRequest createPropertyDefinitionRequest) {
        return createProperty(
                organizationId,
                objectTypeId,
                createPropertyDefinitionRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param createPropertyDefinitionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PropertyDefinition> createProperty(
            final UUID organizationId,
            final UUID objectTypeId,
            final CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateProperty(
                        organizationId,
                        objectTypeId,
                        createPropertyDefinitionRequest,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code instances} operations.
         *
         * @return the operations
         */
        public OntologyObjectTypesInstancesAsync.WithRawResponse instances() {
            return OntologyObjectTypesAsync.this.instances.withRawResponse();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ObjectType>>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ObjectType>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createObjectTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectType>> create(
                final UUID organizationId, final CreateObjectTypeRequest createObjectTypeRequest) {
            return create(organizationId, createObjectTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createObjectTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectType>> create(
                final UUID organizationId,
                final CreateObjectTypeRequest createObjectTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, createObjectTypeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectTypeWithProperties>> retrieve(
                final UUID organizationId, final UUID objectTypeId) {
            return retrieve(organizationId, objectTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectTypeWithProperties>> retrieve(
                final UUID organizationId,
                final UUID objectTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, objectTypeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID objectTypeId) {
            return delete(organizationId, objectTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID objectTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, objectTypeId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param updateObjectTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectType>> update(
                final UUID organizationId,
                final UUID objectTypeId,
                final UpdateObjectTypeRequest updateObjectTypeRequest) {
            return update(
                    organizationId, objectTypeId, updateObjectTypeRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param updateObjectTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectType>> update(
                final UUID organizationId,
                final UUID objectTypeId,
                final UpdateObjectTypeRequest updateObjectTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, objectTypeId, updateObjectTypeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param createPropertyDefinitionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PropertyDefinition>> createProperty(
                final UUID organizationId,
                final UUID objectTypeId,
                final CreatePropertyDefinitionRequest createPropertyDefinitionRequest) {
            return createProperty(
                    organizationId,
                    objectTypeId,
                    createPropertyDefinitionRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param createPropertyDefinitionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PropertyDefinition>> createProperty(
                final UUID organizationId,
                final UUID objectTypeId,
                final CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateProperty(
                            organizationId,
                            objectTypeId,
                            createPropertyDefinitionRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
