// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type RunnerFlavorDtoC2Variant,
  RunnerFlavorDtoC2VariantSerializer,
} from "./runnerFlavorDtoC2Variant.js";
import {
  type RunnerFlavorDtoC3Variant,
  RunnerFlavorDtoC3VariantSerializer,
} from "./runnerFlavorDtoC3Variant.js";
import {
  type RunnerFlavorDtoC4Variant,
  RunnerFlavorDtoC4VariantSerializer,
} from "./runnerFlavorDtoC4Variant.js";
import {
  type RunnerFlavorDtoC8Variant,
  RunnerFlavorDtoC8VariantSerializer,
} from "./runnerFlavorDtoC8Variant.js";
import {
  type RunnerFlavorDtoCustomVariant,
  RunnerFlavorDtoCustomVariantSerializer,
} from "./runnerFlavorDtoCustomVariant.js";
import {
  type RunnerFlavorDtoLVariant,
  RunnerFlavorDtoLVariantSerializer,
} from "./runnerFlavorDtoLVariant.js";
import {
  type RunnerFlavorDtoMVariant,
  RunnerFlavorDtoMVariantSerializer,
} from "./runnerFlavorDtoMVariant.js";
import {
  type RunnerFlavorDtoSVariant,
  RunnerFlavorDtoSVariantSerializer,
} from "./runnerFlavorDtoSVariant.js";
import {
  type RunnerFlavorDtoXlVariant,
  RunnerFlavorDtoXlVariantSerializer,
} from "./runnerFlavorDtoXlVariant.js";

export interface RunnerFlavorDtoS extends RunnerFlavorDtoSVariant {
  kind: "s";
}
export interface RunnerFlavorDtoM extends RunnerFlavorDtoMVariant {
  kind: "m";
}
export interface RunnerFlavorDtoL extends RunnerFlavorDtoLVariant {
  kind: "l";
}
export interface RunnerFlavorDtoXl extends RunnerFlavorDtoXlVariant {
  kind: "xl";
}
export interface RunnerFlavorDtoC2 extends RunnerFlavorDtoC2Variant {
  kind: "c2";
}
export interface RunnerFlavorDtoC3 extends RunnerFlavorDtoC3Variant {
  kind: "c3";
}
export interface RunnerFlavorDtoC4 extends RunnerFlavorDtoC4Variant {
  kind: "c4";
}
export interface RunnerFlavorDtoC8 extends RunnerFlavorDtoC8Variant {
  kind: "c8";
}
export interface RunnerFlavorDtoCustom extends RunnerFlavorDtoCustomVariant {
  kind: "custom";
}

/**
 * A runner's size: one of the named rungs, or `custom` with explicit
 * quantities. The named rungs' cpu/memory/disk are published by
 * `GET /api/v1/ci/runner-flavors`, together with the bounds a custom size
 * must fit in.
 */
export type RunnerFlavorDto =
  | RunnerFlavorDtoS
  | RunnerFlavorDtoM
  | RunnerFlavorDtoL
  | RunnerFlavorDtoXl
  | RunnerFlavorDtoC2
  | RunnerFlavorDtoC3
  | RunnerFlavorDtoC4
  | RunnerFlavorDtoC8
  | RunnerFlavorDtoCustom;

/** Converts `RunnerFlavorDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoSerializer = {
  parse(json: any, path = "$"): RunnerFlavorDto {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "s":
        return {
          ...RunnerFlavorDtoSVariantSerializer.parse(json, path),
          kind: "s",
        };
      case "m":
        return {
          ...RunnerFlavorDtoMVariantSerializer.parse(json, path),
          kind: "m",
        };
      case "l":
        return {
          ...RunnerFlavorDtoLVariantSerializer.parse(json, path),
          kind: "l",
        };
      case "xl":
        return {
          ...RunnerFlavorDtoXlVariantSerializer.parse(json, path),
          kind: "xl",
        };
      case "c2":
        return {
          ...RunnerFlavorDtoC2VariantSerializer.parse(json, path),
          kind: "c2",
        };
      case "c3":
        return {
          ...RunnerFlavorDtoC3VariantSerializer.parse(json, path),
          kind: "c3",
        };
      case "c4":
        return {
          ...RunnerFlavorDtoC4VariantSerializer.parse(json, path),
          kind: "c4",
        };
      case "c8":
        return {
          ...RunnerFlavorDtoC8VariantSerializer.parse(json, path),
          kind: "c8",
        };
      case "custom":
        return {
          ...RunnerFlavorDtoCustomVariantSerializer.parse(json, path),
          kind: "custom",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: RunnerFlavorDto): any {
    switch (value.kind) {
      case "s":
        return {
          ...RunnerFlavorDtoSVariantSerializer.serialize(value),
          kind: "s",
        };
      case "m":
        return {
          ...RunnerFlavorDtoMVariantSerializer.serialize(value),
          kind: "m",
        };
      case "l":
        return {
          ...RunnerFlavorDtoLVariantSerializer.serialize(value),
          kind: "l",
        };
      case "xl":
        return {
          ...RunnerFlavorDtoXlVariantSerializer.serialize(value),
          kind: "xl",
        };
      case "c2":
        return {
          ...RunnerFlavorDtoC2VariantSerializer.serialize(value),
          kind: "c2",
        };
      case "c3":
        return {
          ...RunnerFlavorDtoC3VariantSerializer.serialize(value),
          kind: "c3",
        };
      case "c4":
        return {
          ...RunnerFlavorDtoC4VariantSerializer.serialize(value),
          kind: "c4",
        };
      case "c8":
        return {
          ...RunnerFlavorDtoC8VariantSerializer.serialize(value),
          kind: "c8",
        };
      case "custom":
        return {
          ...RunnerFlavorDtoCustomVariantSerializer.serialize(value),
          kind: "custom",
        };
      default:
        return value;
    }
  },
};
