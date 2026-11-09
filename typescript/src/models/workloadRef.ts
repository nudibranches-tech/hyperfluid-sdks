// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type WorkloadKind, WorkloadKindSerializer } from "./workloadKind.js";
/**
 * A `(namespace, kind, name)` identity for cross-referencing a workload
 * without repeating its whole row.
 */
export interface WorkloadRef {
  harborId?: string | null | undefined;
  harborSlug?: string | null | undefined;
  kind: WorkloadKind | (string & {});
  name: string;
  namespace: string;
  organizationId?: string | null | undefined;
}

/** Converts `WorkloadRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadRefSerializer = {
  parse(json: any, path = "$"): WorkloadRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "harbor_id",
        "harbor_slug",
        "kind",
        "name",
        "namespace",
        "organization_id",
      ]),
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      harborSlug:
        json["harbor_slug"] != null
          ? decodeString(json["harbor_slug"], path, "harbor_slug")
          : json["harbor_slug"],
      kind: WorkloadKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      namespace: decodeString(json["namespace"], path, "namespace"),
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
    };
  },

  serialize(value: WorkloadRef): any {
    return {
      ...extraProperties(value, [
        "harborId",
        "harborSlug",
        "kind",
        "name",
        "namespace",
        "organizationId",
      ]),
      harbor_id: value.harborId,
      harbor_slug: value.harborSlug,
      kind: WorkloadKindSerializer.serialize(value.kind),
      name: value.name,
      namespace: value.namespace,
      organization_id: value.organizationId,
    };
  },
};
