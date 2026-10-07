// this file is @generated

import {
  type CreateSkillRegistryRequest,
  CreateSkillRegistryRequestSerializer,
} from "../models/createSkillRegistryRequest.js";
import {
  type CreateSkillRequest,
  CreateSkillRequestSerializer,
} from "../models/createSkillRequest.js";
import {
  type SkillRegistryCatalogEntry,
  SkillRegistryCatalogEntrySerializer,
} from "../models/skillRegistryCatalogEntry.js";
import {
  type SkillRegistryResponse,
  SkillRegistryResponseSerializer,
} from "../models/skillRegistryResponse.js";
import { type SkillResponse, SkillResponseSerializer } from "../models/skillResponse.js";
import {
  type UpdateSkillRegistryRequest,
  UpdateSkillRegistryRequestSerializer,
} from "../models/updateSkillRegistryRequest.js";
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

/** The dev workstations skill registries operations, reached through the client's `devWorkstationsSkillRegistries`. */
export class DevWorkstationsSkillRegistries {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The registry catalog for a harbor: its own registries first, then the
   * platform's stock ones. Every entry carries `scope`, `read_only`,
   * `auto_attach` and a skill count — enough to render the Skills tab and the
   * create wizard's picker without a second call.
   *
   * A harbor registry shadows a platform registry of the same name. The agent
   * catalog dedups the other way (built-ins win), but here the two cannot
   * coexist on a workstation regardless of scope: a registry is mounted at
   * `/run/skills/<name>`, so attaching both would be two volumes claiming one
   * path. Hiding the platform row keeps the picker from offering a pair that
   * cannot both be attached, and the harbor's own authored content is the more
   * specific answer of the two.
   */
  public listDevHarborSkillRegistries(
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SkillRegistryCatalogEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/harbors/{harbor_id}/skill-registries"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) =>
        json.map((item) => SkillRegistryCatalogEntrySerializer.parse(item)),
      requestOptions
    );
  }

  /** Create a registry in this harbor, optionally with its first skills. */
  public createDevHarborSkillRegistry(
    harborId: string,
    createSkillRegistryRequest: CreateSkillRegistryRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SkillRegistryResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/harbors/{harbor_id}/skill-registries"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateSkillRegistryRequestSerializer.serialize(createSkillRegistryRequest)
    );
    return request.send(
      this.requestCtx,
      SkillRegistryResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * One platform registry, by name, with every skill body. Read-only: it is a
   * chart-installed CR with no row behind it, so nothing here can be edited.
   */
  public retrieveDevHarborSkillRegistryPlatform(
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<SkillRegistryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/harbors/{harbor_id}/skill-registries/platform/{name}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      SkillRegistryResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * One harbor registry with every skill body. A registry id from another harbor
   * is a 404, not a 403 — the console never confirms that someone else's id
   * exists.
   */
  public retrieveDevHarborSkillRegistry(
    harborId: string,
    registryId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SkillRegistryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("registry_id", registryId, "simple", false);
    return request.send(
      this.requestCtx,
      SkillRegistryResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Delete a registry and its projected CR.
   *
   * Workstations that still name it keep the reference: the operator skips a
   * reference that resolves to nothing rather than failing the reconcile, so a
   * delete can never wedge a running pod. The console shows such an attachment as
   * unresolved.
   */
  public deleteDevHarborSkillRegistry(
    harborId: string,
    registryId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("registry_id", registryId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Patch a registry's metadata or root doc. `name` cannot change: it is the CR
   * name and the in-pod mount directory. Absent fields are untouched; an empty
   * string clears a nullable one.
   */
  public updateDevHarborSkillRegistry(
    harborId: string,
    registryId: string,
    updateSkillRegistryRequest: UpdateSkillRegistryRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SkillRegistryResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("registry_id", registryId, "simple", false);
    request.setBody(
      UpdateSkillRegistryRequestSerializer.serialize(updateSkillRegistryRequest)
    );
    return request.send(
      this.requestCtx,
      SkillRegistryResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Add a skill to a harbor registry. The body is markdown **without** front
   * matter — the operator composes it when rendering the file into the pod.
   */
  public createDevHarborSkillRegistrySkill(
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
  public deleteDevHarborSkillRegistrySkill(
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
  public updateDevHarborSkillRegistrySkill(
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
