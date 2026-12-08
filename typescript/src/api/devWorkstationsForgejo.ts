// this file is @generated

import {
  type ForgejoRepoEntry,
  ForgejoRepoEntrySerializer,
} from "../models/forgejoRepoEntry.js";
import { decodeList, decodePath, decodeString } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listDevForgejoRepositories`. */
export interface DevWorkstationsForgejoListDevForgejoRepositoriesOptions {
  /** Case-insensitive substring filter applied on `full_name`. */
  q?: string | undefined;
}

/**
 * The dev workstations forgejo operations, reached through the client's `devWorkstationsForgejo`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsForgejo {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/forgejo/{harbor_id}/repositories`. */
  public listDevForgejoRepositories(
    harborId: string,
    options?: DevWorkstationsForgejoListDevForgejoRepositoriesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ForgejoRepoEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/forgejo/{harbor_id}/repositories"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("q", options?.q);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ForgejoRepoEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches`. */
  public listDevForgejoRepositoryBranches(
    harborId: string,
    owner: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<string[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("owner", owner);
    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          decodeString(item, p, i)
        ),
      requestOptions
    );
  }
}
