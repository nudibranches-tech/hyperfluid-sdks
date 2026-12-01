// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code access_requests} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AccessRequestsAsync {
    private final AccessRequests sync;
    private final WithRawResponse withRawResponse;

    private final AccessRequestsApprovalRulesAsync approvalRules;

    private final AccessRequestsRequestsAsync requests;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AccessRequestsAsync(AccessRequests sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.approvalRules = new AccessRequestsApprovalRulesAsync(sync.approvalRules());

        this.requests = new AccessRequestsRequestsAsync(sync.requests());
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
    public AccessRequestsApprovalRulesAsync approvalRules() {
        return approvalRules;
    }

    /**
     * The {@code requests} operations.
     *
     * @return the operations
     */
    public AccessRequestsRequestsAsync requests() {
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
        public AccessRequestsApprovalRulesAsync.WithRawResponse approvalRules() {
            return AccessRequestsAsync.this.approvalRules.withRawResponse();
        }

        /**
         * The {@code requests} operations.
         *
         * @return the operations
         */
        public AccessRequestsRequestsAsync.WithRawResponse requests() {
            return AccessRequestsAsync.this.requests.withRawResponse();
        }
    }
}
