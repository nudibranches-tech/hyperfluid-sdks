// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ScmBranch;
import cloud.hyperfluid.models.ScmRepository;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_scm} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class DevWorkstationsScm {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsScm(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/scm/{secret_id}/branches}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param repo the {@code repo} required parameter
     * @return the response body
     */
    public List<ScmBranch> listDevScmBranches(final UUID secretId, final String repo) {
        return listDevScmBranches(secretId, repo, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/scm/{secret_id}/branches}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param repo the {@code repo} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ScmBranch> listDevScmBranches(
            final UUID secretId, final String repo, final RequestOptions requestOptions) {
        return exchangeListDevScmBranches(secretId, repo, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ScmBranch>> exchangeListDevScmBranches(
            final UUID secretId, final String repo, final RequestOptions requestOptions) {
        Objects.requireNonNull(secretId, "secret_id");
        Objects.requireNonNull(repo, "repo");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/scm")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "secret_id",
                                        Utils.encodePathParam(
                                                "secret_id", secretId, "simple", false)))
                        .addPathSegments("branches");
        url.addQueryParameter("repo", repo);
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "429",
                        "500",
                        "502")
                .options(requestOptions)
                .returning(new TypeReference<List<ScmBranch>>() {});
    }

    /**
     * {@code GET /api/dev/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @return the response body
     */
    public List<ScmRepository> listDevScmRepositories(final UUID secretId) {
        return listDevScmRepositories(
                secretId,
                DevWorkstationsScmListDevScmRepositoriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<ScmRepository> listDevScmRepositories(
            final UUID secretId, final DevWorkstationsScmListDevScmRepositoriesOptions options) {
        return listDevScmRepositories(secretId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ScmRepository> listDevScmRepositories(
            final UUID secretId, final RequestOptions requestOptions) {
        return listDevScmRepositories(
                secretId, DevWorkstationsScmListDevScmRepositoriesOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/dev/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ScmRepository> listDevScmRepositories(
            final UUID secretId,
            final DevWorkstationsScmListDevScmRepositoriesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDevScmRepositories(secretId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ScmRepository>> exchangeListDevScmRepositories(
            final UUID secretId,
            final DevWorkstationsScmListDevScmRepositoriesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(secretId, "secret_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/scm")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "secret_id",
                                        Utils.encodePathParam(
                                                "secret_id", secretId, "simple", false)))
                        .addPathSegments("repositories");
        String value1 = options.q().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("q", value1);
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "429",
                        "500",
                        "502")
                .options(requestOptions)
                .returning(new TypeReference<List<ScmRepository>>() {});
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/branches}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param repo the {@code repo} required parameter
     * @return the response body
     */
    public List<ScmBranch> listScmBranches(final UUID secretId, final String repo) {
        return listScmBranches(secretId, repo, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/branches}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param repo the {@code repo} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ScmBranch> listScmBranches(
            final UUID secretId, final String repo, final RequestOptions requestOptions) {
        return exchangeListScmBranches(secretId, repo, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ScmBranch>> exchangeListScmBranches(
            final UUID secretId, final String repo, final RequestOptions requestOptions) {
        Objects.requireNonNull(secretId, "secret_id");
        Objects.requireNonNull(repo, "repo");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/scm")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "secret_id",
                                        Utils.encodePathParam(
                                                "secret_id", secretId, "simple", false)))
                        .addPathSegments("branches");
        url.addQueryParameter("repo", repo);
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "429",
                        "500",
                        "502")
                .options(requestOptions)
                .returning(new TypeReference<List<ScmBranch>>() {});
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @return the response body
     */
    public List<ScmRepository> listScmRepositories(final UUID secretId) {
        return listScmRepositories(
                secretId,
                DevWorkstationsScmListScmRepositoriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<ScmRepository> listScmRepositories(
            final UUID secretId, final DevWorkstationsScmListScmRepositoriesOptions options) {
        return listScmRepositories(secretId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ScmRepository> listScmRepositories(
            final UUID secretId, final RequestOptions requestOptions) {
        return listScmRepositories(
                secretId, DevWorkstationsScmListScmRepositoriesOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/scm/{secret_id}/repositories}.
     *
     * @param secretId the {@code secret_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ScmRepository> listScmRepositories(
            final UUID secretId,
            final DevWorkstationsScmListScmRepositoriesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListScmRepositories(secretId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ScmRepository>> exchangeListScmRepositories(
            final UUID secretId,
            final DevWorkstationsScmListScmRepositoriesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(secretId, "secret_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/scm")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "secret_id",
                                        Utils.encodePathParam(
                                                "secret_id", secretId, "simple", false)))
                        .addPathSegments("repositories");
        String value1 = options.q().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("q", value1);
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "429",
                        "500",
                        "502")
                .options(requestOptions)
                .returning(new TypeReference<List<ScmRepository>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/scm/{secret_id}/branches}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param repo the {@code repo} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmBranch>> listDevScmBranches(
                final UUID secretId, final String repo) {
            return listDevScmBranches(secretId, repo, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/scm/{secret_id}/branches}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param repo the {@code repo} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmBranch>> listDevScmBranches(
                final UUID secretId, final String repo, final RequestOptions requestOptions) {
            return DevWorkstationsScm.this
                    .exchangeListDevScmBranches(secretId, repo, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmRepository>> listDevScmRepositories(final UUID secretId) {
            return listDevScmRepositories(
                    secretId,
                    DevWorkstationsScmListDevScmRepositoriesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmRepository>> listDevScmRepositories(
                final UUID secretId,
                final DevWorkstationsScmListDevScmRepositoriesOptions options) {
            return listDevScmRepositories(secretId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmRepository>> listDevScmRepositories(
                final UUID secretId, final RequestOptions requestOptions) {
            return listDevScmRepositories(
                    secretId,
                    DevWorkstationsScmListDevScmRepositoriesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmRepository>> listDevScmRepositories(
                final UUID secretId,
                final DevWorkstationsScmListDevScmRepositoriesOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsScm.this
                    .exchangeListDevScmRepositories(secretId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/branches}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param repo the {@code repo} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmBranch>> listScmBranches(
                final UUID secretId, final String repo) {
            return listScmBranches(secretId, repo, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/branches}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param repo the {@code repo} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmBranch>> listScmBranches(
                final UUID secretId, final String repo, final RequestOptions requestOptions) {
            return DevWorkstationsScm.this
                    .exchangeListScmBranches(secretId, repo, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmRepository>> listScmRepositories(final UUID secretId) {
            return listScmRepositories(
                    secretId,
                    DevWorkstationsScmListScmRepositoriesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmRepository>> listScmRepositories(
                final UUID secretId, final DevWorkstationsScmListScmRepositoriesOptions options) {
            return listScmRepositories(secretId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmRepository>> listScmRepositories(
                final UUID secretId, final RequestOptions requestOptions) {
            return listScmRepositories(
                    secretId, DevWorkstationsScmListScmRepositoriesOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/scm/{secret_id}/repositories}.
         *
         * @param secretId the {@code secret_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ScmRepository>> listScmRepositories(
                final UUID secretId,
                final DevWorkstationsScmListScmRepositoriesOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsScm.this
                    .exchangeListScmRepositories(secretId, options, requestOptions)
                    .sendRaw();
        }
    }
}
