// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code access_requests} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class AccessRequests {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final AccessRequestsApprovalRules approvalRules;

    private final AccessRequestsRequests requests;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AccessRequests(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.approvalRules = new AccessRequestsApprovalRules(client);

        this.requests = new AccessRequestsRequests(client);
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
     * The {@code approval_rules} operations.
     *
     * @return the operations
     */
    public AccessRequestsApprovalRules approvalRules() {
        return approvalRules;
    }

    /**
     * The {@code requests} operations.
     *
     * @return the operations
     */
    public AccessRequestsRequests requests() {
        return requests;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code approval_rules} operations.
         *
         * @return the operations
         */
        public AccessRequestsApprovalRules.WithRawResponse approvalRules() {
            return AccessRequests.this.approvalRules.withRawResponse();
        }

        /**
         * The {@code requests} operations.
         *
         * @return the operations
         */
        public AccessRequestsRequests.WithRawResponse requests() {
            return AccessRequests.this.requests.withRawResponse();
        }
    }
}
