// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateFolderRequest;
import cloud.hyperfluid.models.WorkstationSearchResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_files} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class DevWorkstationsFiles {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final DevWorkstationsFilesFile file;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsFiles(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.file = new DevWorkstationsFilesFile(client);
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
     * The {@code file} operations.
     *
     * @return the operations
     */
    public DevWorkstationsFilesFile file() {
        return file;
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/folder}.
     *
     * @param id the {@code id} path parameter
     * @param createFolderRequest the request body
     */
    public void createFolder(final UUID id, final CreateFolderRequest createFolderRequest) {
        createFolder(id, createFolderRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/folder}.
     *
     * @param id the {@code id} path parameter
     * @param createFolderRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void createFolder(
            final UUID id,
            final CreateFolderRequest createFolderRequest,
            final RequestOptions requestOptions) {
        exchangeCreateFolder(id, createFolderRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreateFolder(
            final UUID id,
            final CreateFolderRequest createFolderRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(createFolderRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/folder")
                        .build();
        return client.call("POST", url)
                .json(createFolderRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Search the text of the files of one clone.
     *
     * <p>One read-exec permit per workstation is held for the whole search; a request waits up to 5
     * s for it before it is answered 429, so a fan-out over several clones queues instead of
     * failing. The clone must still be the registered repository.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @return the response body
     */
    public WorkstationSearchResponse searchWorkstation(final UUID id, final String q) {
        return searchWorkstation(
                id, q, DevWorkstationsFilesSearchWorkstationOptions.none(), RequestOptions.none());
    }

    /**
     * Search the text of the files of one clone.
     *
     * <p>One read-exec permit per workstation is held for the whole search; a request waits up to 5
     * s for it before it is answered 429, so a fan-out over several clones queues instead of
     * failing. The clone must still be the registered repository.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public WorkstationSearchResponse searchWorkstation(
            final UUID id,
            final String q,
            final DevWorkstationsFilesSearchWorkstationOptions options) {
        return searchWorkstation(id, q, options, RequestOptions.none());
    }

    /**
     * Search the text of the files of one clone.
     *
     * <p>One read-exec permit per workstation is held for the whole search; a request waits up to 5
     * s for it before it is answered 429, so a fan-out over several clones queues instead of
     * failing. The clone must still be the registered repository.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WorkstationSearchResponse searchWorkstation(
            final UUID id, final String q, final RequestOptions requestOptions) {
        return searchWorkstation(
                id, q, DevWorkstationsFilesSearchWorkstationOptions.none(), requestOptions);
    }

    /**
     * Search the text of the files of one clone.
     *
     * <p>One read-exec permit per workstation is held for the whole search; a request waits up to 5
     * s for it before it is answered 429, so a fan-out over several clones queues instead of
     * failing. The clone must still be the registered repository.
     *
     * @param id the {@code id} path parameter
     * @param q the {@code q} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WorkstationSearchResponse searchWorkstation(
            final UUID id,
            final String q,
            final DevWorkstationsFilesSearchWorkstationOptions options,
            final RequestOptions requestOptions) {
        return exchangeSearchWorkstation(id, q, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<WorkstationSearchResponse> exchangeSearchWorkstation(
            final UUID id,
            final String q,
            final DevWorkstationsFilesSearchWorkstationOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(q, "q");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/search");
        url.addQueryParameter("q", q);
        String value2 = options.repo().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("repo", value2);
        }
        Boolean value3 = options.regex().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("regex", Utils.serializeQueryParam(value3));
        }
        Boolean value4 = options.caseSensitive().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("case_sensitive", Utils.serializeQueryParam(value4));
        }
        Boolean value5 = options.wholeWord().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("whole_word", Utils.serializeQueryParam(value5));
        }
        String value6 = options.include().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("include", value6);
        }
        String value7 = options.exclude().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("exclude", value7);
        }
        Integer value8 = options.limit().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value8));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "429",
                        "502",
                        "504")
                .options(requestOptions)
                .returning(WorkstationSearchResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code file} operations.
         *
         * @return the operations
         */
        public DevWorkstationsFilesFile.WithRawResponse file() {
            return DevWorkstationsFiles.this.file.withRawResponse();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/folder}.
         *
         * @param id the {@code id} path parameter
         * @param createFolderRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> createFolder(
                final UUID id, final CreateFolderRequest createFolderRequest) {
            return createFolder(id, createFolderRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/folder}.
         *
         * @param id the {@code id} path parameter
         * @param createFolderRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> createFolder(
                final UUID id,
                final CreateFolderRequest createFolderRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsFiles.this
                    .exchangeCreateFolder(id, createFolderRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Search the text of the files of one clone.
         *
         * <p>One read-exec permit per workstation is held for the whole search; a request waits up
         * to 5 s for it before it is answered 429, so a fan-out over several clones queues instead
         * of failing. The clone must still be the registered repository.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationSearchResponse> searchWorkstation(
                final UUID id, final String q) {
            return searchWorkstation(
                    id,
                    q,
                    DevWorkstationsFilesSearchWorkstationOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Search the text of the files of one clone.
         *
         * <p>One read-exec permit per workstation is held for the whole search; a request waits up
         * to 5 s for it before it is answered 429, so a fan-out over several clones queues instead
         * of failing. The clone must still be the registered repository.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationSearchResponse> searchWorkstation(
                final UUID id,
                final String q,
                final DevWorkstationsFilesSearchWorkstationOptions options) {
            return searchWorkstation(id, q, options, RequestOptions.none());
        }

        /**
         * Search the text of the files of one clone.
         *
         * <p>One read-exec permit per workstation is held for the whole search; a request waits up
         * to 5 s for it before it is answered 429, so a fan-out over several clones queues instead
         * of failing. The clone must still be the registered repository.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationSearchResponse> searchWorkstation(
                final UUID id, final String q, final RequestOptions requestOptions) {
            return searchWorkstation(
                    id, q, DevWorkstationsFilesSearchWorkstationOptions.none(), requestOptions);
        }

        /**
         * Search the text of the files of one clone.
         *
         * <p>One read-exec permit per workstation is held for the whole search; a request waits up
         * to 5 s for it before it is answered 429, so a fan-out over several clones queues instead
         * of failing. The clone must still be the registered repository.
         *
         * @param id the {@code id} path parameter
         * @param q the {@code q} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationSearchResponse> searchWorkstation(
                final UUID id,
                final String q,
                final DevWorkstationsFilesSearchWorkstationOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsFiles.this
                    .exchangeSearchWorkstation(id, q, options, requestOptions)
                    .sendRaw();
        }
    }
}
