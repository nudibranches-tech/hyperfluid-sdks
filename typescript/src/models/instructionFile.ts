// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type InstructionFileStatus,
  InstructionFileStatusSerializer,
} from "./instructionFileStatus.js";
/** A file a run changed, between the head it started from and the head it pushed. */
export interface InstructionFile {
  /** Lines added; absent when the forge does not count them. */
  additions?: number | null | undefined;
  deletions?: number | null | undefined;
  path: string;
  status: InstructionFileStatus | (string & {});
}

/** Converts `InstructionFile` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionFileSerializer = {
  parse(json: any, path = "$"): InstructionFile {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["additions", "deletions", "path", "status"]),
      additions:
        json["additions"] != null
          ? decodeInteger(json["additions"], path, "additions")
          : json["additions"],
      deletions:
        json["deletions"] != null
          ? decodeInteger(json["deletions"], path, "deletions")
          : json["deletions"],
      path: decodeString(json["path"], path, "path"),
      status: InstructionFileStatusSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
    };
  },

  serialize(value: InstructionFile): any {
    return {
      ...extraProperties(value, ["additions", "deletions", "path", "status"]),
      additions: value.additions,
      deletions: value.deletions,
      path: value.path,
      status: InstructionFileStatusSerializer.serialize(value.status),
    };
  },
};
