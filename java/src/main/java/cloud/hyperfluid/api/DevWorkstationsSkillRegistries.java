// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateSkillRegistryRequest;
import cloud.hyperfluid.models.SkillRegistryCatalogEntry;
import cloud.hyperfluid.models.SkillRegistryResponse;
import cloud.hyperfluid.models.UpdateSkillRegistryRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_skill_registries} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsSkillRegistries {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final DevWorkstationsSkillRegistriesSkills skills;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsSkillRegistries(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.skills = new DevWorkstationsSkillRegistriesSkills(client);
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
     * The {@code skills} operations.
     *
     * @return the operations
     */
    public DevWorkstationsSkillRegistriesSkills skills() {
        return skills;
    }

    /**
     * The registry catalog for a harbor: its own registries first, then the platform's stock ones.
     * Every entry carries <code>scope</code>, <code>read_only</code>, <code>auto_attach</code> and
     * a skill count — enough to render the Skills tab and the create wizard's picker without a
     * second call.
     *
     * <p>A harbor registry shadows a platform registry of the same name. The agent catalog dedups
     * the other way (built-ins win), but here the two cannot coexist on a workstation regardless of
     * scope: a registry is mounted at <code>/run/skills/&lt;name&gt;</code>, so attaching both
     * would be two volumes claiming one path. Hiding the platform row keeps the picker from
     * offering a pair that cannot both be attached, and the harbor's own authored content is the
     * more specific answer of the two.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<SkillRegistryCatalogEntry> listDevHarborSkillRegistries(final UUID harborId) {
        return listDevHarborSkillRegistries(harborId, RequestOptions.none());
    }

    /**
     * The registry catalog for a harbor: its own registries first, then the platform's stock ones.
     * Every entry carries <code>scope</code>, <code>read_only</code>, <code>auto_attach</code> and
     * a skill count — enough to render the Skills tab and the create wizard's picker without a
     * second call.
     *
     * <p>A harbor registry shadows a platform registry of the same name. The agent catalog dedups
     * the other way (built-ins win), but here the two cannot coexist on a workstation regardless of
     * scope: a registry is mounted at <code>/run/skills/&lt;name&gt;</code>, so attaching both
     * would be two volumes claiming one path. Hiding the platform row keeps the picker from
     * offering a pair that cannot both be attached, and the harbor's own authored content is the
     * more specific answer of the two.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SkillRegistryCatalogEntry> listDevHarborSkillRegistries(
            final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListDevHarborSkillRegistries(harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SkillRegistryCatalogEntry>>
            exchangeListDevHarborSkillRegistries(
                    final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("skill-registries")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<SkillRegistryCatalogEntry>>() {});
    }

    /**
     * Create a registry in this harbor, optionally with its first skills.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createSkillRegistryRequest the request body
     * @return the response body
     */
    public SkillRegistryResponse createDevHarborSkillRegistry(
            final UUID harborId, final CreateSkillRegistryRequest createSkillRegistryRequest) {
        return createDevHarborSkillRegistry(
                harborId, createSkillRegistryRequest, RequestOptions.none());
    }

    /**
     * Create a registry in this harbor, optionally with its first skills.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createSkillRegistryRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SkillRegistryResponse createDevHarborSkillRegistry(
            final UUID harborId,
            final CreateSkillRegistryRequest createSkillRegistryRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateDevHarborSkillRegistry(
                        harborId, createSkillRegistryRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SkillRegistryResponse> exchangeCreateDevHarborSkillRegistry(
            final UUID harborId,
            final CreateSkillRegistryRequest createSkillRegistryRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createSkillRegistryRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("skill-registries")
                        .build();
        return client.call("POST", url)
                .json(createSkillRegistryRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returning(SkillRegistryResponse.class);
    }

    /**
     * One platform registry, by name, with every skill body. Read-only: it is a chart-installed CR
     * with no row behind it, so nothing here can be edited.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public SkillRegistryResponse retrieveDevHarborSkillRegistryPlatform(
            final UUID harborId, final String name) {
        return retrieveDevHarborSkillRegistryPlatform(harborId, name, RequestOptions.none());
    }

    /**
     * One platform registry, by name, with every skill body. Read-only: it is a chart-installed CR
     * with no row behind it, so nothing here can be edited.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SkillRegistryResponse retrieveDevHarborSkillRegistryPlatform(
            final UUID harborId, final String name, final RequestOptions requestOptions) {
        return exchangeRetrieveDevHarborSkillRegistryPlatform(harborId, name, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SkillRegistryResponse>
            exchangeRetrieveDevHarborSkillRegistryPlatform(
                    final UUID harborId, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("skill-registries/platform")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(SkillRegistryResponse.class);
    }

    /**
     * One harbor registry with every skill body. A registry id from another harbor is a 404, not a
     * 403 — the console never confirms that someone else's id exists.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @return the response body
     */
    public SkillRegistryResponse retrieveDevHarborSkillRegistry(
            final UUID harborId, final UUID registryId) {
        return retrieveDevHarborSkillRegistry(harborId, registryId, RequestOptions.none());
    }

    /**
     * One harbor registry with every skill body. A registry id from another harbor is a 404, not a
     * 403 — the console never confirms that someone else's id exists.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SkillRegistryResponse retrieveDevHarborSkillRegistry(
            final UUID harborId, final UUID registryId, final RequestOptions requestOptions) {
        return exchangeRetrieveDevHarborSkillRegistry(harborId, registryId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SkillRegistryResponse> exchangeRetrieveDevHarborSkillRegistry(
            final UUID harborId, final UUID registryId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(registryId, "registry_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("skill-registries")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "registry_id",
                                        Utils.encodePathParam(
                                                "registry_id", registryId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(SkillRegistryResponse.class);
    }

    /**
     * Delete a registry and its projected CR.
     *
     * <p>Workstations that still name it keep the reference: the operator skips a reference that
     * resolves to nothing rather than failing the reconcile, so a delete can never wedge a running
     * pod. The console shows such an attachment as unresolved.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     */
    public void deleteDevHarborSkillRegistry(final UUID harborId, final UUID registryId) {
        deleteDevHarborSkillRegistry(harborId, registryId, RequestOptions.none());
    }

    /**
     * Delete a registry and its projected CR.
     *
     * <p>Workstations that still name it keep the reference: the operator skips a reference that
     * resolves to nothing rather than failing the reconcile, so a delete can never wedge a running
     * pod. The console shows such an attachment as unresolved.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDevHarborSkillRegistry(
            final UUID harborId, final UUID registryId, final RequestOptions requestOptions) {
        exchangeDeleteDevHarborSkillRegistry(harborId, registryId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDevHarborSkillRegistry(
            final UUID harborId, final UUID registryId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(registryId, "registry_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("skill-registries")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "registry_id",
                                        Utils.encodePathParam(
                                                "registry_id", registryId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Patch a registry's metadata or root doc. <code>name</code> cannot change: it is the CR name
     * and the in-pod mount directory. Absent fields are untouched; an empty string clears a
     * nullable one.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param updateSkillRegistryRequest the request body
     * @return the response body
     */
    public SkillRegistryResponse updateDevHarborSkillRegistry(
            final UUID harborId,
            final UUID registryId,
            final UpdateSkillRegistryRequest updateSkillRegistryRequest) {
        return updateDevHarborSkillRegistry(
                harborId, registryId, updateSkillRegistryRequest, RequestOptions.none());
    }

    /**
     * Patch a registry's metadata or root doc. <code>name</code> cannot change: it is the CR name
     * and the in-pod mount directory. Absent fields are untouched; an empty string clears a
     * nullable one.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param updateSkillRegistryRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SkillRegistryResponse updateDevHarborSkillRegistry(
            final UUID harborId,
            final UUID registryId,
            final UpdateSkillRegistryRequest updateSkillRegistryRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDevHarborSkillRegistry(
                        harborId, registryId, updateSkillRegistryRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SkillRegistryResponse> exchangeUpdateDevHarborSkillRegistry(
            final UUID harborId,
            final UUID registryId,
            final UpdateSkillRegistryRequest updateSkillRegistryRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(registryId, "registry_id");
        Objects.requireNonNull(updateSkillRegistryRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("skill-registries")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "registry_id",
                                        Utils.encodePathParam(
                                                "registry_id", registryId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateSkillRegistryRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(SkillRegistryResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code skills} operations.
         *
         * @return the operations
         */
        public DevWorkstationsSkillRegistriesSkills.WithRawResponse skills() {
            return DevWorkstationsSkillRegistries.this.skills.withRawResponse();
        }

        /**
         * The registry catalog for a harbor: its own registries first, then the platform's stock
         * ones. Every entry carries <code>scope</code>, <code>read_only</code>, <code>auto_attach
         * </code> and a skill count — enough to render the Skills tab and the create wizard's
         * picker without a second call.
         *
         * <p>A harbor registry shadows a platform registry of the same name. The agent catalog
         * dedups the other way (built-ins win), but here the two cannot coexist on a workstation
         * regardless of scope: a registry is mounted at <code>/run/skills/&lt;name&gt;</code>, so
         * attaching both would be two volumes claiming one path. Hiding the platform row keeps the
         * picker from offering a pair that cannot both be attached, and the harbor's own authored
         * content is the more specific answer of the two.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SkillRegistryCatalogEntry>> listDevHarborSkillRegistries(
                final UUID harborId) {
            return listDevHarborSkillRegistries(harborId, RequestOptions.none());
        }

        /**
         * The registry catalog for a harbor: its own registries first, then the platform's stock
         * ones. Every entry carries <code>scope</code>, <code>read_only</code>, <code>auto_attach
         * </code> and a skill count — enough to render the Skills tab and the create wizard's
         * picker without a second call.
         *
         * <p>A harbor registry shadows a platform registry of the same name. The agent catalog
         * dedups the other way (built-ins win), but here the two cannot coexist on a workstation
         * regardless of scope: a registry is mounted at <code>/run/skills/&lt;name&gt;</code>, so
         * attaching both would be two volumes claiming one path. Hiding the platform row keeps the
         * picker from offering a pair that cannot both be attached, and the harbor's own authored
         * content is the more specific answer of the two.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SkillRegistryCatalogEntry>> listDevHarborSkillRegistries(
                final UUID harborId, final RequestOptions requestOptions) {
            return DevWorkstationsSkillRegistries.this
                    .exchangeListDevHarborSkillRegistries(harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Create a registry in this harbor, optionally with its first skills.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createSkillRegistryRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SkillRegistryResponse> createDevHarborSkillRegistry(
                final UUID harborId, final CreateSkillRegistryRequest createSkillRegistryRequest) {
            return createDevHarborSkillRegistry(
                    harborId, createSkillRegistryRequest, RequestOptions.none());
        }

        /**
         * Create a registry in this harbor, optionally with its first skills.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createSkillRegistryRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SkillRegistryResponse> createDevHarborSkillRegistry(
                final UUID harborId,
                final CreateSkillRegistryRequest createSkillRegistryRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsSkillRegistries.this
                    .exchangeCreateDevHarborSkillRegistry(
                            harborId, createSkillRegistryRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * One platform registry, by name, with every skill body. Read-only: it is a chart-installed
         * CR with no row behind it, so nothing here can be edited.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SkillRegistryResponse> retrieveDevHarborSkillRegistryPlatform(
                final UUID harborId, final String name) {
            return retrieveDevHarborSkillRegistryPlatform(harborId, name, RequestOptions.none());
        }

        /**
         * One platform registry, by name, with every skill body. Read-only: it is a chart-installed
         * CR with no row behind it, so nothing here can be edited.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SkillRegistryResponse> retrieveDevHarborSkillRegistryPlatform(
                final UUID harborId, final String name, final RequestOptions requestOptions) {
            return DevWorkstationsSkillRegistries.this
                    .exchangeRetrieveDevHarborSkillRegistryPlatform(harborId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * One harbor registry with every skill body. A registry id from another harbor is a 404,
         * not a 403 — the console never confirms that someone else's id exists.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SkillRegistryResponse> retrieveDevHarborSkillRegistry(
                final UUID harborId, final UUID registryId) {
            return retrieveDevHarborSkillRegistry(harborId, registryId, RequestOptions.none());
        }

        /**
         * One harbor registry with every skill body. A registry id from another harbor is a 404,
         * not a 403 — the console never confirms that someone else's id exists.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SkillRegistryResponse> retrieveDevHarborSkillRegistry(
                final UUID harborId, final UUID registryId, final RequestOptions requestOptions) {
            return DevWorkstationsSkillRegistries.this
                    .exchangeRetrieveDevHarborSkillRegistry(harborId, registryId, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a registry and its projected CR.
         *
         * <p>Workstations that still name it keep the reference: the operator skips a reference
         * that resolves to nothing rather than failing the reconcile, so a delete can never wedge a
         * running pod. The console shows such an attachment as unresolved.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevHarborSkillRegistry(
                final UUID harborId, final UUID registryId) {
            return deleteDevHarborSkillRegistry(harborId, registryId, RequestOptions.none());
        }

        /**
         * Delete a registry and its projected CR.
         *
         * <p>Workstations that still name it keep the reference: the operator skips a reference
         * that resolves to nothing rather than failing the reconcile, so a delete can never wedge a
         * running pod. The console shows such an attachment as unresolved.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevHarborSkillRegistry(
                final UUID harborId, final UUID registryId, final RequestOptions requestOptions) {
            return DevWorkstationsSkillRegistries.this
                    .exchangeDeleteDevHarborSkillRegistry(harborId, registryId, requestOptions)
                    .sendRaw();
        }

        /**
         * Patch a registry's metadata or root doc. <code>name</code> cannot change: it is the CR
         * name and the in-pod mount directory. Absent fields are untouched; an empty string clears
         * a nullable one.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param updateSkillRegistryRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SkillRegistryResponse> updateDevHarborSkillRegistry(
                final UUID harborId,
                final UUID registryId,
                final UpdateSkillRegistryRequest updateSkillRegistryRequest) {
            return updateDevHarborSkillRegistry(
                    harborId, registryId, updateSkillRegistryRequest, RequestOptions.none());
        }

        /**
         * Patch a registry's metadata or root doc. <code>name</code> cannot change: it is the CR
         * name and the in-pod mount directory. Absent fields are untouched; an empty string clears
         * a nullable one.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param updateSkillRegistryRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SkillRegistryResponse> updateDevHarborSkillRegistry(
                final UUID harborId,
                final UUID registryId,
                final UpdateSkillRegistryRequest updateSkillRegistryRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsSkillRegistries.this
                    .exchangeUpdateDevHarborSkillRegistry(
                            harborId, registryId, updateSkillRegistryRequest, requestOptions)
                    .sendRaw();
        }
    }
}
