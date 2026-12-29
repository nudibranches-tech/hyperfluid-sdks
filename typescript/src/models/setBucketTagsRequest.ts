// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type BucketTagInput, BucketTagInputSerializer } from "./bucketTagInput.js";
/** The tag set a bucket should hold, replacing the whole set (S3 semantics). */
export interface SetBucketTagsRequest {
  /**
   * The bucket's tags, checked as the creation checks them: at most 49
   * (the platform's ownership tag takes the 50th), no key under the
   * reserved prefix or `aws:`, no key twice. `[]` removes them, as
   * `DELETE …/tags` does.
   */
  tags: BucketTagInput[];
}

/** Converts `SetBucketTagsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetBucketTagsRequestSerializer = {
  parse(json: any, path = "$"): SetBucketTagsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["tags"]),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        BucketTagInputSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: SetBucketTagsRequest): any {
    return {
      ...extraProperties(value, ["tags"]),
      tags: value.tags.map((item: any) => BucketTagInputSerializer.serialize(item)),
    };
  },
};
