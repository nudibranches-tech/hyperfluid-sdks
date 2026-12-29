# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .catalogue_mode import CatalogueMode
    from .ceph_zone_response import CephZoneResponse
    from .console_config_feature_flag import ConsoleConfigFeatureFlag
    from .custom_domain_target_response import CustomDomainTargetResponse
    from .managed_mail_config_response import ManagedMailConfigResponse


@dataclasses.dataclass(kw_only=True)
class GetConsoleConfigResponse(BaseModel):
    """The `GetConsoleConfigResponse` object."""

    app_version: str

    bifrost_api_url: str

    bifrost_sql_endpoint: str

    ceph_zones: list[CephZoneResponse]
    """Storage zones a data dock can be created in."""

    console_base_domain: str
    """The base domain for the console (e.g., "localhost" for dev, "hyperfluid.app" for prod)."""

    console_public_url: str
    """Full canonical public URL of the console (e.g. "https://console.hyperfluid.cloud").
    Lets the frontend show canonical URLs (e.g. the CLI install command) instead
    of the org-subdomain origin the user happens to be browsing."""

    console_service_account_client_id: str

    feature_flags: list[ConsoleConfigFeatureFlag]

    llm_gateway_public_url: str
    """Public ingress URL of the LLMaaS gateway, shown in copy-paste endpoint
    snippets on model detail pages. Empty when the gateway has no public
    ingress; the console then falls back to its own origin."""

    managed_mail: ManagedMailConfigResponse

    oidc_base_url: str

    oidc_expected_audiences: list[str]

    sapience_api_url: str

    apps_base_domain: str | None = None
    """Base domain under which ContainerApp workloads are served
    (e.g. `"apps.example.com"`). Absent when the platform
    has not configured a CaaS apps domain."""

    cli_public_client_id: str | None = None
    """Client id `hfctl` signs a user in with, in the organization's realm under `oidc_base_url`.
    Absent when the platform does not accept user login from the CLI."""

    custom_domain_target: CustomDomainTargetResponse | None = None

    preview_host_suffix: str | None = None
    """Fixed DNS parent workstation previews are served under, e.g.
    `"ws-preview.example.com"` — a preview is then
    `p-{workstation_id}-{port}.<suffix>`. `null` means previews live one
    label under the console host the browser is on, which is what a
    single-host console uses; the frontend falls back to
    `window.location.host` there."""

    tunnel_base_url: str | None = None
    """Public base URL of the port-forward relay, e.g.
    `"https://console.example.com"`: `hfctl port-forward` opens
    `<tunnel_base_url>/tunnel/v1/...` on it, as `wss://`. Absent when port
    forwarding is unavailable (the body is then unchanged); a client
    that finds none uses the console origin."""

    volume_backups_enabled: bool | None = None
    """The volume backup engine runs: the console shows the environment's Backups
    page. Absent means `false`."""

    volume_storage_catalogue: CatalogueMode | None = None
