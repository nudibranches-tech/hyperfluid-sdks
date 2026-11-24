// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ServiceLinkKind, ServiceLinkKindSerializer } from "./serviceLinkKind.js";
/**
 * One service node in the environment map — a linkable resource of a known
 * kind.
 */
export interface EnvironmentMapNode {
  /**
   * Whether the service has an internet-facing endpoint (public ingress /
   * external endpoint), so the map can flag it.
   */
  exposed: boolean;
  /**
   * The resource's console id, so the UI can deep-link to its detail page.
   * `null` for a workstation the caller does not own: its name is public to
   * the environment (the link's own name carries it), the page is not.
   */
  id?: string | null | undefined;
  kind: ServiceLinkKind | (string & {});
  /** The resource's slug (matches the operator's pod selector). */
  name: string;
}

/** Converts `EnvironmentMapNode` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentMapNodeSerializer = {
  parse(json: any, path = "$"): EnvironmentMapNode {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["exposed", "id", "kind", "name"]),
      exposed: decodeBoolean(json["exposed"], path, "exposed"),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      kind: ServiceLinkKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: EnvironmentMapNode): any {
    return {
      ...extraProperties(value, ["exposed", "id", "kind", "name"]),
      exposed: value.exposed,
      id: value.id,
      kind: ServiceLinkKindSerializer.serialize(value.kind),
      name: value.name,
    };
  },
};
