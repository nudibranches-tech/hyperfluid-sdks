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

export interface UpdateEgressListRequest {
  accept?: boolean | null | undefined;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  inherit?: boolean | null | undefined;
  /**
   * The `resource_version` of the list as read. When given and the list
   * changed since, nothing is written: 409 `concurrent_write`. Absent,
   * the replacement wins.
   */
  resourceVersion?: string | null | undefined;
  rules: EgressRuleDto[];
}

/** Converts `UpdateEgressListRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateEgressListRequestSerializer = {
  parse(json: any, path = "$"): UpdateEgressListRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "accept",
        "description",
        "display_name",
        "inherit",
        "resource_version",
        "rules",
      ]),
      accept:
        json["accept"] != null
          ? decodeBoolean(json["accept"], path, "accept")
          : json["accept"],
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
      resourceVersion:
        json["resource_version"] != null
          ? decodeString(json["resource_version"], path, "resource_version")
          : json["resource_version"],
      rules: decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
        EgressRuleDtoSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: UpdateEgressListRequest): any {
    return {
      ...extraProperties(value, [
        "accept",
        "description",
        "displayName",
        "inherit",
        "resourceVersion",
        "rules",
      ]),
      accept: value.accept,
      description: value.description,
      display_name: value.displayName,
      inherit: value.inherit,
      resource_version: value.resourceVersion,
      rules: value.rules.map((item: any) => EgressRuleDtoSerializer.serialize(item)),
    };
  },
};
