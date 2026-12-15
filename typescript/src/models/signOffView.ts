// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";
/**
 * The release sign-off (ADR-0060 D13.5, "Validation" on the canvas): an approval of layer
 * `release` on its `content_hash`, given while it runs on Staging. It may accept known failures.
 */
export interface SignOffView {
  /** The failing Examples the sign-off accepts ("1 failing: E-12, fix in C-215"). */
  acceptedFailing: string[];
  /**
   * The Examples no Staging check ran, accepted explicitly by the person who signed off
   * (decision D9 of the UX revision).
   */
  acceptedUnchecked?: string[] | undefined;
  at: Date;
  by: string;
  checked?: number | null | undefined;
  contentHash: string;
  /** The Examples of the release, and how many a Staging check ran, when the sign-off was given. */
  examples?: number | null | undefined;
  /** Given under Solo: no second person was asked for. */
  noSecondPerson: boolean;
}

/** Converts `SignOffView` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignOffViewSerializer = {
  parse(json: any, path = "$"): SignOffView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "accepted_failing",
        "accepted_unchecked",
        "at",
        "by",
        "checked",
        "content_hash",
        "examples",
        "no_second_person",
      ]),
      acceptedFailing: decodeList(
        json["accepted_failing"],
        path,
        "accepted_failing",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      acceptedUnchecked:
        json["accepted_unchecked"] != null
          ? decodeList(
              json["accepted_unchecked"],
              path,
              "accepted_unchecked",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      at: decodeDateTime(json["at"], path, "at"),
      by: decodeString(json["by"], path, "by"),
      checked:
        json["checked"] != null
          ? decodeInteger(json["checked"], path, "checked")
          : json["checked"],
      contentHash: decodeString(json["content_hash"], path, "content_hash"),
      examples:
        json["examples"] != null
          ? decodeInteger(json["examples"], path, "examples")
          : json["examples"],
      noSecondPerson: decodeBoolean(json["no_second_person"], path, "no_second_person"),
    };
  },

  serialize(value: SignOffView): any {
    return {
      ...extraProperties(value, [
        "acceptedFailing",
        "acceptedUnchecked",
        "at",
        "by",
        "checked",
        "contentHash",
        "examples",
        "noSecondPerson",
      ]),
      accepted_failing: value.acceptedFailing,
      accepted_unchecked: value.acceptedUnchecked,
      at: value.at,
      by: value.by,
      checked: value.checked,
      content_hash: value.contentHash,
      examples: value.examples,
      no_second_person: value.noSecondPerson,
    };
  },
};
