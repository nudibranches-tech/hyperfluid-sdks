// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AuthorizePreviewResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_preview_proxy} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsPreviewProxy {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsPreviewProxy(HyperfluidHttpClient client) {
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
     * {@code POST /api/dev/workstations/{id}/preview-authorize/{port}}.
     *
     * @param id the {@code id} path parameter
     * @param port the {@code port} path parameter
     * @return the response body
     */
    public AuthorizePreviewResponse authorizePreview(final UUID id, final Integer port) {
        return authorizePreview(id, port, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/preview-authorize/{port}}.
     *
     * @param id the {@code id} path parameter
     * @param port the {@code port} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AuthorizePreviewResponse authorizePreview(
            final UUID id, final Integer port, final RequestOptions requestOptions) {
        return exchangeAuthorizePreview(id, port, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AuthorizePreviewResponse> exchangeAuthorizePreview(
            final UUID id, final Integer port, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(port, "port");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("preview-authorize")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "port",
                                        Utils.encodePathParam("port", port, "simple", false)))
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(AuthorizePreviewResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/dev/workstations/{id}/preview-authorize/{port}}.
         *
         * @param id the {@code id} path parameter
         * @param port the {@code port} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AuthorizePreviewResponse> authorizePreview(
                final UUID id, final Integer port) {
            return authorizePreview(id, port, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/preview-authorize/{port}}.
         *
         * @param id the {@code id} path parameter
         * @param port the {@code port} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AuthorizePreviewResponse> authorizePreview(
                final UUID id, final Integer port, final RequestOptions requestOptions) {
            return DevWorkstationsPreviewProxy.this
                    .exchangeAuthorizePreview(id, port, requestOptions)
                    .sendRaw();
        }
    }
}
