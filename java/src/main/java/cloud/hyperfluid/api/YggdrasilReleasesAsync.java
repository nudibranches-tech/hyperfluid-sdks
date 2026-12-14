// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ApproveChangeRequest;
import cloud.hyperfluid.models.ReleaseRules;
import cloud.hyperfluid.models.ReleaseView;
import cloud.hyperfluid.models.SignOffRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.releases} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilReleasesAsync {
    private final YggdrasilReleases sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilReleasesAsync(YggdrasilReleases sync) {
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
     * A release: its stage, commit, digests, tag, the Changes it carries, its notes, its sign-off
     * and what it waits for.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param releaseId the {@code release_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseView> retrieve(
            final UUID organizationId, final UUID harborId, final UUID releaseId) {
        return retrieve(organizationId, harborId, releaseId, RequestOptions.none());
    }

    /**
     * A release: its stage, commit, digests, tag, the Changes it carries, its notes, its sign-off
     * and what it waits for.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param releaseId the {@code release_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseView> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, releaseId, requestOptions)
                .sendAsync();
    }

    /**
     * Approve, on the release itself, an approval its Production pin asks that the Changes it
     * carries do not hold (a rule edited since, an approval given on an earlier content): the rule
     * at the version <code>GET .../rules</code> gave, on its <code>subject_hash</code>, by someone
     * the rule names who wrote none of what the release carries.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param releaseId the {@code release_id} path parameter
     * @param approveChangeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseRules> approve(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final ApproveChangeRequest approveChangeRequest) {
        return approve(
                organizationId, harborId, releaseId, approveChangeRequest, RequestOptions.none());
    }

    /**
     * Approve, on the release itself, an approval its Production pin asks that the Changes it
     * carries do not hold (a rule edited since, an approval given on an earlier content): the rule
     * at the version <code>GET .../rules</code> gave, on its <code>subject_hash</code>, by someone
     * the rule names who wrote none of what the release carries.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param releaseId the {@code release_id} path parameter
     * @param approveChangeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseRules> approve(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final ApproveChangeRequest approveChangeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeApprove(
                        organizationId, harborId, releaseId, approveChangeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * What the Production pin of a release asks under the catalog's approval rules, against what
     * Production runs: every approval it needs, the ones neither its Changes nor the release itself
     * hold (<code>unmet</code>: the pin is refused with <code>rules_not_approved</code> until they
     * are given), the subject an approval of the release binds to, and the rules the caller may
     * approve on it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param releaseId the {@code release_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseRules> listRules(
            final UUID organizationId, final UUID harborId, final UUID releaseId) {
        return listRules(organizationId, harborId, releaseId, RequestOptions.none());
    }

    /**
     * What the Production pin of a release asks under the catalog's approval rules, against what
     * Production runs: every approval it needs, the ones neither its Changes nor the release itself
     * hold (<code>unmet</code>: the pin is refused with <code>rules_not_approved</code> until they
     * are given), the subject an approval of the release binds to, and the rules the caller may
     * approve on it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param releaseId the {@code release_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseRules> listRules(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final RequestOptions requestOptions) {
        return sync.exchangeListRules(organizationId, harborId, releaseId, requestOptions)
                .sendAsync();
    }

    /**
     * Sign off the release running on Staging ("Validation"): an approval of layer <code>release
     * </code> on its <code>content_hash</code> by the product's owner team, while Staging runs it
     * live with its checks recorded, listing every failing Example it accepts and every Example no
     * check ran.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param releaseId the {@code release_id} path parameter
     * @param signOffRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseView> signOff(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final SignOffRequest signOffRequest) {
        return signOff(organizationId, harborId, releaseId, signOffRequest, RequestOptions.none());
    }

    /**
     * Sign off the release running on Staging ("Validation"): an approval of layer <code>release
     * </code> on its <code>content_hash</code> by the product's owner team, while Staging runs it
     * live with its checks recorded, listing every failing Example it accepts and every Example no
     * check ran.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param releaseId the {@code release_id} path parameter
     * @param signOffRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ReleaseView> signOff(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final SignOffRequest signOffRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeSignOff(
                        organizationId, harborId, releaseId, signOffRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * A release: its stage, commit, digests, tag, the Changes it carries, its notes, its
         * sign-off and what it waits for.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param releaseId the {@code release_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseView>> retrieve(
                final UUID organizationId, final UUID harborId, final UUID releaseId) {
            return retrieve(organizationId, harborId, releaseId, RequestOptions.none());
        }

        /**
         * A release: its stage, commit, digests, tag, the Changes it carries, its notes, its
         * sign-off and what it waits for.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param releaseId the {@code release_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseView>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID releaseId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, releaseId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Approve, on the release itself, an approval its Production pin asks that the Changes it
         * carries do not hold (a rule edited since, an approval given on an earlier content): the
         * rule at the version <code>GET .../rules</code> gave, on its <code>subject_hash</code>, by
         * someone the rule names who wrote none of what the release carries.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param releaseId the {@code release_id} path parameter
         * @param approveChangeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseRules>> approve(
                final UUID organizationId,
                final UUID harborId,
                final UUID releaseId,
                final ApproveChangeRequest approveChangeRequest) {
            return approve(
                    organizationId,
                    harborId,
                    releaseId,
                    approveChangeRequest,
                    RequestOptions.none());
        }

        /**
         * Approve, on the release itself, an approval its Production pin asks that the Changes it
         * carries do not hold (a rule edited since, an approval given on an earlier content): the
         * rule at the version <code>GET .../rules</code> gave, on its <code>subject_hash</code>, by
         * someone the rule names who wrote none of what the release carries.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param releaseId the {@code release_id} path parameter
         * @param approveChangeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseRules>> approve(
                final UUID organizationId,
                final UUID harborId,
                final UUID releaseId,
                final ApproveChangeRequest approveChangeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeApprove(
                            organizationId,
                            harborId,
                            releaseId,
                            approveChangeRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * What the Production pin of a release asks under the catalog's approval rules, against
         * what Production runs: every approval it needs, the ones neither its Changes nor the
         * release itself hold (<code>unmet</code>: the pin is refused with <code>rules_not_approved
         * </code> until they are given), the subject an approval of the release binds to, and the
         * rules the caller may approve on it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param releaseId the {@code release_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseRules>> listRules(
                final UUID organizationId, final UUID harborId, final UUID releaseId) {
            return listRules(organizationId, harborId, releaseId, RequestOptions.none());
        }

        /**
         * What the Production pin of a release asks under the catalog's approval rules, against
         * what Production runs: every approval it needs, the ones neither its Changes nor the
         * release itself hold (<code>unmet</code>: the pin is refused with <code>rules_not_approved
         * </code> until they are given), the subject an approval of the release binds to, and the
         * rules the caller may approve on it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param releaseId the {@code release_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseRules>> listRules(
                final UUID organizationId,
                final UUID harborId,
                final UUID releaseId,
                final RequestOptions requestOptions) {
            return sync.exchangeListRules(organizationId, harborId, releaseId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Sign off the release running on Staging ("Validation"): an approval of layer <code>
         * release</code> on its <code>content_hash</code> by the product's owner team, while
         * Staging runs it live with its checks recorded, listing every failing Example it accepts
         * and every Example no check ran.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param releaseId the {@code release_id} path parameter
         * @param signOffRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseView>> signOff(
                final UUID organizationId,
                final UUID harborId,
                final UUID releaseId,
                final SignOffRequest signOffRequest) {
            return signOff(
                    organizationId, harborId, releaseId, signOffRequest, RequestOptions.none());
        }

        /**
         * Sign off the release running on Staging ("Validation"): an approval of layer <code>
         * release</code> on its <code>content_hash</code> by the product's owner team, while
         * Staging runs it live with its checks recorded, listing every failing Example it accepts
         * and every Example no check ran.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param releaseId the {@code release_id} path parameter
         * @param signOffRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReleaseView>> signOff(
                final UUID organizationId,
                final UUID harborId,
                final UUID releaseId,
                final SignOffRequest signOffRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeSignOff(
                            organizationId, harborId, releaseId, signOffRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
