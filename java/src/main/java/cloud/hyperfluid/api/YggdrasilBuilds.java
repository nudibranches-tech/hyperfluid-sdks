// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.BuildDetail;
import cloud.hyperfluid.models.BuildLogView;
import cloud.hyperfluid.models.CaptureSummary;
import cloud.hyperfluid.streaming.BinaryResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.builds} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class YggdrasilBuilds {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilBuilds(HyperfluidHttpClient client) {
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
     * A Build: its status, images and tests, each test bound to the Spec items its name proves
     * (read through the Spec at the built commit), those items' text, and the size of its kept log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @return the response body
     */
    public BuildDetail retrieve(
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
     * @return the response body
     */
    public BuildDetail retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, buildId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BuildDetail> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(buildId, "build_id");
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
                        .addPathSegments("yggdrasil/builds")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "build_id",
                                        Utils.encodePathParam(
                                                "build_id", buildId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(BuildDetail.class);
    }

    /**
     * "Capture again": renders the image a Build built, building nothing.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @return the response body
     */
    public CaptureSummary capture(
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
     * @return the response body
     */
    public CaptureSummary capture(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final RequestOptions requestOptions) {
        return exchangeCapture(organizationId, harborId, buildId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CaptureSummary> exchangeCapture(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(buildId, "build_id");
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
                        .addPathSegments("yggdrasil/builds")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "build_id",
                                        Utils.encodePathParam(
                                                "build_id", buildId, "simple", false)))
                        .addPathSegments("capture")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "503")
                .options(requestOptions)
                .returning(CaptureSummary.class);
    }

    /**
     * Lines of a Build's log as the console keeps it (the image job's output, then the tests'), so
     * the log reads in the console.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param buildId the {@code build_id} path parameter
     * @return the response body
     */
    public BuildLogView retrieveLog(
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
     * @return the response body
     */
    public BuildLogView retrieveLog(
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
     * @return the response body
     */
    public BuildLogView retrieveLog(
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
     * @return the response body
     */
    public BuildLogView retrieveLog(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final YggdrasilBuildsRetrieveLogOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveLog(organizationId, harborId, buildId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BuildLogView> exchangeRetrieveLog(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final YggdrasilBuildsRetrieveLogOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(buildId, "build_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("yggdrasil/builds")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "build_id",
                                        Utils.encodePathParam(
                                                "build_id", buildId, "simple", false)))
                        .addPathSegments("log");
        Integer value1 = options.from().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value1));
        }
        Integer value2 = options.to().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(BuildLogView.class);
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveRender(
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveRender(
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveRender(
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveRender(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final String screen,
            final String state,
            final String file,
            final YggdrasilBuildsRetrieveRenderOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveRender(
                        organizationId,
                        harborId,
                        buildId,
                        screen,
                        state,
                        file,
                        options,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BinaryResponse> exchangeRetrieveRender(
            final UUID organizationId,
            final UUID harborId,
            final UUID buildId,
            final String screen,
            final String state,
            final String file,
            final YggdrasilBuildsRetrieveRenderOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(buildId, "build_id");
        Objects.requireNonNull(screen, "screen");
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(file, "file");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("yggdrasil/builds")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "build_id",
                                        Utils.encodePathParam(
                                                "build_id", buildId, "simple", false)))
                        .addPathSegments("renders")
                        .addPathSegment(Utils.pathSegment("screen", screen))
                        .addPathSegment(Utils.pathSegment("state", state))
                        .addPathSegment(Utils.pathSegment("file", file));
        String value1 = options.v().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("v", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningBinary();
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
         * @return the status, headers and body
         */
        public ApiResponse<BuildDetail> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<BuildDetail> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final RequestOptions requestOptions) {
            return YggdrasilBuilds.this
                    .exchangeRetrieve(organizationId, harborId, buildId, requestOptions)
                    .sendRaw();
        }

        /**
         * "Capture again": renders the image a Build built, building nothing.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CaptureSummary> capture(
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
         * @return the status, headers and body
         */
        public ApiResponse<CaptureSummary> capture(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final RequestOptions requestOptions) {
            return YggdrasilBuilds.this
                    .exchangeCapture(organizationId, harborId, buildId, requestOptions)
                    .sendRaw();
        }

        /**
         * Lines of a Build's log as the console keeps it (the image job's output, then the tests'),
         * so the log reads in the console.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param buildId the {@code build_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BuildLogView> retrieveLog(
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
         * @return the status, headers and body
         */
        public ApiResponse<BuildLogView> retrieveLog(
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
         * @return the status, headers and body
         */
        public ApiResponse<BuildLogView> retrieveLog(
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
         * @return the status, headers and body
         */
        public ApiResponse<BuildLogView> retrieveLog(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final YggdrasilBuildsRetrieveLogOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilBuilds.this
                    .exchangeRetrieveLog(organizationId, harborId, buildId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrieveRender(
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrieveRender(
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrieveRender(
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrieveRender(
                final UUID organizationId,
                final UUID harborId,
                final UUID buildId,
                final String screen,
                final String state,
                final String file,
                final YggdrasilBuildsRetrieveRenderOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilBuilds.this
                    .exchangeRetrieveRender(
                            organizationId,
                            harborId,
                            buildId,
                            screen,
                            state,
                            file,
                            options,
                            requestOptions)
                    .sendRaw();
        }
    }
}
