// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Egress an environment's head and tasks are granted **on top of** the fixed
 * platform baseline (DNS, the API server, the object store): the egress lists
 * of the environment to attach. No host is named here.
 */
export interface NextflowEgressRequest {
  /** Names of the environment's egress lists to attach. */
  allowlists?: string[] | undefined;
}

/** Converts `NextflowEgressRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowEgressRequestSerializer = {
  parse(json: any, path = "$"): NextflowEgressRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allowlists"]),
      allowlists:
        json["allowlists"] != null
          ? decodeList(
              json["allowlists"],
              path,
              "allowlists",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: NextflowEgressRequest): any {
    return {
      ...extraProperties(value, ["allowlists"]),
      allowlists: value.allowlists,
    };
  },
};
