// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.PublicSignupPageCopy;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code get_signup_page_copy} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class GetSignupPageCopyAsync {
    private final GetSignupPageCopy sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public GetSignupPageCopyAsync(GetSignupPageCopy sync) {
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
     * The platform's copy overrides for the public pages, shaped as i18next resource bundles the
     * SPA merges over its own.
     *
     * <p>Unauthenticated by construction: this is what an anonymous visitor reads before any
     * account exists. It returns nothing but copy a platform admin deliberately published, and an
     * empty object on a deployment that never customised it — in which case the pages render the
     * wording shipped in the bundle, which is also what happens if this call fails.
     *
     * @param locale the {@code locale} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PublicSignupPageCopy> retrieveSignupPageCopy(final String locale) {
        return retrieveSignupPageCopy(locale, RequestOptions.none());
    }

    /**
     * The platform's copy overrides for the public pages, shaped as i18next resource bundles the
     * SPA merges over its own.
     *
     * <p>Unauthenticated by construction: this is what an anonymous visitor reads before any
     * account exists. It returns nothing but copy a platform admin deliberately published, and an
     * empty object on a deployment that never customised it — in which case the pages render the
     * wording shipped in the bundle, which is also what happens if this call fails.
     *
     * @param locale the {@code locale} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PublicSignupPageCopy> retrieveSignupPageCopy(
            final String locale, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSignupPageCopy(locale, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The platform's copy overrides for the public pages, shaped as i18next resource bundles
         * the SPA merges over its own.
         *
         * <p>Unauthenticated by construction: this is what an anonymous visitor reads before any
         * account exists. It returns nothing but copy a platform admin deliberately published, and
         * an empty object on a deployment that never customised it — in which case the pages render
         * the wording shipped in the bundle, which is also what happens if this call fails.
         *
         * @param locale the {@code locale} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PublicSignupPageCopy>> retrieveSignupPageCopy(
                final String locale) {
            return retrieveSignupPageCopy(locale, RequestOptions.none());
        }

        /**
         * The platform's copy overrides for the public pages, shaped as i18next resource bundles
         * the SPA merges over its own.
         *
         * <p>Unauthenticated by construction: this is what an anonymous visitor reads before any
         * account exists. It returns nothing but copy a platform admin deliberately published, and
         * an empty object on a deployment that never customised it — in which case the pages render
         * the wording shipped in the bundle, which is also what happens if this call fails.
         *
         * @param locale the {@code locale} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PublicSignupPageCopy>> retrieveSignupPageCopy(
                final String locale, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSignupPageCopy(locale, requestOptions).sendRawAsync();
        }
    }
}
