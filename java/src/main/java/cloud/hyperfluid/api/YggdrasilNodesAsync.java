// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateNodeRequest;
import cloud.hyperfluid.models.CreateStreamRequest;
import cloud.hyperfluid.models.Node;
import cloud.hyperfluid.models.ProgressEvent;
import cloud.hyperfluid.models.UpdateNodeRequest;
import cloud.hyperfluid.models.YggNodeView;
import cloud.hyperfluid.streaming.EventStream;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.nodes} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilNodesAsync {
    private final YggdrasilNodes sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilNodesAsync(YggdrasilNodes sync) {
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
     * Create a group or a product owned by one of the caller's teams, or by a team created with it
     * (<code>new_owner_team</code>, the caller its first member), at the root or in a group that
     * the caller's team owns. A product gets its repository, with the Spec it starts from (empty,
     * the built-in example, or the Assistant's answer to a sentence) as the first commit. A part is
     * declared in the repository and cannot be created here. A product records its template (the
     * one a drafted Spec is put on).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createNodeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Node> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateNodeRequest createNodeRequest) {
        return create(organizationId, harborId, createNodeRequest, RequestOptions.none());
    }

    /**
     * Create a group or a product owned by one of the caller's teams, or by a team created with it
     * (<code>new_owner_team</code>, the caller its first member), at the root or in a group that
     * the caller's team owns. A product gets its repository, with the Spec it starts from (empty,
     * the built-in example, or the Assistant's answer to a sentence) as the first commit. A part is
     * declared in the repository and cannot be created here. A product records its template (the
     * one a drafted Spec is put on).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createNodeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Node> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateNodeRequest createNodeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, harborId, createNodeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Create a group or a product as <code>POST .../nodes</code> does, step by step: <code>steps
     * </code>, then a <code>step</code> as each begins (checking, the team, the repository, its
     * starting files, version 1), <code>created</code> with the node, and, with <code>build</code>,
     * the steps of starting the Builder on version 1 and <code>started</code>; <code>done</code> at
     * the end, or <code>failed</code> with the refusal of the step under way. A product whose
     * Builder could not start is kept: <code>created</code> came first, and the build is asked
     * again on its own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createStreamRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<ProgressEvent>> stream(
            final UUID organizationId,
            final UUID harborId,
            final CreateStreamRequest createStreamRequest) {
        return stream(organizationId, harborId, createStreamRequest, RequestOptions.none());
    }

    /**
     * Create a group or a product as <code>POST .../nodes</code> does, step by step: <code>steps
     * </code>, then a <code>step</code> as each begins (checking, the team, the repository, its
     * starting files, version 1), <code>created</code> with the node, and, with <code>build</code>,
     * the steps of starting the Builder on version 1 and <code>started</code>; <code>done</code> at
     * the end, or <code>failed</code> with the refusal of the step under way. A product whose
     * Builder could not start is kept: <code>created</code> came first, and the build is asked
     * again on its own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createStreamRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<ProgressEvent>> stream(
            final UUID organizationId,
            final UUID harborId,
            final CreateStreamRequest createStreamRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeStream(organizationId, harborId, createStreamRequest, requestOptions)
                .sendAsync();
    }

    /**
     * A node with its owner, where it sits and what is in it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param nodeId the {@code node_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<YggNodeView> retrieve(
            final UUID organizationId, final UUID harborId, final UUID nodeId) {
        return retrieve(organizationId, harborId, nodeId, RequestOptions.none());
    }

    /**
     * A node with its owner, where it sits and what is in it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param nodeId the {@code node_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<YggNodeView> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID nodeId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, nodeId, requestOptions).sendAsync();
    }

    /**
     * Delete a group with nothing in it, or a product with no app and no open Change. A product's
     * repository is archived, never deleted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param nodeId the {@code node_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final UUID nodeId) {
        return delete(organizationId, harborId, nodeId, RequestOptions.none());
    }

    /**
     * Delete a group with nothing in it, or a product with no app and no open Change. A product's
     * repository is archived, never deleted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param nodeId the {@code node_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID nodeId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, nodeId, requestOptions).sendAsync();
    }

    /**
     * Rename a node, move it, or change its owner or steward team (the current team must consent
     * and be a member, a holder of <code>GroupUpdate</code> repairs a lost one).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param nodeId the {@code node_id} path parameter
     * @param updateNodeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<YggNodeView> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID nodeId,
            final UpdateNodeRequest updateNodeRequest) {
        return update(organizationId, harborId, nodeId, updateNodeRequest, RequestOptions.none());
    }

    /**
     * Rename a node, move it, or change its owner or steward team (the current team must consent
     * and be a member, a holder of <code>GroupUpdate</code> repairs a lost one).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param nodeId the {@code node_id} path parameter
     * @param updateNodeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<YggNodeView> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID nodeId,
            final UpdateNodeRequest updateNodeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, nodeId, updateNodeRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Create a group or a product owned by one of the caller's teams, or by a team created with
         * it (<code>new_owner_team</code>, the caller its first member), at the root or in a group
         * that the caller's team owns. A product gets its repository, with the Spec it starts from
         * (empty, the built-in example, or the Assistant's answer to a sentence) as the first
         * commit. A part is declared in the repository and cannot be created here. A product
         * records its template (the one a drafted Spec is put on).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createNodeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Node>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateNodeRequest createNodeRequest) {
            return create(organizationId, harborId, createNodeRequest, RequestOptions.none());
        }

        /**
         * Create a group or a product owned by one of the caller's teams, or by a team created with
         * it (<code>new_owner_team</code>, the caller its first member), at the root or in a group
         * that the caller's team owns. A product gets its repository, with the Spec it starts from
         * (empty, the built-in example, or the Assistant's answer to a sentence) as the first
         * commit. A part is declared in the repository and cannot be created here. A product
         * records its template (the one a drafted Spec is put on).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createNodeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Node>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateNodeRequest createNodeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, harborId, createNodeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Create a group or a product as <code>POST .../nodes</code> does, step by step: <code>
         * steps</code>, then a <code>step</code> as each begins (checking, the team, the
         * repository, its starting files, version 1), <code>created</code> with the node, and, with
         * <code>build</code>, the steps of starting the Builder on version 1 and <code>started
         * </code>; <code>done</code> at the end, or <code>failed</code> with the refusal of the
         * step under way. A product whose Builder could not start is kept: <code>created</code>
         * came first, and the build is asked again on its own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createStreamRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<ProgressEvent>>> stream(
                final UUID organizationId,
                final UUID harborId,
                final CreateStreamRequest createStreamRequest) {
            return stream(organizationId, harborId, createStreamRequest, RequestOptions.none());
        }

        /**
         * Create a group or a product as <code>POST .../nodes</code> does, step by step: <code>
         * steps</code>, then a <code>step</code> as each begins (checking, the team, the
         * repository, its starting files, version 1), <code>created</code> with the node, and, with
         * <code>build</code>, the steps of starting the Builder on version 1 and <code>started
         * </code>; <code>done</code> at the end, or <code>failed</code> with the refusal of the
         * step under way. A product whose Builder could not start is kept: <code>created</code>
         * came first, and the build is asked again on its own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createStreamRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<ProgressEvent>>> stream(
                final UUID organizationId,
                final UUID harborId,
                final CreateStreamRequest createStreamRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeStream(
                            organizationId, harborId, createStreamRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * A node with its owner, where it sits and what is in it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param nodeId the {@code node_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<YggNodeView>> retrieve(
                final UUID organizationId, final UUID harborId, final UUID nodeId) {
            return retrieve(organizationId, harborId, nodeId, RequestOptions.none());
        }

        /**
         * A node with its owner, where it sits and what is in it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param nodeId the {@code node_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<YggNodeView>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID nodeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, nodeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a group with nothing in it, or a product with no app and no open Change. A
         * product's repository is archived, never deleted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param nodeId the {@code node_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final UUID nodeId) {
            return delete(organizationId, harborId, nodeId, RequestOptions.none());
        }

        /**
         * Delete a group with nothing in it, or a product with no app and no open Change. A
         * product's repository is archived, never deleted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param nodeId the {@code node_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID nodeId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, nodeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Rename a node, move it, or change its owner or steward team (the current team must
         * consent and be a member, a holder of <code>GroupUpdate</code> repairs a lost one).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param nodeId the {@code node_id} path parameter
         * @param updateNodeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<YggNodeView>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID nodeId,
                final UpdateNodeRequest updateNodeRequest) {
            return update(
                    organizationId, harborId, nodeId, updateNodeRequest, RequestOptions.none());
        }

        /**
         * Rename a node, move it, or change its owner or steward team (the current team must
         * consent and be a member, a holder of <code>GroupUpdate</code> repairs a lost one).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param nodeId the {@code node_id} path parameter
         * @param updateNodeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<YggNodeView>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID nodeId,
                final UpdateNodeRequest updateNodeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, harborId, nodeId, updateNodeRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
