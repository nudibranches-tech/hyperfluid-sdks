// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.BranchList;
import cloud.hyperfluid.models.CheckoutRequest;
import cloud.hyperfluid.models.CommitRequest;
import cloud.hyperfluid.models.CommitResponse;
import cloud.hyperfluid.models.DiscardRequest;
import cloud.hyperfluid.models.GitDiff;
import cloud.hyperfluid.models.GitRepoStatus;
import cloud.hyperfluid.models.PrRequest;
import cloud.hyperfluid.models.PrResponse;
import cloud.hyperfluid.models.PrSummary;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_git_ops} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsGitOps {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsGitOps(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public BranchList listDevWorkstationAgentGitBranches(final UUID id) {
        return listDevWorkstationAgentGitBranches(
                id,
                DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public BranchList listDevWorkstationAgentGitBranches(
            final UUID id,
            final DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions options) {
        return listDevWorkstationAgentGitBranches(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BranchList listDevWorkstationAgentGitBranches(
            final UUID id, final RequestOptions requestOptions) {
        return listDevWorkstationAgentGitBranches(
                id,
                DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BranchList listDevWorkstationAgentGitBranches(
            final UUID id,
            final DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentGitBranches(id, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BranchList> exchangeListDevWorkstationAgentGitBranches(
            final UUID id,
            final DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/git/branches");
        String value1 = options.repo().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repo", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(BranchList.class);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/checkout}.
     *
     * @param id the {@code id} path parameter
     * @param checkoutRequest the request body
     * @return the response body
     */
    public BranchList agentGitCheckoutDevWorkstation(
            final UUID id, final CheckoutRequest checkoutRequest) {
        return agentGitCheckoutDevWorkstation(
                id,
                checkoutRequest,
                DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/checkout}.
     *
     * @param id the {@code id} path parameter
     * @param checkoutRequest the request body
     * @param options the optional parameters
     * @return the response body
     */
    public BranchList agentGitCheckoutDevWorkstation(
            final UUID id,
            final CheckoutRequest checkoutRequest,
            final DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions options) {
        return agentGitCheckoutDevWorkstation(id, checkoutRequest, options, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/checkout}.
     *
     * @param id the {@code id} path parameter
     * @param checkoutRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BranchList agentGitCheckoutDevWorkstation(
            final UUID id,
            final CheckoutRequest checkoutRequest,
            final RequestOptions requestOptions) {
        return agentGitCheckoutDevWorkstation(
                id,
                checkoutRequest,
                DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions.none(),
                requestOptions);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/checkout}.
     *
     * @param id the {@code id} path parameter
     * @param checkoutRequest the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BranchList agentGitCheckoutDevWorkstation(
            final UUID id,
            final CheckoutRequest checkoutRequest,
            final DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        return exchangeAgentGitCheckoutDevWorkstation(id, checkoutRequest, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BranchList> exchangeAgentGitCheckoutDevWorkstation(
            final UUID id,
            final CheckoutRequest checkoutRequest,
            final DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(checkoutRequest, "body");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/git/checkout");
        String value1 = options.repo().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repo", value1);
        }
        return client.call("POST", url.build())
                .json(checkoutRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(BranchList.class);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/commit}.
     *
     * @param id the {@code id} path parameter
     * @param commitRequest the request body
     * @return the response body
     */
    public CommitResponse agentGitCommitDevWorkstation(
            final UUID id, final CommitRequest commitRequest) {
        return agentGitCommitDevWorkstation(
                id,
                commitRequest,
                DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/commit}.
     *
     * @param id the {@code id} path parameter
     * @param commitRequest the request body
     * @param options the optional parameters
     * @return the response body
     */
    public CommitResponse agentGitCommitDevWorkstation(
            final UUID id,
            final CommitRequest commitRequest,
            final DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions options) {
        return agentGitCommitDevWorkstation(id, commitRequest, options, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/commit}.
     *
     * @param id the {@code id} path parameter
     * @param commitRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CommitResponse agentGitCommitDevWorkstation(
            final UUID id, final CommitRequest commitRequest, final RequestOptions requestOptions) {
        return agentGitCommitDevWorkstation(
                id,
                commitRequest,
                DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions.none(),
                requestOptions);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/commit}.
     *
     * @param id the {@code id} path parameter
     * @param commitRequest the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CommitResponse agentGitCommitDevWorkstation(
            final UUID id,
            final CommitRequest commitRequest,
            final DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        return exchangeAgentGitCommitDevWorkstation(id, commitRequest, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CommitResponse> exchangeAgentGitCommitDevWorkstation(
            final UUID id,
            final CommitRequest commitRequest,
            final DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(commitRequest, "body");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/git/commit");
        String value1 = options.repo().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repo", value1);
        }
        return client.call("POST", url.build())
                .json(commitRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CommitResponse.class);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public GitDiff retrieveDevWorkstationAgentGitDiff(final UUID id) {
        return retrieveDevWorkstationAgentGitDiff(
                id,
                DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public GitDiff retrieveDevWorkstationAgentGitDiff(
            final UUID id,
            final DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions options) {
        return retrieveDevWorkstationAgentGitDiff(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public GitDiff retrieveDevWorkstationAgentGitDiff(
            final UUID id, final RequestOptions requestOptions) {
        return retrieveDevWorkstationAgentGitDiff(
                id,
                DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public GitDiff retrieveDevWorkstationAgentGitDiff(
            final UUID id,
            final DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveDevWorkstationAgentGitDiff(id, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<GitDiff> exchangeRetrieveDevWorkstationAgentGitDiff(
            final UUID id,
            final DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/git/diff");
        String value1 = options.repo().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repo", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(GitDiff.class);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/discard}.
     *
     * @param id the {@code id} path parameter
     * @param discardRequest the request body
     */
    public void agentGitDiscardDevWorkstation(final UUID id, final DiscardRequest discardRequest) {
        agentGitDiscardDevWorkstation(
                id,
                discardRequest,
                DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/discard}.
     *
     * @param id the {@code id} path parameter
     * @param discardRequest the request body
     * @param options the optional parameters
     */
    public void agentGitDiscardDevWorkstation(
            final UUID id,
            final DiscardRequest discardRequest,
            final DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions options) {
        agentGitDiscardDevWorkstation(id, discardRequest, options, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/discard}.
     *
     * @param id the {@code id} path parameter
     * @param discardRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void agentGitDiscardDevWorkstation(
            final UUID id,
            final DiscardRequest discardRequest,
            final RequestOptions requestOptions) {
        agentGitDiscardDevWorkstation(
                id,
                discardRequest,
                DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions.none(),
                requestOptions);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/discard}.
     *
     * @param id the {@code id} path parameter
     * @param discardRequest the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void agentGitDiscardDevWorkstation(
            final UUID id,
            final DiscardRequest discardRequest,
            final DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        exchangeAgentGitDiscardDevWorkstation(id, discardRequest, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeAgentGitDiscardDevWorkstation(
            final UUID id,
            final DiscardRequest discardRequest,
            final DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(discardRequest, "body");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/git/discard");
        String value1 = options.repo().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repo", value1);
        }
        return client.call("POST", url.build())
                .json(discardRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/pr}.
     *
     * @param id the {@code id} path parameter
     * @param prRequest the request body
     * @return the response body
     */
    public PrResponse agentGitDevWorkstation(final UUID id, final PrRequest prRequest) {
        return agentGitDevWorkstation(
                id,
                prRequest,
                DevWorkstationsGitOpsAgentGitDevWorkstationOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/pr}.
     *
     * @param id the {@code id} path parameter
     * @param prRequest the request body
     * @param options the optional parameters
     * @return the response body
     */
    public PrResponse agentGitDevWorkstation(
            final UUID id,
            final PrRequest prRequest,
            final DevWorkstationsGitOpsAgentGitDevWorkstationOptions options) {
        return agentGitDevWorkstation(id, prRequest, options, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/pr}.
     *
     * @param id the {@code id} path parameter
     * @param prRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PrResponse agentGitDevWorkstation(
            final UUID id, final PrRequest prRequest, final RequestOptions requestOptions) {
        return agentGitDevWorkstation(
                id,
                prRequest,
                DevWorkstationsGitOpsAgentGitDevWorkstationOptions.none(),
                requestOptions);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/pr}.
     *
     * @param id the {@code id} path parameter
     * @param prRequest the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PrResponse agentGitDevWorkstation(
            final UUID id,
            final PrRequest prRequest,
            final DevWorkstationsGitOpsAgentGitDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        return exchangeAgentGitDevWorkstation(id, prRequest, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PrResponse> exchangeAgentGitDevWorkstation(
            final UUID id,
            final PrRequest prRequest,
            final DevWorkstationsGitOpsAgentGitDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(prRequest, "body");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/git/pr");
        String value1 = options.repo().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repo", value1);
        }
        return client.call("POST", url.build())
                .json(prRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(PrResponse.class);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<PrSummary> listDevWorkstationAgentGitPrs(final UUID id) {
        return listDevWorkstationAgentGitPrs(
                id,
                DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<PrSummary> listDevWorkstationAgentGitPrs(
            final UUID id,
            final DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions options) {
        return listDevWorkstationAgentGitPrs(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PrSummary> listDevWorkstationAgentGitPrs(
            final UUID id, final RequestOptions requestOptions) {
        return listDevWorkstationAgentGitPrs(
                id,
                DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PrSummary> listDevWorkstationAgentGitPrs(
            final UUID id,
            final DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentGitPrs(id, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PrSummary>> exchangeListDevWorkstationAgentGitPrs(
            final UUID id,
            final DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/git/prs");
        String value1 = options.repo().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repo", value1);
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(new TypeReference<List<PrSummary>>() {});
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/repos}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<GitRepoStatus> listDevWorkstationAgentGitRepos(final UUID id) {
        return listDevWorkstationAgentGitRepos(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/repos}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<GitRepoStatus> listDevWorkstationAgentGitRepos(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentGitRepos(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<GitRepoStatus>> exchangeListDevWorkstationAgentGitRepos(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/git/repos")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<GitRepoStatus>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BranchList> listDevWorkstationAgentGitBranches(final UUID id) {
            return listDevWorkstationAgentGitBranches(
                    id,
                    DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<BranchList> listDevWorkstationAgentGitBranches(
                final UUID id,
                final DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions options) {
            return listDevWorkstationAgentGitBranches(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BranchList> listDevWorkstationAgentGitBranches(
                final UUID id, final RequestOptions requestOptions) {
            return listDevWorkstationAgentGitBranches(
                    id,
                    DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BranchList> listDevWorkstationAgentGitBranches(
                final UUID id,
                final DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsGitOps.this
                    .exchangeListDevWorkstationAgentGitBranches(id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/checkout}.
         *
         * @param id the {@code id} path parameter
         * @param checkoutRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<BranchList> agentGitCheckoutDevWorkstation(
                final UUID id, final CheckoutRequest checkoutRequest) {
            return agentGitCheckoutDevWorkstation(
                    id,
                    checkoutRequest,
                    DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/checkout}.
         *
         * @param id the {@code id} path parameter
         * @param checkoutRequest the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<BranchList> agentGitCheckoutDevWorkstation(
                final UUID id,
                final CheckoutRequest checkoutRequest,
                final DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions options) {
            return agentGitCheckoutDevWorkstation(
                    id, checkoutRequest, options, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/checkout}.
         *
         * @param id the {@code id} path parameter
         * @param checkoutRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BranchList> agentGitCheckoutDevWorkstation(
                final UUID id,
                final CheckoutRequest checkoutRequest,
                final RequestOptions requestOptions) {
            return agentGitCheckoutDevWorkstation(
                    id,
                    checkoutRequest,
                    DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions.none(),
                    requestOptions);
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/checkout}.
         *
         * @param id the {@code id} path parameter
         * @param checkoutRequest the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BranchList> agentGitCheckoutDevWorkstation(
                final UUID id,
                final CheckoutRequest checkoutRequest,
                final DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsGitOps.this
                    .exchangeAgentGitCheckoutDevWorkstation(
                            id, checkoutRequest, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/commit}.
         *
         * @param id the {@code id} path parameter
         * @param commitRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CommitResponse> agentGitCommitDevWorkstation(
                final UUID id, final CommitRequest commitRequest) {
            return agentGitCommitDevWorkstation(
                    id,
                    commitRequest,
                    DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/commit}.
         *
         * @param id the {@code id} path parameter
         * @param commitRequest the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CommitResponse> agentGitCommitDevWorkstation(
                final UUID id,
                final CommitRequest commitRequest,
                final DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions options) {
            return agentGitCommitDevWorkstation(id, commitRequest, options, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/commit}.
         *
         * @param id the {@code id} path parameter
         * @param commitRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CommitResponse> agentGitCommitDevWorkstation(
                final UUID id,
                final CommitRequest commitRequest,
                final RequestOptions requestOptions) {
            return agentGitCommitDevWorkstation(
                    id,
                    commitRequest,
                    DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions.none(),
                    requestOptions);
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/commit}.
         *
         * @param id the {@code id} path parameter
         * @param commitRequest the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CommitResponse> agentGitCommitDevWorkstation(
                final UUID id,
                final CommitRequest commitRequest,
                final DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsGitOps.this
                    .exchangeAgentGitCommitDevWorkstation(
                            id, commitRequest, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<GitDiff> retrieveDevWorkstationAgentGitDiff(final UUID id) {
            return retrieveDevWorkstationAgentGitDiff(
                    id,
                    DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<GitDiff> retrieveDevWorkstationAgentGitDiff(
                final UUID id,
                final DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions options) {
            return retrieveDevWorkstationAgentGitDiff(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<GitDiff> retrieveDevWorkstationAgentGitDiff(
                final UUID id, final RequestOptions requestOptions) {
            return retrieveDevWorkstationAgentGitDiff(
                    id,
                    DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<GitDiff> retrieveDevWorkstationAgentGitDiff(
                final UUID id,
                final DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsGitOps.this
                    .exchangeRetrieveDevWorkstationAgentGitDiff(id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/discard}.
         *
         * @param id the {@code id} path parameter
         * @param discardRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> agentGitDiscardDevWorkstation(
                final UUID id, final DiscardRequest discardRequest) {
            return agentGitDiscardDevWorkstation(
                    id,
                    discardRequest,
                    DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/discard}.
         *
         * @param id the {@code id} path parameter
         * @param discardRequest the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> agentGitDiscardDevWorkstation(
                final UUID id,
                final DiscardRequest discardRequest,
                final DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions options) {
            return agentGitDiscardDevWorkstation(
                    id, discardRequest, options, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/discard}.
         *
         * @param id the {@code id} path parameter
         * @param discardRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> agentGitDiscardDevWorkstation(
                final UUID id,
                final DiscardRequest discardRequest,
                final RequestOptions requestOptions) {
            return agentGitDiscardDevWorkstation(
                    id,
                    discardRequest,
                    DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions.none(),
                    requestOptions);
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/discard}.
         *
         * @param id the {@code id} path parameter
         * @param discardRequest the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> agentGitDiscardDevWorkstation(
                final UUID id,
                final DiscardRequest discardRequest,
                final DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsGitOps.this
                    .exchangeAgentGitDiscardDevWorkstation(
                            id, discardRequest, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/pr}.
         *
         * @param id the {@code id} path parameter
         * @param prRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<PrResponse> agentGitDevWorkstation(
                final UUID id, final PrRequest prRequest) {
            return agentGitDevWorkstation(
                    id,
                    prRequest,
                    DevWorkstationsGitOpsAgentGitDevWorkstationOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/pr}.
         *
         * @param id the {@code id} path parameter
         * @param prRequest the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<PrResponse> agentGitDevWorkstation(
                final UUID id,
                final PrRequest prRequest,
                final DevWorkstationsGitOpsAgentGitDevWorkstationOptions options) {
            return agentGitDevWorkstation(id, prRequest, options, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/pr}.
         *
         * @param id the {@code id} path parameter
         * @param prRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PrResponse> agentGitDevWorkstation(
                final UUID id, final PrRequest prRequest, final RequestOptions requestOptions) {
            return agentGitDevWorkstation(
                    id,
                    prRequest,
                    DevWorkstationsGitOpsAgentGitDevWorkstationOptions.none(),
                    requestOptions);
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/pr}.
         *
         * @param id the {@code id} path parameter
         * @param prRequest the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PrResponse> agentGitDevWorkstation(
                final UUID id,
                final PrRequest prRequest,
                final DevWorkstationsGitOpsAgentGitDevWorkstationOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsGitOps.this
                    .exchangeAgentGitDevWorkstation(id, prRequest, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<PrSummary>> listDevWorkstationAgentGitPrs(final UUID id) {
            return listDevWorkstationAgentGitPrs(
                    id,
                    DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<PrSummary>> listDevWorkstationAgentGitPrs(
                final UUID id,
                final DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions options) {
            return listDevWorkstationAgentGitPrs(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PrSummary>> listDevWorkstationAgentGitPrs(
                final UUID id, final RequestOptions requestOptions) {
            return listDevWorkstationAgentGitPrs(
                    id,
                    DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PrSummary>> listDevWorkstationAgentGitPrs(
                final UUID id,
                final DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsGitOps.this
                    .exchangeListDevWorkstationAgentGitPrs(id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/repos}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<GitRepoStatus>> listDevWorkstationAgentGitRepos(final UUID id) {
            return listDevWorkstationAgentGitRepos(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/repos}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<GitRepoStatus>> listDevWorkstationAgentGitRepos(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsGitOps.this
                    .exchangeListDevWorkstationAgentGitRepos(id, requestOptions)
                    .sendRaw();
        }
    }
}
