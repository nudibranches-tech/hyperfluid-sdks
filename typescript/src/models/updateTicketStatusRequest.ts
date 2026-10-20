// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type TicketStatus, TicketStatusSerializer } from "./ticketStatus.js";
/**
 * The explicit transitions a tenant may drive: resolve, close, or reopen.
 * `pending_support`/`pending_customer` are derived from the conversation and
 * are rejected here.
 */
export interface UpdateTicketStatusRequest {
  status: TicketStatus;
}

/** Converts `UpdateTicketStatusRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateTicketStatusRequestSerializer = {
  parse(json: any, path = "$"): UpdateTicketStatusRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["status"]),
      status: TicketStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: UpdateTicketStatusRequest): any {
    return {
      ...extraProperties(value, ["status"]),
      status: TicketStatusSerializer.serialize(value.status),
    };
  },
};
