// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ForeignConnectionReachability,
  ForeignConnectionReachabilitySerializer,
} from "./foreignConnectionReachability.js";
/** One foreign row: exactly what the operator publishes (D8), plus the verdict. */
export interface ForeignAirflowConnectionResponse {
  connId: string;
  connType: string;
  host?: string | null | undefined;
  port?: number | null | undefined;
  reachability: ForeignConnectionReachability | (string & {});
}

/** Converts `ForeignAirflowConnectionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ForeignAirflowConnectionResponseSerializer = {
  parse(json: any, path = "$"): ForeignAirflowConnectionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["conn_id", "conn_type", "host", "port", "reachability"]),
      connId: decodeString(json["conn_id"], path, "conn_id"),
      connType: decodeString(json["conn_type"], path, "conn_type"),
      host:
        json["host"] != null ? decodeString(json["host"], path, "host") : json["host"],
      port:
        json["port"] != null ? decodeInteger(json["port"], path, "port") : json["port"],
      reachability: ForeignConnectionReachabilitySerializer.parse(
        json["reachability"],
        decodePath(path, "reachability")
      ),
    };
  },

  serialize(value: ForeignAirflowConnectionResponse): any {
    return {
      ...extraProperties(value, ["connId", "connType", "host", "port", "reachability"]),
      conn_id: value.connId,
      conn_type: value.connType,
      host: value.host,
      port: value.port,
      reachability: ForeignConnectionReachabilitySerializer.serialize(value.reachability),
    };
  },
};
