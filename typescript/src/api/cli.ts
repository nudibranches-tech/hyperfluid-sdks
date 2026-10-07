// this file is @generated

import {
  type CliVersionResponse,
  CliVersionResponseSerializer,
} from "../models/cliVersionResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The cli operations, reached through the client's `cli`. */
export class Cli {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/cli/version`. */
  public retrieveVersion(
    requestOptions?: RequestOptions
  ): APIPromise<CliVersionResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/cli/version");

    return request.send(
      this.requestCtx,
      CliVersionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /downloads/hfctl-darwin-aarch64`. */
  public downloadDarwinAarch64(requestOptions?: RequestOptions): APIPromise<Uint8Array> {
    const request = new HyperfluidRequest("GET", "/downloads/hfctl-darwin-aarch64");

    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** `GET /downloads/hfctl-darwin-aarch64.sha256`. */
  public downloadDarwinAarch64Sha256(
    requestOptions?: RequestOptions
  ): APIPromise<string> {
    const request = new HyperfluidRequest(
      "GET",
      "/downloads/hfctl-darwin-aarch64.sha256"
    );

    return request.sendText(this.requestCtx, requestOptions);
  }

  /** `GET /downloads/hfctl-darwin-x86_64`. */
  public downloadDarwinX86(requestOptions?: RequestOptions): APIPromise<Uint8Array> {
    const request = new HyperfluidRequest("GET", "/downloads/hfctl-darwin-x86_64");

    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** `GET /downloads/hfctl-darwin-x86_64.sha256`. */
  public downloadDarwinX86Sha256(requestOptions?: RequestOptions): APIPromise<string> {
    const request = new HyperfluidRequest("GET", "/downloads/hfctl-darwin-x86_64.sha256");

    return request.sendText(this.requestCtx, requestOptions);
  }

  /** `GET /downloads/hfctl-linux-aarch64`. */
  public downloadAarch64(requestOptions?: RequestOptions): APIPromise<Uint8Array> {
    const request = new HyperfluidRequest("GET", "/downloads/hfctl-linux-aarch64");

    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** `GET /downloads/hfctl-linux-aarch64.sha256`. */
  public downloadAarch64Sha256(requestOptions?: RequestOptions): APIPromise<string> {
    const request = new HyperfluidRequest("GET", "/downloads/hfctl-linux-aarch64.sha256");

    return request.sendText(this.requestCtx, requestOptions);
  }

  /** `GET /downloads/hfctl-linux-x86_64`. */
  public downloadX86(requestOptions?: RequestOptions): APIPromise<Uint8Array> {
    const request = new HyperfluidRequest("GET", "/downloads/hfctl-linux-x86_64");

    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** `GET /downloads/hfctl-linux-x86_64.sha256`. */
  public downloadX86Sha256(requestOptions?: RequestOptions): APIPromise<string> {
    const request = new HyperfluidRequest("GET", "/downloads/hfctl-linux-x86_64.sha256");

    return request.sendText(this.requestCtx, requestOptions);
  }

  /** `GET /downloads/hfctl-windows-x86_64.exe`. */
  public downloadWindowsX86(requestOptions?: RequestOptions): APIPromise<Uint8Array> {
    const request = new HyperfluidRequest("GET", "/downloads/hfctl-windows-x86_64.exe");

    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** `GET /downloads/hfctl-windows-x86_64.exe.sha256`. */
  public downloadWindowsX86Sha256(requestOptions?: RequestOptions): APIPromise<string> {
    const request = new HyperfluidRequest(
      "GET",
      "/downloads/hfctl-windows-x86_64.exe.sha256"
    );

    return request.sendText(this.requestCtx, requestOptions);
  }

  /** `GET /downloads/install.ps1`. */
  public downloadInstallPs1(requestOptions?: RequestOptions): APIPromise<string> {
    const request = new HyperfluidRequest("GET", "/downloads/install.ps1");

    return request.sendText(this.requestCtx, requestOptions);
  }

  /** `GET /downloads/install.sh`. */
  public downloadInstallSh(requestOptions?: RequestOptions): APIPromise<string> {
    const request = new HyperfluidRequest("GET", "/downloads/install.sh");

    return request.sendText(this.requestCtx, requestOptions);
  }
}
