// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Whether the volume's holder owns the claim (`Claimed`) or is giving it up
 * (`Releasing`). The operator's open enum folds an unknown state into
 * `Releasing`: held, nothing granted, nothing rendered.
 */
export const HfVolumeAttachmentState = {
  Claimed: "Claimed",
  Releasing: "Releasing",
} as const;
export type HfVolumeAttachmentState =
  (typeof HfVolumeAttachmentState)[keyof typeof HfVolumeAttachmentState];

/** Converts `HfVolumeAttachmentState` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfVolumeAttachmentStateSerializer = {
  parse(json: any, path = "$"): HfVolumeAttachmentState {
    return decodeString(json, path) as HfVolumeAttachmentState;
  },

  serialize(value: HfVolumeAttachmentState | (string & {})): any {
    return value;
  },
};
