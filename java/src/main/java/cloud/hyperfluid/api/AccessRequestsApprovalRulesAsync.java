// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ApplyApprovalPresetResponse;
import cloud.hyperfluid.models.ApprovalRuleHistoryEntry;
import cloud.hyperfluid.models.ApprovalRulesResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code access_requests.approval_rules} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AccessRequestsApprovalRulesAsync {
    private final AccessRequestsApprovalRules sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AccessRequestsApprovalRulesAsync(AccessRequestsApprovalRules sync) {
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
     * How many approvers each kind of request needs in this organization.
     *
     * <p>A rule never set reads as the built-in count of 1 with <code>is_default</code> set.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ApprovalRulesResponse> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * How many approvers each kind of request needs in this organization.
     *
     * <p>A rule never set reads as the built-in count of 1 with <code>is_default</code> set.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ApprovalRulesResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * The applied changes of the organization's approval rules, newest first.
     *
     * <p>Each entry says the rule, its count before and after, when it was applied and how many
     * approvals the change carried. Who asked and who approved are named, without an address, only
     * for a caller who holds <code>organization:update</code> or <code>request:audit</code>; for
     * anyone else those fields are absent. A service account is refused.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ApprovalRuleHistoryEntry>> listHistory(
            final UUID organizationId) {
        return listHistory(organizationId, RequestOptions.none());
    }

    /**
     * The applied changes of the organization's approval rules, newest first.
     *
     * <p>Each entry says the rule, its count before and after, when it was applied and how many
     * approvals the change carried. Who asked and who approved are named, without an address, only
     * for a caller who holds <code>organization:update</code> or <code>request:audit</code>; for
     * anyone else those fields are absent. A service account is refused.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ApprovalRuleHistoryEntry>> listHistory(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListHistory(organizationId, requestOptions).sendAsync();
    }

    /**
     * Proposes the recommended approval preset: one <code>approval_rule_change</code> request per
     * rule whose count differs. Each is decided like any other request.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ApplyApprovalPresetResponse> preset(final UUID organizationId) {
        return preset(organizationId, RequestOptions.none());
    }

    /**
     * Proposes the recommended approval preset: one <code>approval_rule_change</code> request per
     * rule whose count differs. Each is decided like any other request.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ApplyApprovalPresetResponse> preset(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangePreset(organizationId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * How many approvers each kind of request needs in this organization.
         *
         * <p>A rule never set reads as the built-in count of 1 with <code>is_default</code> set.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ApprovalRulesResponse>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * How many approvers each kind of request needs in this organization.
         *
         * <p>A rule never set reads as the built-in count of 1 with <code>is_default</code> set.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ApprovalRulesResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * The applied changes of the organization's approval rules, newest first.
         *
         * <p>Each entry says the rule, its count before and after, when it was applied and how many
         * approvals the change carried. Who asked and who approved are named, without an address,
         * only for a caller who holds <code>organization:update</code> or <code>request:audit
         * </code>; for anyone else those fields are absent. A service account is refused.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ApprovalRuleHistoryEntry>>> listHistory(
                final UUID organizationId) {
            return listHistory(organizationId, RequestOptions.none());
        }

        /**
         * The applied changes of the organization's approval rules, newest first.
         *
         * <p>Each entry says the rule, its count before and after, when it was applied and how many
         * approvals the change carried. Who asked and who approved are named, without an address,
         * only for a caller who holds <code>organization:update</code> or <code>request:audit
         * </code>; for anyone else those fields are absent. A service account is refused.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ApprovalRuleHistoryEntry>>> listHistory(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListHistory(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * Proposes the recommended approval preset: one <code>approval_rule_change</code> request
         * per rule whose count differs. Each is decided like any other request.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ApplyApprovalPresetResponse>> preset(
                final UUID organizationId) {
            return preset(organizationId, RequestOptions.none());
        }

        /**
         * Proposes the recommended approval preset: one <code>approval_rule_change</code> request
         * per rule whose count differs. Each is decided like any other request.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ApplyApprovalPresetResponse>> preset(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangePreset(organizationId, requestOptions).sendRawAsync();
        }
    }
}
