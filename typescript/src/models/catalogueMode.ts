// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Whether the catalogue drives placement (ADR-0056 D8). One switch, from the
 * Helm value `volumeStorage.catalogue`, read by the operator, the console
 * and the cockpit.
 */
export const CatalogueMode = {
  Off: "Off",
  Enforced: "Enforced",
} as const;
export type CatalogueMode = (typeof CatalogueMode)[keyof typeof CatalogueMode];

/** Converts `CatalogueMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogueModeSerializer = {
  parse(json: any, path = "$"): CatalogueMode {
    return decodeString(json, path) as CatalogueMode;
  },

  serialize(value: CatalogueMode | (string & {})): any {
    return value;
  },
};
