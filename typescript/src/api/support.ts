// this file is @generated

import {
  type CreateSupportMessageRequest,
  CreateSupportMessageRequestSerializer,
} from "../models/createSupportMessageRequest.js";
import {
  type CreateSupportTicketRequest,
  CreateSupportTicketRequestSerializer,
} from "../models/createSupportTicketRequest.js";
import {
  type SupportTicketEventResponse,
  SupportTicketEventResponseSerializer,
} from "../models/supportTicketEventResponse.js";
import {
  type SupportTicketMessageResponse,
  SupportTicketMessageResponseSerializer,
} from "../models/supportTicketMessageResponse.js";
import {
  type SupportTicketResponse,
  SupportTicketResponseSerializer,
} from "../models/supportTicketResponse.js";
import type { TicketStatus } from "../models/ticketStatus.js";
import {
  type UpdateTicketStatusRequest,
  UpdateTicketStatusRequestSerializer,
} from "../models/updateTicketStatusRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listTickets`. */
export interface SupportListTicketsOptions {
  /** Restrict to one status. Absent returns every ticket the caller can see. */
  status?: TicketStatus | undefined;
}

/** The support operations, reached through the client's `support`. */
export class Support {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/support/tickets`. */
  public listTickets(
    organizationId: string,
    options?: SupportListTicketsOptions,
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
      (json: any[]) => json.map((item) => SupportTicketResponseSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/support/tickets`. */
  public createTicket(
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
  public retrieveTicket(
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
  public listTicketEvents(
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
      (json: any[]) =>
        json.map((item) => SupportTicketEventResponseSerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages`. */
  public listTicketMessages(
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
      (json: any[]) =>
        json.map((item) => SupportTicketMessageResponseSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages`. */
  public createTicketMessage(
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

  /** `POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status`. */
  public statusTicket(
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
