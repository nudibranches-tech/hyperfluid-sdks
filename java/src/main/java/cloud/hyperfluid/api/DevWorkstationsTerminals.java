// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.RenameTerminalRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations.terminals} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsTerminals {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsTerminals(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/terminals}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<String> list(final UUID id) {
        return list(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/terminals}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<String> list(final UUID id, final RequestOptions requestOptions) {
        return exchangeList(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<String>> exchangeList(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("terminals")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<String>>() {});
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     */
    public void delete(final UUID id, final String name) {
        delete(id, name, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final UUID id, final String name, final RequestOptions requestOptions) {
        exchangeDelete(id, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID id, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("terminals")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @param renameTerminalRequest the request body
     * @return the response body
     */
    public List<String> update(
            final UUID id, final String name, final RenameTerminalRequest renameTerminalRequest) {
        return update(id, name, renameTerminalRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @param renameTerminalRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<String> update(
            final UUID id,
            final String name,
            final RenameTerminalRequest renameTerminalRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(id, name, renameTerminalRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<String>> exchangeUpdate(
            final UUID id,
            final String name,
            final RenameTerminalRequest renameTerminalRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(renameTerminalRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("terminals")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("PATCH", url)
                .json(renameTerminalRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(new TypeReference<List<String>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/terminals}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<String>> list(final UUID id) {
            return list(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/terminals}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<String>> list(final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsTerminals.this.exchangeList(id, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID id, final String name) {
            return delete(id, name, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID id, final String name, final RequestOptions requestOptions) {
            return DevWorkstationsTerminals.this.exchangeDelete(id, name, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @param renameTerminalRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<List<String>> update(
                final UUID id,
                final String name,
                final RenameTerminalRequest renameTerminalRequest) {
            return update(id, name, renameTerminalRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @param renameTerminalRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<String>> update(
                final UUID id,
                final String name,
                final RenameTerminalRequest renameTerminalRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsTerminals.this
                    .exchangeUpdate(id, name, renameTerminalRequest, requestOptions)
                    .sendRaw();
        }
    }
}
