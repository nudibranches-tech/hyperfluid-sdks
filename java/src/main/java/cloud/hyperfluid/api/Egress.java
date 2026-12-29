// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AcceptEgressOfferRequest;
import cloud.hyperfluid.models.DroppedDestinationDto;
import cloud.hyperfluid.models.EgressManagerDto;
import cloud.hyperfluid.models.EgressModeResponse;
import cloud.hyperfluid.models.EgressProtocolDto;
import cloud.hyperfluid.models.ExplainEgressResponse;
import cloud.hyperfluid.models.HarborEgressResponse;
import cloud.hyperfluid.models.OrganizationEgressResponse;
import cloud.hyperfluid.models.SetHarborEgressRequest;
import cloud.hyperfluid.models.SetOrganizationEgressRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code egress} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Egress {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final EgressLists lists;

    private final EgressReviews reviews;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Egress(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.lists = new EgressLists(client);

        this.reviews = new EgressReviews(client);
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
     * The {@code lists} operations.
     *
     * @return the operations
     */
    public EgressLists lists() {
        return lists;
    }

    /**
     * The {@code reviews} operations.
     *
     * @return the operations
     */
    public EgressReviews reviews() {
        return reviews;
    }

    /**
     * The organization's egress list: what it keeps of the platform's, the offers it does not hold
     * yet, and what the platform opened for it alone.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrganizationEgressResponse getOrganizationEgress(final UUID organizationId) {
        return getOrganizationEgress(organizationId, RequestOptions.none());
    }

    /**
     * The organization's egress list: what it keeps of the platform's, the offers it does not hold
     * yet, and what the platform opened for it alone.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrganizationEgressResponse getOrganizationEgress(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeGetOrganizationEgress(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrganizationEgressResponse> exchangeGetOrganizationEgress(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("egress")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(OrganizationEgressResponse.class);
    }

    /**
     * Follow the platform, or keep an own list within what the platform opens.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrganizationEgressRequest the request body
     * @return the response body
     */
    public OrganizationEgressResponse setOrganizationEgress(
            final UUID organizationId,
            final SetOrganizationEgressRequest setOrganizationEgressRequest) {
        return setOrganizationEgress(
                organizationId, setOrganizationEgressRequest, RequestOptions.none());
    }

    /**
     * Follow the platform, or keep an own list within what the platform opens.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrganizationEgressRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrganizationEgressResponse setOrganizationEgress(
            final UUID organizationId,
            final SetOrganizationEgressRequest setOrganizationEgressRequest,
            final RequestOptions requestOptions) {
        return exchangeSetOrganizationEgress(
                        organizationId, setOrganizationEgressRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OrganizationEgressResponse> exchangeSetOrganizationEgress(
            final UUID organizationId,
            final SetOrganizationEgressRequest setOrganizationEgressRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(setOrganizationEgressRequest, "body");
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
                        .addPathSegments("egress")
                        .build();
        return client.call("PUT", url)
                .json(setOrganizationEgressRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(OrganizationEgressResponse.class);
    }

    /**
     * Would this destination be allowed? <code>allowed</code>, <code>not_in_environment</code> (the
     * organization holds it, the environment's own list does not), <code>
     * not_allowed_by_organization</code> (the platform offers it: a reviewer may accept it), or
     * <code>not_offered_by_platform</code> (it needs the cockpit).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ExplainEgressResponse retrieveExplain(final UUID organizationId) {
        return retrieveExplain(
                organizationId, EgressRetrieveExplainOptions.none(), RequestOptions.none());
    }

    /**
     * Would this destination be allowed? <code>allowed</code>, <code>not_in_environment</code> (the
     * organization holds it, the environment's own list does not), <code>
     * not_allowed_by_organization</code> (the platform offers it: a reviewer may accept it), or
     * <code>not_offered_by_platform</code> (it needs the cockpit).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ExplainEgressResponse retrieveExplain(
            final UUID organizationId, final EgressRetrieveExplainOptions options) {
        return retrieveExplain(organizationId, options, RequestOptions.none());
    }

    /**
     * Would this destination be allowed? <code>allowed</code>, <code>not_in_environment</code> (the
     * organization holds it, the environment's own list does not), <code>
     * not_allowed_by_organization</code> (the platform offers it: a reviewer may accept it), or
     * <code>not_offered_by_platform</code> (it needs the cockpit).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ExplainEgressResponse retrieveExplain(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveExplain(organizationId, EgressRetrieveExplainOptions.none(), requestOptions);
    }

    /**
     * Would this destination be allowed? <code>allowed</code>, <code>not_in_environment</code> (the
     * organization holds it, the environment's own list does not), <code>
     * not_allowed_by_organization</code> (the platform offers it: a reviewer may accept it), or
     * <code>not_offered_by_platform</code> (it needs the cockpit).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ExplainEgressResponse retrieveExplain(
            final UUID organizationId,
            final EgressRetrieveExplainOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveExplain(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ExplainEgressResponse> exchangeRetrieveExplain(
            final UUID organizationId,
            final EgressRetrieveExplainOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("egress/explain");
        String value1 = options.host().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("host", value1);
        }
        String value2 = options.cidr().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("cidr", value2);
        }
        Integer value3 = options.port().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("port", Utils.serializeQueryParam(value3));
        }
        EgressProtocolDto value4 = options.protocol().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("protocol", Utils.serializeQueryParam(value4));
        }
        String value5 = options.harborId().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("harbor_id", value5);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(ExplainEgressResponse.class);
    }

    /**
     * The resolved tenant egress mode of the installation (set in the cockpit only).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public EgressModeResponse retrieveMode(final UUID organizationId) {
        return retrieveMode(organizationId, RequestOptions.none());
    }

    /**
     * The resolved tenant egress mode of the installation (set in the cockpit only).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressModeResponse retrieveMode(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieveMode(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EgressModeResponse> exchangeRetrieveMode(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("egress/mode")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(EgressModeResponse.class);
    }

    /**
     * Enable an offered platform rule for the organization: a reference to it is appended to the
     * organization's list.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param platformRule the {@code platform_rule} path parameter
     * @param acceptEgressOfferRequest the request body
     * @return the response body
     */
    public OrganizationEgressResponse acceptOffer(
            final UUID organizationId,
            final String platformRule,
            final AcceptEgressOfferRequest acceptEgressOfferRequest) {
        return acceptOffer(
                organizationId, platformRule, acceptEgressOfferRequest, RequestOptions.none());
    }

    /**
     * Enable an offered platform rule for the organization: a reference to it is appended to the
     * organization's list.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param platformRule the {@code platform_rule} path parameter
     * @param acceptEgressOfferRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrganizationEgressResponse acceptOffer(
            final UUID organizationId,
            final String platformRule,
            final AcceptEgressOfferRequest acceptEgressOfferRequest,
            final RequestOptions requestOptions) {
        return exchangeAcceptOffer(
                        organizationId, platformRule, acceptEgressOfferRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OrganizationEgressResponse> exchangeAcceptOffer(
            final UUID organizationId,
            final String platformRule,
            final AcceptEgressOfferRequest acceptEgressOfferRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(platformRule, "platform_rule");
        Objects.requireNonNull(acceptEgressOfferRequest, "body");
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
                        .addPathSegments("egress/offers")
                        .addPathSegment(Utils.pathSegment("platform_rule", platformRule))
                        .addPathSegments("accept")
                        .build();
        return client.call("POST", url)
                .json(acceptEgressOfferRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(OrganizationEgressResponse.class);
    }

    /**
     * The environment's egress list and its egress lists.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public HarborEgressResponse getHarborEgress(final UUID organizationId, final UUID harborId) {
        return getHarborEgress(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The environment's egress list and its egress lists.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HarborEgressResponse getHarborEgress(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeGetHarborEgress(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<HarborEgressResponse> exchangeGetHarborEgress(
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
                        .addPathSegments("egress")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(HarborEgressResponse.class);
    }

    /**
     * Follow the organization, or keep an own list within the organization's.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setHarborEgressRequest the request body
     * @return the response body
     */
    public HarborEgressResponse setHarborEgress(
            final UUID organizationId,
            final UUID harborId,
            final SetHarborEgressRequest setHarborEgressRequest) {
        return setHarborEgress(
                organizationId, harborId, setHarborEgressRequest, RequestOptions.none());
    }

    /**
     * Follow the organization, or keep an own list within the organization's.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setHarborEgressRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HarborEgressResponse setHarborEgress(
            final UUID organizationId,
            final UUID harborId,
            final SetHarborEgressRequest setHarborEgressRequest,
            final RequestOptions requestOptions) {
        return exchangeSetHarborEgress(
                        organizationId, harborId, setHarborEgressRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<HarborEgressResponse> exchangeSetHarborEgress(
            final UUID organizationId,
            final UUID harborId,
            final SetHarborEgressRequest setHarborEgressRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(setHarborEgressRequest, "body");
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
                        .addPathSegments("egress")
                        .build();
        return client.call("PUT", url)
                .json(setHarborEgressRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(HarborEgressResponse.class);
    }

    /**
     * The destinations the environment's workloads were refused, from the network map. Like the
     * network map, only the flows of resources the caller may read are listed; the pods no resource
     * owns only to a caller who may read the environment's service links.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<DroppedDestinationDto> listDropped(final UUID organizationId, final UUID harborId) {
        return listDropped(
                organizationId, harborId, EgressListDroppedOptions.none(), RequestOptions.none());
    }

    /**
     * The destinations the environment's workloads were refused, from the network map. Like the
     * network map, only the flows of resources the caller may read are listed; the pods no resource
     * owns only to a caller who may read the environment's service links.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<DroppedDestinationDto> listDropped(
            final UUID organizationId,
            final UUID harborId,
            final EgressListDroppedOptions options) {
        return listDropped(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * The destinations the environment's workloads were refused, from the network map. Like the
     * network map, only the flows of resources the caller may read are listed; the pods no resource
     * owns only to a caller who may read the environment's service links.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DroppedDestinationDto> listDropped(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return listDropped(
                organizationId, harborId, EgressListDroppedOptions.none(), requestOptions);
    }

    /**
     * The destinations the environment's workloads were refused, from the network map. Like the
     * network map, only the flows of resources the caller may read are listed; the pods no resource
     * owns only to a caller who may read the environment's service links.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DroppedDestinationDto> listDropped(
            final UUID organizationId,
            final UUID harborId,
            final EgressListDroppedOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDropped(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DroppedDestinationDto>> exchangeListDropped(
            final UUID organizationId,
            final UUID harborId,
            final EgressListDroppedOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("egress/dropped");
        Long value1 = options.sinceSecs().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("since_secs", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<DroppedDestinationDto>>() {});
    }

    /**
     * Who manages the environment's egress lists.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<EgressManagerDto> listManagers(final UUID organizationId, final UUID harborId) {
        return listManagers(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Who manages the environment's egress lists.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<EgressManagerDto> listManagers(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListManagers(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<EgressManagerDto>> exchangeListManagers(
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
                        .addPathSegments("egress/managers")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<EgressManagerDto>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code lists} operations.
         *
         * @return the operations
         */
        public EgressLists.WithRawResponse lists() {
            return Egress.this.lists.withRawResponse();
        }

        /**
         * The {@code reviews} operations.
         *
         * @return the operations
         */
        public EgressReviews.WithRawResponse reviews() {
            return Egress.this.reviews.withRawResponse();
        }

        /**
         * The organization's egress list: what it keeps of the platform's, the offers it does not
         * hold yet, and what the platform opened for it alone.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationEgressResponse> getOrganizationEgress(
                final UUID organizationId) {
            return getOrganizationEgress(organizationId, RequestOptions.none());
        }

        /**
         * The organization's egress list: what it keeps of the platform's, the offers it does not
         * hold yet, and what the platform opened for it alone.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationEgressResponse> getOrganizationEgress(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Egress.this
                    .exchangeGetOrganizationEgress(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Follow the platform, or keep an own list within what the platform opens.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrganizationEgressRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationEgressResponse> setOrganizationEgress(
                final UUID organizationId,
                final SetOrganizationEgressRequest setOrganizationEgressRequest) {
            return setOrganizationEgress(
                    organizationId, setOrganizationEgressRequest, RequestOptions.none());
        }

        /**
         * Follow the platform, or keep an own list within what the platform opens.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrganizationEgressRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationEgressResponse> setOrganizationEgress(
                final UUID organizationId,
                final SetOrganizationEgressRequest setOrganizationEgressRequest,
                final RequestOptions requestOptions) {
            return Egress.this
                    .exchangeSetOrganizationEgress(
                            organizationId, setOrganizationEgressRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Would this destination be allowed? <code>allowed</code>, <code>not_in_environment</code>
         * (the organization holds it, the environment's own list does not), <code>
         * not_allowed_by_organization</code> (the platform offers it: a reviewer may accept it), or
         * <code>not_offered_by_platform</code> (it needs the cockpit).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ExplainEgressResponse> retrieveExplain(final UUID organizationId) {
            return retrieveExplain(
                    organizationId, EgressRetrieveExplainOptions.none(), RequestOptions.none());
        }

        /**
         * Would this destination be allowed? <code>allowed</code>, <code>not_in_environment</code>
         * (the organization holds it, the environment's own list does not), <code>
         * not_allowed_by_organization</code> (the platform offers it: a reviewer may accept it), or
         * <code>not_offered_by_platform</code> (it needs the cockpit).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ExplainEgressResponse> retrieveExplain(
                final UUID organizationId, final EgressRetrieveExplainOptions options) {
            return retrieveExplain(organizationId, options, RequestOptions.none());
        }

        /**
         * Would this destination be allowed? <code>allowed</code>, <code>not_in_environment</code>
         * (the organization holds it, the environment's own list does not), <code>
         * not_allowed_by_organization</code> (the platform offers it: a reviewer may accept it), or
         * <code>not_offered_by_platform</code> (it needs the cockpit).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ExplainEgressResponse> retrieveExplain(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveExplain(
                    organizationId, EgressRetrieveExplainOptions.none(), requestOptions);
        }

        /**
         * Would this destination be allowed? <code>allowed</code>, <code>not_in_environment</code>
         * (the organization holds it, the environment's own list does not), <code>
         * not_allowed_by_organization</code> (the platform offers it: a reviewer may accept it), or
         * <code>not_offered_by_platform</code> (it needs the cockpit).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ExplainEgressResponse> retrieveExplain(
                final UUID organizationId,
                final EgressRetrieveExplainOptions options,
                final RequestOptions requestOptions) {
            return Egress.this
                    .exchangeRetrieveExplain(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * The resolved tenant egress mode of the installation (set in the cockpit only).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EgressModeResponse> retrieveMode(final UUID organizationId) {
            return retrieveMode(organizationId, RequestOptions.none());
        }

        /**
         * The resolved tenant egress mode of the installation (set in the cockpit only).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressModeResponse> retrieveMode(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Egress.this.exchangeRetrieveMode(organizationId, requestOptions).sendRaw();
        }

        /**
         * Enable an offered platform rule for the organization: a reference to it is appended to
         * the organization's list.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param platformRule the {@code platform_rule} path parameter
         * @param acceptEgressOfferRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationEgressResponse> acceptOffer(
                final UUID organizationId,
                final String platformRule,
                final AcceptEgressOfferRequest acceptEgressOfferRequest) {
            return acceptOffer(
                    organizationId, platformRule, acceptEgressOfferRequest, RequestOptions.none());
        }

        /**
         * Enable an offered platform rule for the organization: a reference to it is appended to
         * the organization's list.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param platformRule the {@code platform_rule} path parameter
         * @param acceptEgressOfferRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationEgressResponse> acceptOffer(
                final UUID organizationId,
                final String platformRule,
                final AcceptEgressOfferRequest acceptEgressOfferRequest,
                final RequestOptions requestOptions) {
            return Egress.this
                    .exchangeAcceptOffer(
                            organizationId, platformRule, acceptEgressOfferRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * The environment's egress list and its egress lists.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<HarborEgressResponse> getHarborEgress(
                final UUID organizationId, final UUID harborId) {
            return getHarborEgress(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The environment's egress list and its egress lists.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HarborEgressResponse> getHarborEgress(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Egress.this
                    .exchangeGetHarborEgress(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Follow the organization, or keep an own list within the organization's.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setHarborEgressRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<HarborEgressResponse> setHarborEgress(
                final UUID organizationId,
                final UUID harborId,
                final SetHarborEgressRequest setHarborEgressRequest) {
            return setHarborEgress(
                    organizationId, harborId, setHarborEgressRequest, RequestOptions.none());
        }

        /**
         * Follow the organization, or keep an own list within the organization's.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setHarborEgressRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HarborEgressResponse> setHarborEgress(
                final UUID organizationId,
                final UUID harborId,
                final SetHarborEgressRequest setHarborEgressRequest,
                final RequestOptions requestOptions) {
            return Egress.this
                    .exchangeSetHarborEgress(
                            organizationId, harborId, setHarborEgressRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * The destinations the environment's workloads were refused, from the network map. Like the
         * network map, only the flows of resources the caller may read are listed; the pods no
         * resource owns only to a caller who may read the environment's service links.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DroppedDestinationDto>> listDropped(
                final UUID organizationId, final UUID harborId) {
            return listDropped(
                    organizationId,
                    harborId,
                    EgressListDroppedOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The destinations the environment's workloads were refused, from the network map. Like the
         * network map, only the flows of resources the caller may read are listed; the pods no
         * resource owns only to a caller who may read the environment's service links.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<DroppedDestinationDto>> listDropped(
                final UUID organizationId,
                final UUID harborId,
                final EgressListDroppedOptions options) {
            return listDropped(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * The destinations the environment's workloads were refused, from the network map. Like the
         * network map, only the flows of resources the caller may read are listed; the pods no
         * resource owns only to a caller who may read the environment's service links.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DroppedDestinationDto>> listDropped(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return listDropped(
                    organizationId, harborId, EgressListDroppedOptions.none(), requestOptions);
        }

        /**
         * The destinations the environment's workloads were refused, from the network map. Like the
         * network map, only the flows of resources the caller may read are listed; the pods no
         * resource owns only to a caller who may read the environment's service links.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DroppedDestinationDto>> listDropped(
                final UUID organizationId,
                final UUID harborId,
                final EgressListDroppedOptions options,
                final RequestOptions requestOptions) {
            return Egress.this
                    .exchangeListDropped(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Who manages the environment's egress lists.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<EgressManagerDto>> listManagers(
                final UUID organizationId, final UUID harborId) {
            return listManagers(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Who manages the environment's egress lists.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<EgressManagerDto>> listManagers(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Egress.this
                    .exchangeListManagers(organizationId, harborId, requestOptions)
                    .sendRaw();
        }
    }
}
