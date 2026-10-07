// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateSkillRegistryRequest;
import cloud.hyperfluid.models.CreateSkillRequest;
import cloud.hyperfluid.models.SkillRegistryCatalogEntry;
import cloud.hyperfluid.models.SkillRegistryResponse;
import cloud.hyperfluid.models.SkillResponse;
import cloud.hyperfluid.models.UpdateSkillRegistryRequest;
import cloud.hyperfluid.models.UpdateSkillRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_skill_registries} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsSkillRegistriesAsync {
    private final DevWorkstationsSkillRegistries sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsSkillRegistriesAsync(DevWorkstationsSkillRegistries sync) {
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
     * @return the response body, once received
     */
    public CompletableFuture<List<SkillRegistryCatalogEntry>> listDevHarborSkillRegistries(
            final UUID harborId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<List<SkillRegistryCatalogEntry>> listDevHarborSkillRegistries(
            final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListDevHarborSkillRegistries(harborId, requestOptions).sendAsync();
    }

    /**
     * Create a registry in this harbor, optionally with its first skills.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createSkillRegistryRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SkillRegistryResponse> createDevHarborSkillRegistry(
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
     * @return the response body, once received
     */
    public CompletableFuture<SkillRegistryResponse> createDevHarborSkillRegistry(
            final UUID harborId,
            final CreateSkillRegistryRequest createSkillRegistryRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDevHarborSkillRegistry(
                        harborId, createSkillRegistryRequest, requestOptions)
                .sendAsync();
    }

    /**
     * One platform registry, by name, with every skill body. Read-only: it is a chart-installed CR
     * with no row behind it, so nothing here can be edited.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SkillRegistryResponse> retrieveDevHarborSkillRegistryPlatform(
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
     * @return the response body, once received
     */
    public CompletableFuture<SkillRegistryResponse> retrieveDevHarborSkillRegistryPlatform(
            final UUID harborId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDevHarborSkillRegistryPlatform(harborId, name, requestOptions)
                .sendAsync();
    }

    /**
     * One harbor registry with every skill body. A registry id from another harbor is a 404, not a
     * 403 — the console never confirms that someone else's id exists.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SkillRegistryResponse> retrieveDevHarborSkillRegistry(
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
     * @return the response body, once received
     */
    public CompletableFuture<SkillRegistryResponse> retrieveDevHarborSkillRegistry(
            final UUID harborId, final UUID registryId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDevHarborSkillRegistry(harborId, registryId, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevHarborSkillRegistry(
            final UUID harborId, final UUID registryId) {
        return deleteDevHarborSkillRegistry(harborId, registryId, RequestOptions.none());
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevHarborSkillRegistry(
            final UUID harborId, final UUID registryId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDevHarborSkillRegistry(harborId, registryId, requestOptions)
                .sendAsync();
    }

    /**
     * Patch a registry's metadata or root doc. <code>name</code> cannot change: it is the CR name
     * and the in-pod mount directory. Absent fields are untouched; an empty string clears a
     * nullable one.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param updateSkillRegistryRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SkillRegistryResponse> updateDevHarborSkillRegistry(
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
     * @return the response body, once received
     */
    public CompletableFuture<SkillRegistryResponse> updateDevHarborSkillRegistry(
            final UUID harborId,
            final UUID registryId,
            final UpdateSkillRegistryRequest updateSkillRegistryRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDevHarborSkillRegistry(
                        harborId, registryId, updateSkillRegistryRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Add a skill to a harbor registry. The body is markdown **without** front matter — the
     * operator composes it when rendering the file into the pod.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param createSkillRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SkillResponse> createDevHarborSkillRegistrySkill(
            final UUID harborId,
            final UUID registryId,
            final CreateSkillRequest createSkillRequest) {
        return createDevHarborSkillRegistrySkill(
                harborId, registryId, createSkillRequest, RequestOptions.none());
    }

    /**
     * Add a skill to a harbor registry. The body is markdown **without** front matter — the
     * operator composes it when rendering the file into the pod.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param createSkillRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SkillResponse> createDevHarborSkillRegistrySkill(
            final UUID harborId,
            final UUID registryId,
            final CreateSkillRequest createSkillRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDevHarborSkillRegistrySkill(
                        harborId, registryId, createSkillRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Delete a skill. The registry's revision is bumped and the CR re-applied, so the skill stops
     * reaching attached pods on the operator's next pass.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param skillId the {@code skill_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevHarborSkillRegistrySkill(
            final UUID harborId, final UUID registryId, final UUID skillId) {
        return deleteDevHarborSkillRegistrySkill(
                harborId, registryId, skillId, RequestOptions.none());
    }

    /**
     * Delete a skill. The registry's revision is bumped and the CR re-applied, so the skill stops
     * reaching attached pods on the operator's next pass.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param skillId the {@code skill_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevHarborSkillRegistrySkill(
            final UUID harborId,
            final UUID registryId,
            final UUID skillId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteDevHarborSkillRegistrySkill(
                        harborId, registryId, skillId, requestOptions)
                .sendAsync();
    }

    /**
     * Patch a skill's description or body. <code>name</code> is immutable.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param skillId the {@code skill_id} path parameter
     * @param updateSkillRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SkillResponse> updateDevHarborSkillRegistrySkill(
            final UUID harborId,
            final UUID registryId,
            final UUID skillId,
            final UpdateSkillRequest updateSkillRequest) {
        return updateDevHarborSkillRegistrySkill(
                harborId, registryId, skillId, updateSkillRequest, RequestOptions.none());
    }

    /**
     * Patch a skill's description or body. <code>name</code> is immutable.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param skillId the {@code skill_id} path parameter
     * @param updateSkillRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SkillResponse> updateDevHarborSkillRegistrySkill(
            final UUID harborId,
            final UUID registryId,
            final UUID skillId,
            final UpdateSkillRequest updateSkillRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDevHarborSkillRegistrySkill(
                        harborId, registryId, skillId, updateSkillRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SkillRegistryCatalogEntry>>>
                listDevHarborSkillRegistries(final UUID harborId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SkillRegistryCatalogEntry>>>
                listDevHarborSkillRegistries(
                        final UUID harborId, final RequestOptions requestOptions) {
            return sync.exchangeListDevHarborSkillRegistries(harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Create a registry in this harbor, optionally with its first skills.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createSkillRegistryRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillRegistryResponse>> createDevHarborSkillRegistry(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillRegistryResponse>> createDevHarborSkillRegistry(
                final UUID harborId,
                final CreateSkillRegistryRequest createSkillRegistryRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateDevHarborSkillRegistry(
                            harborId, createSkillRegistryRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * One platform registry, by name, with every skill body. Read-only: it is a chart-installed
         * CR with no row behind it, so nothing here can be edited.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillRegistryResponse>>
                retrieveDevHarborSkillRegistryPlatform(final UUID harborId, final String name) {
            return retrieveDevHarborSkillRegistryPlatform(harborId, name, RequestOptions.none());
        }

        /**
         * One platform registry, by name, with every skill body. Read-only: it is a chart-installed
         * CR with no row behind it, so nothing here can be edited.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillRegistryResponse>>
                retrieveDevHarborSkillRegistryPlatform(
                        final UUID harborId,
                        final String name,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDevHarborSkillRegistryPlatform(
                            harborId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * One harbor registry with every skill body. A registry id from another harbor is a 404,
         * not a 403 — the console never confirms that someone else's id exists.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillRegistryResponse>> retrieveDevHarborSkillRegistry(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillRegistryResponse>> retrieveDevHarborSkillRegistry(
                final UUID harborId, final UUID registryId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDevHarborSkillRegistry(harborId, registryId, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevHarborSkillRegistry(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevHarborSkillRegistry(
                final UUID harborId, final UUID registryId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteDevHarborSkillRegistry(harborId, registryId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Patch a registry's metadata or root doc. <code>name</code> cannot change: it is the CR
         * name and the in-pod mount directory. Absent fields are untouched; an empty string clears
         * a nullable one.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param updateSkillRegistryRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillRegistryResponse>> updateDevHarborSkillRegistry(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillRegistryResponse>> updateDevHarborSkillRegistry(
                final UUID harborId,
                final UUID registryId,
                final UpdateSkillRegistryRequest updateSkillRegistryRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDevHarborSkillRegistry(
                            harborId, registryId, updateSkillRegistryRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Add a skill to a harbor registry. The body is markdown **without** front matter — the
         * operator composes it when rendering the file into the pod.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param createSkillRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillResponse>> createDevHarborSkillRegistrySkill(
                final UUID harborId,
                final UUID registryId,
                final CreateSkillRequest createSkillRequest) {
            return createDevHarborSkillRegistrySkill(
                    harborId, registryId, createSkillRequest, RequestOptions.none());
        }

        /**
         * Add a skill to a harbor registry. The body is markdown **without** front matter — the
         * operator composes it when rendering the file into the pod.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param createSkillRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillResponse>> createDevHarborSkillRegistrySkill(
                final UUID harborId,
                final UUID registryId,
                final CreateSkillRequest createSkillRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateDevHarborSkillRegistrySkill(
                            harborId, registryId, createSkillRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a skill. The registry's revision is bumped and the CR re-applied, so the skill
         * stops reaching attached pods on the operator's next pass.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param skillId the {@code skill_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevHarborSkillRegistrySkill(
                final UUID harborId, final UUID registryId, final UUID skillId) {
            return deleteDevHarborSkillRegistrySkill(
                    harborId, registryId, skillId, RequestOptions.none());
        }

        /**
         * Delete a skill. The registry's revision is bumped and the CR re-applied, so the skill
         * stops reaching attached pods on the operator's next pass.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param skillId the {@code skill_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevHarborSkillRegistrySkill(
                final UUID harborId,
                final UUID registryId,
                final UUID skillId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteDevHarborSkillRegistrySkill(
                            harborId, registryId, skillId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Patch a skill's description or body. <code>name</code> is immutable.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param skillId the {@code skill_id} path parameter
         * @param updateSkillRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillResponse>> updateDevHarborSkillRegistrySkill(
                final UUID harborId,
                final UUID registryId,
                final UUID skillId,
                final UpdateSkillRequest updateSkillRequest) {
            return updateDevHarborSkillRegistrySkill(
                    harborId, registryId, skillId, updateSkillRequest, RequestOptions.none());
        }

        /**
         * Patch a skill's description or body. <code>name</code> is immutable.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param skillId the {@code skill_id} path parameter
         * @param updateSkillRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillResponse>> updateDevHarborSkillRegistrySkill(
                final UUID harborId,
                final UUID registryId,
                final UUID skillId,
                final UpdateSkillRequest updateSkillRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDevHarborSkillRegistrySkill(
                            harborId, registryId, skillId, updateSkillRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
