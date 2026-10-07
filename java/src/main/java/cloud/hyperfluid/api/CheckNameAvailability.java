// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CheckNameAvailabilityResponseData;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code check_name_availability} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class CheckNameAvailability {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CheckNameAvailability(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{name}/available}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public CheckNameAvailabilityResponseData checkHarborNameAvailable(
            final UUID organizationId, final String name) {
        return checkHarborNameAvailable(organizationId, name, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{name}/available}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CheckNameAvailabilityResponseData checkHarborNameAvailable(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return exchangeCheckHarborNameAvailable(organizationId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CheckNameAvailabilityResponseData>
            exchangeCheckHarborNameAvailable(
                    final UUID organizationId,
                    final String name,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("harbors")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("available")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(CheckNameAvailabilityResponseData.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{name}/available}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CheckNameAvailabilityResponseData> checkHarborNameAvailable(
                final UUID organizationId, final String name) {
            return checkHarborNameAvailable(organizationId, name, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{name}/available}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CheckNameAvailabilityResponseData> checkHarborNameAvailable(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return CheckNameAvailability.this
                    .exchangeCheckHarborNameAvailable(organizationId, name, requestOptions)
                    .sendRaw();
        }
    }
}
