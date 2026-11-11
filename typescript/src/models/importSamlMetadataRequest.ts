// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ImportSamlMetadataRequest {
  /**
   * The provider's SAML metadata document (an `EntityDescriptor`), e.g. the
   * "Federation Metadata XML" of a Microsoft Entra ID application. At most 256 KiB.
   */
  metadataXml: string;
}

/** Converts `ImportSamlMetadataRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImportSamlMetadataRequestSerializer = {
  parse(json: any, path = "$"): ImportSamlMetadataRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["metadata_xml"]),
      metadataXml: decodeString(json["metadata_xml"], path, "metadata_xml"),
    };
  },

  serialize(value: ImportSamlMetadataRequest): any {
    return {
      ...extraProperties(value, ["metadataXml"]),
      metadata_xml: value.metadataXml,
    };
  },
};
