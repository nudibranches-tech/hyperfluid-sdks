// this file is @generated

import { type ScmBranch, ScmBranchSerializer } from "../models/scmBranch.js";
import { type ScmRepository, ScmRepositorySerializer } from "../models/scmRepository.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listDevScmBranches`. */
export interface DevWorkstationsScmListDevScmBranchesOptions {
  /**
   * Full repository path as returned in `full_name`: `owner/name` on GitHub,
   * `group/project` or `group/subgroup/project` on GitLab.
   */
  repo: string;
}

/** The query and header parameters of `listDevScmRepositories`. */
export interface DevWorkstationsScmListDevScmRepositoriesOptions {
  /**
   * Case-insensitive substring filter. A repository matches on its
   * `full_name`, and on GitLab also on its display name, which the path is
   * only a slug of (`Billing Service` lives at `acme/billing-service`).
   */
  q?: string | undefined;
}

/** The query and header parameters of `listScmBranches`. */
export interface DevWorkstationsScmListScmBranchesOptions {
  /**
   * Full repository path as returned in `full_name`: `owner/name` on GitHub,
   * `group/project` or `group/subgroup/project` on GitLab.
   */
  repo: string;
}

/** The query and header parameters of `listScmRepositories`. */
export interface DevWorkstationsScmListScmRepositoriesOptions {
  /**
   * Case-insensitive substring filter. A repository matches on its
   * `full_name`, and on GitLab also on its display name, which the path is
   * only a slug of (`Billing Service` lives at `acme/billing-service`).
   */
  q?: string | undefined;
}

/**
 * The dev workstations scm operations, reached through the client's `devWorkstationsScm`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsScm {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/scm/{secret_id}/branches`. */
  public listDevScmBranches(
    secretId: string,
    options: DevWorkstationsScmListDevScmBranchesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ScmBranch[]> {
    const request = new HyperfluidRequest("GET", "/api/dev/scm/{secret_id}/branches");

    request.setStyledPathParam("secret_id", secretId, "simple", false);
    request.setQueryParam("repo", options.repo);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ScmBranchSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/dev/scm/{secret_id}/repositories`. */
  public listDevScmRepositories(
    secretId: string,
    options?: DevWorkstationsScmListDevScmRepositoriesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ScmRepository[]> {
    const request = new HyperfluidRequest("GET", "/api/dev/scm/{secret_id}/repositories");

    request.setStyledPathParam("secret_id", secretId, "simple", false);
    request.setQueryParam("q", options?.q);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ScmRepositorySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/scm/{secret_id}/branches`. */
  public listScmBranches(
    secretId: string,
    options: DevWorkstationsScmListScmBranchesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ScmBranch[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/scm/{secret_id}/branches");

    request.setStyledPathParam("secret_id", secretId, "simple", false);
    request.setQueryParam("repo", options.repo);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ScmBranchSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/scm/{secret_id}/repositories`. */
  public listScmRepositories(
    secretId: string,
    options?: DevWorkstationsScmListScmRepositoriesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ScmRepository[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/scm/{secret_id}/repositories");

    request.setStyledPathParam("secret_id", secretId, "simple", false);
    request.setQueryParam("q", options?.q);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ScmRepositorySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
