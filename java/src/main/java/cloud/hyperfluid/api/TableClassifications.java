// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AiClassifyRequestBody;
import cloud.hyperfluid.models.AiClassifyResponseBody;
import cloud.hyperfluid.models.ClassificationStatsResponse;
import cloud.hyperfluid.models.CreateTableClassificationBody;
import cloud.hyperfluid.models.ListTableClassificationsResponse;
import cloud.hyperfluid.models.TableClassificationResponse;
import cloud.hyperfluid.models.UpdateTableClassificationBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code table_classifications} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class TableClassifications {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public TableClassifications(HyperfluidHttpClient client) {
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
     * List table classifications for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ListTableClassificationsResponse list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * List table classifications for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListTableClassificationsResponse list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ListTableClassificationsResponse> exchangeList(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("table-classifications")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ListTableClassificationsResponse.class);
    }

    /**
     * Create a new table classification.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createTableClassificationBody the request body
     * @return the response body
     */
    public TableClassificationResponse create(
            final UUID organizationId,
            final CreateTableClassificationBody createTableClassificationBody) {
        return create(organizationId, createTableClassificationBody, RequestOptions.none());
    }

    /**
     * Create a new table classification.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createTableClassificationBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TableClassificationResponse create(
            final UUID organizationId,
            final CreateTableClassificationBody createTableClassificationBody,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createTableClassificationBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<TableClassificationResponse> exchangeCreate(
            final UUID organizationId,
            final CreateTableClassificationBody createTableClassificationBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createTableClassificationBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("table-classifications")
                        .build();
        return client.call("POST", url)
                .json(createTableClassificationBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(TableClassificationResponse.class);
    }

    /**
     * AI-assisted classification of tables.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param aiClassifyRequestBody the request body
     * @return the response body
     */
    public AiClassifyResponseBody aiClassify(
            final UUID organizationId, final AiClassifyRequestBody aiClassifyRequestBody) {
        return aiClassify(organizationId, aiClassifyRequestBody, RequestOptions.none());
    }

    /**
     * AI-assisted classification of tables.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param aiClassifyRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiClassifyResponseBody aiClassify(
            final UUID organizationId,
            final AiClassifyRequestBody aiClassifyRequestBody,
            final RequestOptions requestOptions) {
        return exchangeAiClassify(organizationId, aiClassifyRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiClassifyResponseBody> exchangeAiClassify(
            final UUID organizationId,
            final AiClassifyRequestBody aiClassifyRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(aiClassifyRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("table-classifications/ai-classify")
                        .build();
        return client.call("POST", url)
                .json(aiClassifyRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(AiClassifyResponseBody.class);
    }

    /**
     * Get classification statistics for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ClassificationStatsResponse listStats(final UUID organizationId) {
        return listStats(organizationId, RequestOptions.none());
    }

    /**
     * Get classification statistics for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ClassificationStatsResponse listStats(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListStats(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ClassificationStatsResponse> exchangeListStats(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("table-classifications/stats")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ClassificationStatsResponse.class);
    }

    /**
     * Delete a table classification.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param classificationId the {@code classification_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID classificationId) {
        delete(organizationId, classificationId, RequestOptions.none());
    }

    /**
     * Delete a table classification.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param classificationId the {@code classification_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID classificationId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, classificationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID classificationId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(classificationId, "classification_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("table-classifications")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "classification_id",
                                        Utils.encodePathParam(
                                                "classification_id",
                                                classificationId,
                                                "simple",
                                                false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Update a table classification.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param classificationId the {@code classification_id} path parameter
     * @param updateTableClassificationBody the request body
     * @return the response body
     */
    public TableClassificationResponse update(
            final UUID organizationId,
            final UUID classificationId,
            final UpdateTableClassificationBody updateTableClassificationBody) {
        return update(
                organizationId,
                classificationId,
                updateTableClassificationBody,
                RequestOptions.none());
    }

    /**
     * Update a table classification.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param classificationId the {@code classification_id} path parameter
     * @param updateTableClassificationBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TableClassificationResponse update(
            final UUID organizationId,
            final UUID classificationId,
            final UpdateTableClassificationBody updateTableClassificationBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId,
                        classificationId,
                        updateTableClassificationBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<TableClassificationResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID classificationId,
            final UpdateTableClassificationBody updateTableClassificationBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(classificationId, "classification_id");
        Objects.requireNonNull(updateTableClassificationBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("table-classifications")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "classification_id",
                                        Utils.encodePathParam(
                                                "classification_id",
                                                classificationId,
                                                "simple",
                                                false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateTableClassificationBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(TableClassificationResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List table classifications for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ListTableClassificationsResponse> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * List table classifications for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListTableClassificationsResponse> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return TableClassifications.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * Create a new table classification.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createTableClassificationBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<TableClassificationResponse> create(
                final UUID organizationId,
                final CreateTableClassificationBody createTableClassificationBody) {
            return create(organizationId, createTableClassificationBody, RequestOptions.none());
        }

        /**
         * Create a new table classification.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createTableClassificationBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TableClassificationResponse> create(
                final UUID organizationId,
                final CreateTableClassificationBody createTableClassificationBody,
                final RequestOptions requestOptions) {
            return TableClassifications.this
                    .exchangeCreate(organizationId, createTableClassificationBody, requestOptions)
                    .sendRaw();
        }

        /**
         * AI-assisted classification of tables.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param aiClassifyRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<AiClassifyResponseBody> aiClassify(
                final UUID organizationId, final AiClassifyRequestBody aiClassifyRequestBody) {
            return aiClassify(organizationId, aiClassifyRequestBody, RequestOptions.none());
        }

        /**
         * AI-assisted classification of tables.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param aiClassifyRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiClassifyResponseBody> aiClassify(
                final UUID organizationId,
                final AiClassifyRequestBody aiClassifyRequestBody,
                final RequestOptions requestOptions) {
            return TableClassifications.this
                    .exchangeAiClassify(organizationId, aiClassifyRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Get classification statistics for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ClassificationStatsResponse> listStats(final UUID organizationId) {
            return listStats(organizationId, RequestOptions.none());
        }

        /**
         * Get classification statistics for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ClassificationStatsResponse> listStats(
                final UUID organizationId, final RequestOptions requestOptions) {
            return TableClassifications.this
                    .exchangeListStats(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a table classification.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param classificationId the {@code classification_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID classificationId) {
            return delete(organizationId, classificationId, RequestOptions.none());
        }

        /**
         * Delete a table classification.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param classificationId the {@code classification_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID classificationId,
                final RequestOptions requestOptions) {
            return TableClassifications.this
                    .exchangeDelete(organizationId, classificationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Update a table classification.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param classificationId the {@code classification_id} path parameter
         * @param updateTableClassificationBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<TableClassificationResponse> update(
                final UUID organizationId,
                final UUID classificationId,
                final UpdateTableClassificationBody updateTableClassificationBody) {
            return update(
                    organizationId,
                    classificationId,
                    updateTableClassificationBody,
                    RequestOptions.none());
        }

        /**
         * Update a table classification.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param classificationId the {@code classification_id} path parameter
         * @param updateTableClassificationBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TableClassificationResponse> update(
                final UUID organizationId,
                final UUID classificationId,
                final UpdateTableClassificationBody updateTableClassificationBody,
                final RequestOptions requestOptions) {
            return TableClassifications.this
                    .exchangeUpdate(
                            organizationId,
                            classificationId,
                            updateTableClassificationBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
