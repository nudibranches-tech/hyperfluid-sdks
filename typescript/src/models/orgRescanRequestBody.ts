// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): OrgRescanRequestBody {
    return {
      ...extraProperties(json, [
        "digest",
        "kind",
        "name",
        "namespace",
        "organization_id",
        "scope",
      ]),
      digest: json["digest"],
      kind:
        json["kind"] != null ? WorkloadKindSerializer.parse(json["kind"]) : json["kind"],
      name: json["name"],
      namespace: json["namespace"],
      organizationId: json["organization_id"],
      scope: RescanScopeSerializer.parse(json["scope"]),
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
