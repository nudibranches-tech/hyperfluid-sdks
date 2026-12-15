// this file is @generated

import {
  type ConfirmRequest,
  ConfirmRequestSerializer,
} from "../models/confirmRequest.js";
import {
  type DeploymentEvent,
  DeploymentEventSerializer,
} from "../models/deploymentEvent.js";
import {
  type EnvironmentKind,
  EnvironmentKindSerializer,
} from "../models/environmentKind.js";
import {
  type EnvironmentView,
  EnvironmentViewSerializer,
} from "../models/environmentView.js";
import { type PinRequest, PinRequestSerializer } from "../models/pinRequest.js";
import {
  type SecretEnvironment,
  SecretEnvironmentSerializer,
} from "../models/secretEnvironment.js";
import {
  type SetSecretValueRequest,
  SetSecretValueRequestSerializer,
} from "../models/setSecretValueRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface YggdrasilProductsEnvironmentsListOptions {
  /** A Release: adds what pinning it does to each environment. */
  releaseId?: string | undefined;
}

/**
 * The yggdrasil products environments operations, reached through the client's `yggdrasil.products.environments`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilProductsEnvironments {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Staging and Production: their harbor, the pinned release and what the live
   * app says about it (read with the caller's own container-app rights).
   */
  public list(
    organizationId: string,
    harborId: string,
    productId: string,
    options?: YggdrasilProductsEnvironmentsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EnvironmentView[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setQueryParam("release_id", options?.releaseId);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          EnvironmentViewSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Every move of Staging and Production, newest first: the release put there, the one it
   * replaced, who moved it, why on a Return, and what the move did to the data.
   */
  public listHistory(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DeploymentEvent[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/history"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          DeploymentEventSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Set the value of a `secret` resource in an environment: Staging's, Production's, or the one
   * every Preview of the product shares (draft code never reads a Staging or Production value).
   * Yggdrasil makes the Secret Manager entry (`ygg/<product>/<prod|stg|preview>/<resource id>`)
   * empty and never writes it afterwards: only this call or the Secret Manager does. The value is
   * never returned by any route nor logged. The apps that read it wait until it holds one, then go
   * on at their place's next tick. The caller needs the right to pin the environment (the
   * Previews': Staging's) and their own Secret Manager rights on the entry.
   */
  public updateSecret(
    organizationId: string,
    harborId: string,
    productId: string,
    environment: SecretEnvironment,
    resourceId: string,
    setSecretValueRequest: SetSecretValueRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{environment}/secrets/{resource_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setStyledPathParam(
      "environment",
      SecretEnvironmentSerializer.serialize(environment),
      "simple",
      false
    );
    request.setPathParam("resource_id", resourceId);
    request.setBody(SetSecretValueRequestSerializer.serialize(setSecretValueRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Delete the databases, buckets and secrets a decommissioned environment kept, as the caller (a
   * person of the owner team, with their own delete rights on each). Refused while a final backup
   * has not completed. No second person approves it. The caller types `<product slug>/<environment>`.
   */
  public dataDelete(
    organizationId: string,
    harborId: string,
    productId: string,
    kind: EnvironmentKind,
    confirmRequest: ConfirmRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EnvironmentView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/data/delete"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setStyledPathParam(
      "kind",
      EnvironmentKindSerializer.serialize(kind),
      "simple",
      false
    );
    request.setBody(ConfirmRequestSerializer.serialize(confirmRequest));
    return request.send(this.requestCtx, EnvironmentViewSerializer.parse, requestOptions);
  }

  /**
   * Decommission Staging or Production: its apps and jobs are removed, a final backup of each of
   * its databases is asked of the platform, and its databases, buckets and secrets are kept,
   * detached, until "Delete data". The caller needs the right to pin the environment and types
   * `<product slug>/<environment>`. On an environment already decommissioned, the final backups
   * that never started or failed are asked again. A new pin onto it takes its data back.
   */
  public decommission(
    organizationId: string,
    harborId: string,
    productId: string,
    kind: EnvironmentKind,
    confirmRequest: ConfirmRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EnvironmentView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/decommission"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setStyledPathParam(
      "kind",
      EnvironmentKindSerializer.serialize(kind),
      "simple",
      false
    );
    request.setBody(ConfirmRequestSerializer.serialize(confirmRequest));
    return request.send(this.requestCtx, EnvironmentViewSerializer.parse, requestOptions);
  }

  /**
   * Run a Release in an environment. The caller needs the container-app right
   * on the harbor (create) or on the app itself (update). Production also needs
   * the release live in Staging and a release review by someone of the technical
   * team who wrote none of it. Returning is pinning an earlier release.
   */
  public pin(
    organizationId: string,
    harborId: string,
    productId: string,
    kind: EnvironmentKind,
    pinRequest: PinRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EnvironmentView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/pin"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setStyledPathParam(
      "kind",
      EnvironmentKindSerializer.serialize(kind),
      "simple",
      false
    );
    request.setBody(PinRequestSerializer.serialize(pinRequest));
    return request.send(this.requestCtx, EnvironmentViewSerializer.parse, requestOptions);
  }
}
