// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type KeptEdit, KeptEditSerializer } from "./keptEdit.js";
/**
 * "Keep" one or more proposed edits (each as the Builder wrote it, or with the person's own
 * words), or "Keep and build".
 */
export interface KeepProposalRequest {
  /**
   * Keep and build: once the edits are written, the edits not kept are dropped and the
   * instruction becomes a Plan revision with a Task for it, then a run.
   */
  build?: boolean | undefined;
  /** The edits to keep; every edit still proposed when absent. */
  edits?: KeptEdit[] | null | undefined;
  /**
   * The items to keep as the Builder wrote them, by the key their delta names
   * (`<node>/<kind>/<id>`): what a row of the Change's Spec tab sends. Added to `edits`.
   */
  keys?: string[] | null | undefined;
  /**
   * The proposal's `version` as the person read it. Required to keep every edit (neither
   * `edits` nor `keys`); when given, a proposal whose edits changed since (a run added some, a
   * person dropped some) is refused, 409 `proposal_moved`, so nothing the person never saw is
   * kept, nor dropped by "Keep and build".
   */
  version?: string | null | undefined;
}

/** Converts `KeepProposalRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const KeepProposalRequestSerializer = {
  parse(json: any, path = "$"): KeepProposalRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["build", "edits", "keys", "version"]),
      build:
        json["build"] != null ? decodeBoolean(json["build"], path, "build") : undefined,
      edits:
        json["edits"] != null
          ? decodeList(json["edits"], path, "edits", (item: any, p: string, i: number) =>
              KeptEditSerializer.parse(item, decodePath(p, i))
            )
          : json["edits"],
      keys:
        json["keys"] != null
          ? decodeList(json["keys"], path, "keys", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["keys"],
      version:
        json["version"] != null
          ? decodeString(json["version"], path, "version")
          : json["version"],
    };
  },

  serialize(value: KeepProposalRequest): any {
    return {
      ...extraProperties(value, ["build", "edits", "keys", "version"]),
      build: value.build,
      edits:
        value.edits != null
          ? value.edits.map((item: any) => KeptEditSerializer.serialize(item))
          : value.edits,
      keys: value.keys,
      version: value.version,
    };
  },
};
