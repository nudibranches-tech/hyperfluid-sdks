// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.PublicSignupPageSettings;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code get_signup_page_settings} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class GetSignupPageSettingsAsync {
    private final GetSignupPageSettings sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public GetSignupPageSettingsAsync(GetSignupPageSettings sync) {
        this.sync = sync;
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
     * @return the response body, once received
     */
    public CompletableFuture<PublicSignupPageSettings> listSignupPageSettings() {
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
     * @return the response body, once received
     */
    public CompletableFuture<PublicSignupPageSettings> listSignupPageSettings(
            final RequestOptions requestOptions) {
        return sync.exchangeListSignupPageSettings(requestOptions).sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PublicSignupPageSettings>> listSignupPageSettings() {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PublicSignupPageSettings>> listSignupPageSettings(
                final RequestOptions requestOptions) {
            return sync.exchangeListSignupPageSettings(requestOptions).sendRawAsync();
        }
    }
}
