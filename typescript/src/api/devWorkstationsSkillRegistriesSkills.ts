// this file is @generated

import {
  type CreateSkillRequest,
  CreateSkillRequestSerializer,
} from "../models/createSkillRequest.js";
import { type SkillResponse, SkillResponseSerializer } from "../models/skillResponse.js";
import {
  type UpdateSkillRequest,
  UpdateSkillRequestSerializer,
} from "../models/updateSkillRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations skill registries skills operations, reached through the client's `devWorkstationsSkillRegistries.skills`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsSkillRegistriesSkills {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Add a skill to a harbor registry. The body is markdown **without** front
   * matter — the operator composes it when rendering the file into the pod.
   */
  public create(
    harborId: string,
    registryId: string,
    createSkillRequest: CreateSkillRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SkillResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("registry_id", registryId, "simple", false);
    request.setBody(CreateSkillRequestSerializer.serialize(createSkillRequest));
    return request.send(this.requestCtx, SkillResponseSerializer.parse, requestOptions);
  }

  /**
   * Delete a skill. The registry's revision is bumped and the CR re-applied, so
   * the skill stops reaching attached pods on the operator's next pass.
   */
  public delete(
    harborId: string,
    registryId: string,
    skillId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("registry_id", registryId, "simple", false);
    request.setStyledPathParam("skill_id", skillId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** Patch a skill's description or body. `name` is immutable. */
  public update(
    harborId: string,
    registryId: string,
    skillId: string,
    updateSkillRequest: UpdateSkillRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SkillResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("registry_id", registryId, "simple", false);
    request.setStyledPathParam("skill_id", skillId, "simple", false);
    request.setBody(UpdateSkillRequestSerializer.serialize(updateSkillRequest));
    return request.send(this.requestCtx, SkillResponseSerializer.parse, requestOptions);
  }
}
