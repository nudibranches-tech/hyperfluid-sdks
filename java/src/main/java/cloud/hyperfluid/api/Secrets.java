// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CountSecretsResponse;
import cloud.hyperfluid.models.CreateSecretRequestBody;
import cloud.hyperfluid.models.DeleteDirectoryResponse;
import cloud.hyperfluid.models.ListSecretsResponse;
import cloud.hyperfluid.models.SecretMetadataResponse;
import cloud.hyperfluid.models.SecretOrigin;
import cloud.hyperfluid.models.SecretSort;
import cloud.hyperfluid.models.SecretType;
import cloud.hyperfluid.models.SecretValueResponse;
import cloud.hyperfluid.models.SortDir;
import cloud.hyperfluid.models.TagOptions;
import cloud.hyperfluid.models.UpdateSecretRequestBody;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code secrets} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Secrets {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Secrets(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public SecretsListPage list(final UUID organizationId) {
        return list(organizationId, SecretsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public SecretsListPage list(final UUID organizationId, final SecretsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public SecretsListPage list(final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, SecretsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public SecretsListPage list(
            final UUID organizationId,
            final SecretsListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(organizationId, options, requestOptions).send(),
                organizationId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<ListSecretsResponse> exchangeList(
            final UUID organizationId,
            final SecretsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("secrets");
        String value1 = options.name().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("name", value1);
        }
        String value2 = options.tag().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("tag", value2);
        }
        String value3 = options.prefix().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("prefix", value3);
        }
        SecretType value4 = options.secretType().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("secret_type", Utils.serializeQueryParam(value4));
        }
        SecretOrigin value5 = options.origin().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("origin", Utils.serializeQueryParam(value5));
        }
        Long value6 = options.limit().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value6));
        }
        Long value7 = options.offset().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value7));
        }
        SecretSort value8 = options.sort().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value8));
        }
        SortDir value9 = options.dir().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value9));
        }
        List<String> value10 = options.tags().orElse(null);
        if (value10 != null) {
            Utils.addExplodedQueryParameter(url, "tags", value10);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(ListSecretsResponse.class);
    }

    private SecretsListPage pageOfList(
            ListSecretsResponse response,
            final UUID organizationId,
            final SecretsListOptions options,
            final RequestOptions requestOptions) {
        List<SecretMetadataResponse> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.offset().orElse(0L));
        return new SecretsListPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        organizationId,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    static List<SecretMetadataResponse> itemsOfList(ListSecretsResponse response) {
        return Utils.optional(response.secrets()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfList(
            ListSecretsResponse response, List<SecretMetadataResponse> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        Long next = current + items.size();
        long total = Utils.optional(response.total()).map(Number::longValue).orElse(Long.MAX_VALUE);
        if (next >= total) {
            return null;
        }
        return next;
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createSecretRequestBody the request body
     * @return the response body
     */
    public SecretMetadataResponse create(
            final UUID organizationId, final CreateSecretRequestBody createSecretRequestBody) {
        return create(organizationId, createSecretRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createSecretRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SecretMetadataResponse create(
            final UUID organizationId,
            final CreateSecretRequestBody createSecretRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createSecretRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SecretMetadataResponse> exchangeCreate(
            final UUID organizationId,
            final CreateSecretRequestBody createSecretRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createSecretRequestBody, "body");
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
                        .addPathSegments("secrets")
                        .build();
        return client.call("POST", url)
                .json(createSecretRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returning(SecretMetadataResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public CountSecretsResponse count(final UUID organizationId) {
        return count(organizationId, SecretsCountOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CountSecretsResponse count(
            final UUID organizationId, final SecretsCountOptions options) {
        return count(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CountSecretsResponse count(
            final UUID organizationId, final RequestOptions requestOptions) {
        return count(organizationId, SecretsCountOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CountSecretsResponse count(
            final UUID organizationId,
            final SecretsCountOptions options,
            final RequestOptions requestOptions) {
        return exchangeCount(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CountSecretsResponse> exchangeCount(
            final UUID organizationId,
            final SecretsCountOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("secrets/count");
        String value1 = options.name().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("name", value1);
        }
        String value2 = options.tag().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("tag", value2);
        }
        String value3 = options.prefix().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("prefix", value3);
        }
        SecretType value4 = options.secretType().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("secret_type", Utils.serializeQueryParam(value4));
        }
        SecretOrigin value5 = options.origin().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("origin", Utils.serializeQueryParam(value5));
        }
        List<String> value6 = options.tags().orElse(null);
        if (value6 != null) {
            Utils.addExplodedQueryParameter(url, "tags", value6);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(CountSecretsResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/secrets/directory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param prefix the {@code prefix} required parameter
     * @return the response body
     */
    public DeleteDirectoryResponse deleteDirectory(final UUID organizationId, final String prefix) {
        return deleteDirectory(organizationId, prefix, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/secrets/directory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param prefix the {@code prefix} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DeleteDirectoryResponse deleteDirectory(
            final UUID organizationId, final String prefix, final RequestOptions requestOptions) {
        return exchangeDeleteDirectory(organizationId, prefix, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DeleteDirectoryResponse> exchangeDeleteDirectory(
            final UUID organizationId, final String prefix, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(prefix, "prefix");
        HttpUrl.Builder url =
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
                        .addPathSegments("secrets/directory");
        url.addQueryParameter("prefix", prefix);
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(DeleteDirectoryResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public TagOptions listTags(final UUID organizationId) {
        return listTags(organizationId, SecretsListTagsOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public TagOptions listTags(final UUID organizationId, final SecretsListTagsOptions options) {
        return listTags(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TagOptions listTags(final UUID organizationId, final RequestOptions requestOptions) {
        return listTags(organizationId, SecretsListTagsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TagOptions listTags(
            final UUID organizationId,
            final SecretsListTagsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListTags(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<TagOptions> exchangeListTags(
            final UUID organizationId,
            final SecretsListTagsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("secrets/tags");
        String value1 = options.prefix().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("prefix", value1);
        }
        SecretType value2 = options.secretType().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("secret_type", Utils.serializeQueryParam(value2));
        }
        SecretOrigin value3 = options.origin().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("origin", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(TagOptions.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @return the response body
     */
    public SecretMetadataResponse retrieve(final UUID organizationId, final UUID secretId) {
        return retrieve(organizationId, secretId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SecretMetadataResponse retrieve(
            final UUID organizationId, final UUID secretId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, secretId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SecretMetadataResponse> exchangeRetrieve(
            final UUID organizationId, final UUID secretId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(secretId, "secret_id");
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
                        .addPathSegments("secrets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "secret_id",
                                        Utils.encodePathParam(
                                                "secret_id", secretId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(SecretMetadataResponse.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @param updateSecretRequestBody the request body
     * @return the response body
     */
    public SecretMetadataResponse update(
            final UUID organizationId,
            final UUID secretId,
            final UpdateSecretRequestBody updateSecretRequestBody) {
        return update(organizationId, secretId, updateSecretRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @param updateSecretRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SecretMetadataResponse update(
            final UUID organizationId,
            final UUID secretId,
            final UpdateSecretRequestBody updateSecretRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, secretId, updateSecretRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SecretMetadataResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID secretId,
            final UpdateSecretRequestBody updateSecretRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(secretId, "secret_id");
        Objects.requireNonNull(updateSecretRequestBody, "body");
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
                        .addPathSegments("secrets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "secret_id",
                                        Utils.encodePathParam(
                                                "secret_id", secretId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(updateSecretRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(SecretMetadataResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID secretId) {
        delete(organizationId, secretId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final UUID secretId, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, secretId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId, final UUID secretId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(secretId, "secret_id");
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
                        .addPathSegments("secrets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "secret_id",
                                        Utils.encodePathParam(
                                                "secret_id", secretId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @return the response body
     */
    public SecretValueResponse retrieveValue(final UUID organizationId, final UUID secretId) {
        return retrieveValue(organizationId, secretId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SecretValueResponse retrieveValue(
            final UUID organizationId, final UUID secretId, final RequestOptions requestOptions) {
        return exchangeRetrieveValue(organizationId, secretId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SecretValueResponse> exchangeRetrieveValue(
            final UUID organizationId, final UUID secretId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(secretId, "secret_id");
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
                        .addPathSegments("secrets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "secret_id",
                                        Utils.encodePathParam(
                                                "secret_id", secretId, "simple", false)))
                        .addPathSegments("value")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(SecretValueResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<SecretsListPage> list(final UUID organizationId) {
            return list(organizationId, SecretsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<SecretsListPage> list(
                final UUID organizationId, final SecretsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<SecretsListPage> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, SecretsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<SecretsListPage> list(
                final UUID organizationId,
                final SecretsListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<ListSecretsResponse> response =
                    exchangeList(organizationId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), organizationId, options, requestOptions));
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createSecretRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<SecretMetadataResponse> create(
                final UUID organizationId, final CreateSecretRequestBody createSecretRequestBody) {
            return create(organizationId, createSecretRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createSecretRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SecretMetadataResponse> create(
                final UUID organizationId,
                final CreateSecretRequestBody createSecretRequestBody,
                final RequestOptions requestOptions) {
            return Secrets.this
                    .exchangeCreate(organizationId, createSecretRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CountSecretsResponse> count(final UUID organizationId) {
            return count(organizationId, SecretsCountOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CountSecretsResponse> count(
                final UUID organizationId, final SecretsCountOptions options) {
            return count(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CountSecretsResponse> count(
                final UUID organizationId, final RequestOptions requestOptions) {
            return count(organizationId, SecretsCountOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CountSecretsResponse> count(
                final UUID organizationId,
                final SecretsCountOptions options,
                final RequestOptions requestOptions) {
            return Secrets.this.exchangeCount(organizationId, options, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/secrets/directory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param prefix the {@code prefix} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<DeleteDirectoryResponse> deleteDirectory(
                final UUID organizationId, final String prefix) {
            return deleteDirectory(organizationId, prefix, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/secrets/directory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param prefix the {@code prefix} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DeleteDirectoryResponse> deleteDirectory(
                final UUID organizationId,
                final String prefix,
                final RequestOptions requestOptions) {
            return Secrets.this
                    .exchangeDeleteDirectory(organizationId, prefix, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listTags(final UUID organizationId) {
            return listTags(organizationId, SecretsListTagsOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listTags(
                final UUID organizationId, final SecretsListTagsOptions options) {
            return listTags(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listTags(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listTags(organizationId, SecretsListTagsOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listTags(
                final UUID organizationId,
                final SecretsListTagsOptions options,
                final RequestOptions requestOptions) {
            return Secrets.this.exchangeListTags(organizationId, options, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SecretMetadataResponse> retrieve(
                final UUID organizationId, final UUID secretId) {
            return retrieve(organizationId, secretId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SecretMetadataResponse> retrieve(
                final UUID organizationId,
                final UUID secretId,
                final RequestOptions requestOptions) {
            return Secrets.this
                    .exchangeRetrieve(organizationId, secretId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @param updateSecretRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<SecretMetadataResponse> update(
                final UUID organizationId,
                final UUID secretId,
                final UpdateSecretRequestBody updateSecretRequestBody) {
            return update(organizationId, secretId, updateSecretRequestBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @param updateSecretRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SecretMetadataResponse> update(
                final UUID organizationId,
                final UUID secretId,
                final UpdateSecretRequestBody updateSecretRequestBody,
                final RequestOptions requestOptions) {
            return Secrets.this
                    .exchangeUpdate(
                            organizationId, secretId, updateSecretRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID secretId) {
            return delete(organizationId, secretId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID secretId,
                final RequestOptions requestOptions) {
            return Secrets.this.exchangeDelete(organizationId, secretId, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SecretValueResponse> retrieveValue(
                final UUID organizationId, final UUID secretId) {
            return retrieveValue(organizationId, secretId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SecretValueResponse> retrieveValue(
                final UUID organizationId,
                final UUID secretId,
                final RequestOptions requestOptions) {
            return Secrets.this
                    .exchangeRetrieveValue(organizationId, secretId, requestOptions)
                    .sendRaw();
        }
    }
}
