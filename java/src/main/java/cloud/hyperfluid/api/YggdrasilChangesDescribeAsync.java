// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DescribeView;
import cloud.hyperfluid.models.DropDescribeRequest;
import cloud.hyperfluid.models.KeepDescribeRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.changes.describe} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilChangesDescribeAsync {
    private final YggdrasilChangesDescribe sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilChangesDescribeAsync(YggdrasilChangesDescribe sync) {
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
     * The proposals of a describe Change, each with its origin and what became of it, the crawl and
     * the Assistant at work. One database read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DescribeView> retrieve(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return retrieve(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * The proposals of a describe Change, each with its origin and what became of it, the crawl and
     * the Assistant at work. One database read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DescribeView> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, changeId, requestOptions)
                .sendAsync();
    }

    /**
     * Ask the Assistant again, after it failed or stopped.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DescribeView> assistant(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return assistant(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Ask the Assistant again, after it failed or stopped.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DescribeView> assistant(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeAssistant(organizationId, harborId, changeId, requestOptions)
                .sendAsync();
    }

    /**
     * Drop proposals: they stay out of the Spec.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param dropDescribeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<DescribeView> drop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final DropDescribeRequest dropDescribeRequest) {
        return drop(organizationId, harborId, changeId, dropDescribeRequest, RequestOptions.none());
    }

    /**
     * Drop proposals: they stay out of the Spec.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param dropDescribeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DescribeView> drop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final DropDescribeRequest dropDescribeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDrop(
                        organizationId, harborId, changeId, dropDescribeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Keep proposals (as proposed, or with the person's words), or every proposal read from files:
     * written to the branch as the caller.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param keepDescribeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<DescribeView> keep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final KeepDescribeRequest keepDescribeRequest) {
        return keep(organizationId, harborId, changeId, keepDescribeRequest, RequestOptions.none());
    }

    /**
     * Keep proposals (as proposed, or with the person's words), or every proposal read from files:
     * written to the branch as the caller.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param keepDescribeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DescribeView> keep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final KeepDescribeRequest keepDescribeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeKeep(
                        organizationId, harborId, changeId, keepDescribeRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The proposals of a describe Change, each with its origin and what became of it, the crawl
         * and the Assistant at work. One database read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DescribeView>> retrieve(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return retrieve(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * The proposals of a describe Change, each with its origin and what became of it, the crawl
         * and the Assistant at work. One database read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DescribeView>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Ask the Assistant again, after it failed or stopped.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DescribeView>> assistant(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return assistant(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Ask the Assistant again, after it failed or stopped.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DescribeView>> assistant(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeAssistant(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Drop proposals: they stay out of the Spec.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param dropDescribeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DescribeView>> drop(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final DropDescribeRequest dropDescribeRequest) {
            return drop(
                    organizationId, harborId, changeId, dropDescribeRequest, RequestOptions.none());
        }

        /**
         * Drop proposals: they stay out of the Spec.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param dropDescribeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DescribeView>> drop(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final DropDescribeRequest dropDescribeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDrop(
                            organizationId, harborId, changeId, dropDescribeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Keep proposals (as proposed, or with the person's words), or every proposal read from
         * files: written to the branch as the caller.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param keepDescribeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DescribeView>> keep(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final KeepDescribeRequest keepDescribeRequest) {
            return keep(
                    organizationId, harborId, changeId, keepDescribeRequest, RequestOptions.none());
        }

        /**
         * Keep proposals (as proposed, or with the person's words), or every proposal read from
         * files: written to the branch as the caller.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param keepDescribeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DescribeView>> keep(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final KeepDescribeRequest keepDescribeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeKeep(
                            organizationId, harborId, changeId, keepDescribeRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
