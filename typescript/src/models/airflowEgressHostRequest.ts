// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * One custom egress host: a public host name or IP literal, and the TCP
 * ports task pods may open to it.
 */
export interface AirflowEgressHostRequest {
  /**
   * A public host name or a public IP literal, without scheme, user, port
   * or path. Wildcards are refused.
   */
  host: string;
  /** 1 to 5 distinct TCP ports (1-65535), no ranges. */
  ports: number[];
}

/** Converts `AirflowEgressHostRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowEgressHostRequestSerializer = {
  parse(json: any, path = "$"): AirflowEgressHostRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["host", "ports"]),
      host: decodeString(json["host"], path, "host"),
      ports: decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
        decodeInteger(item, p, i)
      ),
    };
  },

  serialize(value: AirflowEgressHostRequest): any {
    return {
      ...extraProperties(value, ["host", "ports"]),
      host: value.host,
      ports: value.ports,
    };
  },
};
