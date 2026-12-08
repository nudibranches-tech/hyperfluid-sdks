// this file is @generated

import { type BranchList, BranchListSerializer } from "../models/branchList.js";
import {
  type CheckoutRequest,
  CheckoutRequestSerializer,
} from "../models/checkoutRequest.js";
import { type CommitRequest, CommitRequestSerializer } from "../models/commitRequest.js";
import {
  type CommitResponse,
  CommitResponseSerializer,
} from "../models/commitResponse.js";
import {
  type DiscardRequest,
  DiscardRequestSerializer,
} from "../models/discardRequest.js";
import { type GitDiff, GitDiffSerializer } from "../models/gitDiff.js";
import { type GitRepoStatus, GitRepoStatusSerializer } from "../models/gitRepoStatus.js";
import { type PrRequest, PrRequestSerializer } from "../models/prRequest.js";
import { type PrResponse, PrResponseSerializer } from "../models/prResponse.js";
import { type PrSummary, PrSummarySerializer } from "../models/prSummary.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listDevWorkstationAgentGitBranches`. */
export interface DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions {
  /**
   * Clone directory under `/workspace`, as returned by
   * `GET /api/dev/workstations/{id}/repositories`.
   */
  repo?: string | undefined;
}

/** The query and header parameters of `agentGitCheckoutDevWorkstation`. */
export interface DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions {
  /**
   * Clone directory under `/workspace`, as returned by
   * `GET /api/dev/workstations/{id}/repositories`.
   */
  repo?: string | undefined;
}

/** The query and header parameters of `agentGitCommitDevWorkstation`. */
export interface DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions {
  /**
   * Clone directory under `/workspace`, as returned by
   * `GET /api/dev/workstations/{id}/repositories`.
   */
  repo?: string | undefined;
}

/** The query and header parameters of `retrieveDevWorkstationAgentGitDiff`. */
export interface DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions {
  /**
   * Clone directory under `/workspace`, as returned by
   * `GET /api/dev/workstations/{id}/repositories`.
   */
  repo?: string | undefined;
}

/** The query and header parameters of `agentGitDiscardDevWorkstation`. */
export interface DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions {
  /**
   * Clone directory under `/workspace`, as returned by
   * `GET /api/dev/workstations/{id}/repositories`.
   */
  repo?: string | undefined;
}

/** The query and header parameters of `agentGitDevWorkstation`. */
export interface DevWorkstationsGitOpsAgentGitDevWorkstationOptions {
  /**
   * Clone directory under `/workspace`, as returned by
   * `GET /api/dev/workstations/{id}/repositories`.
   */
  repo?: string | undefined;
}

/** The query and header parameters of `listDevWorkstationAgentGitPrs`. */
export interface DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions {
  /**
   * Clone directory under `/workspace`, as returned by
   * `GET /api/dev/workstations/{id}/repositories`.
   */
  repo?: string | undefined;
}

/**
 * The dev workstations git ops operations, reached through the client's `devWorkstationsGitOps`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsGitOps {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/agent/git/branches`. */
  public listDevWorkstationAgentGitBranches(
    id: string,
    options?: DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BranchList> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/git/branches"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("repo", options?.repo);
    return request.send(this.requestCtx, BranchListSerializer.parse, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/git/checkout`. */
  public agentGitCheckoutDevWorkstation(
    id: string,
    checkoutRequest: CheckoutRequest,
    options?: DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BranchList> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/git/checkout"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("repo", options?.repo);
    request.setBody(CheckoutRequestSerializer.serialize(checkoutRequest));
    return request.send(this.requestCtx, BranchListSerializer.parse, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/git/commit`. */
  public agentGitCommitDevWorkstation(
    id: string,
    commitRequest: CommitRequest,
    options?: DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CommitResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/git/commit"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("repo", options?.repo);
    request.setBody(CommitRequestSerializer.serialize(commitRequest));
    return request.send(this.requestCtx, CommitResponseSerializer.parse, requestOptions);
  }

  /** `GET /api/dev/workstations/{id}/agent/git/diff`. */
  public retrieveDevWorkstationAgentGitDiff(
    id: string,
    options?: DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions,
    requestOptions?: RequestOptions
  ): APIPromise<GitDiff> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/git/diff"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("repo", options?.repo);
    return request.send(this.requestCtx, GitDiffSerializer.parse, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/git/discard`. */
  public agentGitDiscardDevWorkstation(
    id: string,
    discardRequest: DiscardRequest,
    options?: DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/git/discard"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("repo", options?.repo);
    request.setBody(DiscardRequestSerializer.serialize(discardRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/git/pr`. */
  public agentGitDevWorkstation(
    id: string,
    prRequest: PrRequest,
    options?: DevWorkstationsGitOpsAgentGitDevWorkstationOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PrResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/git/pr"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("repo", options?.repo);
    request.setBody(PrRequestSerializer.serialize(prRequest));
    return request.send(this.requestCtx, PrResponseSerializer.parse, requestOptions);
  }

  /** `GET /api/dev/workstations/{id}/agent/git/prs`. */
  public listDevWorkstationAgentGitPrs(
    id: string,
    options?: DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PrSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/git/prs"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("repo", options?.repo);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          PrSummarySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/dev/workstations/{id}/agent/git/repos`. */
  public listDevWorkstationAgentGitRepos(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<GitRepoStatus[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/git/repos"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          GitRepoStatusSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
