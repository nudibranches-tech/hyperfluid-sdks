// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type CheckPlanState, CheckPlanStateSerializer } from "./checkPlanState.js";
import { type PlannedStep, PlannedStepSerializer } from "./plannedStep.js";
import { type UnwrittenReason, UnwrittenReasonSerializer } from "./unwrittenReason.js";
/** The check a release carries for one Example of its Spec version. */
export interface CheckPlan {
  example: string;
  /** What the model or the Spec said, as it said it (an error, the refused fields). */
  reason?: string | null | undefined;
  reasonCode?: (UnwrittenReason | (string & {})) | null | undefined;
  state: CheckPlanState | (string & {});
  /** The steps of a written check, in order; empty otherwise. */
  steps: PlannedStep[];
}

/** Converts `CheckPlan` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckPlanSerializer = {
  parse(json: any, path = "$"): CheckPlan {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["example", "reason", "reason_code", "state", "steps"]),
      example: decodeString(json["example"], path, "example"),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      reasonCode:
        json["reason_code"] != null
          ? UnwrittenReasonSerializer.parse(
              json["reason_code"],
              decodePath(path, "reason_code")
            )
          : json["reason_code"],
      state: CheckPlanStateSerializer.parse(json["state"], decodePath(path, "state")),
      steps: decodeList(json["steps"], path, "steps", (item: any, p: string, i: number) =>
        PlannedStepSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: CheckPlan): any {
    return {
      ...extraProperties(value, ["example", "reason", "reasonCode", "state", "steps"]),
      example: value.example,
      reason: value.reason,
      reason_code:
        value.reasonCode != null
          ? UnwrittenReasonSerializer.serialize(value.reasonCode)
          : value.reasonCode,
      state: CheckPlanStateSerializer.serialize(value.state),
      steps: value.steps.map((item: any) => PlannedStepSerializer.serialize(item)),
    };
  },
};
