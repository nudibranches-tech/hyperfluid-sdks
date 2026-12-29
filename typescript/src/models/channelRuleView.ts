// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type ChannelLimits, ChannelLimitsSerializer } from "./channelLimits.js";
import { type ChannelRight, ChannelRightSerializer } from "./channelRight.js";
/** An organization's stored rule. */
export interface ChannelRuleView {
  limits: ChannelLimits;
  rights: (ChannelRight | (string & {}))[];
}

/** Converts `ChannelRuleView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelRuleViewSerializer = {
  parse(json: any, path = "$"): ChannelRuleView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["limits", "rights"]),
      limits: ChannelLimitsSerializer.parse(json["limits"], decodePath(path, "limits")),
      rights: decodeList(
        json["rights"],
        path,
        "rights",
        (item: any, p: string, i: number) =>
          ChannelRightSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ChannelRuleView): any {
    return {
      ...extraProperties(value, ["limits", "rights"]),
      limits: ChannelLimitsSerializer.serialize(value.limits),
      rights: value.rights.map((item: any) => ChannelRightSerializer.serialize(item)),
    };
  },
};
