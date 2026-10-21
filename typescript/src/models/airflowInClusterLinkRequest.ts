// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type AirflowLinkKind, AirflowLinkKindSerializer } from "./airflowLinkKind.js";
/**
 * One in-cluster egress grant: a service of `kind` named `name` in the
 * environment's Harbor.
 */
export interface AirflowInClusterLinkRequest {
  kind: AirflowLinkKind;
  /** The target's name (its console slug) in the same Harbor. */
  name: string;
}

/** Converts `AirflowInClusterLinkRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowInClusterLinkRequestSerializer = {
  parse(json: any, path = "$"): AirflowInClusterLinkRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name"]),
      kind: AirflowLinkKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: AirflowInClusterLinkRequest): any {
    return {
      ...extraProperties(value, ["kind", "name"]),
      kind: AirflowLinkKindSerializer.serialize(value.kind),
      name: value.name,
    };
  },
};
