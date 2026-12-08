// this file is @generated

import {
  type AddWorkstationRepositoryResponse,
  AddWorkstationRepositoryResponseSerializer,
} from "../models/addWorkstationRepositoryResponse.js";
import {
  type WorkstationRepositoryInput,
  WorkstationRepositoryInputSerializer,
} from "../models/workstationRepositoryInput.js";
import {
  type WorkstationRepositoryResponse,
  WorkstationRepositoryResponseSerializer,
} from "../models/workstationRepositoryResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations repositories operations, reached through the client's `devWorkstationsRepositories`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsRepositories {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/repositories`. */
  public listDevWorkstationRepositories(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationRepositoryResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/repositories"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          WorkstationRepositoryResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/repositories`. */
  public createDevWorkstationRepository(
    id: string,
    workstationRepositoryInput: WorkstationRepositoryInput,
    requestOptions?: RequestOptions
  ): APIPromise<AddWorkstationRepositoryResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/repositories"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      WorkstationRepositoryInputSerializer.serialize(workstationRepositoryInput)
    );
    return request.send(
      this.requestCtx,
      AddWorkstationRepositoryResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/dev/workstations/{id}/repositories/{repo_id}`. */
  public deleteDevWorkstationRepository(
    id: string,
    repoId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/dev/workstations/{id}/repositories/{repo_id}"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setStyledPathParam("repo_id", repoId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
