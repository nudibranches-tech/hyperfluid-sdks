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
  type HarborEgressEntryDto,
  HarborEgressEntryDtoSerializer,
} from "./harborEgressEntryDto.js";

export interface SetHarborEgressRequest {
  entries?: HarborEgressEntryDto[] | null | undefined;
  followsOrganization: boolean;
  /**
   * The version the environment's list was read at. When given and the
   * list changed since, nothing is written: 409 `concurrent_write`.
   */
  resourceVersion?: string | null | undefined;
}

/** Converts `SetHarborEgressRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetHarborEgressRequestSerializer = {
  parse(json: any, path = "$"): SetHarborEgressRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entries", "follows_organization", "resource_version"]),
      entries:
        json["entries"] != null
          ? decodeList(
              json["entries"],
              path,
              "entries",
              (item: any, p: string, i: number) =>
                HarborEgressEntryDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["entries"],
      followsOrganization: decodeBoolean(
        json["follows_organization"],
        path,
        "follows_organization"
      ),
      resourceVersion:
        json["resource_version"] != null
          ? decodeString(json["resource_version"], path, "resource_version")
          : json["resource_version"],
    };
  },

  serialize(value: SetHarborEgressRequest): any {
    return {
      ...extraProperties(value, ["entries", "followsOrganization", "resourceVersion"]),
      entries:
        value.entries != null
          ? value.entries.map((item: any) =>
              HarborEgressEntryDtoSerializer.serialize(item)
            )
          : value.entries,
      follows_organization: value.followsOrganization,
      resource_version: value.resourceVersion,
    };
  },
};
