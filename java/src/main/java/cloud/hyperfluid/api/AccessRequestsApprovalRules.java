// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ApplyApprovalPresetResponse;
import cloud.hyperfluid.models.ApprovalRuleHistoryEntry;
import cloud.hyperfluid.models.ApprovalRulesResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code access_requests.approval_rules} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class AccessRequestsApprovalRules {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AccessRequestsApprovalRules(HyperfluidHttpClient client) {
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
     * How many approvers each kind of request needs in this organization.
     *
     * <p>A rule never set reads as the built-in count of 1 with <code>is_default</code> set.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ApprovalRulesResponse list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * How many approvers each kind of request needs in this organization.
     *
     * <p>A rule never set reads as the built-in count of 1 with <code>is_default</code> set.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ApprovalRulesResponse list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ApprovalRulesResponse> exchangeList(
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
                        .addPathSegments("approval-rules")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ApprovalRulesResponse.class);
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
     * @return the response body
     */
    public List<ApprovalRuleHistoryEntry> listHistory(final UUID organizationId) {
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
     * @return the response body
     */
    public List<ApprovalRuleHistoryEntry> listHistory(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListHistory(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ApprovalRuleHistoryEntry>> exchangeListHistory(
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
                        .addPathSegments("approval-rules/history")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<ApprovalRuleHistoryEntry>>() {});
    }

    /**
     * Proposes the recommended approval preset: one <code>approval_rule_change</code> request per
     * rule whose count differs. Each is decided like any other request.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ApplyApprovalPresetResponse preset(final UUID organizationId) {
        return preset(organizationId, RequestOptions.none());
    }

    /**
     * Proposes the recommended approval preset: one <code>approval_rule_change</code> request per
     * rule whose count differs. Each is decided like any other request.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ApplyApprovalPresetResponse preset(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangePreset(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ApplyApprovalPresetResponse> exchangePreset(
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
                        .addPathSegments("approval-rules/preset")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "422")
                .options(requestOptions)
                .returning(ApplyApprovalPresetResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<ApprovalRulesResponse> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * How many approvers each kind of request needs in this organization.
         *
         * <p>A rule never set reads as the built-in count of 1 with <code>is_default</code> set.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ApprovalRulesResponse> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AccessRequestsApprovalRules.this
                    .exchangeList(organizationId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<List<ApprovalRuleHistoryEntry>> listHistory(final UUID organizationId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<List<ApprovalRuleHistoryEntry>> listHistory(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AccessRequestsApprovalRules.this
                    .exchangeListHistory(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Proposes the recommended approval preset: one <code>approval_rule_change</code> request
         * per rule whose count differs. Each is decided like any other request.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ApplyApprovalPresetResponse> preset(final UUID organizationId) {
            return preset(organizationId, RequestOptions.none());
        }

        /**
         * Proposes the recommended approval preset: one <code>approval_rule_change</code> request
         * per rule whose count differs. Each is decided like any other request.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ApplyApprovalPresetResponse> preset(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AccessRequestsApprovalRules.this
                    .exchangePreset(organizationId, requestOptions)
                    .sendRaw();
        }
    }
}
