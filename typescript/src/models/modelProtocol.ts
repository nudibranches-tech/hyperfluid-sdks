// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The wire protocol a serving actually speaks.
 *
 * The platform's whole inference surface — the LLM gateway's OpenAI routes,
 * the console playground, agents and workstations — talks OpenAI. A model
 * that only speaks KServe's native v2 predict protocol (Triton, most
 * notably) is a running, GPU-holding serving that none of that can call, and
 * before this type existed nothing in the catalog said so: the model was
 * listed as `Ready`, offered in every picker, and every call to it failed
 * somewhere downstream.
 *
 * [`Default`] is [`ModelProtocol::OpenAi`] on purpose. The vast majority of
 * servings are OpenAI-capable, and the absence of Triton evidence must not
 * black-hole a working model — a wrong `Unknown` would refuse traffic that
 * works today, which is strictly worse than a wrong `OpenAi` that fails the
 * same way it does now.
 */
export const ModelProtocol = {
  Openai: "openai",
  KserveV2: "kserve-v2",
  Unknown: "unknown",
} as const;
export type ModelProtocol = (typeof ModelProtocol)[keyof typeof ModelProtocol];

/** Converts `ModelProtocol` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelProtocolSerializer = {
  parse(json: any, path = "$"): ModelProtocol {
    return decodeString(json, path) as ModelProtocol;
  },

  serialize(value: ModelProtocol | (string & {})): any {
    return value;
  },
};
