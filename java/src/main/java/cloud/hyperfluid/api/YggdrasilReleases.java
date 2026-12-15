// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ApproveChangeRequest;
import cloud.hyperfluid.models.ReleaseRules;
import cloud.hyperfluid.models.ReleaseView;
import cloud.hyperfluid.models.SignOffRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.releases} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class YggdrasilReleases {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilReleases(HyperfluidHttpClient client) {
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
     * A release: its stage, commit, digests, tag, the Changes it carries, its notes, its sign-off
     * and what it waits for.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param releaseId the {@code release_id} path parameter
     * @return the response body
     */
    public ReleaseView retrieve(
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
     * @return the response body
     */
    public ReleaseView retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, releaseId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ReleaseView> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(releaseId, "release_id");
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
                        .addPathSegments("yggdrasil/releases")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "release_id",
                                        Utils.encodePathParam(
                                                "release_id", releaseId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ReleaseView.class);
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
     * @return the response body
     */
    public ReleaseRules approve(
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
     * @return the response body
     */
    public ReleaseRules approve(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final ApproveChangeRequest approveChangeRequest,
            final RequestOptions requestOptions) {
        return exchangeApprove(
                        organizationId, harborId, releaseId, approveChangeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ReleaseRules> exchangeApprove(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final ApproveChangeRequest approveChangeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(releaseId, "release_id");
        Objects.requireNonNull(approveChangeRequest, "body");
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
                        .addPathSegments("yggdrasil/releases")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "release_id",
                                        Utils.encodePathParam(
                                                "release_id", releaseId, "simple", false)))
                        .addPathSegments("approvals")
                        .build();
        return client.call("POST", url)
                .json(approveChangeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(ReleaseRules.class);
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
     * @return the response body
     */
    public ReleaseRules listRules(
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
     * @return the response body
     */
    public ReleaseRules listRules(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final RequestOptions requestOptions) {
        return exchangeListRules(organizationId, harborId, releaseId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ReleaseRules> exchangeListRules(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(releaseId, "release_id");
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
                        .addPathSegments("yggdrasil/releases")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "release_id",
                                        Utils.encodePathParam(
                                                "release_id", releaseId, "simple", false)))
                        .addPathSegments("rules")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ReleaseRules.class);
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
     * @return the response body
     */
    public ReleaseView signOff(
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
     * @return the response body
     */
    public ReleaseView signOff(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final SignOffRequest signOffRequest,
            final RequestOptions requestOptions) {
        return exchangeSignOff(organizationId, harborId, releaseId, signOffRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ReleaseView> exchangeSignOff(
            final UUID organizationId,
            final UUID harborId,
            final UUID releaseId,
            final SignOffRequest signOffRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(releaseId, "release_id");
        Objects.requireNonNull(signOffRequest, "body");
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
                        .addPathSegments("yggdrasil/releases")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "release_id",
                                        Utils.encodePathParam(
                                                "release_id", releaseId, "simple", false)))
                        .addPathSegments("sign-off")
                        .build();
        return client.call("POST", url)
                .json(signOffRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(ReleaseView.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseView> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseView> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID releaseId,
                final RequestOptions requestOptions) {
            return YggdrasilReleases.this
                    .exchangeRetrieve(organizationId, harborId, releaseId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseRules> approve(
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
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseRules> approve(
                final UUID organizationId,
                final UUID harborId,
                final UUID releaseId,
                final ApproveChangeRequest approveChangeRequest,
                final RequestOptions requestOptions) {
            return YggdrasilReleases.this
                    .exchangeApprove(
                            organizationId,
                            harborId,
                            releaseId,
                            approveChangeRequest,
                            requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseRules> listRules(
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
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseRules> listRules(
                final UUID organizationId,
                final UUID harborId,
                final UUID releaseId,
                final RequestOptions requestOptions) {
            return YggdrasilReleases.this
                    .exchangeListRules(organizationId, harborId, releaseId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseView> signOff(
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
         * @return the status, headers and body
         */
        public ApiResponse<ReleaseView> signOff(
                final UUID organizationId,
                final UUID harborId,
                final UUID releaseId,
                final SignOffRequest signOffRequest,
                final RequestOptions requestOptions) {
            return YggdrasilReleases.this
                    .exchangeSignOff(
                            organizationId, harborId, releaseId, signOffRequest, requestOptions)
                    .sendRaw();
        }
    }
}
