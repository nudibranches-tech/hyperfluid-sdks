// this file is @generated
import { extraProperties } from "../json.js";
import { type ChannelKind, ChannelKindSerializer } from "./channelKind.js";

export interface ChannelBody {
  enabled?: boolean | undefined;
  kind: ChannelKind;
  name: string;
  recipients?: string[] | undefined;
  /**
   * Webhook kinds only, rejected for email. Required on create; on update,
   * omitting it keeps the stored URL — reads never return it in full, so a
   * caller cannot echo it back.
   */
  url?: string | null | undefined;
}

/** Converts `ChannelBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelBodySerializer = {
  parse(json: any): ChannelBody {
    return {
      ...extraProperties(json, ["enabled", "kind", "name", "recipients", "url"]),
      enabled: json["enabled"],
      kind: ChannelKindSerializer.parse(json["kind"]),
      name: json["name"],
      recipients: json["recipients"],
      url: json["url"],
    };
  },

  serialize(value: ChannelBody): any {
    return {
      ...extraProperties(value, ["enabled", "kind", "name", "recipients", "url"]),
      enabled: value.enabled,
      kind: ChannelKindSerializer.serialize(value.kind),
      name: value.name,
      recipients: value.recipients,
      url: value.url,
    };
  },
};
