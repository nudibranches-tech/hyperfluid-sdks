// this file is @generated

import {
  type RedTeamRepositoryResponse,
  RedTeamRepositoryResponseSerializer,
} from "../models/redTeamRepositoryResponse.js";
import {
  type RedTeamRepositoryTrendResponse,
  RedTeamRepositoryTrendResponseSerializer,
} from "../models/redTeamRepositoryTrendResponse.js";
import {
  type RegisterRedTeamRepositoryRequest,
  RegisterRedTeamRepositoryRequestSerializer,
} from "../models/registerRedTeamRepositoryRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveTrend`. */
export interface RedTeamRepositoriesRetrieveTrendOptions {
  /** At most 200; default 50. */
  limit?: number | undefined;
}

/**
 * The red team repositories operations, reached through the client's `redTeam.repositories`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RedTeamRepositories {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamRepositoryResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RedTeamRepositoryResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories`. */
  public create(
    organizationId: string,
    harborId: string,
    registerRedTeamRepositoryRequest: RegisterRedTeamRepositoryRequest,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamRepositoryResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      RegisterRedTeamRepositoryRequestSerializer.serialize(
        registerRedTeamRepositoryRequest
      )
    );
    return request.send(
      this.requestCtx,
      RedTeamRepositoryResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}`. */
  public delete(
    organizationId: string,
    harborId: string,
    repositoryId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("repository_id", repositoryId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend`. */
  public retrieveTrend(
    organizationId: string,
    harborId: string,
    repositoryId: string,
    options?: RedTeamRepositoriesRetrieveTrendOptions,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamRepositoryTrendResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("repository_id", repositoryId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      RedTeamRepositoryTrendResponseSerializer.parse,
      requestOptions
    );
  }
}
