// this file is @generated

import {
  type HelmConversionPullRequestsRequest,
  HelmConversionPullRequestsRequestSerializer,
} from "../models/helmConversionPullRequestsRequest.js";
import {
  type HelmConversionRepositoryResponse,
  HelmConversionRepositoryResponseSerializer,
} from "../models/helmConversionRepositoryResponse.js";
import {
  type RegisterHelmConversionRepositoryRequest,
  RegisterHelmConversionRepositoryRequestSerializer,
} from "../models/registerHelmConversionRepositoryRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The helm conversion repositories operations, reached through the client's `helmConversion.repositories`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class HelmConversionRepositories {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HelmConversionRepositoryResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          HelmConversionRepositoryResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories`. */
  public create(
    organizationId: string,
    harborId: string,
    registerHelmConversionRepositoryRequest: RegisterHelmConversionRepositoryRequest,
    requestOptions?: RequestOptions
  ): APIPromise<HelmConversionRepositoryResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      RegisterHelmConversionRepositoryRequestSerializer.serialize(
        registerHelmConversionRepositoryRequest
      )
    );
    return request.send(
      this.requestCtx,
      HelmConversionRepositoryResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}`. */
  public delete(
    organizationId: string,
    harborId: string,
    repositoryId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("repository_id", repositoryId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests`. */
  public updatePullRequests(
    organizationId: string,
    harborId: string,
    repositoryId: string,
    helmConversionPullRequestsRequest: HelmConversionPullRequestsRequest,
    requestOptions?: RequestOptions
  ): APIPromise<HelmConversionRepositoryResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("repository_id", repositoryId, "simple", false);
    request.setBody(
      HelmConversionPullRequestsRequestSerializer.serialize(
        helmConversionPullRequestsRequest
      )
    );
    return request.send(
      this.requestCtx,
      HelmConversionRepositoryResponseSerializer.parse,
      requestOptions
    );
  }
}
