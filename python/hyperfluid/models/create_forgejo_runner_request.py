# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .runner_flavor_dto import RunnerFlavorDto, RunnerFlavorDtoParam


@dataclasses.dataclass(kw_only=True)
class CreateForgejoRunnerRequest(BaseModel):
    """Request body for creating a `ForgejoRunner` CR.

    The forge coordinates (namespace, container-app label) are resolved
    automatically from `harbor_id` via `resolve_forge`; the caller never
    supplies them directly."""

    name: str
    """CR name — must be a valid DNS-1123 label:
    lowercase alphanumeric characters and hyphens only, 1–63 chars,
    cannot start or end with a hyphen."""

    allowlists: list[str] | None = None
    """Names of this harbor's egress allow-lists (the same lists Dev
    Workstations attach) whose FQDNs the runner may also reach."""

    extra_egress_fqdns: list[str] | None | Unset = UNSET
    """Extra FQDNs the runner's `CiliumNetworkPolicy` allows egress to,
    beyond the mandatory set (in-cluster forge + console token endpoint).
    Hostnames only (HTTPS/443), validated like a workstation's extra FQDNs."""

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET

    labels: list[str] | None | Unset = UNSET
    """Forgejo runner labels assigned during registration
    (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:`
    tags the runner accepts."""

    replicas: int | None | Unset = UNSET
    """Number of runner pod replicas. Defaults to 1."""

    runner_image: str | None | Unset = UNSET
    """Runner container image. Defaults to the pinned Forgejo runner release
    (`DEFAULT_RUNNER_IMAGE`). Override to pin a different tag or use a
    custom image compatible with the Forgejo runner binary CLI."""


class _CreateForgejoRunnerRequestParamRequired(t.TypedDict):
    name: str
    """CR name — must be a valid DNS-1123 label:
    lowercase alphanumeric characters and hyphens only, 1–63 chars,
    cannot start or end with a hyphen."""


class CreateForgejoRunnerRequestParam(
    _CreateForgejoRunnerRequestParamRequired, total=False
):
    """The JSON of :class:`CreateForgejoRunnerRequest` as a dict, keyed by its JSON names: methods take either."""

    allowlists: list[str]
    """Names of this harbor's egress allow-lists (the same lists Dev
    Workstations attach) whose FQDNs the runner may also reach."""

    extra_egress_fqdns: list[str] | None
    """Extra FQDNs the runner's `CiliumNetworkPolicy` allows egress to,
    beyond the mandatory set (in-cluster forge + console token endpoint).
    Hostnames only (HTTPS/443), validated like a workstation's extra FQDNs."""

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None

    labels: list[str] | None
    """Forgejo runner labels assigned during registration
    (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:`
    tags the runner accepts."""

    replicas: int | None
    """Number of runner pod replicas. Defaults to 1."""

    runner_image: str | None
    """Runner container image. Defaults to the pinned Forgejo runner release
    (`DEFAULT_RUNNER_IMAGE`). Override to pin a different tag or use a
    custom image compatible with the Forgejo runner binary CLI."""
