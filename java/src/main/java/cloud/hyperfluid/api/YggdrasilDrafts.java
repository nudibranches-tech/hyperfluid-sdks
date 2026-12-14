// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ProductDraftSummary;
import cloud.hyperfluid.models.SaveProductDraftRequest;
import cloud.hyperfluid.models.SavedProductDraft;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.drafts} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class YggdrasilDrafts {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilDrafts(HyperfluidHttpClient client) {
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
     * The caller's New products in progress in this catalog ("My apps"), newest saved first. A
     * draft an app was created from is not listed: the app is.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<ProductDraftSummary> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The caller's New products in progress in this catalog ("My apps"), newest saved first. A
     * draft an app was created from is not listed: the app is.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ProductDraftSummary> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ProductDraftSummary>> exchangeList(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/drafts")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<ProductDraftSummary>>() {});
    }

    /**
     * Starts a New product ("What do you need?"): a draft of the caller's, with its own id.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param saveProductDraftRequest the request body
     * @return the response body
     */
    public SavedProductDraft create(
            final UUID organizationId,
            final UUID harborId,
            final SaveProductDraftRequest saveProductDraftRequest) {
        return create(organizationId, harborId, saveProductDraftRequest, RequestOptions.none());
    }

    /**
     * Starts a New product ("What do you need?"): a draft of the caller's, with its own id.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param saveProductDraftRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SavedProductDraft create(
            final UUID organizationId,
            final UUID harborId,
            final SaveProductDraftRequest saveProductDraftRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, saveProductDraftRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SavedProductDraft> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final SaveProductDraftRequest saveProductDraftRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(saveProductDraftRequest, "body");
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
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/drafts")
                        .build();
        return client.call("POST", url)
                .json(saveProductDraftRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "422")
                .options(requestOptions)
                .returning(SavedProductDraft.class);
    }

    /**
     * One of the caller's New products. A draft an app was created from is answered too, with the
     * app (<code>product_id</code>): its pages send on to the app's.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     * @return the response body
     */
    public SavedProductDraft retrieve(
            final UUID organizationId, final UUID harborId, final UUID draftId) {
        return retrieve(organizationId, harborId, draftId, RequestOptions.none());
    }

    /**
     * One of the caller's New products. A draft an app was created from is answered too, with the
     * app (<code>product_id</code>): its pages send on to the app's.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SavedProductDraft retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID draftId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, draftId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SavedProductDraft> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID draftId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(draftId, "draft_id");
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
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/drafts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "draft_id",
                                        Utils.encodePathParam(
                                                "draft_id", draftId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(SavedProductDraft.class);
    }

    /**
     * Saves one of the caller's New products in progress as it stands.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     * @param saveProductDraftRequest the request body
     * @return the response body
     */
    public SavedProductDraft update(
            final UUID organizationId,
            final UUID harborId,
            final UUID draftId,
            final SaveProductDraftRequest saveProductDraftRequest) {
        return update(
                organizationId, harborId, draftId, saveProductDraftRequest, RequestOptions.none());
    }

    /**
     * Saves one of the caller's New products in progress as it stands.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     * @param saveProductDraftRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SavedProductDraft update(
            final UUID organizationId,
            final UUID harborId,
            final UUID draftId,
            final SaveProductDraftRequest saveProductDraftRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId, harborId, draftId, saveProductDraftRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SavedProductDraft> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final UUID draftId,
            final SaveProductDraftRequest saveProductDraftRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(draftId, "draft_id");
        Objects.requireNonNull(saveProductDraftRequest, "body");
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
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/drafts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "draft_id",
                                        Utils.encodePathParam(
                                                "draft_id", draftId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(saveProductDraftRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "422")
                .options(requestOptions)
                .returning(SavedProductDraft.class);
    }

    /**
     * Drops one of the caller's New products in progress (they left it). A draft an app was created
     * from stays.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final UUID draftId) {
        delete(organizationId, harborId, draftId, RequestOptions.none());
    }

    /**
     * Drops one of the caller's New products in progress (they left it). A draft an app was created
     * from stays.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftId the {@code draft_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID draftId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, draftId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final UUID draftId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(draftId, "draft_id");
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
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/drafts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "draft_id",
                                        Utils.encodePathParam(
                                                "draft_id", draftId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The caller's New products in progress in this catalog ("My apps"), newest saved first. A
         * draft an app was created from is not listed: the app is.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ProductDraftSummary>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The caller's New products in progress in this catalog ("My apps"), newest saved first. A
         * draft an app was created from is not listed: the app is.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ProductDraftSummary>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return YggdrasilDrafts.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Starts a New product ("What do you need?"): a draft of the caller's, with its own id.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param saveProductDraftRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SavedProductDraft> create(
                final UUID organizationId,
                final UUID harborId,
                final SaveProductDraftRequest saveProductDraftRequest) {
            return create(organizationId, harborId, saveProductDraftRequest, RequestOptions.none());
        }

        /**
         * Starts a New product ("What do you need?"): a draft of the caller's, with its own id.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param saveProductDraftRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SavedProductDraft> create(
                final UUID organizationId,
                final UUID harborId,
                final SaveProductDraftRequest saveProductDraftRequest,
                final RequestOptions requestOptions) {
            return YggdrasilDrafts.this
                    .exchangeCreate(
                            organizationId, harborId, saveProductDraftRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * One of the caller's New products. A draft an app was created from is answered too, with
         * the app (<code>product_id</code>): its pages send on to the app's.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SavedProductDraft> retrieve(
                final UUID organizationId, final UUID harborId, final UUID draftId) {
            return retrieve(organizationId, harborId, draftId, RequestOptions.none());
        }

        /**
         * One of the caller's New products. A draft an app was created from is answered too, with
         * the app (<code>product_id</code>): its pages send on to the app's.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SavedProductDraft> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID draftId,
                final RequestOptions requestOptions) {
            return YggdrasilDrafts.this
                    .exchangeRetrieve(organizationId, harborId, draftId, requestOptions)
                    .sendRaw();
        }

        /**
         * Saves one of the caller's New products in progress as it stands.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @param saveProductDraftRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SavedProductDraft> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID draftId,
                final SaveProductDraftRequest saveProductDraftRequest) {
            return update(
                    organizationId,
                    harborId,
                    draftId,
                    saveProductDraftRequest,
                    RequestOptions.none());
        }

        /**
         * Saves one of the caller's New products in progress as it stands.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @param saveProductDraftRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SavedProductDraft> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID draftId,
                final SaveProductDraftRequest saveProductDraftRequest,
                final RequestOptions requestOptions) {
            return YggdrasilDrafts.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            draftId,
                            saveProductDraftRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Drops one of the caller's New products in progress (they left it). A draft an app was
         * created from stays.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID harborId, final UUID draftId) {
            return delete(organizationId, harborId, draftId, RequestOptions.none());
        }

        /**
         * Drops one of the caller's New products in progress (they left it). A draft an app was
         * created from stays.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftId the {@code draft_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID draftId,
                final RequestOptions requestOptions) {
            return YggdrasilDrafts.this
                    .exchangeDelete(organizationId, harborId, draftId, requestOptions)
                    .sendRaw();
        }
    }
}
