// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateLinkTypeRequest;
import cloud.hyperfluid.models.LinkType;
import cloud.hyperfluid.models.UpdateLinkTypeRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code ontology.link_types} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class OntologyLinkTypes {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OntologyLinkTypes(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<LinkType> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<LinkType> list(final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<LinkType>> exchangeList(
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
                        .addPathSegments("ontology/link-types")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<LinkType>>() {});
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createLinkTypeRequest the request body
     * @return the response body
     */
    public LinkType create(
            final UUID organizationId, final CreateLinkTypeRequest createLinkTypeRequest) {
        return create(organizationId, createLinkTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createLinkTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LinkType create(
            final UUID organizationId,
            final CreateLinkTypeRequest createLinkTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createLinkTypeRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LinkType> exchangeCreate(
            final UUID organizationId,
            final CreateLinkTypeRequest createLinkTypeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createLinkTypeRequest, "body");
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
                        .addPathSegments("ontology/link-types")
                        .build();
        return client.call("POST", url)
                .json(createLinkTypeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(LinkType.class);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @return the response body
     */
    public LinkType retrieve(final UUID organizationId, final UUID linkTypeId) {
        return retrieve(organizationId, linkTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LinkType retrieve(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, linkTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LinkType> exchangeRetrieve(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(linkTypeId, "link_type_id");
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
                        .addPathSegments("ontology/link-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "link_type_id",
                                        Utils.encodePathParam(
                                                "link_type_id", linkTypeId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(LinkType.class);
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID linkTypeId) {
        delete(organizationId, linkTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, linkTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(linkTypeId, "link_type_id");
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
                        .addPathSegments("ontology/link-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "link_type_id",
                                        Utils.encodePathParam(
                                                "link_type_id", linkTypeId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param updateLinkTypeRequest the request body
     * @return the response body
     */
    public LinkType update(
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
     * @return the response body
     */
    public LinkType update(
            final UUID organizationId,
            final UUID linkTypeId,
            final UpdateLinkTypeRequest updateLinkTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, linkTypeId, updateLinkTypeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<LinkType> exchangeUpdate(
            final UUID organizationId,
            final UUID linkTypeId,
            final UpdateLinkTypeRequest updateLinkTypeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(linkTypeId, "link_type_id");
        Objects.requireNonNull(updateLinkTypeRequest, "body");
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
                        .addPathSegments("ontology/link-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "link_type_id",
                                        Utils.encodePathParam(
                                                "link_type_id", linkTypeId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateLinkTypeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(LinkType.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<LinkType>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<LinkType>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return OntologyLinkTypes.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createLinkTypeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> create(
                final UUID organizationId, final CreateLinkTypeRequest createLinkTypeRequest) {
            return create(organizationId, createLinkTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createLinkTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> create(
                final UUID organizationId,
                final CreateLinkTypeRequest createLinkTypeRequest,
                final RequestOptions requestOptions) {
            return OntologyLinkTypes.this
                    .exchangeCreate(organizationId, createLinkTypeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> retrieve(final UUID organizationId, final UUID linkTypeId) {
            return retrieve(organizationId, linkTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> retrieve(
                final UUID organizationId,
                final UUID linkTypeId,
                final RequestOptions requestOptions) {
            return OntologyLinkTypes.this
                    .exchangeRetrieve(organizationId, linkTypeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID linkTypeId) {
            return delete(organizationId, linkTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID linkTypeId,
                final RequestOptions requestOptions) {
            return OntologyLinkTypes.this
                    .exchangeDelete(organizationId, linkTypeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param updateLinkTypeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> update(
                final UUID organizationId,
                final UUID linkTypeId,
                final UpdateLinkTypeRequest updateLinkTypeRequest,
                final RequestOptions requestOptions) {
            return OntologyLinkTypes.this
                    .exchangeUpdate(
                            organizationId, linkTypeId, updateLinkTypeRequest, requestOptions)
                    .sendRaw();
        }
    }
}
