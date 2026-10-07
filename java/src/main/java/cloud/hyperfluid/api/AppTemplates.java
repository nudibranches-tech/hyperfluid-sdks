// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AppTemplateResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code app_templates} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class AppTemplates {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AppTemplates(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/app-templates}.
     *
     * @return the response body
     */
    public List<AppTemplateResponse> list() {
        return list(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/app-templates}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AppTemplateResponse> list(final RequestOptions requestOptions) {
        return exchangeList(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AppTemplateResponse>> exchangeList(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/app-templates").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<AppTemplateResponse>>() {});
    }

    /**
     * {@code GET /api/v1/app-templates/{name}/{version}}.
     *
     * @param name the {@code name} path parameter
     * @param version the {@code version} path parameter
     * @return the response body
     */
    public AppTemplateResponse retrieve(final String name, final String version) {
        return retrieve(name, version, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/app-templates/{name}/{version}}.
     *
     * @param name the {@code name} path parameter
     * @param version the {@code version} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AppTemplateResponse retrieve(
            final String name, final String version, final RequestOptions requestOptions) {
        return exchangeRetrieve(name, version, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AppTemplateResponse> exchangeRetrieve(
            final String name, final String version, final RequestOptions requestOptions) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(version, "version");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/app-templates")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegment(Utils.pathSegment("version", version))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(AppTemplateResponse.class);
    }

    /**
     * {@code GET /api/v1/app-templates/{name}/{version}/crd}.
     *
     * @param name the {@code name} path parameter
     * @param version the {@code version} path parameter
     */
    public void retrieveCrd(final String name, final String version) {
        retrieveCrd(name, version, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/app-templates/{name}/{version}/crd}.
     *
     * @param name the {@code name} path parameter
     * @param version the {@code version} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void retrieveCrd(
            final String name, final String version, final RequestOptions requestOptions) {
        exchangeRetrieveCrd(name, version, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRetrieveCrd(
            final String name, final String version, final RequestOptions requestOptions) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(version, "version");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/app-templates")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegment(Utils.pathSegment("version", version))
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/app-templates}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<List<AppTemplateResponse>> list() {
            return list(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/app-templates}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AppTemplateResponse>> list(final RequestOptions requestOptions) {
            return AppTemplates.this.exchangeList(requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/app-templates/{name}/{version}}.
         *
         * @param name the {@code name} path parameter
         * @param version the {@code version} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AppTemplateResponse> retrieve(final String name, final String version) {
            return retrieve(name, version, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/app-templates/{name}/{version}}.
         *
         * @param name the {@code name} path parameter
         * @param version the {@code version} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AppTemplateResponse> retrieve(
                final String name, final String version, final RequestOptions requestOptions) {
            return AppTemplates.this.exchangeRetrieve(name, version, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/app-templates/{name}/{version}/crd}.
         *
         * @param name the {@code name} path parameter
         * @param version the {@code version} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> retrieveCrd(final String name, final String version) {
            return retrieveCrd(name, version, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/app-templates/{name}/{version}/crd}.
         *
         * @param name the {@code name} path parameter
         * @param version the {@code version} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> retrieveCrd(
                final String name, final String version, final RequestOptions requestOptions) {
            return AppTemplates.this.exchangeRetrieveCrd(name, version, requestOptions).sendRaw();
        }
    }
}
