// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface AppTemplateResponse {
  createdAt: Date;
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
  parse(json: any): AppTemplateResponse {
    return {
      ...extraProperties(json, [
        "created_at",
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
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      displayName: json["display_name"],
      icon: json["icon"],
      id: json["id"],
      license: json["license"],
      maintainer: json["maintainer"],
      name: json["name"],
      singleton: json["singleton"],
      sourceUrl: json["source_url"],
      spec: json["spec"],
      tags: json["tags"],
      updatedAt: parseDateTime(json["updated_at"]),
      version: json["version"],
    };
  },

  serialize(value: AppTemplateResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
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
