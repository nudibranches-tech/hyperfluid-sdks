// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type RescanScope, RescanScopeSerializer } from "./rescanScope.js";
import { type WorkloadKind, WorkloadKindSerializer } from "./workloadKind.js";

export interface OrgRescanRequestBody {
  digest?: string | null | undefined;
  kind?: WorkloadKind | null | undefined;
  name?: string | null | undefined;
  namespace?: string | null | undefined;
  organizationId?: string | null | undefined;
  scope: RescanScope;
}

/** Converts `OrgRescanRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgRescanRequestBodySerializer = {
  parse(json: any, path = "$"): OrgRescanRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "digest",
        "kind",
        "name",
        "namespace",
        "organization_id",
        "scope",
      ]),
      digest:
        json["digest"] != null
          ? decodeString(json["digest"], path, "digest")
          : json["digest"],
      kind:
        json["kind"] != null
          ? WorkloadKindSerializer.parse(json["kind"], decodePath(path, "kind"))
          : json["kind"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      namespace:
        json["namespace"] != null
          ? decodeString(json["namespace"], path, "namespace")
          : json["namespace"],
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
      scope: RescanScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
    };
  },

  serialize(value: OrgRescanRequestBody): any {
    return {
      ...extraProperties(value, [
        "digest",
        "kind",
        "name",
        "namespace",
        "organizationId",
        "scope",
      ]),
      digest: value.digest,
      kind:
        value.kind != null ? WorkloadKindSerializer.serialize(value.kind) : value.kind,
      name: value.name,
      namespace: value.namespace,
      organization_id: value.organizationId,
      scope: RescanScopeSerializer.serialize(value.scope),
    };
  },
};
