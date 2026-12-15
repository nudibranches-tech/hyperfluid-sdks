// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.BuildDetail;
import cloud.hyperfluid.models.BuildLogView;
import cloud.hyperfluid.models.CaptureSummary;
import cloud.hyperfluid.streaming.BinaryResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.builds} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilBuildsAsync {
    private final YggdrasilBuilds sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilBuildsAsync(YggdrasilBuilds sync) {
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
     * A Build: its status, images and tests, each test bound to the Spec items its name proves
     * (read through the Spec at the built commit), those items' text, and the size of its kept log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BuildDetail> retrieve(
            final UUID organizationId, final UUID harborId, final UUID buildId) {
        return retrieve(organizationId, harborId, buildId, RequestOptions.none());
    }

    /**
     * A Build: its status, images and tests, each test bound to the Spec items its name proves
     * (read through the Spec at the built commit), those items' text, and the size of its kept log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BuildDetail> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, buildId, requestOptions).sendAsync();
    }

    /**
     * "Capture again": renders the image a Build built, building nothing.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CaptureSummary> capture(
            final UUID organizationId, final UUID harborId, final UUID buildId) {
        return capture(organizationId, harborId, buildId, RequestOptions.none());
    }

    /**
     * "Capture again": renders the image a Build built, building nothing.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CaptureSummary> capture(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final RequestOptions requestOptions) {
        return sync.exchangeCapture(organizationId, harborId, buildId, requestOptions).sendAsync();
    }

    /**
     * Lines of a Build's log as the console keeps it (the image job's output, then the tests'), so
     * the log reads in the console.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BuildLogView> retrieveLog(
            final UUID organizationId, final UUID harborId, final UUID buildId) {
        return retrieveLog(
                organizationId,
                harborId,
                buildId,
                YggdrasilBuildsRetrieveLogOptions.none(),
                RequestOptions.none());
    }

    /**
     * Lines of a Build's log as the console keeps it (the image job's output, then the tests'), so
     * the log reads in the console.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<BuildLogView> retrieveLog(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final YggdrasilBuildsRetrieveLogOptions options) {
        return retrieveLog(organizationId, harborId, buildId, options, RequestOptions.none());
    }

    /**
     * Lines of a Build's log as the console keeps it (the image job's output, then the tests'), so
     * the log reads in the console.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BuildLogView> retrieveLog(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final RequestOptions requestOptions) {
        return retrieveLog(
                organizationId,
                harborId,
                buildId,
                YggdrasilBuildsRetrieveLogOptions.none(),
                requestOptions);
    }

    /**
     * Lines of a Build's log as the console keeps it (the image job's output, then the tests'), so
     * the log reads in the console.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BuildLogView> retrieveLog(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final YggdrasilBuildsRetrieveLogOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveLog(organizationId, harborId, buildId, options, requestOptions)
                .sendAsync();
    }

    /**
     * One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as
     * text. A render is never generated on read, and a Build's renders never change, so the answer
     * is cached for good (the Design tab adds <code>?v=&lt;dom hash&gt;</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @param screen the {@code screen} path parameter
     * @param state the {@code state} path parameter
     * @param file the {@code file} path parameter
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> retrieveRender(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final String screen,
            final String state,
            final String file) {
        return retrieveRender(
                organizationId,
                harborId,
                buildId,
                screen,
                state,
                file,
                YggdrasilBuildsRetrieveRenderOptions.none(),
                RequestOptions.none());
    }

    /**
     * One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as
     * text. A render is never generated on read, and a Build's renders never change, so the answer
     * is cached for good (the Design tab adds <code>?v=&lt;dom hash&gt;</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @param screen the {@code screen} path parameter
     * @param state the {@code state} path parameter
     * @param file the {@code file} path parameter
     * @param options the optional parameters
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> retrieveRender(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final String screen,
            final String state,
            final String file,
            final YggdrasilBuildsRetrieveRenderOptions options) {
        return retrieveRender(
                organizationId,
                harborId,
                buildId,
                screen,
                state,
                file,
                options,
                RequestOptions.none());
    }

    /**
     * One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as
     * text. A render is never generated on read, and a Build's renders never change, so the answer
     * is cached for good (the Design tab adds <code>?v=&lt;dom hash&gt;</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @param screen the {@code screen} path parameter
     * @param state the {@code state} path parameter
     * @param file the {@code file} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> retrieveRender(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final String screen,
            final String state,
            final String file,
            final RequestOptions requestOptions) {
        return retrieveRender(
                organizationId,
                harborId,
                buildId,
                screen,
                state,
                file,
                YggdrasilBuildsRetrieveRenderOptions.none(),
                requestOptions);
    }

    /**
     * One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as
     * text. A render is never generated on read, and a Build's renders never change, so the answer
     * is cached for good (the Design tab adds <code>?v=&lt;dom hash&gt;</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @param screen the {@code screen} path parameter
     * @param state the {@code state} path parameter
     * @param file the {@code file} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> retrieveRender(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final String screen,
            final String state,
            final String file,
            final YggdrasilBuildsRetrieveRenderOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveRender(
                        organizationId,
                        harborId,
                        buildId,
                        screen,
                        state,
                        file,
                        options,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * A Build: its status, images and tests, each test bound to the Spec items its name proves
         * (read through the Spec at the built commit), those items' text, and the size of its kept
         * log.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuildDetail>> retrieve(
                final UUID organizationId, final UUID harborId, final UUID buildId) {
            return retrieve(organizationId, harborId, buildId, RequestOptions.none());
        }

        /**
         * A Build: its status, images and tests, each test bound to the Spec items its name proves
         * (read through the Spec at the built commit), those items' text, and the size of its kept
         * log.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuildDetail>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, buildId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * "Capture again": renders the image a Build built, building nothing.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CaptureSummary>> capture(
                final UUID organizationId, final UUID harborId, final UUID buildId) {
            return capture(organizationId, harborId, buildId, RequestOptions.none());
        }

        /**
         * "Capture again": renders the image a Build built, building nothing.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CaptureSummary>> capture(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final RequestOptions requestOptions) {
            return sync.exchangeCapture(organizationId, harborId, buildId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Lines of a Build's log as the console keeps it (the image job's output, then the tests'),
         * so the log reads in the console.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuildLogView>> retrieveLog(
                final UUID organizationId, final UUID harborId, final UUID buildId) {
            return retrieveLog(
                    organizationId,
                    harborId,
                    buildId,
                    YggdrasilBuildsRetrieveLogOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Lines of a Build's log as the console keeps it (the image job's output, then the tests'),
         * so the log reads in the console.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuildLogView>> retrieveLog(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final YggdrasilBuildsRetrieveLogOptions options) {
            return retrieveLog(organizationId, harborId, buildId, options, RequestOptions.none());
        }

        /**
         * Lines of a Build's log as the console keeps it (the image job's output, then the tests'),
         * so the log reads in the console.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuildLogView>> retrieveLog(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final RequestOptions requestOptions) {
            return retrieveLog(
                    organizationId,
                    harborId,
                    buildId,
                    YggdrasilBuildsRetrieveLogOptions.none(),
                    requestOptions);
        }

        /**
         * Lines of a Build's log as the console keeps it (the image job's output, then the tests'),
         * so the log reads in the console.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuildLogView>> retrieveLog(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final YggdrasilBuildsRetrieveLogOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveLog(
                            organizationId, harborId, buildId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as
         * text. A render is never generated on read, and a Build's renders never change, so the
         * answer is cached for good (the Design tab adds <code>?v=&lt;dom hash&gt;</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @param screen the {@code screen} path parameter
         * @param state the {@code state} path parameter
         * @param file the {@code file} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> retrieveRender(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final String screen,
                final String state,
                final String file) {
            return retrieveRender(
                    organizationId,
                    harborId,
                    buildId,
                    screen,
                    state,
                    file,
                    YggdrasilBuildsRetrieveRenderOptions.none(),
                    RequestOptions.none());
        }

        /**
         * One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as
         * text. A render is never generated on read, and a Build's renders never change, so the
         * answer is cached for good (the Design tab adds <code>?v=&lt;dom hash&gt;</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @param screen the {@code screen} path parameter
         * @param state the {@code state} path parameter
         * @param file the {@code file} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> retrieveRender(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final String screen,
                final String state,
                final String file,
                final YggdrasilBuildsRetrieveRenderOptions options) {
            return retrieveRender(
                    organizationId,
                    harborId,
                    buildId,
                    screen,
                    state,
                    file,
                    options,
                    RequestOptions.none());
        }

        /**
         * One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as
         * text. A render is never generated on read, and a Build's renders never change, so the
         * answer is cached for good (the Design tab adds <code>?v=&lt;dom hash&gt;</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @param screen the {@code screen} path parameter
         * @param state the {@code state} path parameter
         * @param file the {@code file} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> retrieveRender(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final String screen,
                final String state,
                final String file,
                final RequestOptions requestOptions) {
            return retrieveRender(
                    organizationId,
                    harborId,
                    buildId,
                    screen,
                    state,
                    file,
                    YggdrasilBuildsRetrieveRenderOptions.none(),
                    requestOptions);
        }

        /**
         * One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as
         * text. A render is never generated on read, and a Build's renders never change, so the
         * answer is cached for good (the Design tab adds <code>?v=&lt;dom hash&gt;</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @param screen the {@code screen} path parameter
         * @param state the {@code state} path parameter
         * @param file the {@code file} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> retrieveRender(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final String screen,
                final String state,
                final String file,
                final YggdrasilBuildsRetrieveRenderOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveRender(
                            organizationId,
                            harborId,
                            buildId,
                            screen,
                            state,
                            file,
                            options,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
