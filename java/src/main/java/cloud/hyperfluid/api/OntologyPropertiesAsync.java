// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.PropertyDefinition;
import cloud.hyperfluid.models.UpdatePropertyDefinitionRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ontology.properties} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OntologyPropertiesAsync {
    private final OntologyProperties sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OntologyPropertiesAsync(OntologyProperties sync) {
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
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID propertyId) {
        return delete(organizationId, propertyId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID propertyId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, propertyId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @param updatePropertyDefinitionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PropertyDefinition> update(
            final UUID organizationId,
            final UUID propertyId,
            final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest) {
        return update(
                organizationId, propertyId, updatePropertyDefinitionRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @param updatePropertyDefinitionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PropertyDefinition> update(
            final UUID organizationId,
            final UUID propertyId,
            final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, propertyId, updatePropertyDefinitionRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID propertyId) {
            return delete(organizationId, propertyId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID propertyId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, propertyId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @param updatePropertyDefinitionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PropertyDefinition>> update(
                final UUID organizationId,
                final UUID propertyId,
                final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest) {
            return update(
                    organizationId,
                    propertyId,
                    updatePropertyDefinitionRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @param updatePropertyDefinitionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PropertyDefinition>> update(
                final UUID organizationId,
                final UUID propertyId,
                final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            propertyId,
                            updatePropertyDefinitionRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
