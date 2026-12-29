// this file is @generated

import {
  type CreateHfRabbitMqCrdRequestBody,
  CreateHfRabbitMqCrdRequestBodySerializer,
} from "../models/createHfRabbitMqCrdRequestBody.js";
import {
  type HfRabbitMqCrdSpecResponse,
  HfRabbitMqCrdSpecResponseSerializer,
} from "../models/hfRabbitMqCrdSpecResponse.js";
import {
  type HfRabbitMqResponse,
  HfRabbitMqResponseSerializer,
} from "../models/hfRabbitMqResponse.js";
import {
  type PatchHfRabbitMqCrdRequestBody,
  PatchHfRabbitMqCrdRequestBodySerializer,
} from "../models/patchHfRabbitMqCrdRequestBody.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface HfRabbitMqsListOptions {
  /**
   * Keep only the resource with this exact slug (case-sensitive). Absent:
   * no slug filter.
   */
  slug?: string | undefined;
}

/**
 * The hf rabbit mqs operations, reached through the client's `hfRabbitMqs`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class HfRabbitMqs {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs`. */
  public list(
    organizationId: string,
    harborId: string,
    options?: HfRabbitMqsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<HfRabbitMqResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("slug", options?.slug);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          HfRabbitMqResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createHfRabbitMqCrdRequestBody: CreateHfRabbitMqCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<HfRabbitMqResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateHfRabbitMqCrdRequestBodySerializer.serialize(createHfRabbitMqCrdRequestBody)
    );
    return request.send(
      this.requestCtx,
      HfRabbitMqResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}`. */
  public retrieve(
    organizationId: string,
    rabbitmqId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HfRabbitMqResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("rabbitmq_id", rabbitmqId, "simple", false);
    return request.send(
      this.requestCtx,
      HfRabbitMqResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`. */
  public retrieveCrd(
    organizationId: string,
    rabbitmqId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HfRabbitMqCrdSpecResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("rabbitmq_id", rabbitmqId, "simple", false);
    return request.send(
      this.requestCtx,
      HfRabbitMqCrdSpecResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    rabbitmqId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("rabbitmq_id", rabbitmqId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`. */
  public updateCrd(
    organizationId: string,
    rabbitmqId: string,
    patchHfRabbitMqCrdRequestBody: PatchHfRabbitMqCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("rabbitmq_id", rabbitmqId, "simple", false);
    request.setBody(
      PatchHfRabbitMqCrdRequestBodySerializer.serialize(patchHfRabbitMqCrdRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Rotate the broker's admin password.
   *
   * The request is asynchronous: the platform changes the password on the
   * running broker, then updates the connection secrets in place. The broker
   * stays available; clients holding the old password must reconnect with the
   * new one.
   */
  public rotateCredentials(
    organizationId: string,
    rabbitmqId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/rotate-credentials"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("rabbitmq_id", rabbitmqId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
