// this file is @generated

import {
  type CreateSkillRegistryRequest,
  CreateSkillRegistryRequestSerializer,
} from "../models/createSkillRegistryRequest.js";
import {
  type SkillRegistryCatalogEntry,
  SkillRegistryCatalogEntrySerializer,
} from "../models/skillRegistryCatalogEntry.js";
import {
  type SkillRegistryResponse,
  SkillRegistryResponseSerializer,
} from "../models/skillRegistryResponse.js";
import {
  type UpdateSkillRegistryRequest,
  UpdateSkillRegistryRequestSerializer,
} from "../models/updateSkillRegistryRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { DevWorkstationsSkillRegistriesSkills } from "./devWorkstationsSkillRegistriesSkills.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations skill registries operations, reached through the client's `devWorkstationsSkillRegistries`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsSkillRegistries {
  private _skills?: DevWorkstationsSkillRegistriesSkills;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The skills operations. */
  public get skills(): DevWorkstationsSkillRegistriesSkills {
    this._skills ??= new DevWorkstationsSkillRegistriesSkills(this.requestCtx);
    return this._skills;
  }

  /**
   * The registry catalog for a harbor: its own registries first, then the
   * platform's stock ones. Every entry carries `scope`, `read_only`,
   * `auto_attach` and a skill count — enough to render the Skills tab and the
   * create wizard's picker without a second call.
   *
   * A registry of the environment hides a platform registry of the same name: a
   * workstation cannot have both attached.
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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          SkillRegistryCatalogEntrySerializer.parse(item, decodePath(p, i))
        ),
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

  /** One platform registry, by name, with every skill body. */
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
   * Delete a skill registry.
   *
   * Workstations that still name it keep running and keep the reference, which the console shows as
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
   * Patch a registry's metadata or root doc. `name` cannot change. Absent fields are untouched; an
   * empty string clears a nullable one.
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
}
