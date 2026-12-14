// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ForeignAirflowConnectionResponse,
  ForeignAirflowConnectionResponseSerializer,
} from "./foreignAirflowConnectionResponse.js";

export interface ForeignAirflowConnectionsResponse {
  /**
   * When the operator last saw the inventory change (RFC 3339); absent
   * until it has published one.
   */
  changedAt?: string | null | undefined;
  connections: ForeignAirflowConnectionResponse[];
  /** The operator capped the inventory or stopped its listing early. */
  truncated: boolean;
}

/** Converts `ForeignAirflowConnectionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ForeignAirflowConnectionsResponseSerializer = {
  parse(json: any, path = "$"): ForeignAirflowConnectionsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["changed_at", "connections", "truncated"]),
      changedAt:
        json["changed_at"] != null
          ? decodeString(json["changed_at"], path, "changed_at")
          : json["changed_at"],
      connections: decodeList(
        json["connections"],
        path,
        "connections",
        (item: any, p: string, i: number) =>
          ForeignAirflowConnectionResponseSerializer.parse(item, decodePath(p, i))
      ),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: ForeignAirflowConnectionsResponse): any {
    return {
      ...extraProperties(value, ["changedAt", "connections", "truncated"]),
      changed_at: value.changedAt,
      connections: value.connections.map((item: any) =>
        ForeignAirflowConnectionResponseSerializer.serialize(item)
      ),
      truncated: value.truncated,
    };
  },
};
