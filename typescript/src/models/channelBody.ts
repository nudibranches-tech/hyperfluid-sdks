// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ChannelKind, ChannelKindSerializer } from "./channelKind.js";
import {
  type MatrixChannelBody,
  MatrixChannelBodySerializer,
} from "./matrixChannelBody.js";

export interface ChannelBody {
  enabled?: boolean | undefined;
  kind: ChannelKind;
  matrix?: MatrixChannelBody | null | undefined;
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
  parse(json: any, path = "$"): ChannelBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "enabled",
        "kind",
        "matrix",
        "name",
        "recipients",
        "url",
      ]),
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      kind: ChannelKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      matrix:
        json["matrix"] != null
          ? MatrixChannelBodySerializer.parse(json["matrix"], decodePath(path, "matrix"))
          : json["matrix"],
      name: decodeString(json["name"], path, "name"),
      recipients:
        json["recipients"] != null
          ? decodeList(
              json["recipients"],
              path,
              "recipients",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      url: json["url"] != null ? decodeString(json["url"], path, "url") : json["url"],
    };
  },

  serialize(value: ChannelBody): any {
    return {
      ...extraProperties(value, [
        "enabled",
        "kind",
        "matrix",
        "name",
        "recipients",
        "url",
      ]),
      enabled: value.enabled,
      kind: ChannelKindSerializer.serialize(value.kind),
      matrix:
        value.matrix != null
          ? MatrixChannelBodySerializer.serialize(value.matrix)
          : value.matrix,
      name: value.name,
      recipients: value.recipients,
      url: value.url,
    };
  },
};
