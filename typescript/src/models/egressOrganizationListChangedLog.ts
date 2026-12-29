// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";
/**
 * The organization's egress list changed: it follows the platform, or keeps
 * its own list of `entries` entries.
 */
export interface EgressOrganizationListChangedLog {
  entries: number;
  followsPlatform: boolean;
}

/** Converts `EgressOrganizationListChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressOrganizationListChangedLogSerializer = {
  parse(json: any, path = "$"): EgressOrganizationListChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entries", "follows_platform"]),
      entries: decodeInteger(json["entries"], path, "entries"),
      followsPlatform: decodeBoolean(json["follows_platform"], path, "follows_platform"),
    };
  },

  serialize(value: EgressOrganizationListChangedLog): any {
    return {
      ...extraProperties(value, ["entries", "followsPlatform"]),
      entries: value.entries,
      follows_platform: value.followsPlatform,
    };
  },
};
