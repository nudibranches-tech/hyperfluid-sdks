// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PublicSignupPageCopy;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code get_signup_page_copy} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class GetSignupPageCopy {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public GetSignupPageCopy(HyperfluidHttpClient client) {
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
     * The platform's copy overrides for the public pages, shaped as i18next resource bundles the
     * SPA merges over its own.
     *
     * <p>Unauthenticated by construction: this is what an anonymous visitor reads before any
     * account exists. It returns nothing but copy a platform admin deliberately published, and an
     * empty object on a deployment that never customised it — in which case the pages render the
     * wording shipped in the bundle, which is also what happens if this call fails.
     *
     * @param locale the {@code locale} path parameter
     * @return the response body
     */
    public PublicSignupPageCopy retrieveSignupPageCopy(final String locale) {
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
     * @return the response body
     */
    public PublicSignupPageCopy retrieveSignupPageCopy(
            final String locale, final RequestOptions requestOptions) {
        return exchangeRetrieveSignupPageCopy(locale, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PublicSignupPageCopy> exchangeRetrieveSignupPageCopy(
            final String locale, final RequestOptions requestOptions) {
        Objects.requireNonNull(locale, "locale");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/signup-page-copy")
                        .addPathSegment(Utils.pathSegment("locale", locale))
                        .build();
        return client.withSecurity(List.of())
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(PublicSignupPageCopy.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<PublicSignupPageCopy> retrieveSignupPageCopy(final String locale) {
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
         * @return the status, headers and body
         */
        public ApiResponse<PublicSignupPageCopy> retrieveSignupPageCopy(
                final String locale, final RequestOptions requestOptions) {
            return GetSignupPageCopy.this
                    .exchangeRetrieveSignupPageCopy(locale, requestOptions)
                    .sendRaw();
        }
    }
}
