// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type WorkstationFileOp,
  WorkstationFileOpSerializer,
} from "./workstationFileOp.js";
/**
 * Audit payload for one IDE file operation on a dev workstation, recorded
 * while the organization is in audit mode (ADR-0058 U-1).
 *
 * METADATA ONLY, like [`WorkstationTerminalCommandLog`]: there is no field
 * for file content, a search query or a match line, so no defect in a capture
 * site can put a secret into the record. A search is identified by the
 * sha256 of its query, which lets a reviewer match two searches without
 * reading either.
 */
export interface WorkstationFileAccessLog {
  /**
   * Bytes that moved: the file read, the body written or uploaded, the
   * archive downloaded, the preview text a search returned. 0 when none
   * moved (a delete, a move).
   */
  bytes: number;
  /** `search` only: how many matches were returned. */
  matches?: number | null | undefined;
  op: WorkstationFileOp | (string & {});
  /**
   * Repo-relative path acted on (the source of a move). Absent for a
   * search, which names no path.
   */
  path?: string | null | undefined;
  /** `search` only: sha256 of the query text. */
  qSha256?: string | null | undefined;
  /** The clone dir the path is relative to. */
  repo: string;
  /** See [`WorkstationAgentRequestLog::resource_id`]. */
  resourceId: string;
  /** sha256 of those bytes, when they are known. */
  sha256?: string | null | undefined;
  /** `move` only: where the entry went. */
  toPath?: string | null | undefined;
  /** `move` only: the clone dir the entry went to. */
  toRepo?: string | null | undefined;
  workstationId: string;
  workstationName: string;
}

/** Converts `WorkstationFileAccessLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationFileAccessLogSerializer = {
  parse(json: any, path = "$"): WorkstationFileAccessLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bytes",
        "matches",
        "op",
        "path",
        "q_sha256",
        "repo",
        "resource_id",
        "sha256",
        "to_path",
        "to_repo",
        "workstation_id",
        "workstation_name",
      ]),
      bytes: decodeInteger(json["bytes"], path, "bytes"),
      matches:
        json["matches"] != null
          ? decodeInteger(json["matches"], path, "matches")
          : json["matches"],
      op: WorkstationFileOpSerializer.parse(json["op"], decodePath(path, "op")),
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      qSha256:
        json["q_sha256"] != null
          ? decodeString(json["q_sha256"], path, "q_sha256")
          : json["q_sha256"],
      repo: decodeString(json["repo"], path, "repo"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      sha256:
        json["sha256"] != null
          ? decodeString(json["sha256"], path, "sha256")
          : json["sha256"],
      toPath:
        json["to_path"] != null
          ? decodeString(json["to_path"], path, "to_path")
          : json["to_path"],
      toRepo:
        json["to_repo"] != null
          ? decodeString(json["to_repo"], path, "to_repo")
          : json["to_repo"],
      workstationId: decodeString(json["workstation_id"], path, "workstation_id"),
      workstationName: decodeString(json["workstation_name"], path, "workstation_name"),
    };
  },

  serialize(value: WorkstationFileAccessLog): any {
    return {
      ...extraProperties(value, [
        "bytes",
        "matches",
        "op",
        "path",
        "qSha256",
        "repo",
        "resourceId",
        "sha256",
        "toPath",
        "toRepo",
        "workstationId",
        "workstationName",
      ]),
      bytes: value.bytes,
      matches: value.matches,
      op: WorkstationFileOpSerializer.serialize(value.op),
      path: value.path,
      q_sha256: value.qSha256,
      repo: value.repo,
      resource_id: value.resourceId,
      sha256: value.sha256,
      to_path: value.toPath,
      to_repo: value.toRepo,
      workstation_id: value.workstationId,
      workstation_name: value.workstationName,
    };
  },
};
