// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Egress an environment's head and tasks are granted **on top of** the fixed
 * platform baseline (DNS, the API server, the object store, the platform
 * pipeline-source list). The baseline is not editable and never appears here.
 */
export interface NextflowEgressRequest {
  /** Names of the harbor's egress allow-lists to attach. */
  allowlists?: string[] | undefined;
  /**
   * Public FQDNs the head and tasks may reach on 443 (`example.com`,
   * `*.example.org`). No IP literals, no bare wildcards.
   */
  fqdns?: string[] | undefined;
}

/** Converts `NextflowEgressRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowEgressRequestSerializer = {
  parse(json: any, path = "$"): NextflowEgressRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allowlists", "fqdns"]),
      allowlists:
        json["allowlists"] != null
          ? decodeList(
              json["allowlists"],
              path,
              "allowlists",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      fqdns:
        json["fqdns"] != null
          ? decodeList(json["fqdns"], path, "fqdns", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: NextflowEgressRequest): any {
    return {
      ...extraProperties(value, ["allowlists", "fqdns"]),
      allowlists: value.allowlists,
      fqdns: value.fqdns,
    };
  },
};
