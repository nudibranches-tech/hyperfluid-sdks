// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type ChannelLimits, ChannelLimitsSerializer } from "./channelLimits.js";
import { type ChannelRight, ChannelRightSerializer } from "./channelRight.js";
/**
 * The body of `PUT …/virtual-desktops/channel-rules`: the rights the
 * organization allows (grant names) and its limits. Replaces the rule.
 */
export interface PutVirtualDesktopChannelRulesBody {
  limits?: ChannelLimits | undefined;
  /**
   * The `revision` of the answer the administrator's form was loaded from.
   * When the stored rule is no longer that one, nothing is written (`409`
   * `CHANNEL_RULE_CHANGED`).
   */
  revision: number;
  /**
   * Rights to allow; read as names so an unknown one answers
   * `CHANNEL_RULE_INVALID`.
   */
  rights: ChannelRight[];
}

/** Converts `PutVirtualDesktopChannelRulesBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PutVirtualDesktopChannelRulesBodySerializer = {
  parse(json: any, path = "$"): PutVirtualDesktopChannelRulesBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["limits", "revision", "rights"]),
      limits:
        json["limits"] != null
          ? ChannelLimitsSerializer.parse(json["limits"], decodePath(path, "limits"))
          : undefined,
      revision: decodeInteger(json["revision"], path, "revision"),
      rights: decodeList(
        json["rights"],
        path,
        "rights",
        (item: any, p: string, i: number) =>
          ChannelRightSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: PutVirtualDesktopChannelRulesBody): any {
    return {
      ...extraProperties(value, ["limits", "revision", "rights"]),
      limits:
        value.limits != null
          ? ChannelLimitsSerializer.serialize(value.limits)
          : undefined,
      revision: value.revision,
      rights: value.rights.map((item: any) => ChannelRightSerializer.serialize(item)),
    };
  },
};
