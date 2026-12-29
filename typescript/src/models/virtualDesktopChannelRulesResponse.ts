// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ChannelCeilingView,
  ChannelCeilingViewSerializer,
} from "./channelCeilingView.js";
import { type ChannelRuleView, ChannelRuleViewSerializer } from "./channelRuleView.js";
import {
  type EffectiveChannelsView,
  EffectiveChannelsViewSerializer,
} from "./effectiveChannelsView.js";
/** The answer of `GET` and `PUT …/virtual-desktops/channel-rules`. */
export interface VirtualDesktopChannelRulesResponse {
  ceiling: ChannelCeilingView;
  effective: EffectiveChannelsView;
  /**
   * The stored rule's revision, which grows with every change: a `PUT`
   * sends back the one its form was loaded from. 0 when the organization
   * has no stored rule.
   */
  revision: number;
  rule: ChannelRuleView;
  updatedAt?: Date | null | undefined;
  /**
   * `user:<uuid>` or `service_account:<uuid>`. Only for a caller with
   * `organization:update`.
   */
  updatedBy?: string | null | undefined;
}

/** Converts `VirtualDesktopChannelRulesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopChannelRulesResponseSerializer = {
  parse(json: any, path = "$"): VirtualDesktopChannelRulesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "ceiling",
        "effective",
        "revision",
        "rule",
        "updated_at",
        "updated_by",
      ]),
      ceiling: ChannelCeilingViewSerializer.parse(
        json["ceiling"],
        decodePath(path, "ceiling")
      ),
      effective: EffectiveChannelsViewSerializer.parse(
        json["effective"],
        decodePath(path, "effective")
      ),
      revision: decodeInteger(json["revision"], path, "revision"),
      rule: ChannelRuleViewSerializer.parse(json["rule"], decodePath(path, "rule")),
      updatedAt:
        json["updated_at"] != null
          ? decodeDateTime(json["updated_at"], path, "updated_at")
          : json["updated_at"],
      updatedBy:
        json["updated_by"] != null
          ? decodeString(json["updated_by"], path, "updated_by")
          : json["updated_by"],
    };
  },

  serialize(value: VirtualDesktopChannelRulesResponse): any {
    return {
      ...extraProperties(value, [
        "ceiling",
        "effective",
        "revision",
        "rule",
        "updatedAt",
        "updatedBy",
      ]),
      ceiling: ChannelCeilingViewSerializer.serialize(value.ceiling),
      effective: EffectiveChannelsViewSerializer.serialize(value.effective),
      revision: value.revision,
      rule: ChannelRuleViewSerializer.serialize(value.rule),
      updated_at: value.updatedAt,
      updated_by: value.updatedBy,
    };
  },
};
