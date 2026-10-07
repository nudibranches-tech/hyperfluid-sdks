// this file is @generated

import {
  type DiscoveryResponse,
  DiscoveryResponseSerializer,
} from "../models/discoveryResponse.js";
import {
  type DownloadResponse,
  DownloadResponseSerializer,
} from "../models/downloadResponse.js";
import {
  type VersionsResponse,
  VersionsResponseSerializer,
} from "../models/versionsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The terraform registry operations, reached through the client's `terraformRegistry`. */
export class TerraformRegistry {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /.well-known/terraform.json`. */
  public retrieveTerraform(
    requestOptions?: RequestOptions
  ): APIPromise<DiscoveryResponse> {
    const request = new HyperfluidRequest("GET", "/.well-known/terraform.json");

    return request.send(
      this.requestCtx,
      DiscoveryResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /downloads/terraform-provider/{version}/{filename}`. */
  public downloadArtifact(
    version: string,
    filename: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "GET",
      "/downloads/terraform-provider/{version}/{filename}"
    );

    request.setPathParam("version", version);
    request.setPathParam("filename", filename);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /v1/providers/{namespace}/{provider_type}/versions`. */
  public listProviderVersions(
    namespace: string,
    providerType: string,
    requestOptions?: RequestOptions
  ): APIPromise<VersionsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/v1/providers/{namespace}/{provider_type}/versions"
    );

    request.setPathParam("namespace", namespace);
    request.setPathParam("provider_type", providerType);
    return request.send(
      this.requestCtx,
      VersionsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}`. */
  public download(
    namespace: string,
    providerType: string,
    version: string,
    os: string,
    arch: string,
    requestOptions?: RequestOptions
  ): APIPromise<DownloadResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}"
    );

    request.setPathParam("namespace", namespace);
    request.setPathParam("provider_type", providerType);
    request.setPathParam("version", version);
    request.setPathParam("os", os);
    request.setPathParam("arch", arch);
    return request.send(
      this.requestCtx,
      DownloadResponseSerializer.parse,
      requestOptions
    );
  }
}
