// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ChoiceNeed, ChoiceNeedSerializer } from "./choiceNeed.js";
import { type NeededApproval, NeededApprovalSerializer } from "./neededApproval.js";
/**
 * One way the Builder offers to go ("Use the institute's model"), with what it would need
 * approved.
 */
export interface InstructionChoice {
  /**
   * An estimate: the approvals the resources in `needs` would add to the version's under the
   * catalog's rules, as they read now; empty: none expected. The gate of "Put in use" reads the
   * version the instruction actually writes.
   */
  approvals: NeededApproval[];
  /**
   * The instruction it sends to the Builder, word for word, as picking it sends it: show it
   * before the person picks. Absent for a "not now" choice.
   */
  instruction?: string | null | undefined;
  /** A few words the person picks it by. */
  label: string;
  /** Leave it for a later version: nothing changes now. */
  later: boolean;
  /**
   * The resources it would add, as the Builder said; what its instruction ends up writing may
   * differ.
   */
  needs: ChoiceNeed[];
  /**
   * The same estimate in the requester's words ("Needs the administrators: Apps that use an AI
   * model are checked by the administrators."); empty: no approval expected.
   */
  verdict: string[];
}

/** Converts `InstructionChoice` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionChoiceSerializer = {
  parse(json: any, path = "$"): InstructionChoice {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approvals",
        "instruction",
        "label",
        "later",
        "needs",
        "verdict",
      ]),
      approvals: decodeList(
        json["approvals"],
        path,
        "approvals",
        (item: any, p: string, i: number) =>
          NeededApprovalSerializer.parse(item, decodePath(p, i))
      ),
      instruction:
        json["instruction"] != null
          ? decodeString(json["instruction"], path, "instruction")
          : json["instruction"],
      label: decodeString(json["label"], path, "label"),
      later: decodeBoolean(json["later"], path, "later"),
      needs: decodeList(json["needs"], path, "needs", (item: any, p: string, i: number) =>
        ChoiceNeedSerializer.parse(item, decodePath(p, i))
      ),
      verdict: decodeList(
        json["verdict"],
        path,
        "verdict",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: InstructionChoice): any {
    return {
      ...extraProperties(value, [
        "approvals",
        "instruction",
        "label",
        "later",
        "needs",
        "verdict",
      ]),
      approvals: value.approvals.map((item: any) =>
        NeededApprovalSerializer.serialize(item)
      ),
      instruction: value.instruction,
      label: value.label,
      later: value.later,
      needs: value.needs.map((item: any) => ChoiceNeedSerializer.serialize(item)),
      verdict: value.verdict,
    };
  },
};
