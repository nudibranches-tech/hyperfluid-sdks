// this file is @generated

import {
  type FlinkArtifactResponse,
  FlinkArtifactResponseSerializer,
} from "../models/flinkArtifactResponse.js";
import {
  type FlinkArtifactsPage,
  FlinkArtifactsPageSerializer,
} from "../models/flinkArtifactsPage.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import { MultipartBody, type Upload } from "../streaming.js";

/** The query and header parameters of `list`. */
export interface FlinkArtifactsListOptions {
  page?: number | undefined;
  limit?: number | undefined;
  search?: string | undefined;
}

/** Multipart form fields. */
export interface FlinkArtifactsUploadBody {
  /** The jar: at most 256 MiB, a zip with `META-INF/MANIFEST.MF`. */
  file: Upload;
  /** Lowercase letters, digits, `.`, `_` and `-`. */
  name: string;
  version: string;
}

/**
 * The flink artifacts operations, reached through the client's `flinkArtifacts`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FlinkArtifacts {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `DELETE /api/v1/flink-artifacts/{artifact_id}`. */
  public delete(artifactId: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/flink-artifacts/{artifact_id}"
    );

    request.setStyledPathParam("artifact_id", artifactId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    orgId: string,
    harborId: string,
    options?: FlinkArtifactsListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<FlinkArtifactsPage, FlinkArtifactResponse> {
    return new PagePromise<FlinkArtifactsPage, FlinkArtifactResponse>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#list(orgId, harborId, { ...options, page: page }, requestOptions),
      },
      options?.page
    );
  }

  #list(
    orgId: string,
    harborId: string,
    options?: FlinkArtifactsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkArtifactsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    return request.send(
      this.requestCtx,
      FlinkArtifactsPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts`. */
  public upload(
    orgId: string,
    harborId: string,
    body: FlinkArtifactsUploadBody,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkArtifactResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);

    const form = new MultipartBody();
    form.file("file", body.file);
    form.field("name", body.name);
    form.field("version", body.version);
    request.setMultipartBody(form);

    return request.send(
      this.requestCtx,
      FlinkArtifactResponseSerializer.parse,
      requestOptions
    );
  }
}
