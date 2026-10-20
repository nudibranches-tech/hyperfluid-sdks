// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A harbor is a collection of [DataDocks](super::datadock::Datadock)
 * Each harbor belongs to an [Org](super::org::Org)
 * Each harbor has an owner who is a [User](super::user::User)
 */
export interface Harbor {
  id: string;
  name: string;
  /**
   * The Kubernetes namespace the harbor's workloads are placed in
   * (`hf-{org}-{harbor}`, hash-truncated to 63 chars). The console derives
   * it once when it inserts the row and stores it in `harbors.namespace`;
   * every reader uses the stored value.
   */
  namespace: string;
  organizationId: string;
  ownerId?: string | null | undefined;
  slug: string;
}

/** Converts `Harbor` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborSerializer = {
  parse(json: any, path = "$"): Harbor {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "id",
        "name",
        "namespace",
        "organization_id",
        "owner_id",
        "slug",
      ]),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      namespace: decodeString(json["namespace"], path, "namespace"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      ownerId:
        json["owner_id"] != null
          ? decodeString(json["owner_id"], path, "owner_id")
          : json["owner_id"],
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: Harbor): any {
    return {
      ...extraProperties(value, [
        "id",
        "name",
        "namespace",
        "organizationId",
        "ownerId",
        "slug",
      ]),
      id: value.id,
      name: value.name,
      namespace: value.namespace,
      organization_id: value.organizationId,
      owner_id: value.ownerId,
      slug: value.slug,
    };
  },
};
