// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CatalogStyle;
import cloud.hyperfluid.models.ImportStyle;
import cloud.hyperfluid.models.PublishStyle;
import cloud.hyperfluid.models.SaveStyleDraft;
import cloud.hyperfluid.models.SetStyleEditors;
import cloud.hyperfluid.models.SetStyleLogo;
import cloud.hyperfluid.models.StyleHistoryEntry;
import cloud.hyperfluid.models.StyleImport;
import cloud.hyperfluid.models.StyleVersion;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.style} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class YggdrasilStyle {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final YggdrasilStyleVersions versions;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilStyle(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.versions = new YggdrasilStyleVersions(client);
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
     * The {@code versions} operations.
     *
     * @return the operations
     */
    public YggdrasilStyleVersions versions() {
        return versions;
    }

    /**
     * The catalog's Style: the draft, the latest version, the contrast of the draft and what the
     * caller may do (<code>can_edit_style</code>, <code>can_name_editors</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public CatalogStyle retrieve(final UUID organizationId, final UUID harborId) {
        return retrieve(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The catalog's Style: the draft, the latest version, the contrast of the draft and what the
     * caller may do (<code>can_edit_style</code>, <code>can_name_editors</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CatalogStyle retrieve(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CatalogStyle> exchangeRetrieve(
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
                        .addPathSegments("yggdrasil/style")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CatalogStyle.class);
    }

    /**
     * Save the draft's values, as the caller saw it at <code>revision</code>. A save that changes
     * nothing keeps the revision.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param saveStyleDraft the request body
     * @return the response body
     */
    public CatalogStyle update(
            final UUID organizationId, final UUID harborId, final SaveStyleDraft saveStyleDraft) {
        return update(organizationId, harborId, saveStyleDraft, RequestOptions.none());
    }

    /**
     * Save the draft's values, as the caller saw it at <code>revision</code>. A save that changes
     * nothing keeps the revision.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param saveStyleDraft the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CatalogStyle update(
            final UUID organizationId,
            final UUID harborId,
            final SaveStyleDraft saveStyleDraft,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, harborId, saveStyleDraft, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CatalogStyle> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final SaveStyleDraft saveStyleDraft,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(saveStyleDraft, "body");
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
                        .addPathSegments("yggdrasil/style")
                        .build();
        return client.call("PUT", url)
                .json(saveStyleDraft)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "422")
                .options(requestOptions)
                .returning(CatalogStyle.class);
    }

    /**
     * Name the team that edits the Style (or clear it), under the Style's revision. A catalog admin
     * only.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setStyleEditors the request body
     * @return the response body
     */
    public CatalogStyle updateEditors(
            final UUID organizationId, final UUID harborId, final SetStyleEditors setStyleEditors) {
        return updateEditors(organizationId, harborId, setStyleEditors, RequestOptions.none());
    }

    /**
     * Name the team that edits the Style (or clear it), under the Style's revision. A catalog admin
     * only.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setStyleEditors the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CatalogStyle updateEditors(
            final UUID organizationId,
            final UUID harborId,
            final SetStyleEditors setStyleEditors,
            final RequestOptions requestOptions) {
        return exchangeUpdateEditors(organizationId, harborId, setStyleEditors, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CatalogStyle> exchangeUpdateEditors(
            final UUID organizationId,
            final UUID harborId,
            final SetStyleEditors setStyleEditors,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(setStyleEditors, "body");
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
                        .addPathSegments("yggdrasil/style/editors")
                        .build();
        return client.call("PUT", url)
                .json(setStyleEditors)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "422")
                .options(requestOptions)
                .returning(CatalogStyle.class);
    }

    /**
     * The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public Map<String, Object> export(final UUID organizationId, final UUID harborId) {
        return export(
                organizationId,
                harborId,
                YggdrasilStyleExportOptions.none(),
                RequestOptions.none());
    }

    /**
     * The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Map<String, Object> export(
            final UUID organizationId,
            final UUID harborId,
            final YggdrasilStyleExportOptions options) {
        return export(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Map<String, Object> export(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return export(organizationId, harborId, YggdrasilStyleExportOptions.none(), requestOptions);
    }

    /**
     * The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Map<String, Object> export(
            final UUID organizationId,
            final UUID harborId,
            final YggdrasilStyleExportOptions options,
            final RequestOptions requestOptions) {
        return exchangeExport(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Map<String, Object>> exchangeExport(
            final UUID organizationId,
            final UUID harborId,
            final YggdrasilStyleExportOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/style/export");
        Integer value1 = options.version().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("version", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<Map<String, Object>>() {});
    }

    /**
     * Who did what to the Style, newest first, the last 100 changes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<StyleHistoryEntry> listHistory(final UUID organizationId, final UUID harborId) {
        return listHistory(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Who did what to the Style, newest first, the last 100 changes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<StyleHistoryEntry> listHistory(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListHistory(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<StyleHistoryEntry>> exchangeListHistory(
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
                        .addPathSegments("yggdrasil/style/history")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<StyleHistoryEntry>>() {});
    }

    /**
     * Merge a design tokens document into the draft. Aliases and unknown tokens are refused, each
     * with its path.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param importStyle the request body
     * @return the response body
     */
    public StyleImport importYggdrasilStyle(
            final UUID organizationId, final UUID harborId, final ImportStyle importStyle) {
        return importYggdrasilStyle(organizationId, harborId, importStyle, RequestOptions.none());
    }

    /**
     * Merge a design tokens document into the draft. Aliases and unknown tokens are refused, each
     * with its path.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param importStyle the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public StyleImport importYggdrasilStyle(
            final UUID organizationId,
            final UUID harborId,
            final ImportStyle importStyle,
            final RequestOptions requestOptions) {
        return exchangeImport(organizationId, harborId, importStyle, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<StyleImport> exchangeImport(
            final UUID organizationId,
            final UUID harborId,
            final ImportStyle importStyle,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(importStyle, "body");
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
                        .addPathSegments("yggdrasil/style/import")
                        .build();
        return client.call("POST", url)
                .json(importStyle)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "413", "422")
                .options(requestOptions)
                .returning(StyleImport.class);
    }

    /**
     * Set the draft's logo: an SVG (32 KiB) or a PNG (64 KiB), checked by its content.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setStyleLogo the request body
     * @return the response body
     */
    public CatalogStyle updateLogo(
            final UUID organizationId, final UUID harborId, final SetStyleLogo setStyleLogo) {
        return updateLogo(organizationId, harborId, setStyleLogo, RequestOptions.none());
    }

    /**
     * Set the draft's logo: an SVG (32 KiB) or a PNG (64 KiB), checked by its content.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setStyleLogo the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CatalogStyle updateLogo(
            final UUID organizationId,
            final UUID harborId,
            final SetStyleLogo setStyleLogo,
            final RequestOptions requestOptions) {
        return exchangeUpdateLogo(organizationId, harborId, setStyleLogo, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CatalogStyle> exchangeUpdateLogo(
            final UUID organizationId,
            final UUID harborId,
            final SetStyleLogo setStyleLogo,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(setStyleLogo, "body");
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
                        .addPathSegments("yggdrasil/style/logo")
                        .build();
        return client.call("PUT", url)
                .json(setStyleLogo)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "413", "422")
                .options(requestOptions)
                .returning(CatalogStyle.class);
    }

    /**
     * Remove the draft's logo.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param revision the {@code revision} required parameter
     * @return the response body
     */
    public CatalogStyle deleteLogo(
            final UUID organizationId, final UUID harborId, final Integer revision) {
        return deleteLogo(organizationId, harborId, revision, RequestOptions.none());
    }

    /**
     * Remove the draft's logo.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param revision the {@code revision} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CatalogStyle deleteLogo(
            final UUID organizationId,
            final UUID harborId,
            final Integer revision,
            final RequestOptions requestOptions) {
        return exchangeDeleteLogo(organizationId, harborId, revision, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CatalogStyle> exchangeDeleteLogo(
            final UUID organizationId,
            final UUID harborId,
            final Integer revision,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(revision, "revision");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/style/logo");
        url.addQueryParameter("revision", Utils.serializeQueryParam(revision));
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409")
                .options(requestOptions)
                .returning(CatalogStyle.class);
    }

    /**
     * Publish the draft as the next version. The contrast of every pair <code>components.css</code>
     * paints is checked first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param publishStyle the request body
     * @return the response body
     */
    public StyleVersion publish(
            final UUID organizationId, final UUID harborId, final PublishStyle publishStyle) {
        return publish(organizationId, harborId, publishStyle, RequestOptions.none());
    }

    /**
     * Publish the draft as the next version. The contrast of every pair <code>components.css</code>
     * paints is checked first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param publishStyle the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public StyleVersion publish(
            final UUID organizationId,
            final UUID harborId,
            final PublishStyle publishStyle,
            final RequestOptions requestOptions) {
        return exchangePublish(organizationId, harborId, publishStyle, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<StyleVersion> exchangePublish(
            final UUID organizationId,
            final UUID harborId,
            final PublishStyle publishStyle,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(publishStyle, "body");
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
                        .addPathSegments("yggdrasil/style/publish")
                        .build();
        return client.call("POST", url)
                .json(publishStyle)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "422")
                .options(requestOptions)
                .returning(StyleVersion.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code versions} operations.
         *
         * @return the operations
         */
        public YggdrasilStyleVersions.WithRawResponse versions() {
            return YggdrasilStyle.this.versions.withRawResponse();
        }

        /**
         * The catalog's Style: the draft, the latest version, the contrast of the draft and what
         * the caller may do (<code>can_edit_style</code>, <code>can_name_editors</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CatalogStyle> retrieve(final UUID organizationId, final UUID harborId) {
            return retrieve(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The catalog's Style: the draft, the latest version, the contrast of the draft and what
         * the caller may do (<code>can_edit_style</code>, <code>can_name_editors</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CatalogStyle> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return YggdrasilStyle.this
                    .exchangeRetrieve(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Save the draft's values, as the caller saw it at <code>revision</code>. A save that
         * changes nothing keeps the revision.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param saveStyleDraft the request body
         * @return the status, headers and body
         */
        public ApiResponse<CatalogStyle> update(
                final UUID organizationId,
                final UUID harborId,
                final SaveStyleDraft saveStyleDraft) {
            return update(organizationId, harborId, saveStyleDraft, RequestOptions.none());
        }

        /**
         * Save the draft's values, as the caller saw it at <code>revision</code>. A save that
         * changes nothing keeps the revision.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param saveStyleDraft the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CatalogStyle> update(
                final UUID organizationId,
                final UUID harborId,
                final SaveStyleDraft saveStyleDraft,
                final RequestOptions requestOptions) {
            return YggdrasilStyle.this
                    .exchangeUpdate(organizationId, harborId, saveStyleDraft, requestOptions)
                    .sendRaw();
        }

        /**
         * Name the team that edits the Style (or clear it), under the Style's revision. A catalog
         * admin only.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setStyleEditors the request body
         * @return the status, headers and body
         */
        public ApiResponse<CatalogStyle> updateEditors(
                final UUID organizationId,
                final UUID harborId,
                final SetStyleEditors setStyleEditors) {
            return updateEditors(organizationId, harborId, setStyleEditors, RequestOptions.none());
        }

        /**
         * Name the team that edits the Style (or clear it), under the Style's revision. A catalog
         * admin only.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setStyleEditors the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CatalogStyle> updateEditors(
                final UUID organizationId,
                final UUID harborId,
                final SetStyleEditors setStyleEditors,
                final RequestOptions requestOptions) {
            return YggdrasilStyle.this
                    .exchangeUpdateEditors(
                            organizationId, harborId, setStyleEditors, requestOptions)
                    .sendRaw();
        }

        /**
         * The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Map<String, Object>> export(
                final UUID organizationId, final UUID harborId) {
            return export(
                    organizationId,
                    harborId,
                    YggdrasilStyleExportOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Map<String, Object>> export(
                final UUID organizationId,
                final UUID harborId,
                final YggdrasilStyleExportOptions options) {
            return export(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Map<String, Object>> export(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return export(
                    organizationId, harborId, YggdrasilStyleExportOptions.none(), requestOptions);
        }

        /**
         * The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Map<String, Object>> export(
                final UUID organizationId,
                final UUID harborId,
                final YggdrasilStyleExportOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilStyle.this
                    .exchangeExport(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Who did what to the Style, newest first, the last 100 changes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<StyleHistoryEntry>> listHistory(
                final UUID organizationId, final UUID harborId) {
            return listHistory(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Who did what to the Style, newest first, the last 100 changes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<StyleHistoryEntry>> listHistory(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return YggdrasilStyle.this
                    .exchangeListHistory(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Merge a design tokens document into the draft. Aliases and unknown tokens are refused,
         * each with its path.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param importStyle the request body
         * @return the status, headers and body
         */
        public ApiResponse<StyleImport> importYggdrasilStyle(
                final UUID organizationId, final UUID harborId, final ImportStyle importStyle) {
            return importYggdrasilStyle(
                    organizationId, harborId, importStyle, RequestOptions.none());
        }

        /**
         * Merge a design tokens document into the draft. Aliases and unknown tokens are refused,
         * each with its path.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param importStyle the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<StyleImport> importYggdrasilStyle(
                final UUID organizationId,
                final UUID harborId,
                final ImportStyle importStyle,
                final RequestOptions requestOptions) {
            return YggdrasilStyle.this
                    .exchangeImport(organizationId, harborId, importStyle, requestOptions)
                    .sendRaw();
        }

        /**
         * Set the draft's logo: an SVG (32 KiB) or a PNG (64 KiB), checked by its content.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setStyleLogo the request body
         * @return the status, headers and body
         */
        public ApiResponse<CatalogStyle> updateLogo(
                final UUID organizationId, final UUID harborId, final SetStyleLogo setStyleLogo) {
            return updateLogo(organizationId, harborId, setStyleLogo, RequestOptions.none());
        }

        /**
         * Set the draft's logo: an SVG (32 KiB) or a PNG (64 KiB), checked by its content.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setStyleLogo the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CatalogStyle> updateLogo(
                final UUID organizationId,
                final UUID harborId,
                final SetStyleLogo setStyleLogo,
                final RequestOptions requestOptions) {
            return YggdrasilStyle.this
                    .exchangeUpdateLogo(organizationId, harborId, setStyleLogo, requestOptions)
                    .sendRaw();
        }

        /**
         * Remove the draft's logo.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param revision the {@code revision} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<CatalogStyle> deleteLogo(
                final UUID organizationId, final UUID harborId, final Integer revision) {
            return deleteLogo(organizationId, harborId, revision, RequestOptions.none());
        }

        /**
         * Remove the draft's logo.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param revision the {@code revision} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CatalogStyle> deleteLogo(
                final UUID organizationId,
                final UUID harborId,
                final Integer revision,
                final RequestOptions requestOptions) {
            return YggdrasilStyle.this
                    .exchangeDeleteLogo(organizationId, harborId, revision, requestOptions)
                    .sendRaw();
        }

        /**
         * Publish the draft as the next version. The contrast of every pair <code>components.css
         * </code> paints is checked first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param publishStyle the request body
         * @return the status, headers and body
         */
        public ApiResponse<StyleVersion> publish(
                final UUID organizationId, final UUID harborId, final PublishStyle publishStyle) {
            return publish(organizationId, harborId, publishStyle, RequestOptions.none());
        }

        /**
         * Publish the draft as the next version. The contrast of every pair <code>components.css
         * </code> paints is checked first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param publishStyle the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<StyleVersion> publish(
                final UUID organizationId,
                final UUID harborId,
                final PublishStyle publishStyle,
                final RequestOptions requestOptions) {
            return YggdrasilStyle.this
                    .exchangePublish(organizationId, harborId, publishStyle, requestOptions)
                    .sendRaw();
        }
    }
}
