// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.EvaluateRulesRequest;
import cloud.hyperfluid.models.RuleDraft;
import cloud.hyperfluid.models.RuleHistoryEntry;
import cloud.hyperfluid.models.RulesEvaluation;
import cloud.hyperfluid.models.UpdateRuleRequest;
import cloud.hyperfluid.models.YggApprovalRule;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.approval_rules} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilApprovalRulesAsync {
    private final YggdrasilApprovalRules sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilApprovalRulesAsync(YggdrasilApprovalRules sync) {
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
     * The catalog's approval rules in the order they are evaluated. The first read of a catalog
     * writes its default rules (those of its preset).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<YggApprovalRule>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The catalog's approval rules in the order they are evaluated. The first read of a catalog
     * writes its default rules (those of its preset).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<YggApprovalRule>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Add an approval rule to the catalog. Only a holder of <code>GroupUpdate</code> does, as for
     * the settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param ruleDraft the request body
     * @return the response body, once received
     */
    public CompletableFuture<YggApprovalRule> create(
            final UUID organizationId, final UUID harborId, final RuleDraft ruleDraft) {
        return create(organizationId, harborId, ruleDraft, RequestOptions.none());
    }

    /**
     * Add an approval rule to the catalog. Only a holder of <code>GroupUpdate</code> does, as for
     * the settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param ruleDraft the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<YggApprovalRule> create(
            final UUID organizationId,
            final UUID harborId,
            final RuleDraft ruleDraft,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, harborId, ruleDraft, requestOptions).sendAsync();
    }

    /**
     * The approvals a version needs under the catalog's rules, with their reasons: a drafted Spec
     * (a version card of the creation flow) or a Change, against the version its product's
     * Production runs. <code>needed</code> empty: no approval needed. A read: nothing is written
     * but a catalog's default rules on its first read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param evaluateRulesRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<RulesEvaluation> evaluate(
            final UUID organizationId,
            final UUID harborId,
            final EvaluateRulesRequest evaluateRulesRequest) {
        return evaluate(organizationId, harborId, evaluateRulesRequest, RequestOptions.none());
    }

    /**
     * The approvals a version needs under the catalog's rules, with their reasons: a drafted Spec
     * (a version card of the creation flow) or a Change, against the version its product's
     * Production runs. <code>needed</code> empty: no approval needed. A read: nothing is written
     * but a catalog's default rules on its first read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param evaluateRulesRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RulesEvaluation> evaluate(
            final UUID organizationId,
            final UUID harborId,
            final EvaluateRulesRequest evaluateRulesRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeEvaluate(organizationId, harborId, evaluateRulesRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Who changed which approval rule, when, and from what: newest first, the last 200 changes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RuleHistoryEntry>> listHistory(
            final UUID organizationId, final UUID harborId) {
        return listHistory(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Who changed which approval rule, when, and from what: newest first, the last 200 changes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RuleHistoryEntry>> listHistory(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListHistory(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Replace an approval rule, as the caller saw it at <code>version</code>. A save that changes
     * nothing keeps the version.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param updateRuleRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<YggApprovalRule> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID ruleId,
            final UpdateRuleRequest updateRuleRequest) {
        return update(organizationId, harborId, ruleId, updateRuleRequest, RequestOptions.none());
    }

    /**
     * Replace an approval rule, as the caller saw it at <code>version</code>. A save that changes
     * nothing keeps the version.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param updateRuleRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<YggApprovalRule> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID ruleId,
            final UpdateRuleRequest updateRuleRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, ruleId, updateRuleRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Delete an approval rule; its history stays.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final UUID ruleId) {
        return delete(organizationId, harborId, ruleId, RequestOptions.none());
    }

    /**
     * Delete an approval rule; its history stays.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID ruleId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, ruleId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The catalog's approval rules in the order they are evaluated. The first read of a catalog
         * writes its default rules (those of its preset).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<YggApprovalRule>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The catalog's approval rules in the order they are evaluated. The first read of a catalog
         * writes its default rules (those of its preset).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<YggApprovalRule>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Add an approval rule to the catalog. Only a holder of <code>GroupUpdate</code> does, as
         * for the settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param ruleDraft the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<YggApprovalRule>> create(
                final UUID organizationId, final UUID harborId, final RuleDraft ruleDraft) {
            return create(organizationId, harborId, ruleDraft, RequestOptions.none());
        }

        /**
         * Add an approval rule to the catalog. Only a holder of <code>GroupUpdate</code> does, as
         * for the settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param ruleDraft the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<YggApprovalRule>> create(
                final UUID organizationId,
                final UUID harborId,
                final RuleDraft ruleDraft,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, harborId, ruleDraft, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The approvals a version needs under the catalog's rules, with their reasons: a drafted
         * Spec (a version card of the creation flow) or a Change, against the version its product's
         * Production runs. <code>needed</code> empty: no approval needed. A read: nothing is
         * written but a catalog's default rules on its first read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param evaluateRulesRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RulesEvaluation>> evaluate(
                final UUID organizationId,
                final UUID harborId,
                final EvaluateRulesRequest evaluateRulesRequest) {
            return evaluate(organizationId, harborId, evaluateRulesRequest, RequestOptions.none());
        }

        /**
         * The approvals a version needs under the catalog's rules, with their reasons: a drafted
         * Spec (a version card of the creation flow) or a Change, against the version its product's
         * Production runs. <code>needed</code> empty: no approval needed. A read: nothing is
         * written but a catalog's default rules on its first read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param evaluateRulesRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RulesEvaluation>> evaluate(
                final UUID organizationId,
                final UUID harborId,
                final EvaluateRulesRequest evaluateRulesRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeEvaluate(
                            organizationId, harborId, evaluateRulesRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Who changed which approval rule, when, and from what: newest first, the last 200 changes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RuleHistoryEntry>>> listHistory(
                final UUID organizationId, final UUID harborId) {
            return listHistory(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Who changed which approval rule, when, and from what: newest first, the last 200 changes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RuleHistoryEntry>>> listHistory(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListHistory(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Replace an approval rule, as the caller saw it at <code>version</code>. A save that
         * changes nothing keeps the version.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param updateRuleRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<YggApprovalRule>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID ruleId,
                final UpdateRuleRequest updateRuleRequest) {
            return update(
                    organizationId, harborId, ruleId, updateRuleRequest, RequestOptions.none());
        }

        /**
         * Replace an approval rule, as the caller saw it at <code>version</code>. A save that
         * changes nothing keeps the version.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param updateRuleRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<YggApprovalRule>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID ruleId,
                final UpdateRuleRequest updateRuleRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, harborId, ruleId, updateRuleRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete an approval rule; its history stays.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final UUID ruleId) {
            return delete(organizationId, harborId, ruleId, RequestOptions.none());
        }

        /**
         * Delete an approval rule; its history stays.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID ruleId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, ruleId, requestOptions)
                    .sendRawAsync();
        }
    }
}
