// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface AppTemplateResponse {
  createdAt: Date;
  /** Retired version: existing instances keep it, new ones are refused. */
  deprecated?: boolean | undefined;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  icon?: string | null | undefined;
  id: string;
  license?: string | null | undefined;
  maintainer?: string | null | undefined;
  name: string;
  /** Run-once: at most one instance of this template may exist per environment. */
  singleton: boolean;
  sourceUrl?: string | null | undefined;
  spec: unknown;
  tags: string[];
  updatedAt: Date;
  version: string;
}

/** Converts `AppTemplateResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AppTemplateResponseSerializer = {
  parse(json: any, path = "$"): AppTemplateResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "deprecated",
        "description",
        "display_name",
        "icon",
        "id",
        "license",
        "maintainer",
        "name",
        "singleton",
        "source_url",
        "spec",
        "tags",
        "updated_at",
        "version",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      deprecated:
        json["deprecated"] != null
          ? decodeBoolean(json["deprecated"], path, "deprecated")
          : undefined,
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      icon:
        json["icon"] != null ? decodeString(json["icon"], path, "icon") : json["icon"],
      id: decodeString(json["id"], path, "id"),
      license:
        json["license"] != null
          ? decodeString(json["license"], path, "license")
          : json["license"],
      maintainer:
        json["maintainer"] != null
          ? decodeString(json["maintainer"], path, "maintainer")
          : json["maintainer"],
      name: decodeString(json["name"], path, "name"),
      singleton: decodeBoolean(json["singleton"], path, "singleton"),
      sourceUrl:
        json["source_url"] != null
          ? decodeString(json["source_url"], path, "source_url")
          : json["source_url"],
      spec: json["spec"],
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: AppTemplateResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "deprecated",
        "description",
        "displayName",
        "icon",
        "id",
        "license",
        "maintainer",
        "name",
        "singleton",
        "sourceUrl",
        "spec",
        "tags",
        "updatedAt",
        "version",
      ]),
      created_at: value.createdAt,
      deprecated: value.deprecated,
      description: value.description,
      display_name: value.displayName,
      icon: value.icon,
      id: value.id,
      license: value.license,
      maintainer: value.maintainer,
      name: value.name,
      singleton: value.singleton,
      source_url: value.sourceUrl,
      spec: value.spec,
      tags: value.tags,
      updated_at: value.updatedAt,
      version: value.version,
    };
  },
};
