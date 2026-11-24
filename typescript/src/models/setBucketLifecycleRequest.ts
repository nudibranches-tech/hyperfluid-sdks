// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type LifecycleRuleInput,
  LifecycleRuleInputSerializer,
} from "./lifecycleRuleInput.js";

export interface SetBucketLifecycleRequest {
  /** The whole new set of rules (S3 semantics: it replaces the old one). */
  rules: LifecycleRuleInput[];
}

/** Converts `SetBucketLifecycleRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetBucketLifecycleRequestSerializer = {
  parse(json: any, path = "$"): SetBucketLifecycleRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["rules"]),
      rules: decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
        LifecycleRuleInputSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: SetBucketLifecycleRequest): any {
    return {
      ...extraProperties(value, ["rules"]),
      rules: value.rules.map((item: any) => LifecycleRuleInputSerializer.serialize(item)),
    };
  },
};
