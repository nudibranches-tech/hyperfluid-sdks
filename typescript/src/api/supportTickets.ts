// this file is @generated

import {
  type CreateSupportTicketRequest,
  CreateSupportTicketRequestSerializer,
} from "../models/createSupportTicketRequest.js";
import {
  type SupportTicketEventResponse,
  SupportTicketEventResponseSerializer,
} from "../models/supportTicketEventResponse.js";
import {
  type SupportTicketResponse,
  SupportTicketResponseSerializer,
} from "../models/supportTicketResponse.js";
import type { TicketStatus } from "../models/ticketStatus.js";
import {
  type UpdateTicketStatusRequest,
  UpdateTicketStatusRequestSerializer,
} from "../models/updateTicketStatusRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { SupportTicketsMessages } from "./supportTicketsMessages.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface SupportTicketsListOptions {
  /** Restrict to one status. Absent returns every ticket the caller can see. */
  status?: TicketStatus | undefined;
}

/**
 * The support tickets operations, reached through the client's `support.tickets`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SupportTickets {
  private _messages?: SupportTicketsMessages;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The messages operations. */
  public get messages(): SupportTicketsMessages {
    this._messages ??= new SupportTicketsMessages(this.requestCtx);
    return this._messages;
  }

  /** `GET /api/v1/organizations/{organization_id}/support/tickets`. */
  public list(
    organizationId: string,
    options?: SupportTicketsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<SupportTicketResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/support/tickets"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("status", options?.status);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          SupportTicketResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/support/tickets`. */
  public create(
    organizationId: string,
    createSupportTicketRequest: CreateSupportTicketRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SupportTicketResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/support/tickets"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateSupportTicketRequestSerializer.serialize(createSupportTicketRequest)
    );
    return request.send(
      this.requestCtx,
      SupportTicketResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}`. */
  public retrieve(
    organizationId: string,
    ticketId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SupportTicketResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("ticket_id", ticketId, "simple", false);
    return request.send(
      this.requestCtx,
      SupportTicketResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events`. */
  public listEvents(
    organizationId: string,
    ticketId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SupportTicketEventResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("ticket_id", ticketId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          SupportTicketEventResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status`. */
  public status(
    organizationId: string,
    ticketId: string,
    updateTicketStatusRequest: UpdateTicketStatusRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SupportTicketResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("ticket_id", ticketId, "simple", false);
    request.setBody(
      UpdateTicketStatusRequestSerializer.serialize(updateTicketStatusRequest)
    );
    return request.send(
      this.requestCtx,
      SupportTicketResponseSerializer.parse,
      requestOptions
    );
  }
}
