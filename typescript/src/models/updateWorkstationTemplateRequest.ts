// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type WorkstationToolDto,
  WorkstationToolDtoSerializer,
} from "./workstationToolDto.js";
/**
 * Request body for updating an existing workstation template.
 * All fields are optional: absent fields leave the existing value unchanged.
 */
export interface UpdateWorkstationTemplateRequest {
  baseImage?: string | null | undefined;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  icon?: string | null | undefined;
  language?: string | null | undefined;
  /**
   * Send an empty string `""` to clear the explicit script and fall back to
   * the tooling-generated one. Absent = do not change the script.
   */
  script?: string | null | undefined;
  /**
   * Replaces the tooling list. When provided (with no `script`), triggers
   * script regeneration from the new tooling.
   */
  tooling?: WorkstationToolDto[] | null | undefined;
  version?: string | null | undefined;
}

/** Converts `UpdateWorkstationTemplateRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateWorkstationTemplateRequestSerializer = {
  parse(json: any, path = "$"): UpdateWorkstationTemplateRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "baseImage",
        "description",
        "displayName",
        "icon",
        "language",
        "script",
        "tooling",
        "version",
      ]),
      baseImage:
        json["baseImage"] != null
          ? decodeString(json["baseImage"], path, "baseImage")
          : json["baseImage"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["displayName"] != null
          ? decodeString(json["displayName"], path, "displayName")
          : json["displayName"],
      icon:
        json["icon"] != null ? decodeString(json["icon"], path, "icon") : json["icon"],
      language:
        json["language"] != null
          ? decodeString(json["language"], path, "language")
          : json["language"],
      script:
        json["script"] != null
          ? decodeString(json["script"], path, "script")
          : json["script"],
      tooling:
        json["tooling"] != null
          ? decodeList(
              json["tooling"],
              path,
              "tooling",
              (item: any, p: string, i: number) =>
                WorkstationToolDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["tooling"],
      version:
        json["version"] != null
          ? decodeString(json["version"], path, "version")
          : json["version"],
    };
  },

  serialize(value: UpdateWorkstationTemplateRequest): any {
    return {
      ...extraProperties(value, [
        "baseImage",
        "description",
        "displayName",
        "icon",
        "language",
        "script",
        "tooling",
        "version",
      ]),
      baseImage: value.baseImage,
      description: value.description,
      displayName: value.displayName,
      icon: value.icon,
      language: value.language,
      script: value.script,
      tooling:
        value.tooling != null
          ? value.tooling.map((item: any) => WorkstationToolDtoSerializer.serialize(item))
          : value.tooling,
      version: value.version,
    };
  },
};
