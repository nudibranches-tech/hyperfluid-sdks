// this file is @generated

import {
  type CreateSupportMessageRequest,
  CreateSupportMessageRequestSerializer,
} from "../models/createSupportMessageRequest.js";
import {
  type SupportTicketMessageResponse,
  SupportTicketMessageResponseSerializer,
} from "../models/supportTicketMessageResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The support tickets messages operations, reached through the client's `support.tickets.messages`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SupportTicketsMessages {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages`. */
  public list(
    organizationId: string,
    ticketId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SupportTicketMessageResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("ticket_id", ticketId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          SupportTicketMessageResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages`. */
  public create(
    organizationId: string,
    ticketId: string,
    createSupportMessageRequest: CreateSupportMessageRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SupportTicketMessageResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("ticket_id", ticketId, "simple", false);
    request.setBody(
      CreateSupportMessageRequestSerializer.serialize(createSupportMessageRequest)
    );
    return request.send(
      this.requestCtx,
      SupportTicketMessageResponseSerializer.parse,
      requestOptions
    );
  }
}
