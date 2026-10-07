// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.GetFakerFieldTypesResponse;

import okhttp3.HttpUrl;

/**
 * The {@code faker_get_field_types} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class FakerGetFieldTypes {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FakerGetFieldTypes(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/data-containers/faker/field-types}.
     *
     * @return the response body
     */
    public GetFakerFieldTypesResponse listDataContainersFakerFieldTypes() {
        return listDataContainersFakerFieldTypes(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/faker/field-types}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public GetFakerFieldTypesResponse listDataContainersFakerFieldTypes(
            final RequestOptions requestOptions) {
        return exchangeListDataContainersFakerFieldTypes(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<GetFakerFieldTypesResponse>
            exchangeListDataContainersFakerFieldTypes(final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers/faker/field-types")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(GetFakerFieldTypesResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-containers/faker/field-types}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<GetFakerFieldTypesResponse> listDataContainersFakerFieldTypes() {
            return listDataContainersFakerFieldTypes(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/faker/field-types}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<GetFakerFieldTypesResponse> listDataContainersFakerFieldTypes(
                final RequestOptions requestOptions) {
            return FakerGetFieldTypes.this
                    .exchangeListDataContainersFakerFieldTypes(requestOptions)
                    .sendRaw();
        }
    }
}
