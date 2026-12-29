// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ApproveKafkaRebalanceRequest {
  /** The id the request answered with. */
  requestId: string;
}

/** Converts `ApproveKafkaRebalanceRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApproveKafkaRebalanceRequestSerializer = {
  parse(json: any, path = "$"): ApproveKafkaRebalanceRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["request_id"]),
      requestId: decodeString(json["request_id"], path, "request_id"),
    };
  },

  serialize(value: ApproveKafkaRebalanceRequest): any {
    return {
      ...extraProperties(value, ["requestId"]),
      request_id: value.requestId,
    };
  },
};
