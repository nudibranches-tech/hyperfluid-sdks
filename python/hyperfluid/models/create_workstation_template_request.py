# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .workstation_template_scope_dto import WorkstationTemplateScopeDto
    from .workstation_tool_dto import WorkstationToolDto


@dataclasses.dataclass(kw_only=True)
class CreateWorkstationTemplateRequest(BaseModel):
    """Request body for creating a workstation template."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "base_image": "baseImage",
        "display_name": "displayName",
        "organization_id": "organizationId",
    }

    base_image: str
    """Fully-qualified base image reference. Must be on the vetted-base
    allow-list (`DEV_WORKSTATION_VETTED_BASE_IMAGES` env, plus the platform
    default the Helm chart derives from `global.registry`)."""

    display_name: str
    """Human-facing catalog name."""

    organization_id: UUID
    """Organization the template is created in. Required for `org` and `user`
    scopes."""

    scope: WorkstationTemplateScopeDto

    version: str
    """Semver string (e.g. `"1.0.0"`)."""

    description: str | None | Unset = UNSET

    icon: str | None | Unset = UNSET
    """URL of the icon shown on the catalog card."""

    language: str | None | Unset = UNSET
    """Facet badge for catalog filtering (e.g. `"python"`, `"rust"`)."""

    name: str | None | Unset = UNSET
    """Desired CRD name (ASCII, slugified by the server). When absent, the
    server generates a name from `displayName`."""

    script: str | None | Unset = UNSET
    """Raw, idempotent bash setup script. When non-empty, takes precedence over
    the `tooling`-generated script."""

    tooling: list[WorkstationToolDto] | None = None
    """High-level tool declarations. Resolved into a setup script by the server
    when `script` is absent or empty."""
