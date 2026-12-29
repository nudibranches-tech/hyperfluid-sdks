// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface FlinkArtifactResponse {
  createdAt: Date;
  harborId: string;
  id: string;
  name: string;
  organizationId: string;
  sha256: string;
  sizeBytes: number;
  uploadedBy?: string | null | undefined;
  version: string;
}

/** Converts `FlinkArtifactResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkArtifactResponseSerializer = {
  parse(json: any, path = "$"): FlinkArtifactResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "harbor_id",
        "id",
        "name",
        "organization_id",
        "sha256",
        "size_bytes",
        "uploaded_by",
        "version",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      sha256: decodeString(json["sha256"], path, "sha256"),
      sizeBytes: decodeInteger(json["size_bytes"], path, "size_bytes"),
      uploadedBy:
        json["uploaded_by"] != null
          ? decodeString(json["uploaded_by"], path, "uploaded_by")
          : json["uploaded_by"],
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: FlinkArtifactResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "harborId",
        "id",
        "name",
        "organizationId",
        "sha256",
        "sizeBytes",
        "uploadedBy",
        "version",
      ]),
      created_at: value.createdAt,
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      organization_id: value.organizationId,
      sha256: value.sha256,
      size_bytes: value.sizeBytes,
      uploaded_by: value.uploadedBy,
      version: value.version,
    };
  },
};
