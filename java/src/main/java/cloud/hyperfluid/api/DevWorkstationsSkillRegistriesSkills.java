// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateSkillRequest;
import cloud.hyperfluid.models.SkillResponse;
import cloud.hyperfluid.models.UpdateSkillRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_skill_registries.skills} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsSkillRegistriesSkills {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsSkillRegistriesSkills(HyperfluidHttpClient client) {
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
     * Add a skill to a harbor registry. The body is markdown **without** front matter — the
     * operator composes it when rendering the file into the pod.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param createSkillRequest the request body
     * @return the response body
     */
    public SkillResponse create(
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
     * @return the response body
     */
    public SkillResponse create(
            final UUID harborId,
            final UUID registryId,
            final CreateSkillRequest createSkillRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(harborId, registryId, createSkillRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SkillResponse> exchangeCreate(
            final UUID harborId,
            final UUID registryId,
            final CreateSkillRequest createSkillRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(registryId, "registry_id");
        Objects.requireNonNull(createSkillRequest, "body");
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
                        .addPathSegments("skills")
                        .build();
        return client.call("POST", url)
                .json(createSkillRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(SkillResponse.class);
    }

    /**
     * Delete a skill. The registry's revision is bumped and the CR re-applied, so the skill stops
     * reaching attached pods on the operator's next pass.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param skillId the {@code skill_id} path parameter
     */
    public void delete(final UUID harborId, final UUID registryId, final UUID skillId) {
        delete(harborId, registryId, skillId, RequestOptions.none());
    }

    /**
     * Delete a skill. The registry's revision is bumped and the CR re-applied, so the skill stops
     * reaching attached pods on the operator's next pass.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param skillId the {@code skill_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID harborId,
            final UUID registryId,
            final UUID skillId,
            final RequestOptions requestOptions) {
        exchangeDelete(harborId, registryId, skillId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID harborId,
            final UUID registryId,
            final UUID skillId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(registryId, "registry_id");
        Objects.requireNonNull(skillId, "skill_id");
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
                        .addPathSegments("skills")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "skill_id",
                                        Utils.encodePathParam(
                                                "skill_id", skillId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Patch a skill's description or body. <code>name</code> is immutable.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param registryId the {@code registry_id} path parameter
     * @param skillId the {@code skill_id} path parameter
     * @param updateSkillRequest the request body
     * @return the response body
     */
    public SkillResponse update(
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
     * @return the response body
     */
    public SkillResponse update(
            final UUID harborId,
            final UUID registryId,
            final UUID skillId,
            final UpdateSkillRequest updateSkillRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(harborId, registryId, skillId, updateSkillRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SkillResponse> exchangeUpdate(
            final UUID harborId,
            final UUID registryId,
            final UUID skillId,
            final UpdateSkillRequest updateSkillRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(registryId, "registry_id");
        Objects.requireNonNull(skillId, "skill_id");
        Objects.requireNonNull(updateSkillRequest, "body");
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
                        .addPathSegments("skills")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "skill_id",
                                        Utils.encodePathParam(
                                                "skill_id", skillId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateSkillRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(SkillResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<SkillResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<SkillResponse> create(
                final UUID harborId,
                final UUID registryId,
                final CreateSkillRequest createSkillRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsSkillRegistriesSkills.this
                    .exchangeCreate(harborId, registryId, createSkillRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a skill. The registry's revision is bumped and the CR re-applied, so the skill
         * stops reaching attached pods on the operator's next pass.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param skillId the {@code skill_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID harborId,
                final UUID registryId,
                final UUID skillId,
                final RequestOptions requestOptions) {
            return DevWorkstationsSkillRegistriesSkills.this
                    .exchangeDelete(harborId, registryId, skillId, requestOptions)
                    .sendRaw();
        }

        /**
         * Patch a skill's description or body. <code>name</code> is immutable.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param registryId the {@code registry_id} path parameter
         * @param skillId the {@code skill_id} path parameter
         * @param updateSkillRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SkillResponse> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<SkillResponse> update(
                final UUID harborId,
                final UUID registryId,
                final UUID skillId,
                final UpdateSkillRequest updateSkillRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsSkillRegistriesSkills.this
                    .exchangeUpdate(
                            harborId, registryId, skillId, updateSkillRequest, requestOptions)
                    .sendRaw();
        }
    }
}
