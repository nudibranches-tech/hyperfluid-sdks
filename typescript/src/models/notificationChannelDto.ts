// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ChannelKind, ChannelKindSerializer } from "./channelKind.js";
import { type ChannelTestDto, ChannelTestDtoSerializer } from "./channelTestDto.js";
import { type MatrixChannelDto, MatrixChannelDtoSerializer } from "./matrixChannelDto.js";

export interface NotificationChannelDto {
  createdAt: Date;
  enabled: boolean;
  id: string;
  kind: ChannelKind | (string & {});
  lastTest?: ChannelTestDto | null | undefined;
  matrix?: MatrixChannelDto | null | undefined;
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
  parse(json: any, path = "$"): NotificationChannelDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "enabled",
        "id",
        "kind",
        "last_test",
        "matrix",
        "name",
        "recipients",
        "updated_at",
        "url_masked",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      id: decodeString(json["id"], path, "id"),
      kind: ChannelKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      lastTest:
        json["last_test"] != null
          ? ChannelTestDtoSerializer.parse(
              json["last_test"],
              decodePath(path, "last_test")
            )
          : json["last_test"],
      matrix:
        json["matrix"] != null
          ? MatrixChannelDtoSerializer.parse(json["matrix"], decodePath(path, "matrix"))
          : json["matrix"],
      name: decodeString(json["name"], path, "name"),
      recipients: decodeList(
        json["recipients"],
        path,
        "recipients",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      urlMasked:
        json["url_masked"] != null
          ? decodeString(json["url_masked"], path, "url_masked")
          : json["url_masked"],
    };
  },

  serialize(value: NotificationChannelDto): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "enabled",
        "id",
        "kind",
        "lastTest",
        "matrix",
        "name",
        "recipients",
        "updatedAt",
        "urlMasked",
      ]),
      created_at: value.createdAt,
      enabled: value.enabled,
      id: value.id,
      kind: ChannelKindSerializer.serialize(value.kind),
      last_test:
        value.lastTest != null
          ? ChannelTestDtoSerializer.serialize(value.lastTest)
          : value.lastTest,
      matrix:
        value.matrix != null
          ? MatrixChannelDtoSerializer.serialize(value.matrix)
          : value.matrix,
      name: value.name,
      recipients: value.recipients,
      updated_at: value.updatedAt,
      url_masked: value.urlMasked,
    };
  },
};
