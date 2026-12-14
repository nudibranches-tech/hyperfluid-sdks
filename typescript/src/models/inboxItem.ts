// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Assignee, AssigneeSerializer } from "./assignee.js";
import { type InboxApproval, InboxApprovalSerializer } from "./inboxApproval.js";
import { type InboxChange, InboxChangeSerializer } from "./inboxChange.js";
import { type InboxKind, InboxKindSerializer } from "./inboxKind.js";
import { type NextStep, NextStepSerializer } from "./nextStep.js";
import { type ReleaseRef, ReleaseRefSerializer } from "./releaseRef.js";
/** One thing that waits on a person. */
export interface InboxItem {
  approval?: InboxApproval | null | undefined;
  change?: InboxChange | null | undefined;
  /** The Examples failing, on a `failing` row about the product's Spec. */
  failingExamples?: number | null | undefined;
  /**
   * The person whose step asked for it (who submitted, who put it on Staging…); absent when
   * nothing records one.
   */
  from?: string | null | undefined;
  kind: InboxKind | (string & {});
  /** The caller is among them. */
  mine: boolean;
  productId: string;
  productName: string;
  release?: ReleaseRef | null | undefined;
  /** Since when it waits; absent when nothing records it. */
  since?: Date | null | undefined;
  step: NextStep | (string & {});
  /** Who must act. */
  who: Assignee[];
}

/** Converts `InboxItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboxItemSerializer = {
  parse(json: any, path = "$"): InboxItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approval",
        "change",
        "failing_examples",
        "from",
        "kind",
        "mine",
        "product_id",
        "product_name",
        "release",
        "since",
        "step",
        "who",
      ]),
      approval:
        json["approval"] != null
          ? InboxApprovalSerializer.parse(json["approval"], decodePath(path, "approval"))
          : json["approval"],
      change:
        json["change"] != null
          ? InboxChangeSerializer.parse(json["change"], decodePath(path, "change"))
          : json["change"],
      failingExamples:
        json["failing_examples"] != null
          ? decodeInteger(json["failing_examples"], path, "failing_examples")
          : json["failing_examples"],
      from:
        json["from"] != null ? decodeString(json["from"], path, "from") : json["from"],
      kind: InboxKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      mine: decodeBoolean(json["mine"], path, "mine"),
      productId: decodeString(json["product_id"], path, "product_id"),
      productName: decodeString(json["product_name"], path, "product_name"),
      release:
        json["release"] != null
          ? ReleaseRefSerializer.parse(json["release"], decodePath(path, "release"))
          : json["release"],
      since:
        json["since"] != null
          ? decodeDateTime(json["since"], path, "since")
          : json["since"],
      step: NextStepSerializer.parse(json["step"], decodePath(path, "step")),
      who: decodeList(json["who"], path, "who", (item: any, p: string, i: number) =>
        AssigneeSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: InboxItem): any {
    return {
      ...extraProperties(value, [
        "approval",
        "change",
        "failingExamples",
        "from",
        "kind",
        "mine",
        "productId",
        "productName",
        "release",
        "since",
        "step",
        "who",
      ]),
      approval:
        value.approval != null
          ? InboxApprovalSerializer.serialize(value.approval)
          : value.approval,
      change:
        value.change != null
          ? InboxChangeSerializer.serialize(value.change)
          : value.change,
      failing_examples: value.failingExamples,
      from: value.from,
      kind: InboxKindSerializer.serialize(value.kind),
      mine: value.mine,
      product_id: value.productId,
      product_name: value.productName,
      release:
        value.release != null
          ? ReleaseRefSerializer.serialize(value.release)
          : value.release,
      since: value.since,
      step: NextStepSerializer.serialize(value.step),
      who: value.who.map((item: any) => AssigneeSerializer.serialize(item)),
    };
  },
};
