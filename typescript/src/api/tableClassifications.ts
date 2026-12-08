// this file is @generated

import {
  type AiClassifyRequestBody,
  AiClassifyRequestBodySerializer,
} from "../models/aiClassifyRequestBody.js";
import {
  type AiClassifyResponseBody,
  AiClassifyResponseBodySerializer,
} from "../models/aiClassifyResponseBody.js";
import {
  type ClassificationStatsResponse,
  ClassificationStatsResponseSerializer,
} from "../models/classificationStatsResponse.js";
import {
  type CreateTableClassificationBody,
  CreateTableClassificationBodySerializer,
} from "../models/createTableClassificationBody.js";
import {
  type ListTableClassificationsResponse,
  ListTableClassificationsResponseSerializer,
} from "../models/listTableClassificationsResponse.js";
import {
  type TableClassificationResponse,
  TableClassificationResponseSerializer,
} from "../models/tableClassificationResponse.js";
import {
  type UpdateTableClassificationBody,
  UpdateTableClassificationBodySerializer,
} from "../models/updateTableClassificationBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The table classifications operations, reached through the client's `tableClassifications`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class TableClassifications {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** List table classifications for an organization. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ListTableClassificationsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/table-classifications"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      ListTableClassificationsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Create a new table classification. */
  public create(
    organizationId: string,
    createTableClassificationBody: CreateTableClassificationBody,
    requestOptions?: RequestOptions
  ): APIPromise<TableClassificationResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/table-classifications"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateTableClassificationBodySerializer.serialize(createTableClassificationBody)
    );
    return request.send(
      this.requestCtx,
      TableClassificationResponseSerializer.parse,
      requestOptions
    );
  }

  /** AI-assisted classification of tables. */
  public aiClassify(
    organizationId: string,
    aiClassifyRequestBody: AiClassifyRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AiClassifyResponseBody> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/table-classifications/ai-classify"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(AiClassifyRequestBodySerializer.serialize(aiClassifyRequestBody));
    return request.send(
      this.requestCtx,
      AiClassifyResponseBodySerializer.parse,
      requestOptions
    );
  }

  /** Get classification statistics for an organization. */
  public listStats(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ClassificationStatsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/table-classifications/stats"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      ClassificationStatsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Delete a table classification. */
  public delete(
    organizationId: string,
    classificationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/orgs/{organization_id}/table-classifications/{classification_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("classification_id", classificationId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** Update a table classification. */
  public update(
    organizationId: string,
    classificationId: string,
    updateTableClassificationBody: UpdateTableClassificationBody,
    requestOptions?: RequestOptions
  ): APIPromise<TableClassificationResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/orgs/{organization_id}/table-classifications/{classification_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("classification_id", classificationId, "simple", false);
    request.setBody(
      UpdateTableClassificationBodySerializer.serialize(updateTableClassificationBody)
    );
    return request.send(
      this.requestCtx,
      TableClassificationResponseSerializer.parse,
      requestOptions
    );
  }
}
