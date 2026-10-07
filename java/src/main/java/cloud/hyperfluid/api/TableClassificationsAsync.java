// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AiClassifyRequestBody;
import cloud.hyperfluid.models.AiClassifyResponseBody;
import cloud.hyperfluid.models.ClassificationStatsResponse;
import cloud.hyperfluid.models.CreateTableClassificationBody;
import cloud.hyperfluid.models.ListTableClassificationsResponse;
import cloud.hyperfluid.models.TableClassificationResponse;
import cloud.hyperfluid.models.UpdateTableClassificationBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code table_classifications} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class TableClassificationsAsync {
    private final TableClassifications sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public TableClassificationsAsync(TableClassifications sync) {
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
     * List table classifications for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ListTableClassificationsResponse> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * List table classifications for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListTableClassificationsResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * Create a new table classification.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createTableClassificationBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<TableClassificationResponse> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<TableClassificationResponse> create(
            final UUID organizationId,
            final CreateTableClassificationBody createTableClassificationBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createTableClassificationBody, requestOptions)
                .sendAsync();
    }

    /**
     * AI-assisted classification of tables.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param aiClassifyRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AiClassifyResponseBody> aiClassify(
            final UUID organizationId, final AiClassifyRequestBody aiClassifyRequestBody) {
        return aiClassify(organizationId, aiClassifyRequestBody, RequestOptions.none());
    }

    /**
     * AI-assisted classification of tables.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param aiClassifyRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiClassifyResponseBody> aiClassify(
            final UUID organizationId,
            final AiClassifyRequestBody aiClassifyRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeAiClassify(organizationId, aiClassifyRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * Get classification statistics for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ClassificationStatsResponse> listStats(final UUID organizationId) {
        return listStats(organizationId, RequestOptions.none());
    }

    /**
     * Get classification statistics for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ClassificationStatsResponse> listStats(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListStats(organizationId, requestOptions).sendAsync();
    }

    /**
     * Delete a table classification.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param classificationId the {@code classification_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID classificationId) {
        return delete(organizationId, classificationId, RequestOptions.none());
    }

    /**
     * Delete a table classification.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param classificationId the {@code classification_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID classificationId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, classificationId, requestOptions).sendAsync();
    }

    /**
     * Update a table classification.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param classificationId the {@code classification_id} path parameter
     * @param updateTableClassificationBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<TableClassificationResponse> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<TableClassificationResponse> update(
            final UUID organizationId,
            final UUID classificationId,
            final UpdateTableClassificationBody updateTableClassificationBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId,
                        classificationId,
                        updateTableClassificationBody,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List table classifications for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListTableClassificationsResponse>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * List table classifications for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListTableClassificationsResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * Create a new table classification.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createTableClassificationBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TableClassificationResponse>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TableClassificationResponse>> create(
                final UUID organizationId,
                final CreateTableClassificationBody createTableClassificationBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, createTableClassificationBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * AI-assisted classification of tables.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param aiClassifyRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiClassifyResponseBody>> aiClassify(
                final UUID organizationId, final AiClassifyRequestBody aiClassifyRequestBody) {
            return aiClassify(organizationId, aiClassifyRequestBody, RequestOptions.none());
        }

        /**
         * AI-assisted classification of tables.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param aiClassifyRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiClassifyResponseBody>> aiClassify(
                final UUID organizationId,
                final AiClassifyRequestBody aiClassifyRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeAiClassify(organizationId, aiClassifyRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get classification statistics for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ClassificationStatsResponse>> listStats(
                final UUID organizationId) {
            return listStats(organizationId, RequestOptions.none());
        }

        /**
         * Get classification statistics for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ClassificationStatsResponse>> listStats(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListStats(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * Delete a table classification.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param classificationId the {@code classification_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID classificationId) {
            return delete(organizationId, classificationId, RequestOptions.none());
        }

        /**
         * Delete a table classification.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param classificationId the {@code classification_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID classificationId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, classificationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Update a table classification.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param classificationId the {@code classification_id} path parameter
         * @param updateTableClassificationBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TableClassificationResponse>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TableClassificationResponse>> update(
                final UUID organizationId,
                final UUID classificationId,
                final UpdateTableClassificationBody updateTableClassificationBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            classificationId,
                            updateTableClassificationBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
