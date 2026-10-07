// this file is @generated
import { extraProperties } from "../json.js";
import {
  type SecurityDecisionLogResponse,
  SecurityDecisionLogResponseSerializer,
} from "./securityDecisionLogResponse.js";

export interface ListSecurityDecisionsResponse {
  logs: SecurityDecisionLogResponse[];
}

/** Converts `ListSecurityDecisionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListSecurityDecisionsResponseSerializer = {
  parse(json: any): ListSecurityDecisionsResponse {
    return {
      ...extraProperties(json, ["logs"]),
      logs: json["logs"].map((item: any) =>
        SecurityDecisionLogResponseSerializer.parse(item)
      ),
    };
  },

  serialize(value: ListSecurityDecisionsResponse): any {
    return {
      ...extraProperties(value, ["logs"]),
      logs: value.logs.map((item: any) =>
        SecurityDecisionLogResponseSerializer.serialize(item)
      ),
    };
  },
};
