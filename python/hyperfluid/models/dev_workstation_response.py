# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .dev_workstation_status_response import DevWorkstationStatusResponse
    from .workstation_repository_response import WorkstationRepositoryResponse


@dataclasses.dataclass(kw_only=True)
class DevWorkstationResponse(BaseModel):
    """The `DevWorkstationResponse` object."""

    created_at: datetime

    harbor_id: UUID

    id: UUID

    name: str

    organization_id: UUID

    owner_user_id: str

    preview_ports: list[int]
    """Dev-server ports this workstation *declares* for preview
    (`spec.preview.ports`; empty by default — nothing is declared unless a
    template pins it). It is the picker's fallback while the live call is in
    flight, not the allowed set: the live set — declared plus whatever is
    actually listening — comes from `GET /api/dev/workstations/{id}/ports`."""

    repo_ref: str

    repo_url: str
    """Primary repository. Kept as a flat field for existing clients; it is
    always `repositories[0]`."""

    repositories: list[WorkstationRepositoryResponse]
    """Every repository the workstation clones, primary first."""

    status: DevWorkstationStatusResponse

    inference_provider: str | None = None
    """Inference provider from the live CR (`sapience` | `openrouter` |
    `claude`). Populated on the detail GET only (the CR read is per-resource);
    `null` in list responses. Drives provider-dependent UI such as the
    Agents tab surface (opencode chat vs Claude Code terminals)."""

    scm_secret_id: UUID | None = None
    """Secret reference used to browse repositories with the workstation's
    SCM credential. The credential value is never exposed."""

    volume_backup_enabled: bool | None = None
    """Whether the workspace is backed up (ADR-0063 D2), from the live CR. Populated on the
    detail GET and the PATCH only; `null` in list responses."""

    volume_backup_target: str | None = None
    """The backup target (its name) the workspace points go to, `null` for the platform's
    placement. Populated like `volume_backup_enabled`."""
