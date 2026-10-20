// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type SecurityDecisionLogResponse,
  SecurityDecisionLogResponseSerializer,
} from "./securityDecisionLogResponse.js";

export interface ListSecurityDecisionsResponse {
  logs: SecurityDecisionLogResponse[];
}

/** Converts `ListSecurityDecisionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListSecurityDecisionsResponseSerializer = {
  parse(json: any, path = "$"): ListSecurityDecisionsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["logs"]),
      logs: decodeList(json["logs"], path, "logs", (item: any, p: string, i: number) =>
        SecurityDecisionLogResponseSerializer.parse(item, decodePath(p, i))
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
