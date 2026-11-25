// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type MirrorImageBody, MirrorImageBodySerializer } from "./mirrorImageBody.js";
/** The pre-sync of pinned images. */
export interface MirrorBody {
  images: MirrorImageBody[];
  /** 5-field cron expression (UTC). Absent: the platform's default cadence. */
  schedule?: string | null | undefined;
}

/** Converts `MirrorBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const MirrorBodySerializer = {
  parse(json: any, path = "$"): MirrorBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["images", "schedule"]),
      images: decodeList(
        json["images"],
        path,
        "images",
        (item: any, p: string, i: number) =>
          MirrorImageBodySerializer.parse(item, decodePath(p, i))
      ),
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
    };
  },

  serialize(value: MirrorBody): any {
    return {
      ...extraProperties(value, ["images", "schedule"]),
      images: value.images.map((item: any) => MirrorImageBodySerializer.serialize(item)),
      schedule: value.schedule,
    };
  },
};
