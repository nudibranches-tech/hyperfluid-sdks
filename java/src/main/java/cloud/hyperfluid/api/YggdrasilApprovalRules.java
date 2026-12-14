// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.EvaluateRulesRequest;
import cloud.hyperfluid.models.RuleDraft;
import cloud.hyperfluid.models.RuleHistoryEntry;
import cloud.hyperfluid.models.RulesEvaluation;
import cloud.hyperfluid.models.UpdateRuleRequest;
import cloud.hyperfluid.models.YggApprovalRule;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.approval_rules} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class YggdrasilApprovalRules {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilApprovalRules(HyperfluidHttpClient client) {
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
     * The catalog's approval rules in the order they are evaluated. The first read of a catalog
     * writes its default rules (those of its preset).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<YggApprovalRule> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The catalog's approval rules in the order they are evaluated. The first read of a catalog
     * writes its default rules (those of its preset).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<YggApprovalRule> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<YggApprovalRule>> exchangeList(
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
                        .addPathSegments("yggdrasil/approval-rules")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<YggApprovalRule>>() {});
    }

    /**
     * Add an approval rule to the catalog. Only a holder of <code>GroupUpdate</code> does, as for
     * the settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param ruleDraft the request body
     * @return the response body
     */
    public YggApprovalRule create(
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
     * @return the response body
     */
    public YggApprovalRule create(
            final UUID organizationId,
            final UUID harborId,
            final RuleDraft ruleDraft,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, ruleDraft, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<YggApprovalRule> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final RuleDraft ruleDraft,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(ruleDraft, "body");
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
                        .addPathSegments("yggdrasil/approval-rules")
                        .build();
        return client.call("POST", url)
                .json(ruleDraft)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "422")
                .options(requestOptions)
                .returning(YggApprovalRule.class);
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
     * @return the response body
     */
    public RulesEvaluation evaluate(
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
     * @return the response body
     */
    public RulesEvaluation evaluate(
            final UUID organizationId,
            final UUID harborId,
            final EvaluateRulesRequest evaluateRulesRequest,
            final RequestOptions requestOptions) {
        return exchangeEvaluate(organizationId, harborId, evaluateRulesRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RulesEvaluation> exchangeEvaluate(
            final UUID organizationId,
            final UUID harborId,
            final EvaluateRulesRequest evaluateRulesRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(evaluateRulesRequest, "body");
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
                        .addPathSegments("yggdrasil/approval-rules/evaluate")
                        .build();
        return client.call("POST", url)
                .json(evaluateRulesRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returning(RulesEvaluation.class);
    }

    /**
     * Who changed which approval rule, when, and from what: newest first, the last 200 changes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<RuleHistoryEntry> listHistory(final UUID organizationId, final UUID harborId) {
        return listHistory(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Who changed which approval rule, when, and from what: newest first, the last 200 changes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<RuleHistoryEntry> listHistory(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListHistory(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<RuleHistoryEntry>> exchangeListHistory(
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
                        .addPathSegments("yggdrasil/approval-rules/history")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<RuleHistoryEntry>>() {});
    }

    /**
     * Replace an approval rule, as the caller saw it at <code>version</code>. A save that changes
     * nothing keeps the version.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param updateRuleRequest the request body
     * @return the response body
     */
    public YggApprovalRule update(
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
     * @return the response body
     */
    public YggApprovalRule update(
            final UUID organizationId,
            final UUID harborId,
            final UUID ruleId,
            final UpdateRuleRequest updateRuleRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, harborId, ruleId, updateRuleRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<YggApprovalRule> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final UUID ruleId,
            final UpdateRuleRequest updateRuleRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(ruleId, "rule_id");
        Objects.requireNonNull(updateRuleRequest, "body");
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
                        .addPathSegments("yggdrasil/approval-rules")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "rule_id",
                                        Utils.encodePathParam("rule_id", ruleId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(updateRuleRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(YggApprovalRule.class);
    }

    /**
     * Delete an approval rule; its history stays.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final UUID ruleId) {
        delete(organizationId, harborId, ruleId, RequestOptions.none());
    }

    /**
     * Delete an approval rule; its history stays.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID ruleId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, ruleId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final UUID ruleId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(ruleId, "rule_id");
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
                        .addPathSegments("yggdrasil/approval-rules")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "rule_id",
                                        Utils.encodePathParam("rule_id", ruleId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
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
         * @return the status, headers and body
         */
        public ApiResponse<List<YggApprovalRule>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<YggApprovalRule>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return YggdrasilApprovalRules.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Add an approval rule to the catalog. Only a holder of <code>GroupUpdate</code> does, as
         * for the settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param ruleDraft the request body
         * @return the status, headers and body
         */
        public ApiResponse<YggApprovalRule> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<YggApprovalRule> create(
                final UUID organizationId,
                final UUID harborId,
                final RuleDraft ruleDraft,
                final RequestOptions requestOptions) {
            return YggdrasilApprovalRules.this
                    .exchangeCreate(organizationId, harborId, ruleDraft, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RulesEvaluation> evaluate(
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
         * @return the status, headers and body
         */
        public ApiResponse<RulesEvaluation> evaluate(
                final UUID organizationId,
                final UUID harborId,
                final EvaluateRulesRequest evaluateRulesRequest,
                final RequestOptions requestOptions) {
            return YggdrasilApprovalRules.this
                    .exchangeEvaluate(
                            organizationId, harborId, evaluateRulesRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Who changed which approval rule, when, and from what: newest first, the last 200 changes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<RuleHistoryEntry>> listHistory(
                final UUID organizationId, final UUID harborId) {
            return listHistory(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Who changed which approval rule, when, and from what: newest first, the last 200 changes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<RuleHistoryEntry>> listHistory(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return YggdrasilApprovalRules.this
                    .exchangeListHistory(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Replace an approval rule, as the caller saw it at <code>version</code>. A save that
         * changes nothing keeps the version.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param updateRuleRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<YggApprovalRule> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<YggApprovalRule> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID ruleId,
                final UpdateRuleRequest updateRuleRequest,
                final RequestOptions requestOptions) {
            return YggdrasilApprovalRules.this
                    .exchangeUpdate(
                            organizationId, harborId, ruleId, updateRuleRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete an approval rule; its history stays.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID ruleId,
                final RequestOptions requestOptions) {
            return YggdrasilApprovalRules.this
                    .exchangeDelete(organizationId, harborId, ruleId, requestOptions)
                    .sendRaw();
        }
    }
}
