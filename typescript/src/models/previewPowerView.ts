// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PreviewPower, PreviewPowerSerializer } from "./previewPower.js";
import { type StopCause, StopCauseSerializer } from "./stopCause.js";
/** The state of a Preview, with its origin: since when, and who stopped it. */
export interface PreviewPowerView {
  power: PreviewPower | (string & {});
  /** When the Preview entered this state; absent when it was not recorded. */
  since?: Date | null | undefined;
  stopCause?: (StopCause | (string & {})) | null | undefined;
  /** The person who stopped it (`stop_cause: person`). */
  stoppedBy?: string | null | undefined;
}

/** Converts `PreviewPowerView` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewPowerViewSerializer = {
  parse(json: any, path = "$"): PreviewPowerView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["power", "since", "stop_cause", "stopped_by"]),
      power: PreviewPowerSerializer.parse(json["power"], decodePath(path, "power")),
      since:
        json["since"] != null
          ? decodeDateTime(json["since"], path, "since")
          : json["since"],
      stopCause:
        json["stop_cause"] != null
          ? StopCauseSerializer.parse(json["stop_cause"], decodePath(path, "stop_cause"))
          : json["stop_cause"],
      stoppedBy:
        json["stopped_by"] != null
          ? decodeString(json["stopped_by"], path, "stopped_by")
          : json["stopped_by"],
    };
  },

  serialize(value: PreviewPowerView): any {
    return {
      ...extraProperties(value, ["power", "since", "stopCause", "stoppedBy"]),
      power: PreviewPowerSerializer.serialize(value.power),
      since: value.since,
      stop_cause:
        value.stopCause != null
          ? StopCauseSerializer.serialize(value.stopCause)
          : value.stopCause,
      stopped_by: value.stoppedBy,
    };
  },
};
