// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ArgocdProjectWarningDestinationOutsideEnvironmentsVariant {
  kind: "destination_outside_environments";
  name?: string | null | undefined;
  namespace: string;
  server?: string | null | undefined;
}

/** Converts `ArgocdProjectWarningDestinationOutsideEnvironmentsVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdProjectWarningDestinationOutsideEnvironmentsVariantSerializer = {
  parse(
    json: any,
    path = "$"
  ): ArgocdProjectWarningDestinationOutsideEnvironmentsVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name", "namespace", "server"]),
      kind:
        json["kind"] != null
          ? (decodeString(
              json["kind"],
              path,
              "kind"
            ) as "destination_outside_environments")
          : "destination_outside_environments",
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      namespace: decodeString(json["namespace"], path, "namespace"),
      server:
        json["server"] != null
          ? decodeString(json["server"], path, "server")
          : json["server"],
    };
  },

  serialize(value: ArgocdProjectWarningDestinationOutsideEnvironmentsVariant): any {
    return {
      ...extraProperties(value, ["kind", "name", "namespace", "server"]),
      kind: value.kind ?? "destination_outside_environments",
      name: value.name,
      namespace: value.namespace,
      server: value.server,
    };
  },
};
