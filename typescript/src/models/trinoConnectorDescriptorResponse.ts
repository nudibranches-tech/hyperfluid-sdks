// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type DataDockCatalogKind,
  DataDockCatalogKindSerializer,
} from "./dataDockCatalogKind.js";
/** One connector the platform can provision from user-supplied credentials. */
export interface TrinoConnectorDescriptorResponse {
  catalogKind?: (DataDockCatalogKind | (string & {})) | null | undefined;
  /**
   * The Trino connector id — `mysql`, `postgresql`, … Also the `kind`
   * string a catalog reports, and the URL segment of its detail page.
   */
  connectorKind: string;
  /**
   * The documentation page these property names were read off, for the
   * Trino version actually deployed.
   */
  docsUrl: string;
  /**
   * Coarse grouping for the connector picker: `jdbc`, `lakehouse`,
   * `nosql`, `streaming`.
   */
  family: string;
  /**
   * JSON Schema of the credential bundle, in the shape the console's
   * existing schema-driven form renderer consumes: `{properties, required}`
   * with `title`, `description`, `default` and `format` per property.
   *
   * `format: "password"` marks a value that must be entered masked and
   * never rendered back; `format: "textarea"` a multi-line one.
   */
  paramsSchema: unknown;
  /**
   * Whether this connector can also be backed by a Hyperfluid-managed
   * instance instead of user-supplied credentials. True only for
   * `postgresql` today (the DBaaS viewer-user path).
   *
   * The console offers a managed/external choice from this, rather than
   * from a hardcoded `kind === "Postgresql"`: with the literal, the next
   * connector added by epic #3559 would open on a "Managed instance" tab
   * that renders nothing.
   */
  supportsManagedCredentials: boolean;
}

/** Converts `TrinoConnectorDescriptorResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoConnectorDescriptorResponseSerializer = {
  parse(json: any, path = "$"): TrinoConnectorDescriptorResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "catalog_kind",
        "connector_kind",
        "docs_url",
        "family",
        "params_schema",
        "supports_managed_credentials",
      ]),
      catalogKind:
        json["catalog_kind"] != null
          ? DataDockCatalogKindSerializer.parse(
              json["catalog_kind"],
              decodePath(path, "catalog_kind")
            )
          : json["catalog_kind"],
      connectorKind: decodeString(json["connector_kind"], path, "connector_kind"),
      docsUrl: decodeString(json["docs_url"], path, "docs_url"),
      family: decodeString(json["family"], path, "family"),
      paramsSchema: json["params_schema"],
      supportsManagedCredentials: decodeBoolean(
        json["supports_managed_credentials"],
        path,
        "supports_managed_credentials"
      ),
    };
  },

  serialize(value: TrinoConnectorDescriptorResponse): any {
    return {
      ...extraProperties(value, [
        "catalogKind",
        "connectorKind",
        "docsUrl",
        "family",
        "paramsSchema",
        "supportsManagedCredentials",
      ]),
      catalog_kind:
        value.catalogKind != null
          ? DataDockCatalogKindSerializer.serialize(value.catalogKind)
          : value.catalogKind,
      connector_kind: value.connectorKind,
      docs_url: value.docsUrl,
      family: value.family,
      params_schema: value.paramsSchema,
      supports_managed_credentials: value.supportsManagedCredentials,
    };
  },
};
