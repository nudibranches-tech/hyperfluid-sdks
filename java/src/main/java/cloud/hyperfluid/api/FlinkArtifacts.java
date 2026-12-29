// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.FlinkArtifactResponse;
import cloud.hyperfluid.models.FlinkArtifactsPage;
import cloud.hyperfluid.streaming.Multipart;
import cloud.hyperfluid.streaming.Upload;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code flink_artifacts} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class FlinkArtifacts {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FlinkArtifacts(HyperfluidHttpClient client) {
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

    /** Multipart form fields of {@link #upload}, immutable: build them with {@link #builder()}. */
    public static final class UploadBody {
        private final Upload file;
        private final String name;
        private final String version;

        private UploadBody(Builder builder) {
            this.file = builder.file;
            this.name = builder.name;
            this.version = builder.version;
        }

        /**
         * A builder of the form.
         *
         * @return a new builder
         */
        public static Builder builder() {
            return new Builder();
        }

        /**
         * The jar: at most 256 MiB, a zip with <code>META-INF/MANIFEST.MF</code>.
         *
         * @return the value
         */
        public Upload file() {
            return file;
        }

        /**
         * Lowercase letters, digits, <code>.</code>, <code>_</code> and <code>-</code>.
         *
         * @return the value
         */
        public String name() {
            return name;
        }

        /**
         * The {@code version} field.
         *
         * @return the value
         */
        public String version() {
            return version;
        }

        /** Builds {@link UploadBody}. */
        public static final class Builder {
            private Upload file;
            private String name;
            private String version;

            private Builder() {}

            /**
             * The jar: at most 256 MiB, a zip with <code>META-INF/MANIFEST.MF</code>.
             *
             * @param file the value
             * @return this builder
             */
            public Builder file(Upload file) {
                this.file = file;
                return this;
            }

            /**
             * Lowercase letters, digits, <code>.</code>, <code>_</code> and <code>-</code>.
             *
             * @param name the value
             * @return this builder
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * The {@code version} field.
             *
             * @param version the value
             * @return this builder
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * The form.
             *
             * @return the immutable form
             * @throws IllegalStateException when a required field is not set
             */
            public UploadBody build() {
                Utils.checkRequired(file, "file");
                Utils.checkRequired(name, "name");
                Utils.checkRequired(version, "version");
                return new UploadBody(this);
            }
        }
    }

    /**
     * {@code DELETE /api/v1/flink-artifacts/{artifact_id}}.
     *
     * @param artifactId the {@code artifact_id} path parameter
     */
    public void delete(final UUID artifactId) {
        delete(artifactId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/flink-artifacts/{artifact_id}}.
     *
     * @param artifactId the {@code artifact_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final UUID artifactId, final RequestOptions requestOptions) {
        exchangeDelete(artifactId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID artifactId, final RequestOptions requestOptions) {
        Objects.requireNonNull(artifactId, "artifact_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-artifacts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "artifact_id",
                                        Utils.encodePathParam(
                                                "artifact_id", artifactId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkArtifactsListPage list(final UUID orgId, final UUID harborId) {
        return list(orgId, harborId, FlinkArtifactsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkArtifactsListPage list(
            final UUID orgId, final UUID harborId, final FlinkArtifactsListOptions options) {
        return list(orgId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkArtifactsListPage list(
            final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
        return list(orgId, harborId, FlinkArtifactsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkArtifactsListPage list(
            final UUID orgId,
            final UUID harborId,
            final FlinkArtifactsListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(orgId, harborId, options, requestOptions).send(),
                orgId,
                harborId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<FlinkArtifactsPage> exchangeList(
            final UUID orgId,
            final UUID harborId,
            final FlinkArtifactsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "org_id",
                                        Utils.encodePathParam("org_id", orgId, "simple", false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("flink-artifacts");
        Long value1 = options.page().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.search().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("search", value3);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(FlinkArtifactsPage.class);
    }

    private FlinkArtifactsListPage pageOfList(
            FlinkArtifactsPage response,
            final UUID orgId,
            final UUID harborId,
            final FlinkArtifactsListOptions options,
            final RequestOptions requestOptions) {
        List<FlinkArtifactResponse> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.page().orElse(0L));
        return new FlinkArtifactsListPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        orgId,
                                        harborId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<FlinkArtifactResponse> itemsOfList(FlinkArtifactsPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfList(
            FlinkArtifactsPage response, List<FlinkArtifactResponse> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param body the request body
     * @return the response body
     */
    public FlinkArtifactResponse upload(
            final UUID orgId, final UUID harborId, final FlinkArtifacts.UploadBody body) {
        return upload(orgId, harborId, body, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkArtifactResponse upload(
            final UUID orgId,
            final UUID harborId,
            final FlinkArtifacts.UploadBody body,
            final RequestOptions requestOptions) {
        return exchangeUpload(orgId, harborId, body, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FlinkArtifactResponse> exchangeUpload(
            final UUID orgId,
            final UUID harborId,
            final FlinkArtifacts.UploadBody body,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(body, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "org_id",
                                        Utils.encodePathParam("org_id", orgId, "simple", false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("flink-artifacts")
                        .build();
        return client.call("POST", url)
                .body(
                        new Multipart()
                                .file("file", body.file())
                                .field("name", body.name())
                                .field("version", body.version())
                                .build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "413",
                        "422",
                        "502")
                .options(requestOptions)
                .returning(FlinkArtifactResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/flink-artifacts/{artifact_id}}.
         *
         * @param artifactId the {@code artifact_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID artifactId) {
            return delete(artifactId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/flink-artifacts/{artifact_id}}.
         *
         * @param artifactId the {@code artifact_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID artifactId, final RequestOptions requestOptions) {
            return FlinkArtifacts.this.exchangeDelete(artifactId, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<FlinkArtifactsListPage> list(final UUID orgId, final UUID harborId) {
            return list(orgId, harborId, FlinkArtifactsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<FlinkArtifactsListPage> list(
                final UUID orgId, final UUID harborId, final FlinkArtifactsListOptions options) {
            return list(orgId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<FlinkArtifactsListPage> list(
                final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
            return list(orgId, harborId, FlinkArtifactsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<FlinkArtifactsListPage> list(
                final UUID orgId,
                final UUID harborId,
                final FlinkArtifactsListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<FlinkArtifactsPage> response =
                    exchangeList(orgId, harborId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), orgId, harborId, options, requestOptions));
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param body the request body
         * @return the status, headers and body
         */
        public ApiResponse<FlinkArtifactResponse> upload(
                final UUID orgId, final UUID harborId, final FlinkArtifacts.UploadBody body) {
            return upload(orgId, harborId, body, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param body the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkArtifactResponse> upload(
                final UUID orgId,
                final UUID harborId,
                final FlinkArtifacts.UploadBody body,
                final RequestOptions requestOptions) {
            return FlinkArtifacts.this
                    .exchangeUpload(orgId, harborId, body, requestOptions)
                    .sendRaw();
        }
    }
}
