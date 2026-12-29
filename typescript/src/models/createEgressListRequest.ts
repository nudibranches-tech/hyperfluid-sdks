// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type EgressRuleDto, EgressRuleDtoSerializer } from "./egressRuleDto.js";

export interface CreateEgressListRequest {
  /** Accept, in the same call, every item the platform offers (needs `organization_egress:review`). */
  accept?: boolean | null | undefined;
  /**
   * The kind of the resource the list is created with: the
   * list is deleted with it unless something else attaches it.
   */
  createdWithKind?: string | null | undefined;
  createdWithName?: string | null | undefined;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  /** Absent = off. */
  inherit?: boolean | null | undefined;
  /** A DNS-1123 label of at most 50 characters; derived from `display_name` when absent. */
  name?: string | null | undefined;
  rules: EgressRuleDto[];
}

/** Converts `CreateEgressListRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateEgressListRequestSerializer = {
  parse(json: any, path = "$"): CreateEgressListRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "accept",
        "created_with_kind",
        "created_with_name",
        "description",
        "display_name",
        "inherit",
        "name",
        "rules",
      ]),
      accept:
        json["accept"] != null
          ? decodeBoolean(json["accept"], path, "accept")
          : json["accept"],
      createdWithKind:
        json["created_with_kind"] != null
          ? decodeString(json["created_with_kind"], path, "created_with_kind")
          : json["created_with_kind"],
      createdWithName:
        json["created_with_name"] != null
          ? decodeString(json["created_with_name"], path, "created_with_name")
          : json["created_with_name"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      inherit:
        json["inherit"] != null
          ? decodeBoolean(json["inherit"], path, "inherit")
          : json["inherit"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      rules: decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
        EgressRuleDtoSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: CreateEgressListRequest): any {
    return {
      ...extraProperties(value, [
        "accept",
        "createdWithKind",
        "createdWithName",
        "description",
        "displayName",
        "inherit",
        "name",
        "rules",
      ]),
      accept: value.accept,
      created_with_kind: value.createdWithKind,
      created_with_name: value.createdWithName,
      description: value.description,
      display_name: value.displayName,
      inherit: value.inherit,
      name: value.name,
      rules: value.rules.map((item: any) => EgressRuleDtoSerializer.serialize(item)),
    };
  },
};
