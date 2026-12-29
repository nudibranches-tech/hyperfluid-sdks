// this file is @generated

import {
  type KafkaHfClientSecretResponse,
  KafkaHfClientSecretResponseSerializer,
} from "../models/kafkaHfClientSecretResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The kafka clients secret operations, reached through the client's `kafkaClients.secret`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaClientsSecret {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/kafka-clients/{client_id}/secret/reveal`. */
  public reveal(
    clientId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfClientSecretResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-clients/{client_id}/secret/reveal"
    );

    request.setStyledPathParam("client_id", clientId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaHfClientSecretResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/kafka-clients/{client_id}/secret/rotate`. */
  public rotate(clientId: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-clients/{client_id}/secret/rotate"
    );

    request.setStyledPathParam("client_id", clientId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
