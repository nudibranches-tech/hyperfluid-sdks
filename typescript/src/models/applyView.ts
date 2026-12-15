// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ApplyBounce, ApplyBounceSerializer } from "./applyBounce.js";
import { type ApplyState, ApplyStateSerializer } from "./applyState.js";
/** An apply as the Change shows it ("Applying", "Sent back"). */
export interface ApplyView {
  bounce?: ApplyBounce | null | undefined;
  finishedAt?: Date | null | undefined;
  requestedAt: Date;
  requestedBy: string;
  /** Ship (any preset): the apply goes on to Staging, the sign-off and Production. */
  ship: boolean;
  state: ApplyState | (string & {});
}

/** Converts `ApplyView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApplyViewSerializer = {
  parse(json: any, path = "$"): ApplyView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bounce",
        "finished_at",
        "requested_at",
        "requested_by",
        "ship",
        "state",
      ]),
      bounce:
        json["bounce"] != null
          ? ApplyBounceSerializer.parse(json["bounce"], decodePath(path, "bounce"))
          : json["bounce"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      requestedAt: decodeDateTime(json["requested_at"], path, "requested_at"),
      requestedBy: decodeString(json["requested_by"], path, "requested_by"),
      ship: decodeBoolean(json["ship"], path, "ship"),
      state: ApplyStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: ApplyView): any {
    return {
      ...extraProperties(value, [
        "bounce",
        "finishedAt",
        "requestedAt",
        "requestedBy",
        "ship",
        "state",
      ]),
      bounce:
        value.bounce != null
          ? ApplyBounceSerializer.serialize(value.bounce)
          : value.bounce,
      finished_at: value.finishedAt,
      requested_at: value.requestedAt,
      requested_by: value.requestedBy,
      ship: value.ship,
      state: ApplyStateSerializer.serialize(value.state),
    };
  },
};
