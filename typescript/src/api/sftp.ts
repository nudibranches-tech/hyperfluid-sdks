// this file is @generated

import {
  type CreateSftpAccountRequest,
  CreateSftpAccountRequestSerializer,
} from "../models/createSftpAccountRequest.js";
import {
  type PatchSftpAccountRequest,
  PatchSftpAccountRequestSerializer,
} from "../models/patchSftpAccountRequest.js";
import {
  type PatchSftpSettingsRequest,
  PatchSftpSettingsRequestSerializer,
} from "../models/patchSftpSettingsRequest.js";
import {
  type SftpAccountView,
  SftpAccountViewSerializer,
} from "../models/sftpAccountView.js";
import {
  type SftpBucketView,
  SftpBucketViewSerializer,
} from "../models/sftpBucketView.js";
import { type SftpKeyInput, SftpKeyInputSerializer } from "../models/sftpKeyInput.js";
import { type SftpKeyView, SftpKeyViewSerializer } from "../models/sftpKeyView.js";
import {
  type SftpSettingsView,
  SftpSettingsViewSerializer,
} from "../models/sftpSettingsView.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The sftp operations, reached through the client's `sftp`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Sftp {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/harbors/{harbor_id}/sftp-accounts`. */
  public listHarborSftpAccounts(
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SftpAccountView[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/sftp-accounts"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          SftpAccountViewSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/sftp-accounts`. */
  public createHarborSftpAccount(
    harborId: string,
    createSftpAccountRequest: CreateSftpAccountRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SftpAccountView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/sftp-accounts"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateSftpAccountRequestSerializer.serialize(createSftpAccountRequest)
    );
    return request.send(this.requestCtx, SftpAccountViewSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`. */
  public retrieveHarborSftpAccount(
    harborId: string,
    accountId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SftpAccountView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("account_id", accountId, "simple", false);
    return request.send(this.requestCtx, SftpAccountViewSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`. */
  public deleteHarborSftpAccount(
    harborId: string,
    accountId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("account_id", accountId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`. */
  public updateHarborSftpAccount(
    harborId: string,
    accountId: string,
    patchSftpAccountRequest: PatchSftpAccountRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SftpAccountView> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("account_id", accountId, "simple", false);
    request.setBody(PatchSftpAccountRequestSerializer.serialize(patchSftpAccountRequest));
    return request.send(this.requestCtx, SftpAccountViewSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys`. */
  public createHarborSftpAccountKey(
    harborId: string,
    accountId: string,
    sftpKeyInput: SftpKeyInput,
    requestOptions?: RequestOptions
  ): APIPromise<SftpKeyView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("account_id", accountId, "simple", false);
    request.setBody(SftpKeyInputSerializer.serialize(sftpKeyInput));
    return request.send(this.requestCtx, SftpKeyViewSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}`. */
  public deleteHarborSftpAccountKey(
    harborId: string,
    accountId: string,
    keyId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("account_id", accountId, "simple", false);
    request.setStyledPathParam("key_id", keyId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/harbors/{harbor_id}/sftp-buckets`. */
  public listHarborSftpBuckets(
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SftpBucketView[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/sftp-buckets"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          SftpBucketViewSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/storage/sftp`. */
  public retrieve(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SftpSettingsView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/storage/sftp"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      SftpSettingsViewSerializer.parse,
      requestOptions
    );
  }

  /** `PATCH /api/v1/organizations/{organization_id}/storage/sftp`. */
  public update(
    organizationId: string,
    patchSftpSettingsRequest: PatchSftpSettingsRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SftpSettingsView> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/storage/sftp"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      PatchSftpSettingsRequestSerializer.serialize(patchSftpSettingsRequest)
    );
    return request.send(
      this.requestCtx,
      SftpSettingsViewSerializer.parse,
      requestOptions
    );
  }
}
