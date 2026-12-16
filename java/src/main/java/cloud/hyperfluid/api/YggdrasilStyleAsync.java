// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CatalogStyle;
import cloud.hyperfluid.models.ImportStyle;
import cloud.hyperfluid.models.PublishStyle;
import cloud.hyperfluid.models.SaveStyleDraft;
import cloud.hyperfluid.models.SetStyleEditors;
import cloud.hyperfluid.models.SetStyleLogo;
import cloud.hyperfluid.models.StyleHistoryEntry;
import cloud.hyperfluid.models.StyleImport;
import cloud.hyperfluid.models.StyleVersion;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.style} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilStyleAsync {
    private final YggdrasilStyle sync;
    private final WithRawResponse withRawResponse;

    private final YggdrasilStyleVersionsAsync versions;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilStyleAsync(YggdrasilStyle sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.versions = new YggdrasilStyleVersionsAsync(sync.versions());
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
    public YggdrasilStyleVersionsAsync versions() {
        return versions;
    }

    /**
     * The catalog's Style: the draft, the latest version, the contrast of the draft and what the
     * caller may do (<code>can_edit_style</code>, <code>can_name_editors</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CatalogStyle> retrieve(
            final UUID organizationId, final UUID harborId) {
        return retrieve(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The catalog's Style: the draft, the latest version, the contrast of the draft and what the
     * caller may do (<code>can_edit_style</code>, <code>can_name_editors</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CatalogStyle> retrieve(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Save the draft's values, as the caller saw it at <code>revision</code>. A save that changes
     * nothing keeps the revision.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param saveStyleDraft the request body
     * @return the response body, once received
     */
    public CompletableFuture<CatalogStyle> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<CatalogStyle> update(
            final UUID organizationId,
            final UUID harborId,
            final SaveStyleDraft saveStyleDraft,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, harborId, saveStyleDraft, requestOptions)
                .sendAsync();
    }

    /**
     * Name the team that edits the Style (or clear it), under the Style's revision. A catalog admin
     * only.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setStyleEditors the request body
     * @return the response body, once received
     */
    public CompletableFuture<CatalogStyle> updateEditors(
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
     * @return the response body, once received
     */
    public CompletableFuture<CatalogStyle> updateEditors(
            final UUID organizationId,
            final UUID harborId,
            final SetStyleEditors setStyleEditors,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateEditors(organizationId, harborId, setStyleEditors, requestOptions)
                .sendAsync();
    }

    /**
     * The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Map<String, Object>> export(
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
     * @return the response body, once received
     */
    public CompletableFuture<Map<String, Object>> export(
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
     * @return the response body, once received
     */
    public CompletableFuture<Map<String, Object>> export(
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
     * @return the response body, once received
     */
    public CompletableFuture<Map<String, Object>> export(
            final UUID organizationId,
            final UUID harborId,
            final YggdrasilStyleExportOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeExport(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * Who did what to the Style, newest first, the last 100 changes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<StyleHistoryEntry>> listHistory(
            final UUID organizationId, final UUID harborId) {
        return listHistory(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Who did what to the Style, newest first, the last 100 changes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<StyleHistoryEntry>> listHistory(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListHistory(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Merge a design tokens document into the draft. Aliases and unknown tokens are refused, each
     * with its path.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param importStyle the request body
     * @return the response body, once received
     */
    public CompletableFuture<StyleImport> importYggdrasilStyle(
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
     * @return the response body, once received
     */
    public CompletableFuture<StyleImport> importYggdrasilStyle(
            final UUID organizationId,
            final UUID harborId,
            final ImportStyle importStyle,
            final RequestOptions requestOptions) {
        return sync.exchangeImport(organizationId, harborId, importStyle, requestOptions)
                .sendAsync();
    }

    /**
     * Set the draft's logo: an SVG (32 KiB) or a PNG (64 KiB), checked by its content.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setStyleLogo the request body
     * @return the response body, once received
     */
    public CompletableFuture<CatalogStyle> updateLogo(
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
     * @return the response body, once received
     */
    public CompletableFuture<CatalogStyle> updateLogo(
            final UUID organizationId,
            final UUID harborId,
            final SetStyleLogo setStyleLogo,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateLogo(organizationId, harborId, setStyleLogo, requestOptions)
                .sendAsync();
    }

    /**
     * Remove the draft's logo.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param revision the {@code revision} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<CatalogStyle> deleteLogo(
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
     * @return the response body, once received
     */
    public CompletableFuture<CatalogStyle> deleteLogo(
            final UUID organizationId,
            final UUID harborId,
            final Integer revision,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteLogo(organizationId, harborId, revision, requestOptions)
                .sendAsync();
    }

    /**
     * Publish the draft as the next version. The contrast of every pair <code>components.css</code>
     * paints is checked first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param publishStyle the request body
     * @return the response body, once received
     */
    public CompletableFuture<StyleVersion> publish(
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
     * @return the response body, once received
     */
    public CompletableFuture<StyleVersion> publish(
            final UUID organizationId,
            final UUID harborId,
            final PublishStyle publishStyle,
            final RequestOptions requestOptions) {
        return sync.exchangePublish(organizationId, harborId, publishStyle, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code versions} operations.
         *
         * @return the operations
         */
        public YggdrasilStyleVersionsAsync.WithRawResponse versions() {
            return YggdrasilStyleAsync.this.versions.withRawResponse();
        }

        /**
         * The catalog's Style: the draft, the latest version, the contrast of the draft and what
         * the caller may do (<code>can_edit_style</code>, <code>can_name_editors</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogStyle>> retrieve(
                final UUID organizationId, final UUID harborId) {
            return retrieve(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The catalog's Style: the draft, the latest version, the contrast of the draft and what
         * the caller may do (<code>can_edit_style</code>, <code>can_name_editors</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogStyle>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Save the draft's values, as the caller saw it at <code>revision</code>. A save that
         * changes nothing keeps the revision.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param saveStyleDraft the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogStyle>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogStyle>> update(
                final UUID organizationId,
                final UUID harborId,
                final SaveStyleDraft saveStyleDraft,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, harborId, saveStyleDraft, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Name the team that edits the Style (or clear it), under the Style's revision. A catalog
         * admin only.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setStyleEditors the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogStyle>> updateEditors(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogStyle>> updateEditors(
                final UUID organizationId,
                final UUID harborId,
                final SetStyleEditors setStyleEditors,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateEditors(
                            organizationId, harborId, setStyleEditors, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Map<String, Object>>> export(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Map<String, Object>>> export(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Map<String, Object>>> export(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Map<String, Object>>> export(
                final UUID organizationId,
                final UUID harborId,
                final YggdrasilStyleExportOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeExport(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Who did what to the Style, newest first, the last 100 changes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<StyleHistoryEntry>>> listHistory(
                final UUID organizationId, final UUID harborId) {
            return listHistory(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Who did what to the Style, newest first, the last 100 changes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<StyleHistoryEntry>>> listHistory(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListHistory(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Merge a design tokens document into the draft. Aliases and unknown tokens are refused,
         * each with its path.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param importStyle the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StyleImport>> importYggdrasilStyle(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StyleImport>> importYggdrasilStyle(
                final UUID organizationId,
                final UUID harborId,
                final ImportStyle importStyle,
                final RequestOptions requestOptions) {
            return sync.exchangeImport(organizationId, harborId, importStyle, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Set the draft's logo: an SVG (32 KiB) or a PNG (64 KiB), checked by its content.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setStyleLogo the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogStyle>> updateLogo(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogStyle>> updateLogo(
                final UUID organizationId,
                final UUID harborId,
                final SetStyleLogo setStyleLogo,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateLogo(organizationId, harborId, setStyleLogo, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Remove the draft's logo.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param revision the {@code revision} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogStyle>> deleteLogo(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogStyle>> deleteLogo(
                final UUID organizationId,
                final UUID harborId,
                final Integer revision,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteLogo(organizationId, harborId, revision, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Publish the draft as the next version. The contrast of every pair <code>components.css
         * </code> paints is checked first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param publishStyle the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StyleVersion>> publish(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StyleVersion>> publish(
                final UUID organizationId,
                final UUID harborId,
                final PublishStyle publishStyle,
                final RequestOptions requestOptions) {
            return sync.exchangePublish(organizationId, harborId, publishStyle, requestOptions)
                    .sendRawAsync();
        }
    }
}
