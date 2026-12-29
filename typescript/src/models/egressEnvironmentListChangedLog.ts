// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * An environment's egress list changed: it follows its organization, or keeps
 * its own list of `entries` entries.
 */
export interface EgressEnvironmentListChangedLog {
  entries: number;
  followsOrganization: boolean;
  harborId: string;
}

/** Converts `EgressEnvironmentListChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressEnvironmentListChangedLogSerializer = {
  parse(json: any, path = "$"): EgressEnvironmentListChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entries", "follows_organization", "harbor_id"]),
      entries: decodeInteger(json["entries"], path, "entries"),
      followsOrganization: decodeBoolean(
        json["follows_organization"],
        path,
        "follows_organization"
      ),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
    };
  },

  serialize(value: EgressEnvironmentListChangedLog): any {
    return {
      ...extraProperties(value, ["entries", "followsOrganization", "harborId"]),
      entries: value.entries,
      follows_organization: value.followsOrganization,
      harbor_id: value.harborId,
    };
  },
};
