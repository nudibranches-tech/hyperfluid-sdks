// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type CheckState, CheckStateSerializer } from "./checkState.js";
import { type ExampleCheck, ExampleCheckSerializer } from "./exampleCheck.js";
import { type ExampleEvidence, ExampleEvidenceSerializer } from "./exampleEvidence.js";
import { type ExampleTest, ExampleTestSerializer } from "./exampleTest.js";
/** What the runs say about one Example of a Spec version. */
export interface ExampleState {
  check?: ExampleCheck | null | undefined;
  evidence: ExampleEvidence | (string & {});
  id: string;
  /** The release of Preview the run was made against. */
  release?: number | null | undefined;
  state: CheckState | (string & {});
  test?: ExampleTest | null | undefined;
}

/** Converts `ExampleState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExampleStateSerializer = {
  parse(json: any, path = "$"): ExampleState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["check", "evidence", "id", "release", "state", "test"]),
      check:
        json["check"] != null
          ? ExampleCheckSerializer.parse(json["check"], decodePath(path, "check"))
          : json["check"],
      evidence: ExampleEvidenceSerializer.parse(
        json["evidence"],
        decodePath(path, "evidence")
      ),
      id: decodeString(json["id"], path, "id"),
      release:
        json["release"] != null
          ? decodeInteger(json["release"], path, "release")
          : json["release"],
      state: CheckStateSerializer.parse(json["state"], decodePath(path, "state")),
      test:
        json["test"] != null
          ? ExampleTestSerializer.parse(json["test"], decodePath(path, "test"))
          : json["test"],
    };
  },

  serialize(value: ExampleState): any {
    return {
      ...extraProperties(value, ["check", "evidence", "id", "release", "state", "test"]),
      check:
        value.check != null ? ExampleCheckSerializer.serialize(value.check) : value.check,
      evidence: ExampleEvidenceSerializer.serialize(value.evidence),
      id: value.id,
      release: value.release,
      state: CheckStateSerializer.serialize(value.state),
      test: value.test != null ? ExampleTestSerializer.serialize(value.test) : value.test,
    };
  },
};
