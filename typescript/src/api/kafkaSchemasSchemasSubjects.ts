// this file is @generated

import {
  type CheckKafkaSchemaCompatibilityRequest,
  CheckKafkaSchemaCompatibilityRequestSerializer,
} from "../models/checkKafkaSchemaCompatibilityRequest.js";
import {
  type KafkaSchemaCompatibilityCheckResponse,
  KafkaSchemaCompatibilityCheckResponseSerializer,
} from "../models/kafkaSchemaCompatibilityCheckResponse.js";
import {
  type KafkaSchemaCompatibilityResponse,
  KafkaSchemaCompatibilityResponseSerializer,
} from "../models/kafkaSchemaCompatibilityResponse.js";
import {
  type KafkaSchemaResponse,
  KafkaSchemaResponseSerializer,
} from "../models/kafkaSchemaResponse.js";
import {
  type KafkaSchemaSubjectsResponse,
  KafkaSchemaSubjectsResponseSerializer,
} from "../models/kafkaSchemaSubjectsResponse.js";
import {
  type KafkaSchemaVersionsResponse,
  KafkaSchemaVersionsResponseSerializer,
} from "../models/kafkaSchemaVersionsResponse.js";
import {
  type RegisterKafkaSchemaRequest,
  RegisterKafkaSchemaRequestSerializer,
} from "../models/registerKafkaSchemaRequest.js";
import {
  type RegisterKafkaSchemaResponse,
  RegisterKafkaSchemaResponseSerializer,
} from "../models/registerKafkaSchemaResponse.js";
import {
  type SetKafkaSchemaCompatibilityRequest,
  SetKafkaSchemaCompatibilityRequestSerializer,
} from "../models/setKafkaSchemaCompatibilityRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The kafka schemas schemas subjects operations, reached through the client's `kafkaSchemas.schemas.subjects`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaSchemasSchemasSubjects {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects`. */
  public list(
    kafkaServiceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaSchemaSubjectsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaSchemaSubjectsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility`. */
  public updateCompatibility(
    kafkaServiceId: string,
    subject: string,
    setKafkaSchemaCompatibilityRequest: SetKafkaSchemaCompatibilityRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaSchemaCompatibilityResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("subject", subject);
    request.setBody(
      SetKafkaSchemaCompatibilityRequestSerializer.serialize(
        setKafkaSchemaCompatibilityRequest
      )
    );
    return request.send(
      this.requestCtx,
      KafkaSchemaCompatibilityResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check`. */
  public checkKafkaCompatibility(
    kafkaServiceId: string,
    subject: string,
    checkKafkaSchemaCompatibilityRequest: CheckKafkaSchemaCompatibilityRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaSchemaCompatibilityCheckResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("subject", subject);
    request.setBody(
      CheckKafkaSchemaCompatibilityRequestSerializer.serialize(
        checkKafkaSchemaCompatibilityRequest
      )
    );
    return request.send(
      this.requestCtx,
      KafkaSchemaCompatibilityCheckResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions`. */
  public listVersions(
    kafkaServiceId: string,
    subject: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaSchemaVersionsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("subject", subject);
    return request.send(
      this.requestCtx,
      KafkaSchemaVersionsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions`. */
  public createVersion(
    kafkaServiceId: string,
    subject: string,
    registerKafkaSchemaRequest: RegisterKafkaSchemaRequest,
    requestOptions?: RequestOptions
  ): APIPromise<RegisterKafkaSchemaResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("subject", subject);
    request.setBody(
      RegisterKafkaSchemaRequestSerializer.serialize(registerKafkaSchemaRequest)
    );
    return request.send(
      this.requestCtx,
      RegisterKafkaSchemaResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}`. */
  public retrieveVersion(
    kafkaServiceId: string,
    subject: string,
    version: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaSchemaResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("subject", subject);
    request.setPathParam("version", version);
    return request.send(
      this.requestCtx,
      KafkaSchemaResponseSerializer.parse,
      requestOptions
    );
  }
}
