# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workstation_template_scope_dto import WorkstationTemplateScopeDto
    from .workstation_tool_dto import WorkstationToolDto


@dataclasses.dataclass(kw_only=True)
class WorkstationTemplateResponse(BaseModel):
    """A workstation template as returned by the API."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "base_image": "baseImage",
        "display_name": "displayName",
        "organization_id": "organizationId",
        "owner_user_id": "ownerUserId",
        "setup_script": "setupScript",
    }

    base_image: str
    """Base image the workstation pod will run on."""

    display_name: str

    name: str
    """Kubernetes CRD name — the stable identifier for subsequent API calls."""

    scope: WorkstationTemplateScopeDto

    tooling: list[WorkstationToolDto]
    """Declared tooling list."""

    version: str
    """Semver string."""

    description: str | None = None

    icon: str | None = None

    language: str | None = None
    """Language facet badge."""

    organization_id: UUID | None = None

    owner_user_id: str | None = None

    setup_script: str | None = None
    """The resolved setup script that the operator runs at provisioning.
    `null` when neither tooling nor an explicit script is declared."""
