// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BuildStatus, BuildStatusSerializer } from "./buildStatus.js";
import { type BuildStep, BuildStepSerializer } from "./buildStep.js";
import { type BuildTest, BuildTestSerializer } from "./buildTest.js";
import { type BuildWaiting, BuildWaitingSerializer } from "./buildWaiting.js";
import { type CaptureSummary, CaptureSummarySerializer } from "./captureSummary.js";
/** A Build as stored and shown. */
export interface BuildView {
  capture?: CaptureSummary | null | undefined;
  changeId?: string | null | undefined;
  /** The commit built. */
  commitSha: string;
  /** Later heads that differ only under `openspec/**`, which this Build stands for. */
  coveredShas: string[];
  createdAt: Date;
  /** The image of each Part, by digest. */
  digests: { [key: string]: string };
  /**
   * The Part the Build failed at, when the failure is one Part's (`failed_step` is then stored
   * as `image:<part>` / `tests:<part>`).
   */
  failedPart?: string | null | undefined;
  failedStep?: (BuildStep | (string & {})) | null | undefined;
  finishedAt?: Date | null | undefined;
  id: string;
  /** The end of the log, shown in plain words when the Build failed. */
  logTail?: string | null | undefined;
  logUrl?: string | null | undefined;
  productId: string;
  startedAt?: Date | null | undefined;
  status: BuildStatus | (string & {});
  tests: BuildTest[];
  waiting?: BuildWaiting | null | undefined;
}

/** Converts `BuildView` values from (`parse`) and to (`serialize`) their JSON form. */
export const BuildViewSerializer = {
  parse(json: any, path = "$"): BuildView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "capture",
        "change_id",
        "commit_sha",
        "covered_shas",
        "created_at",
        "digests",
        "failed_part",
        "failed_step",
        "finished_at",
        "id",
        "log_tail",
        "log_url",
        "product_id",
        "started_at",
        "status",
        "tests",
        "waiting",
      ]),
      capture:
        json["capture"] != null
          ? CaptureSummarySerializer.parse(json["capture"], decodePath(path, "capture"))
          : json["capture"],
      changeId:
        json["change_id"] != null
          ? decodeString(json["change_id"], path, "change_id")
          : json["change_id"],
      commitSha: decodeString(json["commit_sha"], path, "commit_sha"),
      coveredShas: decodeList(
        json["covered_shas"],
        path,
        "covered_shas",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      digests: decodeMap(
        json["digests"],
        path,
        "digests",
        (entry: any, p: string, key: string) => decodeString(entry, p, key)
      ),
      failedPart:
        json["failed_part"] != null
          ? decodeString(json["failed_part"], path, "failed_part")
          : json["failed_part"],
      failedStep:
        json["failed_step"] != null
          ? BuildStepSerializer.parse(
              json["failed_step"],
              decodePath(path, "failed_step")
            )
          : json["failed_step"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      id: decodeString(json["id"], path, "id"),
      logTail:
        json["log_tail"] != null
          ? decodeString(json["log_tail"], path, "log_tail")
          : json["log_tail"],
      logUrl:
        json["log_url"] != null
          ? decodeString(json["log_url"], path, "log_url")
          : json["log_url"],
      productId: decodeString(json["product_id"], path, "product_id"),
      startedAt:
        json["started_at"] != null
          ? decodeDateTime(json["started_at"], path, "started_at")
          : json["started_at"],
      status: BuildStatusSerializer.parse(json["status"], decodePath(path, "status")),
      tests: decodeList(json["tests"], path, "tests", (item: any, p: string, i: number) =>
        BuildTestSerializer.parse(item, decodePath(p, i))
      ),
      waiting:
        json["waiting"] != null
          ? BuildWaitingSerializer.parse(json["waiting"], decodePath(path, "waiting"))
          : json["waiting"],
    };
  },

  serialize(value: BuildView): any {
    return {
      ...extraProperties(value, [
        "capture",
        "changeId",
        "commitSha",
        "coveredShas",
        "createdAt",
        "digests",
        "failedPart",
        "failedStep",
        "finishedAt",
        "id",
        "logTail",
        "logUrl",
        "productId",
        "startedAt",
        "status",
        "tests",
        "waiting",
      ]),
      capture:
        value.capture != null
          ? CaptureSummarySerializer.serialize(value.capture)
          : value.capture,
      change_id: value.changeId,
      commit_sha: value.commitSha,
      covered_shas: value.coveredShas,
      created_at: value.createdAt,
      digests: value.digests,
      failed_part: value.failedPart,
      failed_step:
        value.failedStep != null
          ? BuildStepSerializer.serialize(value.failedStep)
          : value.failedStep,
      finished_at: value.finishedAt,
      id: value.id,
      log_tail: value.logTail,
      log_url: value.logUrl,
      product_id: value.productId,
      started_at: value.startedAt,
      status: BuildStatusSerializer.serialize(value.status),
      tests: value.tests.map((item: any) => BuildTestSerializer.serialize(item)),
      waiting:
        value.waiting != null
          ? BuildWaitingSerializer.serialize(value.waiting)
          : value.waiting,
    };
  },
};
