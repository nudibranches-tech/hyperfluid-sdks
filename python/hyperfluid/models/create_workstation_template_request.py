# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .workstation_template_scope_dto import (
        WorkstationTemplateScopeDto,
        WorkstationTemplateScopeDtoLiteral,
    )
    from .workstation_tool_dto import WorkstationToolDto, WorkstationToolDtoParam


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

    scope: WorkstationTemplateScopeDto | WorkstationTemplateScopeDtoLiteral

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

    tooling: t.Sequence[WorkstationToolDto | WorkstationToolDtoParam] | None = None
    """High-level tool declarations. Resolved into a setup script by the server
    when `script` is absent or empty."""


class _CreateWorkstationTemplateRequestParamRequired(t.TypedDict):
    baseImage: str
    """Fully-qualified base image reference. Must be on the vetted-base
    allow-list (`DEV_WORKSTATION_VETTED_BASE_IMAGES` env, plus the platform
    default the Helm chart derives from `global.registry`)."""

    displayName: str
    """Human-facing catalog name."""

    organizationId: UUID
    """Organization the template is created in. Required for `org` and `user`
    scopes."""

    scope: WorkstationTemplateScopeDto | WorkstationTemplateScopeDtoLiteral

    version: str
    """Semver string (e.g. `"1.0.0"`)."""


class CreateWorkstationTemplateRequestParam(
    _CreateWorkstationTemplateRequestParamRequired, total=False
):
    """The JSON of :class:`CreateWorkstationTemplateRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    icon: str | None
    """URL of the icon shown on the catalog card."""

    language: str | None
    """Facet badge for catalog filtering (e.g. `"python"`, `"rust"`)."""

    name: str | None
    """Desired CRD name (ASCII, slugified by the server). When absent, the
    server generates a name from `displayName`."""

    script: str | None
    """Raw, idempotent bash setup script. When non-empty, takes precedence over
    the `tooling`-generated script."""

    tooling: t.Sequence[WorkstationToolDto | WorkstationToolDtoParam]
    """High-level tool declarations. Resolved into a setup script by the server
    when `script` is absent or empty."""
