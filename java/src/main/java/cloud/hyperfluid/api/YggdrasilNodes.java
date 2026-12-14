// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateNodeRequest;
import cloud.hyperfluid.models.CreateStreamRequest;
import cloud.hyperfluid.models.Node;
import cloud.hyperfluid.models.ProgressEvent;
import cloud.hyperfluid.models.UpdateNodeRequest;
import cloud.hyperfluid.models.YggNodeView;
import cloud.hyperfluid.streaming.EventStream;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.nodes} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class YggdrasilNodes {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilNodes(HyperfluidHttpClient client) {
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
     * @return the response body
     */
    public Node create(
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
     * @return the response body
     */
    public Node create(
            final UUID organizationId,
            final UUID harborId,
            final CreateNodeRequest createNodeRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, createNodeRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Node> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final CreateNodeRequest createNodeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createNodeRequest, "body");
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
                        .addPathSegments("yggdrasil/nodes")
                        .build();
        return client.call("POST", url)
                .json(createNodeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "422", "502")
                .options(requestOptions)
                .returning(Node.class);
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
     * @return the response body
     */
    public EventStream<ProgressEvent> stream(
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
     * @return the response body
     */
    public EventStream<ProgressEvent> stream(
            final UUID organizationId,
            final UUID harborId,
            final CreateStreamRequest createStreamRequest,
            final RequestOptions requestOptions) {
        return exchangeStream(organizationId, harborId, createStreamRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EventStream<ProgressEvent>> exchangeStream(
            final UUID organizationId,
            final UUID harborId,
            final CreateStreamRequest createStreamRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createStreamRequest, "body");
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
                        .addPathSegments("yggdrasil/nodes/stream")
                        .build();
        return client.call("POST", url)
                .json(createStreamRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningEvents(ProgressEvent.class);
    }

    /**
     * A node with its owner, where it sits and what is in it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param nodeId the {@code node_id} path parameter
     * @return the response body
     */
    public YggNodeView retrieve(final UUID organizationId, final UUID harborId, final UUID nodeId) {
        return retrieve(organizationId, harborId, nodeId, RequestOptions.none());
    }

    /**
     * A node with its owner, where it sits and what is in it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param nodeId the {@code node_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public YggNodeView retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID nodeId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, nodeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<YggNodeView> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID nodeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(nodeId, "node_id");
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
                        .addPathSegments("yggdrasil/nodes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "node_id",
                                        Utils.encodePathParam("node_id", nodeId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(YggNodeView.class);
    }

    /**
     * Delete a group with nothing in it, or a product with no app and no open Change. A product's
     * repository is archived, never deleted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param nodeId the {@code node_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final UUID nodeId) {
        delete(organizationId, harborId, nodeId, RequestOptions.none());
    }

    /**
     * Delete a group with nothing in it, or a product with no app and no open Change. A product's
     * repository is archived, never deleted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param nodeId the {@code node_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID nodeId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, nodeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final UUID nodeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(nodeId, "node_id");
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
                        .addPathSegments("yggdrasil/nodes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "node_id",
                                        Utils.encodePathParam("node_id", nodeId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Rename a node, move it, or change its owner or steward team (the current team must consent
     * and be a member, a holder of <code>GroupUpdate</code> repairs a lost one).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param nodeId the {@code node_id} path parameter
     * @param updateNodeRequest the request body
     * @return the response body
     */
    public YggNodeView update(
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
     * @return the response body
     */
    public YggNodeView update(
            final UUID organizationId,
            final UUID harborId,
            final UUID nodeId,
            final UpdateNodeRequest updateNodeRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, harborId, nodeId, updateNodeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<YggNodeView> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final UUID nodeId,
            final UpdateNodeRequest updateNodeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(nodeId, "node_id");
        Objects.requireNonNull(updateNodeRequest, "body");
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
                        .addPathSegments("yggdrasil/nodes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "node_id",
                                        Utils.encodePathParam("node_id", nodeId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateNodeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(YggNodeView.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<Node> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Node> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateNodeRequest createNodeRequest,
                final RequestOptions requestOptions) {
            return YggdrasilNodes.this
                    .exchangeCreate(organizationId, harborId, createNodeRequest, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<ProgressEvent>> stream(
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
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<ProgressEvent>> stream(
                final UUID organizationId,
                final UUID harborId,
                final CreateStreamRequest createStreamRequest,
                final RequestOptions requestOptions) {
            return YggdrasilNodes.this
                    .exchangeStream(organizationId, harborId, createStreamRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * A node with its owner, where it sits and what is in it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param nodeId the {@code node_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<YggNodeView> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<YggNodeView> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID nodeId,
                final RequestOptions requestOptions) {
            return YggdrasilNodes.this
                    .exchangeRetrieve(organizationId, harborId, nodeId, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a group with nothing in it, or a product with no app and no open Change. A
         * product's repository is archived, never deleted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param nodeId the {@code node_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID nodeId,
                final RequestOptions requestOptions) {
            return YggdrasilNodes.this
                    .exchangeDelete(organizationId, harborId, nodeId, requestOptions)
                    .sendRaw();
        }

        /**
         * Rename a node, move it, or change its owner or steward team (the current team must
         * consent and be a member, a holder of <code>GroupUpdate</code> repairs a lost one).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param nodeId the {@code node_id} path parameter
         * @param updateNodeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<YggNodeView> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<YggNodeView> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID nodeId,
                final UpdateNodeRequest updateNodeRequest,
                final RequestOptions requestOptions) {
            return YggdrasilNodes.this
                    .exchangeUpdate(
                            organizationId, harborId, nodeId, updateNodeRequest, requestOptions)
                    .sendRaw();
        }
    }
}
