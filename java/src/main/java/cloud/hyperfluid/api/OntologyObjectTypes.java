// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateObjectTypeRequest;
import cloud.hyperfluid.models.CreatePropertyDefinitionRequest;
import cloud.hyperfluid.models.ObjectType;
import cloud.hyperfluid.models.ObjectTypeWithProperties;
import cloud.hyperfluid.models.PropertyDefinition;
import cloud.hyperfluid.models.UpdateObjectTypeRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code ontology.object_types} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class OntologyObjectTypes {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final OntologyObjectTypesInstances instances;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OntologyObjectTypes(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.instances = new OntologyObjectTypesInstances(client);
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
    public OntologyObjectTypesInstances instances() {
        return instances;
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<ObjectType> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ObjectType> list(final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ObjectType>> exchangeList(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<ObjectType>>() {});
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createObjectTypeRequest the request body
     * @return the response body
     */
    public ObjectType create(
            final UUID organizationId, final CreateObjectTypeRequest createObjectTypeRequest) {
        return create(organizationId, createObjectTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createObjectTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ObjectType create(
            final UUID organizationId,
            final CreateObjectTypeRequest createObjectTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createObjectTypeRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ObjectType> exchangeCreate(
            final UUID organizationId,
            final CreateObjectTypeRequest createObjectTypeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createObjectTypeRequest, "body");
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
                        .build();
        return client.call("POST", url)
                .json(createObjectTypeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409")
                .options(requestOptions)
                .returning(ObjectType.class);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return the response body
     */
    public ObjectTypeWithProperties retrieve(final UUID organizationId, final UUID objectTypeId) {
        return retrieve(organizationId, objectTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ObjectTypeWithProperties retrieve(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, objectTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ObjectTypeWithProperties> exchangeRetrieve(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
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
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ObjectTypeWithProperties.class);
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID objectTypeId) {
        delete(organizationId, objectTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, objectTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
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
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param updateObjectTypeRequest the request body
     * @return the response body
     */
    public ObjectType update(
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
     * @return the response body
     */
    public ObjectType update(
            final UUID organizationId,
            final UUID objectTypeId,
            final UpdateObjectTypeRequest updateObjectTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, objectTypeId, updateObjectTypeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ObjectType> exchangeUpdate(
            final UUID organizationId,
            final UUID objectTypeId,
            final UpdateObjectTypeRequest updateObjectTypeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
        Objects.requireNonNull(updateObjectTypeRequest, "body");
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
                        .build();
        return client.call("PATCH", url)
                .json(updateObjectTypeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ObjectType.class);
    }

    /**
     * {@code POST
     * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param createPropertyDefinitionRequest the request body
     * @return the response body
     */
    public PropertyDefinition createProperty(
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
     * @return the response body
     */
    public PropertyDefinition createProperty(
            final UUID organizationId,
            final UUID objectTypeId,
            final CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateProperty(
                        organizationId,
                        objectTypeId,
                        createPropertyDefinitionRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PropertyDefinition> exchangeCreateProperty(
            final UUID organizationId,
            final UUID objectTypeId,
            final CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
        Objects.requireNonNull(createPropertyDefinitionRequest, "body");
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
                        .addPathSegments("properties")
                        .build();
        return client.call("POST", url)
                .json(createPropertyDefinitionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(PropertyDefinition.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code instances} operations.
         *
         * @return the operations
         */
        public OntologyObjectTypesInstances.WithRawResponse instances() {
            return OntologyObjectTypes.this.instances.withRawResponse();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ObjectType>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ObjectType>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return OntologyObjectTypes.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createObjectTypeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ObjectType> create(
                final UUID organizationId, final CreateObjectTypeRequest createObjectTypeRequest) {
            return create(organizationId, createObjectTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createObjectTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ObjectType> create(
                final UUID organizationId,
                final CreateObjectTypeRequest createObjectTypeRequest,
                final RequestOptions requestOptions) {
            return OntologyObjectTypes.this
                    .exchangeCreate(organizationId, createObjectTypeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ObjectTypeWithProperties> retrieve(
                final UUID organizationId, final UUID objectTypeId) {
            return retrieve(organizationId, objectTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ObjectTypeWithProperties> retrieve(
                final UUID organizationId,
                final UUID objectTypeId,
                final RequestOptions requestOptions) {
            return OntologyObjectTypes.this
                    .exchangeRetrieve(organizationId, objectTypeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID objectTypeId) {
            return delete(organizationId, objectTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID objectTypeId,
                final RequestOptions requestOptions) {
            return OntologyObjectTypes.this
                    .exchangeDelete(organizationId, objectTypeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param updateObjectTypeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ObjectType> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<ObjectType> update(
                final UUID organizationId,
                final UUID objectTypeId,
                final UpdateObjectTypeRequest updateObjectTypeRequest,
                final RequestOptions requestOptions) {
            return OntologyObjectTypes.this
                    .exchangeUpdate(
                            organizationId, objectTypeId, updateObjectTypeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param createPropertyDefinitionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<PropertyDefinition> createProperty(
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
         * @return the status, headers and body
         */
        public ApiResponse<PropertyDefinition> createProperty(
                final UUID organizationId,
                final UUID objectTypeId,
                final CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
                final RequestOptions requestOptions) {
            return OntologyObjectTypes.this
                    .exchangeCreateProperty(
                            organizationId,
                            objectTypeId,
                            createPropertyDefinitionRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
