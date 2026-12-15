// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DesignFinding, DesignFindingSerializer } from "./designFinding.js";
import { type DesignRender, DesignRenderSerializer } from "./designRender.js";
import { type ScreenTest, ScreenTestSerializer } from "./screenTest.js";
/** A state of a Screen: how it is reached, its renders, its test and its findings. */
export interface DesignState {
  /** The Role it is seen as. */
  as?: string | null | undefined;
  fail?: string | null | undefined;
  findings: DesignFinding[];
  given?: string | null | undefined;
  /** One per width the Screen renders at, widest first. */
  renders: DesignRender[];
  state: string;
  test?: ScreenTest | null | undefined;
}

/** Converts `DesignState` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignStateSerializer = {
  parse(json: any, path = "$"): DesignState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "as",
        "fail",
        "findings",
        "given",
        "renders",
        "state",
        "test",
      ]),
      as: json["as"] != null ? decodeString(json["as"], path, "as") : json["as"],
      fail:
        json["fail"] != null ? decodeString(json["fail"], path, "fail") : json["fail"],
      findings: decodeList(
        json["findings"],
        path,
        "findings",
        (item: any, p: string, i: number) =>
          DesignFindingSerializer.parse(item, decodePath(p, i))
      ),
      given:
        json["given"] != null
          ? decodeString(json["given"], path, "given")
          : json["given"],
      renders: decodeList(
        json["renders"],
        path,
        "renders",
        (item: any, p: string, i: number) =>
          DesignRenderSerializer.parse(item, decodePath(p, i))
      ),
      state: decodeString(json["state"], path, "state"),
      test:
        json["test"] != null
          ? ScreenTestSerializer.parse(json["test"], decodePath(path, "test"))
          : json["test"],
    };
  },

  serialize(value: DesignState): any {
    return {
      ...extraProperties(value, [
        "as",
        "fail",
        "findings",
        "given",
        "renders",
        "state",
        "test",
      ]),
      as: value.as,
      fail: value.fail,
      findings: value.findings.map((item: any) =>
        DesignFindingSerializer.serialize(item)
      ),
      given: value.given,
      renders: value.renders.map((item: any) => DesignRenderSerializer.serialize(item)),
      state: value.state,
      test: value.test != null ? ScreenTestSerializer.serialize(value.test) : value.test,
    };
  },
};
