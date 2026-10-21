// this file is @generated

import {
  type DownloadServiceAccountResponse,
  DownloadServiceAccountResponseSerializer,
} from "../models/downloadServiceAccountResponse.js";
import {
  type ListServiceAccountsResponseData,
  ListServiceAccountsResponseDataSerializer,
} from "../models/listServiceAccountsResponseData.js";
import { ServiceAccountsAttributes } from "./serviceAccountsAttributes.js";
import { ServiceAccountsCrd } from "./serviceAccountsCrd.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface ServiceAccountsListOptions {
  name?: string | undefined;
}

/** The service accounts operations, reached through the client's `serviceAccounts`. */
export class ServiceAccounts {
  private _attributes?: ServiceAccountsAttributes;
  private _crd?: ServiceAccountsCrd;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The attributes operations. */
  public get attributes(): ServiceAccountsAttributes {
    this._attributes ??= new ServiceAccountsAttributes(this.requestCtx);
    return this._attributes;
  }

  /** The crd operations. */
  public get crd(): ServiceAccountsCrd {
    this._crd ??= new ServiceAccountsCrd(this.requestCtx);
    return this._crd;
  }

  /** `GET /api/v1/orgs/{organization_id}/service-accounts`. */
  public list(
    organizationId: string,
    options?: ServiceAccountsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ListServiceAccountsResponseData> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/service-accounts"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("name", options?.name);
    return request.send(
      this.requestCtx,
      ListServiceAccountsResponseDataSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`. */
  public download(
    organizationId: string,
    serviceAccountId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DownloadServiceAccountResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("service_account_id", serviceAccountId, "simple", false);
    return request.send(
      this.requestCtx,
      DownloadServiceAccountResponseSerializer.parse,
      requestOptions
    );
  }
}
