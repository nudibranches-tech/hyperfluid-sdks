// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type BucketTagInput, BucketTagInputSerializer } from "./bucketTagInput.js";
/**
 * A bucket's tags. `wanted` is never substituted for `applied`: a tag the
 * spec asks for and the backend does not hold yet is shown as such.
 */
export interface BucketTagsView {
  /**
   * The tags the backend holds, as the operator last read them back, the
   * platform's ownership tag left out. Absent: not read back yet, or the
   * backend cannot say.
   */
  applied?: BucketTagInput[] | null | undefined;
  /** Whether Hyperfluid manages the bucket's tags (the spec holds them). */
  managed: boolean;
  /**
   * The tags the bucket's spec asks for. Absent: Hyperfluid does not
   * manage the bucket's tags (any it holds were set outside Hyperfluid).
   */
  wanted?: BucketTagInput[] | null | undefined;
}

/** Converts `BucketTagsView` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketTagsViewSerializer = {
  parse(json: any, path = "$"): BucketTagsView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["applied", "managed", "wanted"]),
      applied:
        json["applied"] != null
          ? decodeList(
              json["applied"],
              path,
              "applied",
              (item: any, p: string, i: number) =>
                BucketTagInputSerializer.parse(item, decodePath(p, i))
            )
          : json["applied"],
      managed: decodeBoolean(json["managed"], path, "managed"),
      wanted:
        json["wanted"] != null
          ? decodeList(
              json["wanted"],
              path,
              "wanted",
              (item: any, p: string, i: number) =>
                BucketTagInputSerializer.parse(item, decodePath(p, i))
            )
          : json["wanted"],
    };
  },

  serialize(value: BucketTagsView): any {
    return {
      ...extraProperties(value, ["applied", "managed", "wanted"]),
      applied:
        value.applied != null
          ? value.applied.map((item: any) => BucketTagInputSerializer.serialize(item))
          : value.applied,
      managed: value.managed,
      wanted:
        value.wanted != null
          ? value.wanted.map((item: any) => BucketTagInputSerializer.serialize(item))
          : value.wanted,
    };
  },
};
