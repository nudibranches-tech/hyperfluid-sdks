// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type RequestState, RequestStateSerializer } from "./requestState.js";
/** Your own open request for the access a check asks about. */
export interface OpenRequestRefView {
  /** Approvals recorded so far. */
  approvals: number;
  id: string;
  /** Approvals the rule asks for now. */
  required: number;
  state: RequestState | (string & {});
}

/** Converts `OpenRequestRefView` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpenRequestRefViewSerializer = {
  parse(json: any, path = "$"): OpenRequestRefView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["approvals", "id", "required", "state"]),
      approvals: decodeInteger(json["approvals"], path, "approvals"),
      id: decodeString(json["id"], path, "id"),
      required: decodeInteger(json["required"], path, "required"),
      state: RequestStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: OpenRequestRefView): any {
    return {
      ...extraProperties(value, ["approvals", "id", "required", "state"]),
      approvals: value.approvals,
      id: value.id,
      required: value.required,
      state: RequestStateSerializer.serialize(value.state),
    };
  },
};
