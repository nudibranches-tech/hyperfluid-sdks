// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ExtensionPhase, ExtensionPhaseSerializer } from "./extensionPhase.js";
/** The observed state of one extension. */
export interface ExtensionStatus {
  /** Default version the running image ships. */
  availableVersion?: string | null | undefined;
  /** Version installed in the database right now. */
  installedVersion?: string | null | undefined;
  /** Reason, for `failed`. */
  message?: string | null | undefined;
  name: string;
  phase: ExtensionPhase | (string & {});
}

/** Converts `ExtensionStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExtensionStatusSerializer = {
  parse(json: any, path = "$"): ExtensionStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "availableVersion",
        "installedVersion",
        "message",
        "name",
        "phase",
      ]),
      availableVersion:
        json["availableVersion"] != null
          ? decodeString(json["availableVersion"], path, "availableVersion")
          : json["availableVersion"],
      installedVersion:
        json["installedVersion"] != null
          ? decodeString(json["installedVersion"], path, "installedVersion")
          : json["installedVersion"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      phase: ExtensionPhaseSerializer.parse(json["phase"], decodePath(path, "phase")),
    };
  },

  serialize(value: ExtensionStatus): any {
    return {
      ...extraProperties(value, [
        "availableVersion",
        "installedVersion",
        "message",
        "name",
        "phase",
      ]),
      availableVersion: value.availableVersion,
      installedVersion: value.installedVersion,
      message: value.message,
      name: value.name,
      phase: ExtensionPhaseSerializer.serialize(value.phase),
    };
  },
};
