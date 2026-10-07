// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): UpdateWorkstationTemplateRequest {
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
      baseImage: json["baseImage"],
      description: json["description"],
      displayName: json["displayName"],
      icon: json["icon"],
      language: json["language"],
      script: json["script"],
      tooling:
        json["tooling"] != null
          ? json["tooling"].map((item: any) => WorkstationToolDtoSerializer.parse(item))
          : json["tooling"],
      version: json["version"],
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
