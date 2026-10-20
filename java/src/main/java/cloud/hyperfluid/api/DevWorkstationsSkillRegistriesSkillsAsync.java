// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateSkillRequest;
import cloud.hyperfluid.models.SkillResponse;
import cloud.hyperfluid.models.UpdateSkillRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_skill_registries.skills} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsSkillRegistriesSkillsAsync {
    private final DevWorkstationsSkillRegistriesSkills sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsSkillRegistriesSkillsAsync(DevWorkstationsSkillRegistriesSkills sync) {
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
     * Add a skill to a harbor registry. The body is markdown **without** front matter — the
     * operator composes it when rendering the file into the pod.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param createSkillRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SkillResponse> create(
            final UUID harborId,
            final UUID registryId,
            final CreateSkillRequest createSkillRequest) {
        return create(harborId, registryId, createSkillRequest, RequestOptions.none());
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
    public CompletableFuture<SkillResponse> create(
            final UUID harborId,
            final UUID registryId,
            final CreateSkillRequest createSkillRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(harborId, registryId, createSkillRequest, requestOptions)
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
    public CompletableFuture<Void> delete(
            final UUID harborId, final UUID registryId, final UUID skillId) {
        return delete(harborId, registryId, skillId, RequestOptions.none());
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
    public CompletableFuture<Void> delete(
            final UUID harborId,
            final UUID registryId,
            final UUID skillId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(harborId, registryId, skillId, requestOptions).sendAsync();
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
    public CompletableFuture<SkillResponse> update(
            final UUID harborId,
            final UUID registryId,
            final UUID skillId,
            final UpdateSkillRequest updateSkillRequest) {
        return update(harborId, registryId, skillId, updateSkillRequest, RequestOptions.none());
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
    public CompletableFuture<SkillResponse> update(
            final UUID harborId,
            final UUID registryId,
            final UUID skillId,
            final UpdateSkillRequest updateSkillRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        harborId, registryId, skillId, updateSkillRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Add a skill to a harbor registry. The body is markdown **without** front matter — the
         * operator composes it when rendering the file into the pod.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param createSkillRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SkillResponse>> create(
                final UUID harborId,
                final UUID registryId,
                final CreateSkillRequest createSkillRequest) {
            return create(harborId, registryId, createSkillRequest, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<SkillResponse>> create(
                final UUID harborId,
                final UUID registryId,
                final CreateSkillRequest createSkillRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(harborId, registryId, createSkillRequest, requestOptions)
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
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID harborId, final UUID registryId, final UUID skillId) {
            return delete(harborId, registryId, skillId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID harborId,
                final UUID registryId,
                final UUID skillId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(harborId, registryId, skillId, requestOptions)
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
        public CompletableFuture<ApiResponse<SkillResponse>> update(
                final UUID harborId,
                final UUID registryId,
                final UUID skillId,
                final UpdateSkillRequest updateSkillRequest) {
            return update(harborId, registryId, skillId, updateSkillRequest, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<SkillResponse>> update(
                final UUID harborId,
                final UUID registryId,
                final UUID skillId,
                final UpdateSkillRequest updateSkillRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            harborId, registryId, skillId, updateSkillRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
