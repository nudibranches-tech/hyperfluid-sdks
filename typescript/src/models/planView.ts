// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type InvariantResult, InvariantResultSerializer } from "./invariantResult.js";
import { type PlanDoc, PlanDocSerializer } from "./planDoc.js";
import { type PlanScope, PlanScopeSerializer } from "./planScope.js";
import { type PlanSource, PlanSourceSerializer } from "./planSource.js";
import { type PlanTask, PlanTaskSerializer } from "./planTask.js";
import { type ReviewNote, ReviewNoteSerializer } from "./reviewNote.js";
/** The current Plan of a Change, with what the machine says about it now. */
export interface PlanView {
  createdAt: Date;
  createdBy?: string | null | undefined;
  doc: PlanDoc;
  hash: string;
  /** I1 to I9 as they stand now: approvals, the Spec and the Tree move after a Plan is made. */
  invariants: InvariantResult[];
  notes: ReviewNote[];
  planId: string;
  revision: number;
  scope: PlanScope | (string & {});
  source: PlanSource | (string & {});
  /**
   * What the Change and the Tree say no longer equals the Plan's derived parts: edit or
   * generate it again before it is approved.
   */
  stale: boolean;
  tasks: PlanTask[];
}

/** Converts `PlanView` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlanViewSerializer = {
  parse(json: any, path = "$"): PlanView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "created_by",
        "doc",
        "hash",
        "invariants",
        "notes",
        "plan_id",
        "revision",
        "scope",
        "source",
        "stale",
        "tasks",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy:
        json["created_by"] != null
          ? decodeString(json["created_by"], path, "created_by")
          : json["created_by"],
      doc: PlanDocSerializer.parse(json["doc"], decodePath(path, "doc")),
      hash: decodeString(json["hash"], path, "hash"),
      invariants: decodeList(
        json["invariants"],
        path,
        "invariants",
        (item: any, p: string, i: number) =>
          InvariantResultSerializer.parse(item, decodePath(p, i))
      ),
      notes: decodeList(json["notes"], path, "notes", (item: any, p: string, i: number) =>
        ReviewNoteSerializer.parse(item, decodePath(p, i))
      ),
      planId: decodeString(json["plan_id"], path, "plan_id"),
      revision: decodeInteger(json["revision"], path, "revision"),
      scope: PlanScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
      source: PlanSourceSerializer.parse(json["source"], decodePath(path, "source")),
      stale: decodeBoolean(json["stale"], path, "stale"),
      tasks: decodeList(json["tasks"], path, "tasks", (item: any, p: string, i: number) =>
        PlanTaskSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: PlanView): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "createdBy",
        "doc",
        "hash",
        "invariants",
        "notes",
        "planId",
        "revision",
        "scope",
        "source",
        "stale",
        "tasks",
      ]),
      created_at: value.createdAt,
      created_by: value.createdBy,
      doc: PlanDocSerializer.serialize(value.doc),
      hash: value.hash,
      invariants: value.invariants.map((item: any) =>
        InvariantResultSerializer.serialize(item)
      ),
      notes: value.notes.map((item: any) => ReviewNoteSerializer.serialize(item)),
      plan_id: value.planId,
      revision: value.revision,
      scope: PlanScopeSerializer.serialize(value.scope),
      source: PlanSourceSerializer.serialize(value.source),
      stale: value.stale,
      tasks: value.tasks.map((item: any) => PlanTaskSerializer.serialize(item)),
    };
  },
};
