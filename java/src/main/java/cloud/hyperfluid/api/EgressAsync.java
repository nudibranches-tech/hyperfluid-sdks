// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AcceptEgressOfferRequest;
import cloud.hyperfluid.models.DroppedDestinationDto;
import cloud.hyperfluid.models.EgressManagerDto;
import cloud.hyperfluid.models.EgressModeResponse;
import cloud.hyperfluid.models.ExplainEgressResponse;
import cloud.hyperfluid.models.HarborEgressResponse;
import cloud.hyperfluid.models.OrganizationEgressResponse;
import cloud.hyperfluid.models.SetHarborEgressRequest;
import cloud.hyperfluid.models.SetOrganizationEgressRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code egress} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class EgressAsync {
    private final Egress sync;
    private final WithRawResponse withRawResponse;

    private final EgressListsAsync lists;

    private final EgressReviewsAsync reviews;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public EgressAsync(Egress sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.lists = new EgressListsAsync(sync.lists());

        this.reviews = new EgressReviewsAsync(sync.reviews());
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
    public EgressListsAsync lists() {
        return lists;
    }

    /**
     * The {@code reviews} operations.
     *
     * @return the operations
     */
    public EgressReviewsAsync reviews() {
        return reviews;
    }

    /**
     * The organization's egress list: what it keeps of the platform's, the offers it does not hold
     * yet, and what the platform opened for it alone.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationEgressResponse> getOrganizationEgress(
            final UUID organizationId) {
        return getOrganizationEgress(organizationId, RequestOptions.none());
    }

    /**
     * The organization's egress list: what it keeps of the platform's, the offers it does not hold
     * yet, and what the platform opened for it alone.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationEgressResponse> getOrganizationEgress(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeGetOrganizationEgress(organizationId, requestOptions).sendAsync();
    }

    /**
     * Follow the platform, or keep an own list within what the platform opens.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrganizationEgressRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationEgressResponse> setOrganizationEgress(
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
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationEgressResponse> setOrganizationEgress(
            final UUID organizationId,
            final SetOrganizationEgressRequest setOrganizationEgressRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeSetOrganizationEgress(
                        organizationId, setOrganizationEgressRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Would this destination be allowed? <code>allowed</code>, <code>not_in_environment</code> (the
     * organization holds it, the environment's own list does not), <code>
     * not_allowed_by_organization</code> (the platform offers it: a reviewer may accept it), or
     * <code>not_offered_by_platform</code> (it needs the cockpit).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ExplainEgressResponse> retrieveExplain(final UUID organizationId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ExplainEgressResponse> retrieveExplain(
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
     * @return the response body, once received
     */
    public CompletableFuture<ExplainEgressResponse> retrieveExplain(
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
     * @return the response body, once received
     */
    public CompletableFuture<ExplainEgressResponse> retrieveExplain(
            final UUID organizationId,
            final EgressRetrieveExplainOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveExplain(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * The resolved tenant egress mode of the installation (set in the cockpit only).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EgressModeResponse> retrieveMode(final UUID organizationId) {
        return retrieveMode(organizationId, RequestOptions.none());
    }

    /**
     * The resolved tenant egress mode of the installation (set in the cockpit only).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EgressModeResponse> retrieveMode(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveMode(organizationId, requestOptions).sendAsync();
    }

    /**
     * Enable an offered platform rule for the organization: a reference to it is appended to the
     * organization's list.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param platformRule the {@code platform_rule} path parameter
     * @param acceptEgressOfferRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationEgressResponse> acceptOffer(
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
     * @return the response body, once received
     */
    public CompletableFuture<OrganizationEgressResponse> acceptOffer(
            final UUID organizationId,
            final String platformRule,
            final AcceptEgressOfferRequest acceptEgressOfferRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeAcceptOffer(
                        organizationId, platformRule, acceptEgressOfferRequest, requestOptions)
                .sendAsync();
    }

    /**
     * The environment's egress list and its egress lists.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<HarborEgressResponse> getHarborEgress(
            final UUID organizationId, final UUID harborId) {
        return getHarborEgress(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The environment's egress list and its egress lists.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HarborEgressResponse> getHarborEgress(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeGetHarborEgress(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Follow the organization, or keep an own list within the organization's.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setHarborEgressRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<HarborEgressResponse> setHarborEgress(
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
     * @return the response body, once received
     */
    public CompletableFuture<HarborEgressResponse> setHarborEgress(
            final UUID organizationId,
            final UUID harborId,
            final SetHarborEgressRequest setHarborEgressRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeSetHarborEgress(
                        organizationId, harborId, setHarborEgressRequest, requestOptions)
                .sendAsync();
    }

    /**
     * The destinations the environment's workloads were refused, from the network map. Like the
     * network map, only the flows of resources the caller may read are listed; the pods no resource
     * owns only to a caller who may read the environment's service links.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<DroppedDestinationDto>> listDropped(
            final UUID organizationId, final UUID harborId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<List<DroppedDestinationDto>> listDropped(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<DroppedDestinationDto>> listDropped(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<DroppedDestinationDto>> listDropped(
            final UUID organizationId,
            final UUID harborId,
            final EgressListDroppedOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDropped(organizationId, harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Who manages the environment's egress lists.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<EgressManagerDto>> listManagers(
            final UUID organizationId, final UUID harborId) {
        return listManagers(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Who manages the environment's egress lists.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<EgressManagerDto>> listManagers(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListManagers(organizationId, harborId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code lists} operations.
         *
         * @return the operations
         */
        public EgressListsAsync.WithRawResponse lists() {
            return EgressAsync.this.lists.withRawResponse();
        }

        /**
         * The {@code reviews} operations.
         *
         * @return the operations
         */
        public EgressReviewsAsync.WithRawResponse reviews() {
            return EgressAsync.this.reviews.withRawResponse();
        }

        /**
         * The organization's egress list: what it keeps of the platform's, the offers it does not
         * hold yet, and what the platform opened for it alone.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationEgressResponse>> getOrganizationEgress(
                final UUID organizationId) {
            return getOrganizationEgress(organizationId, RequestOptions.none());
        }

        /**
         * The organization's egress list: what it keeps of the platform's, the offers it does not
         * hold yet, and what the platform opened for it alone.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationEgressResponse>> getOrganizationEgress(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeGetOrganizationEgress(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Follow the platform, or keep an own list within what the platform opens.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrganizationEgressRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationEgressResponse>> setOrganizationEgress(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationEgressResponse>> setOrganizationEgress(
                final UUID organizationId,
                final SetOrganizationEgressRequest setOrganizationEgressRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeSetOrganizationEgress(
                            organizationId, setOrganizationEgressRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Would this destination be allowed? <code>allowed</code>, <code>not_in_environment</code>
         * (the organization holds it, the environment's own list does not), <code>
         * not_allowed_by_organization</code> (the platform offers it: a reviewer may accept it), or
         * <code>not_offered_by_platform</code> (it needs the cockpit).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ExplainEgressResponse>> retrieveExplain(
                final UUID organizationId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ExplainEgressResponse>> retrieveExplain(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ExplainEgressResponse>> retrieveExplain(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ExplainEgressResponse>> retrieveExplain(
                final UUID organizationId,
                final EgressRetrieveExplainOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveExplain(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The resolved tenant egress mode of the installation (set in the cockpit only).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressModeResponse>> retrieveMode(
                final UUID organizationId) {
            return retrieveMode(organizationId, RequestOptions.none());
        }

        /**
         * The resolved tenant egress mode of the installation (set in the cockpit only).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressModeResponse>> retrieveMode(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveMode(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * Enable an offered platform rule for the organization: a reference to it is appended to
         * the organization's list.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param platformRule the {@code platform_rule} path parameter
         * @param acceptEgressOfferRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationEgressResponse>> acceptOffer(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrganizationEgressResponse>> acceptOffer(
                final UUID organizationId,
                final String platformRule,
                final AcceptEgressOfferRequest acceptEgressOfferRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeAcceptOffer(
                            organizationId, platformRule, acceptEgressOfferRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The environment's egress list and its egress lists.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborEgressResponse>> getHarborEgress(
                final UUID organizationId, final UUID harborId) {
            return getHarborEgress(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The environment's egress list and its egress lists.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborEgressResponse>> getHarborEgress(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeGetHarborEgress(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Follow the organization, or keep an own list within the organization's.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setHarborEgressRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborEgressResponse>> setHarborEgress(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HarborEgressResponse>> setHarborEgress(
                final UUID organizationId,
                final UUID harborId,
                final SetHarborEgressRequest setHarborEgressRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeSetHarborEgress(
                            organizationId, harborId, setHarborEgressRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The destinations the environment's workloads were refused, from the network map. Like the
         * network map, only the flows of resources the caller may read are listed; the pods no
         * resource owns only to a caller who may read the environment's service links.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DroppedDestinationDto>>> listDropped(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DroppedDestinationDto>>> listDropped(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DroppedDestinationDto>>> listDropped(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DroppedDestinationDto>>> listDropped(
                final UUID organizationId,
                final UUID harborId,
                final EgressListDroppedOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDropped(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Who manages the environment's egress lists.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EgressManagerDto>>> listManagers(
                final UUID organizationId, final UUID harborId) {
            return listManagers(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Who manages the environment's egress lists.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EgressManagerDto>>> listManagers(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListManagers(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }
    }
}
