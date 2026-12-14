// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CatalogSettings;
import cloud.hyperfluid.models.SettingsHistoryEntry;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.settings} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class YggdrasilSettings {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilSettings(HyperfluidHttpClient client) {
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
     * The catalog's preset, AI model and run limits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public CatalogSettings retrieve(final UUID organizationId, final UUID harborId) {
        return retrieve(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The catalog's preset, AI model and run limits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CatalogSettings retrieve(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CatalogSettings> exchangeRetrieve(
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
                        .addPathSegments("yggdrasil/settings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CatalogSettings.class);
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
     * @return the response body
     */
    public CatalogSettings update(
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
     * @return the response body
     */
    public CatalogSettings update(
            final UUID organizationId,
            final UUID harborId,
            final CatalogSettings catalogSettings,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, harborId, catalogSettings, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CatalogSettings> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final CatalogSettings catalogSettings,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(catalogSettings, "body");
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
                        .addPathSegments("yggdrasil/settings")
                        .build();
        return client.call("PUT", url)
                .json(catalogSettings)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "422")
                .options(requestOptions)
                .returning(CatalogSettings.class);
    }

    /**
     * Who changed the catalog's settings (the model, the preset, the minimum), when, and from what:
     * newest first, the last 100 saves.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<SettingsHistoryEntry> listHistory(final UUID organizationId, final UUID harborId) {
        return listHistory(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Who changed the catalog's settings (the model, the preset, the minimum), when, and from what:
     * newest first, the last 100 saves.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SettingsHistoryEntry> listHistory(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListHistory(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SettingsHistoryEntry>> exchangeListHistory(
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
                        .addPathSegments("yggdrasil/settings/history")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<SettingsHistoryEntry>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The catalog's preset, AI model and run limits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CatalogSettings> retrieve(
                final UUID organizationId, final UUID harborId) {
            return retrieve(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The catalog's preset, AI model and run limits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CatalogSettings> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return YggdrasilSettings.this
                    .exchangeRetrieve(organizationId, harborId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<CatalogSettings> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<CatalogSettings> update(
                final UUID organizationId,
                final UUID harborId,
                final CatalogSettings catalogSettings,
                final RequestOptions requestOptions) {
            return YggdrasilSettings.this
                    .exchangeUpdate(organizationId, harborId, catalogSettings, requestOptions)
                    .sendRaw();
        }

        /**
         * Who changed the catalog's settings (the model, the preset, the minimum), when, and from
         * what: newest first, the last 100 saves.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SettingsHistoryEntry>> listHistory(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<SettingsHistoryEntry>> listHistory(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return YggdrasilSettings.this
                    .exchangeListHistory(organizationId, harborId, requestOptions)
                    .sendRaw();
        }
    }
}
