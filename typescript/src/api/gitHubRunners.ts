// this file is @generated

import {
  type CreateGithubConnectionRequest,
  CreateGithubConnectionRequestSerializer,
} from "../models/createGithubConnectionRequest.js";
import {
  type CreateGithubRunnerRequest,
  CreateGithubRunnerRequestSerializer,
} from "../models/createGithubRunnerRequest.js";
import {
  type GithubConnectionResponse,
  GithubConnectionResponseSerializer,
} from "../models/githubConnectionResponse.js";
import {
  type GithubConnectionTarget,
  GithubConnectionTargetSerializer,
} from "../models/githubConnectionTarget.js";
import {
  type GithubRunnerResponse,
  GithubRunnerResponseSerializer,
} from "../models/githubRunnerResponse.js";
import {
  type UpdateGithubConnectionRequest,
  UpdateGithubConnectionRequestSerializer,
} from "../models/updateGithubConnectionRequest.js";
import {
  type UpdateGithubRunnerRequest,
  UpdateGithubRunnerRequestSerializer,
} from "../models/updateGithubRunnerRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The git hub runners operations, reached through the client's `gitHubRunners`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class GitHubRunners {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** List the org's `GithubConnection`s (metadata only, never credentials). */
  public listOrganizationGithubConnections(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GithubConnectionResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/github-connections"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          GithubConnectionResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Create a `GithubConnection`: an org-scoped user-secret holding the GitHub
   * credential (PAT or App key). Write-only — no read endpoint ever returns it.
   *
   * The credential is checked against GitHub before it is stored. When GitHub refuses it,
   * the 400 carries GitHub's own message ("Bad credentials", "Integration not found", …).
   */
  public createOrganizationGithubConnection(
    organizationId: string,
    createGithubConnectionRequest: CreateGithubConnectionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<GithubConnectionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/github-connections"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateGithubConnectionRequestSerializer.serialize(createGithubConnectionRequest)
    );
    return request.send(
      this.requestCtx,
      GithubConnectionResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Update a `GithubConnection` in place: rotate the stored credential, and
   * optionally move the connection to a different GitHub host.
   *
   * The credential is always required, because the stored one is never returned. It is
   * checked against GitHub before anything is overwritten, so a refused credential changes
   * nothing.
   */
  public updateOrganizationGithubConnection(
    organizationId: string,
    name: string,
    updateGithubConnectionRequest: UpdateGithubConnectionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<GithubConnectionResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/github-connections/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(
      UpdateGithubConnectionRequestSerializer.serialize(updateGithubConnectionRequest)
    );
    return request.send(
      this.requestCtx,
      GithubConnectionResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Delete a `GithubConnection` by name.
   *
   * Answers 409 while a pool still references the connection: delete its pools first.
   */
  public deleteOrganizationGithubConnection(
    organizationId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/github-connections/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * List every org/user a stored connection can register a runner pool on.
   *
   * Each target carries the organization login (the value `scope` needs) and, for a GitHub
   * App, the installation id.
   */
  public listOrganizationGithubConnectionTargets(
    organizationId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<GithubConnectionTarget[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/github-connections/{name}/targets"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          GithubConnectionTargetSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** List the environment's GitHub runner pools. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GithubRunnerResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          GithubRunnerResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Create a GitHub runner pool in the environment. 409 if a pool with that name
   * already exists.
   *
   * The GitHub connection it names must exist.
   */
  public create(
    organizationId: string,
    harborId: string,
    createGithubRunnerRequest: CreateGithubRunnerRequest,
    requestOptions?: RequestOptions
  ): APIPromise<GithubRunnerResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateGithubRunnerRequestSerializer.serialize(createGithubRunnerRequest)
    );
    return request.send(
      this.requestCtx,
      GithubRunnerResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get a GitHub runner pool and its status by name. */
  public retrieve(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<GithubRunnerResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      GithubRunnerResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Delete a GitHub runner pool by name.
   *
   * Idempotent: 204 even when already absent.
   */
  public delete(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Edit a `GithubRunner` pool in place.
   *
   * The pool stays registered with GitHub: its `runs-on:` target and its running jobs are
   * kept.
   */
  public update(
    organizationId: string,
    harborId: string,
    name: string,
    updateGithubRunnerRequest: UpdateGithubRunnerRequest,
    requestOptions?: RequestOptions
  ): APIPromise<GithubRunnerResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(
      UpdateGithubRunnerRequestSerializer.serialize(updateGithubRunnerRequest)
    );
    return request.send(
      this.requestCtx,
      GithubRunnerResponseSerializer.parse,
      requestOptions
    );
  }
}
