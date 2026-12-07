// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CatalogueMode, CatalogueModeSerializer } from "./catalogueMode.js";
import { type CephZoneResponse, CephZoneResponseSerializer } from "./cephZoneResponse.js";
import {
  type ConsoleConfigFeatureFlag,
  ConsoleConfigFeatureFlagSerializer,
} from "./consoleConfigFeatureFlag.js";
import {
  type CustomDomainTargetResponse,
  CustomDomainTargetResponseSerializer,
} from "./customDomainTargetResponse.js";
import {
  type ManagedMailConfigResponse,
  ManagedMailConfigResponseSerializer,
} from "./managedMailConfigResponse.js";

export interface GetConsoleConfigResponse {
  appVersion: string;
  /**
   * Base domain under which ContainerApp workloads are served
   * (e.g. `"apps.192.168.121.100.nip.io"` in dev). `None` when the platform
   * has not configured a CaaS apps domain.
   *
   * Platform information only: a client cannot derive a ContainerApp URL
   * from it, because the operator scopes the app's bare `network.host` label
   * with the org and harbor per a platform-wide host naming mode the client
   * never sees. The serving URL is `ContainerApp.status.endpoint`, or
   * `status.customDomains[]` for a bring-your-own domain.
   */
  appsBaseDomain?: string | null | undefined;
  bifrostApiUrl: string;
  bifrostSqlEndpoint: string;
  /** Available Ceph zones for DataDock creation. */
  cephZones: CephZoneResponse[];
  /**
   * Keycloak client id `hfctl` signs a user in with (ADR-0082), in the
   * organization's realm under `oidc_base_url`. Absent when the platform
   * does not accept user login from the CLI.
   */
  cliPublicClientId?: string | null | undefined;
  /** The base domain for the console (e.g., "localhost" for dev, "hyperfluid.app" for prod). */
  consoleBaseDomain: string;
  /**
   * Full canonical public URL of the console (e.g. "https://console.hyperfluid.cloud").
   * Lets the frontend show canonical URLs (e.g. the CLI install command) instead
   * of the org-subdomain origin the user happens to be browsing.
   */
  consolePublicUrl: string;
  consoleServiceAccountClientId: string;
  customDomainTarget?: CustomDomainTargetResponse | null | undefined;
  featureFlags: (ConsoleConfigFeatureFlag | (string & {}))[];
  /**
   * Public ingress URL of the LLMaaS gateway, shown in copy-paste endpoint
   * snippets on model detail pages. Empty when the gateway has no public
   * ingress; the console then falls back to its own origin.
   */
  llmGatewayPublicUrl: string;
  managedMail: ManagedMailConfigResponse;
  oidcBaseUrl: string;
  oidcExpectedAudiences: string[];
  /**
   * Fixed DNS parent workstation previews are served under, e.g.
   * `"ws-preview.example.com"` — a preview is then
   * `p-{workstation_id}-{port}.<suffix>`. `null` means previews live one
   * label under the console host the browser is on, which is what a
   * single-host console uses; the frontend falls back to
   * `window.location.host` there.
   */
  previewHostSuffix?: string | null | undefined;
  sapienceApiUrl: string;
  /**
   * Public base URL of the port-forward relay (ADR-0062), e.g.
   * `"https://console.example.com"`: `hfctl port-forward` opens
   * `<tunnel_base_url>/tunnel/v1/...` on it, as `wss://`. Absent when port
   * forwarding is unavailable (the body is then unchanged); a client
   * that finds none uses the console origin.
   */
  tunnelBaseUrl?: string | null | undefined;
  /**
   * The volume backup engine runs (ADR-0063): the console shows the environment's Backups
   * page. Absent means `false`.
   */
  volumeBackupsEnabled?: boolean | undefined;
  volumeStorageCatalogue?: (CatalogueMode | (string & {})) | undefined;
}

