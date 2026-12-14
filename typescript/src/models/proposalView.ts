// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type NeedsChoice, NeedsChoiceSerializer } from "./needsChoice.js";
import { type ProposalKind, ProposalKindSerializer } from "./proposalKind.js";
import { type ProposedEditView, ProposedEditViewSerializer } from "./proposedEditView.js";
import { type UpgradeEdit, UpgradeEditSerializer } from "./upgradeEdit.js";
/** The proposal of a Change, as the person reads it. */
export interface ProposalView {
  at: Date;
  edits: ProposedEditView[];
  /**
   * The run whose gaps it proposes: no person asked for it, the Builder found what the Spec
   * lacked for that run's Tasks. Absent for an instruction's proposal.
   */
  fromRun?: string | null | undefined;
  instruction: string;
  /** Why some edits no longer apply to the branch (it moved since they were drafted). */
  issues: string[];
  kind: ProposalKind | (string & {});
  needsChoice?: NeedsChoice | null | undefined;
  /** Drafted by the Builder on behalf of this person. */
  onBehalfOf: string;
  /** The Builder's sentence about its edits ("I propose…"). */
  summary: string;
  upgrade?: UpgradeEdit | null | undefined;
  /** Its edits and upgrade, in a word: sent back as `version` to keep the whole proposal. */
  version: string;
}

/** Converts `ProposalView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProposalViewSerializer = {
  parse(json: any, path = "$"): ProposalView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "at",
        "edits",
        "from_run",
        "instruction",
        "issues",
        "kind",
        "needs_choice",
        "on_behalf_of",
        "summary",
        "upgrade",
        "version",
      ]),
      at: decodeDateTime(json["at"], path, "at"),
      edits: decodeList(json["edits"], path, "edits", (item: any, p: string, i: number) =>
        ProposedEditViewSerializer.parse(item, decodePath(p, i))
      ),
      fromRun:
        json["from_run"] != null
          ? decodeString(json["from_run"], path, "from_run")
          : json["from_run"],
      instruction: decodeString(json["instruction"], path, "instruction"),
      issues: decodeList(
        json["issues"],
        path,
        "issues",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      kind: ProposalKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      needsChoice:
        json["needs_choice"] != null
          ? NeedsChoiceSerializer.parse(
              json["needs_choice"],
              decodePath(path, "needs_choice")
            )
          : json["needs_choice"],
      onBehalfOf: decodeString(json["on_behalf_of"], path, "on_behalf_of"),
      summary: decodeString(json["summary"], path, "summary"),
      upgrade:
        json["upgrade"] != null
          ? UpgradeEditSerializer.parse(json["upgrade"], decodePath(path, "upgrade"))
          : json["upgrade"],
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: ProposalView): any {
    return {
      ...extraProperties(value, [
        "at",
        "edits",
        "fromRun",
        "instruction",
        "issues",
        "kind",
        "needsChoice",
        "onBehalfOf",
        "summary",
        "upgrade",
        "version",
      ]),
      at: value.at,
      edits: value.edits.map((item: any) => ProposedEditViewSerializer.serialize(item)),
      from_run: value.fromRun,
      instruction: value.instruction,
      issues: value.issues,
      kind: ProposalKindSerializer.serialize(value.kind),
      needs_choice:
        value.needsChoice != null
          ? NeedsChoiceSerializer.serialize(value.needsChoice)
          : value.needsChoice,
      on_behalf_of: value.onBehalfOf,
      summary: value.summary,
      upgrade:
        value.upgrade != null
          ? UpgradeEditSerializer.serialize(value.upgrade)
          : value.upgrade,
      version: value.version,
    };
  },
};
