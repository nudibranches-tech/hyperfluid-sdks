// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type MirrorImageBody, MirrorImageBodySerializer } from "./mirrorImageBody.js";
import {
  type MirrorRunResponse,
  MirrorRunResponseSerializer,
} from "./mirrorRunResponse.js";

export interface MirrorStateResponse {
  images: MirrorImageBody[];
  lastRun?: MirrorRunResponse | null | undefined;
  schedule?: string | null | undefined;
}

/** Converts `MirrorStateResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const MirrorStateResponseSerializer = {
  parse(json: any, path = "$"): MirrorStateResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["images", "last_run", "schedule"]),
      images: decodeList(
        json["images"],
        path,
        "images",
        (item: any, p: string, i: number) =>
          MirrorImageBodySerializer.parse(item, decodePath(p, i))
      ),
      lastRun:
        json["last_run"] != null
          ? MirrorRunResponseSerializer.parse(
              json["last_run"],
              decodePath(path, "last_run")
            )
          : json["last_run"],
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
    };
  },

  serialize(value: MirrorStateResponse): any {
    return {
      ...extraProperties(value, ["images", "lastRun", "schedule"]),
      images: value.images.map((item: any) => MirrorImageBodySerializer.serialize(item)),
      last_run:
        value.lastRun != null
          ? MirrorRunResponseSerializer.serialize(value.lastRun)
          : value.lastRun,
      schedule: value.schedule,
    };
  },
};
