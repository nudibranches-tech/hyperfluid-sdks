// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type ChannelKind, ChannelKindSerializer } from "./channelKind.js";

export interface NotificationChannelDto {
  createdAt: Date;
  enabled: boolean;
  id: string;
  kind: ChannelKind;
  name: string;
  /** Email channels only. Empty means "the organization's admins". */
  recipients: string[];
  updatedAt: Date;
  /**
   * Webhook channels only, and deliberately truncated — the full URL is a
   * credential.
   */
  urlMasked?: string | null | undefined;
}

/** Converts `NotificationChannelDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const NotificationChannelDtoSerializer = {
  parse(json: any): NotificationChannelDto {
    return {
      ...extraProperties(json, [
        "created_at",
        "enabled",
        "id",
        "kind",
        "name",
        "recipients",
        "updated_at",
        "url_masked",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      enabled: json["enabled"],
      id: json["id"],
      kind: ChannelKindSerializer.parse(json["kind"]),
      name: json["name"],
      recipients: json["recipients"],
      updatedAt: parseDateTime(json["updated_at"]),
      urlMasked: json["url_masked"],
    };
  },

  serialize(value: NotificationChannelDto): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "enabled",
        "id",
        "kind",
        "name",
        "recipients",
        "updatedAt",
        "urlMasked",
      ]),
      created_at: value.createdAt,
      enabled: value.enabled,
      id: value.id,
      kind: ChannelKindSerializer.serialize(value.kind),
      name: value.name,
      recipients: value.recipients,
      updated_at: value.updatedAt,
      url_masked: value.urlMasked,
    };
  },
};
