// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type OrganizationEgressEntryDto,
  OrganizationEgressEntryDtoSerializer,
} from "./organizationEgressEntryDto.js";

export interface SetOrganizationEgressRequest {
  entries?: OrganizationEgressEntryDto[] | null | undefined;
  followsPlatform: boolean;
  /**
   * The version the organization's list was read at. When given and the
   * list changed since, nothing is written: 409 `concurrent_write`.
   */
  resourceVersion?: string | null | undefined;
}

/** Converts `SetOrganizationEgressRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetOrganizationEgressRequestSerializer = {
  parse(json: any, path = "$"): SetOrganizationEgressRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entries", "follows_platform", "resource_version"]),
      entries:
        json["entries"] != null
          ? decodeList(
              json["entries"],
              path,
              "entries",
              (item: any, p: string, i: number) =>
                OrganizationEgressEntryDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["entries"],
      followsPlatform: decodeBoolean(json["follows_platform"], path, "follows_platform"),
      resourceVersion:
        json["resource_version"] != null
          ? decodeString(json["resource_version"], path, "resource_version")
          : json["resource_version"],
    };
  },

  serialize(value: SetOrganizationEgressRequest): any {
    return {
      ...extraProperties(value, ["entries", "followsPlatform", "resourceVersion"]),
      entries:
        value.entries != null
          ? value.entries.map((item: any) =>
              OrganizationEgressEntryDtoSerializer.serialize(item)
            )
          : value.entries,
      follows_platform: value.followsPlatform,
      resource_version: value.resourceVersion,
    };
  },
};
