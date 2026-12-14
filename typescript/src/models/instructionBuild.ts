// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BuildStatus, BuildStatusSerializer } from "./buildStatus.js";
import { type BuildWaiting, BuildWaitingSerializer } from "./buildWaiting.js";
import { type ItemTestState, ItemTestStateSerializer } from "./itemTestState.js";
/** The Build of the commit a run pushed. */
export interface InstructionBuild {
  commitSha: string;
  failed: number;
  id: string;
  /** The items the instruction wrote, each with what the tests say. */
  items: ItemTestState[];
  passed: number;
  skipped: number;
  status: BuildStatus | (string & {});
  waiting?: BuildWaiting | null | undefined;
}

/** Converts `InstructionBuild` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionBuildSerializer = {
  parse(json: any, path = "$"): InstructionBuild {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "commit_sha",
        "failed",
        "id",
        "items",
        "passed",
        "skipped",
        "status",
        "waiting",
      ]),
      commitSha: decodeString(json["commit_sha"], path, "commit_sha"),
      failed: decodeInteger(json["failed"], path, "failed"),
      id: decodeString(json["id"], path, "id"),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        ItemTestStateSerializer.parse(item, decodePath(p, i))
      ),
      passed: decodeInteger(json["passed"], path, "passed"),
      skipped: decodeInteger(json["skipped"], path, "skipped"),
      status: BuildStatusSerializer.parse(json["status"], decodePath(path, "status")),
      waiting:
        json["waiting"] != null
          ? BuildWaitingSerializer.parse(json["waiting"], decodePath(path, "waiting"))
          : json["waiting"],
    };
  },

  serialize(value: InstructionBuild): any {
    return {
      ...extraProperties(value, [
        "commitSha",
        "failed",
        "id",
        "items",
        "passed",
        "skipped",
        "status",
        "waiting",
      ]),
      commit_sha: value.commitSha,
      failed: value.failed,
      id: value.id,
      items: value.items.map((item: any) => ItemTestStateSerializer.serialize(item)),
      passed: value.passed,
      skipped: value.skipped,
      status: BuildStatusSerializer.serialize(value.status),
      waiting:
        value.waiting != null
          ? BuildWaitingSerializer.serialize(value.waiting)
          : value.waiting,
    };
  },
};
