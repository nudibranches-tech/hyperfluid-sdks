// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CatalogSettings;
import cloud.hyperfluid.models.SettingsHistoryEntry;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.settings} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilSettingsAsync {
    private final YggdrasilSettings sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilSettingsAsync(YggdrasilSettings sync) {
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
     * The catalog's preset, AI model and run limits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CatalogSettings> retrieve(
            final UUID organizationId, final UUID harborId) {
        return retrieve(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The catalog's preset, AI model and run limits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CatalogSettings> retrieve(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Save the preset, the AI model and the run limits of the catalog.
     *
     * <p>Only a holder of <code>GroupUpdate</code> does: they choose the preset and the model, and
     * the key behind it, that every writer of the catalog then spends. The model's key is a console
     * secret named by id: it must exist, be org-scoped and <code>plaintext</code> (422 <code>
     * model.secret_id: ...</code> otherwise), and no route ever returns its value. A new model's
     * key is then shown to its provider once (a cheap authenticated read, never a generation): 422
     * <code>model.secret_id: the
     * provider refused this key</code> when it refuses it; a provider that could not be asked does
     * not stop the save, and <code>GET …/yggdrasil/readiness</code> says the key was not checked. A
     * body without <code>model</code> removes the model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param catalogSettings the request body
     * @return the response body, once received
     */
    public CompletableFuture<CatalogSettings> update(
            final UUID organizationId, final UUID harborId, final CatalogSettings catalogSettings) {
        return update(organizationId, harborId, catalogSettings, RequestOptions.none());
    }

    /**
     * Save the preset, the AI model and the run limits of the catalog.
     *
     * <p>Only a holder of <code>GroupUpdate</code> does: they choose the preset and the model, and
     * the key behind it, that every writer of the catalog then spends. The model's key is a console
     * secret named by id: it must exist, be org-scoped and <code>plaintext</code> (422 <code>
     * model.secret_id: ...</code> otherwise), and no route ever returns its value. A new model's
     * key is then shown to its provider once (a cheap authenticated read, never a generation): 422
     * <code>model.secret_id: the
     * provider refused this key</code> when it refuses it; a provider that could not be asked does
     * not stop the save, and <code>GET …/yggdrasil/readiness</code> says the key was not checked. A
     * body without <code>model</code> removes the model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param catalogSettings the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CatalogSettings> update(
            final UUID organizationId,
            final UUID harborId,
            final CatalogSettings catalogSettings,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, harborId, catalogSettings, requestOptions)
                .sendAsync();
    }

    /**
     * Who changed the catalog's settings (the model, the preset, the minimum), when, and from what:
     * newest first, the last 100 saves.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SettingsHistoryEntry>> listHistory(
            final UUID organizationId, final UUID harborId) {
        return listHistory(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Who changed the catalog's settings (the model, the preset, the minimum), when, and from what:
     * newest first, the last 100 saves.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SettingsHistoryEntry>> listHistory(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListHistory(organizationId, harborId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The catalog's preset, AI model and run limits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogSettings>> retrieve(
                final UUID organizationId, final UUID harborId) {
            return retrieve(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The catalog's preset, AI model and run limits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogSettings>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * Save the preset, the AI model and the run limits of the catalog.
         *
         * <p>Only a holder of <code>GroupUpdate</code> does: they choose the preset and the model,
         * and the key behind it, that every writer of the catalog then spends. The model's key is a
         * console secret named by id: it must exist, be org-scoped and <code>plaintext</code> (422
         * <code>model.secret_id: ...</code> otherwise), and no route ever returns its value. A new
         * model's key is then shown to its provider once (a cheap authenticated read, never a
         * generation): 422 <code>model.secret_id: the
         * provider refused this key</code> when it refuses it; a provider that could not be asked
         * does not stop the save, and <code>GET …/yggdrasil/readiness</code> says the key was not
         * checked. A body without <code>model</code> removes the model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param catalogSettings the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogSettings>> update(
                final UUID organizationId,
                final UUID harborId,
                final CatalogSettings catalogSettings) {
            return update(organizationId, harborId, catalogSettings, RequestOptions.none());
        }

        /**
         * Save the preset, the AI model and the run limits of the catalog.
         *
         * <p>Only a holder of <code>GroupUpdate</code> does: they choose the preset and the model,
         * and the key behind it, that every writer of the catalog then spends. The model's key is a
         * console secret named by id: it must exist, be org-scoped and <code>plaintext</code> (422
         * <code>model.secret_id: ...</code> otherwise), and no route ever returns its value. A new
         * model's key is then shown to its provider once (a cheap authenticated read, never a
         * generation): 422 <code>model.secret_id: the
         * provider refused this key</code> when it refuses it; a provider that could not be asked
         * does not stop the save, and <code>GET …/yggdrasil/readiness</code> says the key was not
         * checked. A body without <code>model</code> removes the model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param catalogSettings the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CatalogSettings>> update(
                final UUID organizationId,
                final UUID harborId,
                final CatalogSettings catalogSettings,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, harborId, catalogSettings, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Who changed the catalog's settings (the model, the preset, the minimum), when, and from
         * what: newest first, the last 100 saves.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SettingsHistoryEntry>>> listHistory(
                final UUID organizationId, final UUID harborId) {
            return listHistory(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Who changed the catalog's settings (the model, the preset, the minimum), when, and from
         * what: newest first, the last 100 saves.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SettingsHistoryEntry>>> listHistory(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListHistory(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }
    }
}