/** Converts `GetConsoleConfigResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GetConsoleConfigResponseSerializer = {
  parse(json: any, path = "$"): GetConsoleConfigResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "app_version",
        "apps_base_domain",
        "bifrost_api_url",
        "bifrost_sql_endpoint",
        "ceph_zones",
        "cli_public_client_id",
        "console_base_domain",
        "console_public_url",
        "console_service_account_client_id",
        "custom_domain_target",
        "feature_flags",
        "llm_gateway_public_url",
        "managed_mail",
        "oidc_base_url",
        "oidc_expected_audiences",
        "preview_host_suffix",
        "sapience_api_url",
        "tunnel_base_url",
        "volume_backups_enabled",
        "volume_storage_catalogue",
      ]),
      appVersion: decodeString(json["app_version"], path, "app_version"),
      appsBaseDomain:
        json["apps_base_domain"] != null
          ? decodeString(json["apps_base_domain"], path, "apps_base_domain")
          : json["apps_base_domain"],
      bifrostApiUrl: decodeString(json["bifrost_api_url"], path, "bifrost_api_url"),
      bifrostSqlEndpoint: decodeString(
        json["bifrost_sql_endpoint"],
        path,
        "bifrost_sql_endpoint"
      ),
      cephZones: decodeList(
        json["ceph_zones"],
        path,
        "ceph_zones",
        (item: any, p: string, i: number) =>
          CephZoneResponseSerializer.parse(item, decodePath(p, i))
      ),
      cliPublicClientId:
        json["cli_public_client_id"] != null
          ? decodeString(json["cli_public_client_id"], path, "cli_public_client_id")
          : json["cli_public_client_id"],
      consoleBaseDomain: decodeString(
        json["console_base_domain"],
        path,
        "console_base_domain"
      ),
      consolePublicUrl: decodeString(
        json["console_public_url"],
        path,
        "console_public_url"
      ),
      consoleServiceAccountClientId: decodeString(
        json["console_service_account_client_id"],
        path,
        "console_service_account_client_id"
      ),
      customDomainTarget:
        json["custom_domain_target"] != null
          ? CustomDomainTargetResponseSerializer.parse(
              json["custom_domain_target"],
              decodePath(path, "custom_domain_target")
            )
          : json["custom_domain_target"],
      featureFlags: decodeList(
        json["feature_flags"],
        path,
        "feature_flags",
        (item: any, p: string, i: number) =>
          ConsoleConfigFeatureFlagSerializer.parse(item, decodePath(p, i))
      ),
      llmGatewayPublicUrl: decodeString(
        json["llm_gateway_public_url"],
        path,
        "llm_gateway_public_url"
      ),
      managedMail: ManagedMailConfigResponseSerializer.parse(
        json["managed_mail"],
        decodePath(path, "managed_mail")
      ),
      oidcBaseUrl: decodeString(json["oidc_base_url"], path, "oidc_base_url"),
      oidcExpectedAudiences: decodeList(
        json["oidc_expected_audiences"],
        path,
        "oidc_expected_audiences",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      previewHostSuffix:
        json["preview_host_suffix"] != null
          ? decodeString(json["preview_host_suffix"], path, "preview_host_suffix")
          : json["preview_host_suffix"],
      sapienceApiUrl: decodeString(json["sapience_api_url"], path, "sapience_api_url"),
      tunnelBaseUrl:
        json["tunnel_base_url"] != null
          ? decodeString(json["tunnel_base_url"], path, "tunnel_base_url")
          : json["tunnel_base_url"],
      volumeBackupsEnabled:
        json["volume_backups_enabled"] != null
          ? decodeBoolean(json["volume_backups_enabled"], path, "volume_backups_enabled")
          : undefined,
      volumeStorageCatalogue:
        json["volume_storage_catalogue"] != null
          ? CatalogueModeSerializer.parse(
              json["volume_storage_catalogue"],
              decodePath(path, "volume_storage_catalogue")
            )
          : undefined,
    };
  },

  serialize(value: GetConsoleConfigResponse): any {
    return {
      ...extraProperties(value, [
        "appVersion",
        "appsBaseDomain",
        "bifrostApiUrl",
        "bifrostSqlEndpoint",
        "cephZones",
        "cliPublicClientId",
        "consoleBaseDomain",
        "consolePublicUrl",
        "consoleServiceAccountClientId",
        "customDomainTarget",
        "featureFlags",
        "llmGatewayPublicUrl",
        "managedMail",
        "oidcBaseUrl",
        "oidcExpectedAudiences",
        "previewHostSuffix",
        "sapienceApiUrl",
        "tunnelBaseUrl",
        "volumeBackupsEnabled",
        "volumeStorageCatalogue",
      ]),
      app_version: value.appVersion,
      apps_base_domain: value.appsBaseDomain,
      bifrost_api_url: value.bifrostApiUrl,
      bifrost_sql_endpoint: value.bifrostSqlEndpoint,
      ceph_zones: value.cephZones.map((item: any) =>
        CephZoneResponseSerializer.serialize(item)
      ),
      cli_public_client_id: value.cliPublicClientId,
      console_base_domain: value.consoleBaseDomain,
      console_public_url: value.consolePublicUrl,
      console_service_account_client_id: value.consoleServiceAccountClientId,
      custom_domain_target:
        value.customDomainTarget != null
          ? CustomDomainTargetResponseSerializer.serialize(value.customDomainTarget)
          : value.customDomainTarget,
      feature_flags: value.featureFlags.map((item: any) =>
        ConsoleConfigFeatureFlagSerializer.serialize(item)
      ),
      llm_gateway_public_url: value.llmGatewayPublicUrl,
      managed_mail: ManagedMailConfigResponseSerializer.serialize(value.managedMail),
      oidc_base_url: value.oidcBaseUrl,
      oidc_expected_audiences: value.oidcExpectedAudiences,
      preview_host_suffix: value.previewHostSuffix,
      sapience_api_url: value.sapienceApiUrl,
      tunnel_base_url: value.tunnelBaseUrl,
      volume_backups_enabled: value.volumeBackupsEnabled,
      volume_storage_catalogue:
        value.volumeStorageCatalogue != null
          ? CatalogueModeSerializer.serialize(value.volumeStorageCatalogue)
          : undefined,
    };
  },
};
