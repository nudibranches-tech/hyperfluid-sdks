// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AddWorkstationRepositoryResponse;
import cloud.hyperfluid.models.WorkstationRepositoryInput;
import cloud.hyperfluid.models.WorkstationRepositoryResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_repositories} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsRepositories {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsRepositories(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/repositories}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<WorkstationRepositoryResponse> listDevWorkstationRepositories(final UUID id) {
        return listDevWorkstationRepositories(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/repositories}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<WorkstationRepositoryResponse> listDevWorkstationRepositories(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationRepositories(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<WorkstationRepositoryResponse>>
            exchangeListDevWorkstationRepositories(
                    final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("repositories")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<WorkstationRepositoryResponse>>() {});
    }

    /**
     * {@code POST /api/dev/workstations/{id}/repositories}.
     *
     * @param id the {@code id} path parameter
     * @param workstationRepositoryInput the request body
     * @return the response body
     */
    public AddWorkstationRepositoryResponse createDevWorkstationRepository(
            final UUID id, final WorkstationRepositoryInput workstationRepositoryInput) {
        return createDevWorkstationRepository(
                id, workstationRepositoryInput, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/repositories}.
     *
     * @param id the {@code id} path parameter
     * @param workstationRepositoryInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AddWorkstationRepositoryResponse createDevWorkstationRepository(
            final UUID id,
            final WorkstationRepositoryInput workstationRepositoryInput,
            final RequestOptions requestOptions) {
        return exchangeCreateDevWorkstationRepository(
                        id, workstationRepositoryInput, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AddWorkstationRepositoryResponse>
            exchangeCreateDevWorkstationRepository(
                    final UUID id,
                    final WorkstationRepositoryInput workstationRepositoryInput,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(workstationRepositoryInput, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("repositories")
                        .build();
        return client.call("POST", url)
                .json(workstationRepositoryInput)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(AddWorkstationRepositoryResponse.class);
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/repositories/{repo_id}}.
     *
     * @param id the {@code id} path parameter
     * @param repoId the {@code repo_id} path parameter
     */
    public void deleteDevWorkstationRepository(final UUID id, final UUID repoId) {
        deleteDevWorkstationRepository(id, repoId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/repositories/{repo_id}}.
     *
     * @param id the {@code id} path parameter
     * @param repoId the {@code repo_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDevWorkstationRepository(
            final UUID id, final UUID repoId, final RequestOptions requestOptions) {
        exchangeDeleteDevWorkstationRepository(id, repoId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDevWorkstationRepository(
            final UUID id, final UUID repoId, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(repoId, "repo_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("repositories")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "repo_id",
                                        Utils.encodePathParam("repo_id", repoId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/repositories}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationRepositoryResponse>> listDevWorkstationRepositories(
                final UUID id) {
            return listDevWorkstationRepositories(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/repositories}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationRepositoryResponse>> listDevWorkstationRepositories(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsRepositories.this
                    .exchangeListDevWorkstationRepositories(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/repositories}.
         *
         * @param id the {@code id} path parameter
         * @param workstationRepositoryInput the request body
         * @return the status, headers and body
         */
        public ApiResponse<AddWorkstationRepositoryResponse> createDevWorkstationRepository(
                final UUID id, final WorkstationRepositoryInput workstationRepositoryInput) {
            return createDevWorkstationRepository(
                    id, workstationRepositoryInput, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/repositories}.
         *
         * @param id the {@code id} path parameter
         * @param workstationRepositoryInput the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AddWorkstationRepositoryResponse> createDevWorkstationRepository(
                final UUID id,
                final WorkstationRepositoryInput workstationRepositoryInput,
                final RequestOptions requestOptions) {
            return DevWorkstationsRepositories.this
                    .exchangeCreateDevWorkstationRepository(
                            id, workstationRepositoryInput, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/repositories/{repo_id}}.
         *
         * @param id the {@code id} path parameter
         * @param repoId the {@code repo_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevWorkstationRepository(final UUID id, final UUID repoId) {
            return deleteDevWorkstationRepository(id, repoId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/repositories/{repo_id}}.
         *
         * @param id the {@code id} path parameter
         * @param repoId the {@code repo_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevWorkstationRepository(
                final UUID id, final UUID repoId, final RequestOptions requestOptions) {
            return DevWorkstationsRepositories.this
                    .exchangeDeleteDevWorkstationRepository(id, repoId, requestOptions)
                    .sendRaw();
        }
    }
}
