// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import { type CeilingLayer, CeilingLayerSerializer } from "./ceilingLayer.js";
import { type ChannelFamily, ChannelFamilySerializer } from "./channelFamily.js";
/** One family under the ceiling of the installation and the platform. */
export interface ChannelFamilyCeiling {
  /** Both layers offer it: the organization may allow it. */
  allowed: boolean;
  closedBy?: (CeilingLayer | (string & {})) | null | undefined;
  family: ChannelFamily | (string & {});
}

/** Converts `ChannelFamilyCeiling` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelFamilyCeilingSerializer = {
  parse(json: any, path = "$"): ChannelFamilyCeiling {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allowed", "closed_by", "family"]),
      allowed: decodeBoolean(json["allowed"], path, "allowed"),
      closedBy:
        json["closed_by"] != null
          ? CeilingLayerSerializer.parse(json["closed_by"], decodePath(path, "closed_by"))
          : json["closed_by"],
      family: ChannelFamilySerializer.parse(json["family"], decodePath(path, "family")),
    };
  },

  serialize(value: ChannelFamilyCeiling): any {
    return {
      ...extraProperties(value, ["allowed", "closedBy", "family"]),
      allowed: value.allowed,
      closed_by:
        value.closedBy != null
          ? CeilingLayerSerializer.serialize(value.closedBy)
          : value.closedBy,
      family: ChannelFamilySerializer.serialize(value.family),
    };
  },
};
