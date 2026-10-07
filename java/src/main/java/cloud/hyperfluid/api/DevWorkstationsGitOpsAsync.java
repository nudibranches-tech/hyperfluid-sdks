// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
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

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_git_ops} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsGitOpsAsync {
    private final DevWorkstationsGitOps sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsGitOpsAsync(DevWorkstationsGitOps sync) {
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
     * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BranchList> listDevWorkstationAgentGitBranches(final UUID id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<BranchList> listDevWorkstationAgentGitBranches(
            final UUID id,
            final DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions options) {
        return listDevWorkstationAgentGitBranches(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BranchList> listDevWorkstationAgentGitBranches(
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
     * @return the response body, once received
     */
    public CompletableFuture<BranchList> listDevWorkstationAgentGitBranches(
            final UUID id,
            final DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentGitBranches(id, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/checkout}.
     *
     * @param id the {@code id} path parameter
     * @param checkoutRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<BranchList> agentGitCheckoutDevWorkstation(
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
     * @return the response body, once received
     */
    public CompletableFuture<BranchList> agentGitCheckoutDevWorkstation(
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
     * @return the response body, once received
     */
    public CompletableFuture<BranchList> agentGitCheckoutDevWorkstation(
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
     * @return the response body, once received
     */
    public CompletableFuture<BranchList> agentGitCheckoutDevWorkstation(
            final UUID id,
            final CheckoutRequest checkoutRequest,
            final DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeAgentGitCheckoutDevWorkstation(
                        id, checkoutRequest, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/commit}.
     *
     * @param id the {@code id} path parameter
     * @param commitRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CommitResponse> agentGitCommitDevWorkstation(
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
     * @return the response body, once received
     */
    public CompletableFuture<CommitResponse> agentGitCommitDevWorkstation(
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
     * @return the response body, once received
     */
    public CompletableFuture<CommitResponse> agentGitCommitDevWorkstation(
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
     * @return the response body, once received
     */
    public CompletableFuture<CommitResponse> agentGitCommitDevWorkstation(
            final UUID id,
            final CommitRequest commitRequest,
            final DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeAgentGitCommitDevWorkstation(id, commitRequest, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<GitDiff> retrieveDevWorkstationAgentGitDiff(final UUID id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<GitDiff> retrieveDevWorkstationAgentGitDiff(
            final UUID id,
            final DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions options) {
        return retrieveDevWorkstationAgentGitDiff(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GitDiff> retrieveDevWorkstationAgentGitDiff(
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
     * @return the response body, once received
     */
    public CompletableFuture<GitDiff> retrieveDevWorkstationAgentGitDiff(
            final UUID id,
            final DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDevWorkstationAgentGitDiff(id, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/discard}.
     *
     * @param id the {@code id} path parameter
     * @param discardRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> agentGitDiscardDevWorkstation(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> agentGitDiscardDevWorkstation(
            final UUID id,
            final DiscardRequest discardRequest,
            final DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions options) {
        return agentGitDiscardDevWorkstation(id, discardRequest, options, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/discard}.
     *
     * @param id the {@code id} path parameter
     * @param discardRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> agentGitDiscardDevWorkstation(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> agentGitDiscardDevWorkstation(
            final UUID id,
            final DiscardRequest discardRequest,
            final DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeAgentGitDiscardDevWorkstation(
                        id, discardRequest, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/git/pr}.
     *
     * @param id the {@code id} path parameter
     * @param prRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PrResponse> agentGitDevWorkstation(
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
     * @return the response body, once received
     */
    public CompletableFuture<PrResponse> agentGitDevWorkstation(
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
     * @return the response body, once received
     */
    public CompletableFuture<PrResponse> agentGitDevWorkstation(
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
     * @return the response body, once received
     */
    public CompletableFuture<PrResponse> agentGitDevWorkstation(
            final UUID id,
            final PrRequest prRequest,
            final DevWorkstationsGitOpsAgentGitDevWorkstationOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeAgentGitDevWorkstation(id, prRequest, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<PrSummary>> listDevWorkstationAgentGitPrs(final UUID id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<List<PrSummary>> listDevWorkstationAgentGitPrs(
            final UUID id,
            final DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions options) {
        return listDevWorkstationAgentGitPrs(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PrSummary>> listDevWorkstationAgentGitPrs(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<PrSummary>> listDevWorkstationAgentGitPrs(
            final UUID id,
            final DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentGitPrs(id, options, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/repos}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<GitRepoStatus>> listDevWorkstationAgentGitRepos(final UUID id) {
        return listDevWorkstationAgentGitRepos(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/git/repos}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<GitRepoStatus>> listDevWorkstationAgentGitRepos(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentGitRepos(id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BranchList>> listDevWorkstationAgentGitBranches(
                final UUID id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BranchList>> listDevWorkstationAgentGitBranches(
                final UUID id,
                final DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions options) {
            return listDevWorkstationAgentGitBranches(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/branches}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BranchList>> listDevWorkstationAgentGitBranches(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BranchList>> listDevWorkstationAgentGitBranches(
                final UUID id,
                final DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentGitBranches(id, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/checkout}.
         *
         * @param id the {@code id} path parameter
         * @param checkoutRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BranchList>> agentGitCheckoutDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BranchList>> agentGitCheckoutDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BranchList>> agentGitCheckoutDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BranchList>> agentGitCheckoutDevWorkstation(
                final UUID id,
                final CheckoutRequest checkoutRequest,
                final DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeAgentGitCheckoutDevWorkstation(
                            id, checkoutRequest, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/commit}.
         *
         * @param id the {@code id} path parameter
         * @param commitRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CommitResponse>> agentGitCommitDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CommitResponse>> agentGitCommitDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CommitResponse>> agentGitCommitDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CommitResponse>> agentGitCommitDevWorkstation(
                final UUID id,
                final CommitRequest commitRequest,
                final DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeAgentGitCommitDevWorkstation(
                            id, commitRequest, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GitDiff>> retrieveDevWorkstationAgentGitDiff(
                final UUID id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GitDiff>> retrieveDevWorkstationAgentGitDiff(
                final UUID id,
                final DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions options) {
            return retrieveDevWorkstationAgentGitDiff(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/diff}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GitDiff>> retrieveDevWorkstationAgentGitDiff(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GitDiff>> retrieveDevWorkstationAgentGitDiff(
                final UUID id,
                final DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDevWorkstationAgentGitDiff(id, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/discard}.
         *
         * @param id the {@code id} path parameter
         * @param discardRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> agentGitDiscardDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> agentGitDiscardDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> agentGitDiscardDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> agentGitDiscardDevWorkstation(
                final UUID id,
                final DiscardRequest discardRequest,
                final DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeAgentGitDiscardDevWorkstation(
                            id, discardRequest, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/git/pr}.
         *
         * @param id the {@code id} path parameter
         * @param prRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PrResponse>> agentGitDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PrResponse>> agentGitDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PrResponse>> agentGitDevWorkstation(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PrResponse>> agentGitDevWorkstation(
                final UUID id,
                final PrRequest prRequest,
                final DevWorkstationsGitOpsAgentGitDevWorkstationOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeAgentGitDevWorkstation(id, prRequest, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrSummary>>> listDevWorkstationAgentGitPrs(
                final UUID id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrSummary>>> listDevWorkstationAgentGitPrs(
                final UUID id,
                final DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions options) {
            return listDevWorkstationAgentGitPrs(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/prs}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrSummary>>> listDevWorkstationAgentGitPrs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrSummary>>> listDevWorkstationAgentGitPrs(
                final UUID id,
                final DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentGitPrs(id, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/repos}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<GitRepoStatus>>> listDevWorkstationAgentGitRepos(
                final UUID id) {
            return listDevWorkstationAgentGitRepos(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/git/repos}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<GitRepoStatus>>> listDevWorkstationAgentGitRepos(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentGitRepos(id, requestOptions).sendRawAsync();
        }
    }
}
