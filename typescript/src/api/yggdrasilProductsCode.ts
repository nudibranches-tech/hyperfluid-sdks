// this file is @generated

import { type CodeCompare, CodeCompareSerializer } from "../models/codeCompare.js";
import { type CodeFile, CodeFileSerializer } from "../models/codeFile.js";
import { type CodeTree, CodeTreeSerializer } from "../models/codeTree.js";
import { type FileDiff, FileDiffSerializer } from "../models/fileDiff.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveCompare`. */
export interface YggdrasilProductsCodeRetrieveCompareOptions {
  /** The commit to compare from; absent, the first parent of `head`: the commit `head` alone. */
  base?: string | undefined;
  /** A commit or a branch. */
  head: string;
}

/** The query and header parameters of `retrieveDiff`. */
export interface YggdrasilProductsCodeRetrieveDiffOptions {
  /** The commit the file is compared from; absent, the file is new at `head`. */
  base?: string | undefined;
  head: string;
  /** From the repository root, inside the product's directory. */
  path: string;
}

/** The query and header parameters of `retrieveFile`. */
export interface YggdrasilProductsCodeRetrieveFileOptions {
  /** A branch or a commit; the product's `main` by default. */
  ref?: string | undefined;
  /** From the repository root, inside the product's directory. */
  path: string;
}

/** The query and header parameters of `retrieveTree`. */
export interface YggdrasilProductsCodeRetrieveTreeOptions {
  /** A branch or a commit; the product's `main` by default. */
  ref?: string | undefined;
}

/**
 * The yggdrasil products code operations, reached through the client's `yggdrasil.products.code`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilProductsCode {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The commits of `head` that `base` lacks and the files they change in the product's directory;
   * without `base`, one commit against its parent.
   */
  public retrieveCompare(
    organizationId: string,
    harborId: string,
    productId: string,
    options: YggdrasilProductsCodeRetrieveCompareOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeCompare> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/compare"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setQueryParam("base", options?.base);
    request.setQueryParam("head", options.head);
    return request.send(this.requestCtx, CodeCompareSerializer.parse, requestOptions);
  }

  /** One file of the product from `base` to `head`, line by line, in hunks with their context. */
  public retrieveDiff(
    organizationId: string,
    harborId: string,
    productId: string,
    options: YggdrasilProductsCodeRetrieveDiffOptions,
    requestOptions?: RequestOptions
  ): APIPromise<FileDiff> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/diff"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setQueryParam("base", options?.base);
    request.setQueryParam("head", options.head);
    request.setQueryParam("path", options.path);
    return request.send(this.requestCtx, FileDiffSerializer.parse, requestOptions);
  }

  /** One file of the product at a branch or a commit, with its text when it is text the console shows. */
  public retrieveFile(
    organizationId: string,
    harborId: string,
    productId: string,
    options: YggdrasilProductsCodeRetrieveFileOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeFile> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/file"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setQueryParam("ref", options?.ref);
    request.setQueryParam("path", options.path);
    return request.send(this.requestCtx, CodeFileSerializer.parse, requestOptions);
  }

  /** The files of the product's directory at a branch or a commit, with their sizes. */
  public retrieveTree(
    organizationId: string,
    harborId: string,
    productId: string,
    options?: YggdrasilProductsCodeRetrieveTreeOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeTree> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/tree"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setQueryParam("ref", options?.ref);
    return request.send(this.requestCtx, CodeTreeSerializer.parse, requestOptions);
  }
}
