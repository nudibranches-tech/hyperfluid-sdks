// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PropertyDefinition;
import cloud.hyperfluid.models.UpdatePropertyDefinitionRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code ontology.properties} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class OntologyProperties {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OntologyProperties(HyperfluidHttpClient client) {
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
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID propertyId) {
        delete(organizationId, propertyId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final UUID propertyId, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, propertyId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId, final UUID propertyId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(propertyId, "property_id");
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
                        .addPathSegments("ontology/properties")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "property_id",
                                        Utils.encodePathParam(
                                                "property_id", propertyId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @param updatePropertyDefinitionRequest the request body
     * @return the response body
     */
    public PropertyDefinition update(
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
     * @return the response body
     */
    public PropertyDefinition update(
            final UUID organizationId,
            final UUID propertyId,
            final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId, propertyId, updatePropertyDefinitionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PropertyDefinition> exchangeUpdate(
            final UUID organizationId,
            final UUID propertyId,
            final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(propertyId, "property_id");
        Objects.requireNonNull(updatePropertyDefinitionRequest, "body");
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
                        .addPathSegments("ontology/properties")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "property_id",
                                        Utils.encodePathParam(
                                                "property_id", propertyId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updatePropertyDefinitionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(PropertyDefinition.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID propertyId) {
            return delete(organizationId, propertyId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID propertyId,
                final RequestOptions requestOptions) {
            return OntologyProperties.this
                    .exchangeDelete(organizationId, propertyId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @param updatePropertyDefinitionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<PropertyDefinition> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<PropertyDefinition> update(
                final UUID organizationId,
                final UUID propertyId,
                final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
                final RequestOptions requestOptions) {
            return OntologyProperties.this
                    .exchangeUpdate(
                            organizationId,
                            propertyId,
                            updatePropertyDefinitionRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
