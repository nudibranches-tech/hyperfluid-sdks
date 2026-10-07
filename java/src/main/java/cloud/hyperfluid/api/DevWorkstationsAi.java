// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AiEditRequest;
import cloud.hyperfluid.models.AiEditResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_ai} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class DevWorkstationsAi {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsAi(HyperfluidHttpClient client) {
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
     * {@code POST /api/dev/workstations/{id}/ai/edit}.
     *
     * @param id the {@code id} path parameter
     * @param aiEditRequest the request body
     * @return the response body
     */
    public AiEditResponse editDevWorkstation(final UUID id, final AiEditRequest aiEditRequest) {
        return editDevWorkstation(id, aiEditRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/ai/edit}.
     *
     * @param id the {@code id} path parameter
     * @param aiEditRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiEditResponse editDevWorkstation(
            final UUID id, final AiEditRequest aiEditRequest, final RequestOptions requestOptions) {
        return exchangeEditDevWorkstation(id, aiEditRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiEditResponse> exchangeEditDevWorkstation(
            final UUID id, final AiEditRequest aiEditRequest, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(aiEditRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("ai/edit")
                        .build();
        return client.call("POST", url)
                .json(aiEditRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(AiEditResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/dev/workstations/{id}/ai/edit}.
         *
         * @param id the {@code id} path parameter
         * @param aiEditRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<AiEditResponse> editDevWorkstation(
                final UUID id, final AiEditRequest aiEditRequest) {
            return editDevWorkstation(id, aiEditRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/ai/edit}.
         *
         * @param id the {@code id} path parameter
         * @param aiEditRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiEditResponse> editDevWorkstation(
                final UUID id,
                final AiEditRequest aiEditRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAi.this
                    .exchangeEditDevWorkstation(id, aiEditRequest, requestOptions)
                    .sendRaw();
        }
    }
}
