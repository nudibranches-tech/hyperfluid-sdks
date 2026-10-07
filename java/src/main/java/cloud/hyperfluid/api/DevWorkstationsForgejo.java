// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ForgejoRepoEntry;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_forgejo} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsForgejo {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsForgejo(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<ForgejoRepoEntry> listDevForgejoRepositories(final UUID harborId) {
        return listDevForgejoRepositories(
                harborId,
                DevWorkstationsForgejoListDevForgejoRepositoriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<ForgejoRepoEntry> listDevForgejoRepositories(
            final UUID harborId,
            final DevWorkstationsForgejoListDevForgejoRepositoriesOptions options) {
        return listDevForgejoRepositories(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ForgejoRepoEntry> listDevForgejoRepositories(
            final UUID harborId, final RequestOptions requestOptions) {
        return listDevForgejoRepositories(
                harborId,
                DevWorkstationsForgejoListDevForgejoRepositoriesOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ForgejoRepoEntry> listDevForgejoRepositories(
            final UUID harborId,
            final DevWorkstationsForgejoListDevForgejoRepositoriesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDevForgejoRepositories(harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ForgejoRepoEntry>> exchangeListDevForgejoRepositories(
            final UUID harborId,
            final DevWorkstationsForgejoListDevForgejoRepositoriesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/forgejo")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("repositories");
        String value1 = options.q().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("q", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<ForgejoRepoEntry>>() {});
    }

    /**
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param owner the {@code owner} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public List<String> listDevForgejoRepositoryBranches(
            final UUID harborId, final String owner, final String name) {
        return listDevForgejoRepositoryBranches(harborId, owner, name, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param owner the {@code owner} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<String> listDevForgejoRepositoryBranches(
            final UUID harborId,
            final String owner,
            final String name,
            final RequestOptions requestOptions) {
        return exchangeListDevForgejoRepositoryBranches(harborId, owner, name, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<String>> exchangeListDevForgejoRepositoryBranches(
            final UUID harborId,
            final String owner,
            final String name,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(owner, "owner");
        Objects.requireNonNull(name, "name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/forgejo")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("repositories")
                        .addPathSegment(Utils.pathSegment("owner", owner))
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("branches")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<String>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ForgejoRepoEntry>> listDevForgejoRepositories(final UUID harborId) {
            return listDevForgejoRepositories(
                    harborId,
                    DevWorkstationsForgejoListDevForgejoRepositoriesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<ForgejoRepoEntry>> listDevForgejoRepositories(
                final UUID harborId,
                final DevWorkstationsForgejoListDevForgejoRepositoriesOptions options) {
            return listDevForgejoRepositories(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ForgejoRepoEntry>> listDevForgejoRepositories(
                final UUID harborId, final RequestOptions requestOptions) {
            return listDevForgejoRepositories(
                    harborId,
                    DevWorkstationsForgejoListDevForgejoRepositoriesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ForgejoRepoEntry>> listDevForgejoRepositories(
                final UUID harborId,
                final DevWorkstationsForgejoListDevForgejoRepositoriesOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsForgejo.this
                    .exchangeListDevForgejoRepositories(harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param owner the {@code owner} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<String>> listDevForgejoRepositoryBranches(
                final UUID harborId, final String owner, final String name) {
            return listDevForgejoRepositoryBranches(harborId, owner, name, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param owner the {@code owner} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<String>> listDevForgejoRepositoryBranches(
                final UUID harborId,
                final String owner,
                final String name,
                final RequestOptions requestOptions) {
            return DevWorkstationsForgejo.this
                    .exchangeListDevForgejoRepositoryBranches(harborId, owner, name, requestOptions)
                    .sendRaw();
        }
    }
}
