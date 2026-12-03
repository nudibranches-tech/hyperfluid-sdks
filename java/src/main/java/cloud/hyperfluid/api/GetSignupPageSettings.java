// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.PublicSignupPageSettings;

import okhttp3.HttpUrl;

import java.util.List;

/**
 * The {@code get_signup_page_settings} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class GetSignupPageSettings {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public GetSignupPageSettings(HyperfluidHttpClient client) {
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
     * What the public pages show besides their copy: the partner logos, the background, how the
     * signup form asks each field with the choices it offers, and the environment sizes offered.
     *
     * <p>Unauthenticated: an anonymous visitor reads it before any account exists. It never says
     * which plan backs a size.
     *
     * @return the response body
     */
    public PublicSignupPageSettings listSignupPageSettings() {
        return listSignupPageSettings(RequestOptions.none());
    }

    /**
     * What the public pages show besides their copy: the partner logos, the background, how the
     * signup form asks each field with the choices it offers, and the environment sizes offered.
     *
     * <p>Unauthenticated: an anonymous visitor reads it before any account exists. It never says
     * which plan backs a size.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PublicSignupPageSettings listSignupPageSettings(final RequestOptions requestOptions) {
        return exchangeListSignupPageSettings(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PublicSignupPageSettings> exchangeListSignupPageSettings(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/signup-page-settings").build();
        return client.withSecurity(List.of())
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(PublicSignupPageSettings.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * What the public pages show besides their copy: the partner logos, the background, how the
         * signup form asks each field with the choices it offers, and the environment sizes
         * offered.
         *
         * <p>Unauthenticated: an anonymous visitor reads it before any account exists. It never
         * says which plan backs a size.
         *
         * @return the status, headers and body
         */
        public ApiResponse<PublicSignupPageSettings> listSignupPageSettings() {
            return listSignupPageSettings(RequestOptions.none());
        }

        /**
         * What the public pages show besides their copy: the partner logos, the background, how the
         * signup form asks each field with the choices it offers, and the environment sizes
         * offered.
         *
         * <p>Unauthenticated: an anonymous visitor reads it before any account exists. It never
         * says which plan backs a size.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PublicSignupPageSettings> listSignupPageSettings(
                final RequestOptions requestOptions) {
            return GetSignupPageSettings.this
                    .exchangeListSignupPageSettings(requestOptions)
                    .sendRaw();
        }
    }
}
