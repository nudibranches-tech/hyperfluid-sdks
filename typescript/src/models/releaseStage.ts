// this file is @generated
import { decodeString } from "../decode.js";
/** Where the release that carries an applied Change stands. */
export const ReleaseStage = {
  Building: "building",
  Built: "built",
  OnStaging: "on_staging",
  SignedOff: "signed_off",
  InProduction: "in_production",
  Replaced: "replaced",
  Failed: "failed",
  Superseded: "superseded",
} as const;
export type ReleaseStage = (typeof ReleaseStage)[keyof typeof ReleaseStage];

/** Converts `ReleaseStage` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReleaseStageSerializer = {
  parse(json: any, path = "$"): ReleaseStage {
    return decodeString(json, path) as ReleaseStage;
  },

  serialize(value: ReleaseStage | (string & {})): any {
    return value;
  },
};
