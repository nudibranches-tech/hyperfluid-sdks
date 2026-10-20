// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AtlasEntry;
import cloud.hyperfluid.models.AtlasProcedureRevision;
import cloud.hyperfluid.models.AtlasSaveEntry;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code atlas.entries} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class AtlasEntries {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AtlasEntries(HyperfluidHttpClient client) {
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
     * {@code PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param atlasSaveEntry the request body
     * @return the response body
     */
    public AtlasEntry update(
            final UUID organizationId, final UUID entryId, final AtlasSaveEntry atlasSaveEntry) {
        return update(organizationId, entryId, atlasSaveEntry, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param atlasSaveEntry the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AtlasEntry update(
            final UUID organizationId,
            final UUID entryId,
            final AtlasSaveEntry atlasSaveEntry,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, entryId, atlasSaveEntry, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AtlasEntry> exchangeUpdate(
            final UUID organizationId,
            final UUID entryId,
            final AtlasSaveEntry atlasSaveEntry,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(entryId, "entry_id");
        Objects.requireNonNull(atlasSaveEntry, "body");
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
                        .addPathSegments("docs/entries")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "entry_id",
                                        Utils.encodePathParam(
                                                "entry_id", entryId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(atlasSaveEntry)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409")
                .options(requestOptions)
                .returning(AtlasEntry.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param revision the {@code revision} required parameter
     */
    public void delete(final UUID organizationId, final UUID entryId, final Long revision) {
        delete(organizationId, entryId, revision, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param revision the {@code revision} required parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID entryId,
            final Long revision,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, entryId, revision, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID entryId,
            final Long revision,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(entryId, "entry_id");
        Objects.requireNonNull(revision, "revision");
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
                        .addPathSegments("docs/entries")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "entry_id",
                                        Utils.encodePathParam(
                                                "entry_id", entryId, "simple", false)));
        url.addQueryParameter("revision", Utils.serializeQueryParam(revision));
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @return the response body
     */
    public List<AtlasProcedureRevision> listHistory(final UUID organizationId, final UUID entryId) {
        return listHistory(
                organizationId,
                entryId,
                AtlasEntriesListHistoryOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<AtlasProcedureRevision> listHistory(
            final UUID organizationId,
            final UUID entryId,
            final AtlasEntriesListHistoryOptions options) {
        return listHistory(organizationId, entryId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AtlasProcedureRevision> listHistory(
            final UUID organizationId, final UUID entryId, final RequestOptions requestOptions) {
        return listHistory(
                organizationId, entryId, AtlasEntriesListHistoryOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param entryId the {@code entry_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AtlasProcedureRevision> listHistory(
            final UUID organizationId,
            final UUID entryId,
            final AtlasEntriesListHistoryOptions options,
            final RequestOptions requestOptions) {
        return exchangeListHistory(organizationId, entryId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AtlasProcedureRevision>> exchangeListHistory(
            final UUID organizationId,
            final UUID entryId,
            final AtlasEntriesListHistoryOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(entryId, "entry_id");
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
                        .addPathSegments("docs/entries")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "entry_id",
                                        Utils.encodePathParam(
                                                "entry_id", entryId, "simple", false)))
                        .addPathSegments("history");
        Long value1 = options.before().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("before", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<AtlasProcedureRevision>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param atlasSaveEntry the request body
         * @return the status, headers and body
         */
        public ApiResponse<AtlasEntry> update(
                final UUID organizationId,
                final UUID entryId,
                final AtlasSaveEntry atlasSaveEntry) {
            return update(organizationId, entryId, atlasSaveEntry, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param atlasSaveEntry the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AtlasEntry> update(
                final UUID organizationId,
                final UUID entryId,
                final AtlasSaveEntry atlasSaveEntry,
                final RequestOptions requestOptions) {
            return AtlasEntries.this
                    .exchangeUpdate(organizationId, entryId, atlasSaveEntry, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param revision the {@code revision} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID entryId, final Long revision) {
            return delete(organizationId, entryId, revision, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param revision the {@code revision} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID entryId,
                final Long revision,
                final RequestOptions requestOptions) {
            return AtlasEntries.this
                    .exchangeDelete(organizationId, entryId, revision, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AtlasProcedureRevision>> listHistory(
                final UUID organizationId, final UUID entryId) {
            return listHistory(
                    organizationId,
                    entryId,
                    AtlasEntriesListHistoryOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<AtlasProcedureRevision>> listHistory(
                final UUID organizationId,
                final UUID entryId,
                final AtlasEntriesListHistoryOptions options) {
            return listHistory(organizationId, entryId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AtlasProcedureRevision>> listHistory(
                final UUID organizationId,
                final UUID entryId,
                final RequestOptions requestOptions) {
            return listHistory(
                    organizationId, entryId, AtlasEntriesListHistoryOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param entryId the {@code entry_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AtlasProcedureRevision>> listHistory(
                final UUID organizationId,
                final UUID entryId,
                final AtlasEntriesListHistoryOptions options,
                final RequestOptions requestOptions) {
            return AtlasEntries.this
                    .exchangeListHistory(organizationId, entryId, options, requestOptions)
                    .sendRaw();
        }
    }
}
