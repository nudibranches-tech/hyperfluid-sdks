# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .workstation_tool_dto import WorkstationToolDto, WorkstationToolDtoParam


@dataclasses.dataclass(kw_only=True)
class UpdateWorkstationTemplateRequest(BaseModel):
    """Request body for updating an existing workstation template.
    All fields are optional: absent fields leave the existing value unchanged."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "base_image": "baseImage",
        "display_name": "displayName",
    }

    base_image: str | None | Unset = UNSET

    description: str | None | Unset = UNSET

    display_name: str | None | Unset = UNSET

    icon: str | None | Unset = UNSET

    language: str | None | Unset = UNSET

    script: str | None | Unset = UNSET
    """Send an empty string `""` to clear the explicit script and fall back to
    the tooling-generated one. Absent = do not change the script."""

    tooling: t.Sequence[WorkstationToolDto | WorkstationToolDtoParam] | None | Unset = (
        UNSET
    )
    """Replaces the tooling list. When provided (with no `script`), triggers
    script regeneration from the new tooling."""

    version: str | None | Unset = UNSET


class UpdateWorkstationTemplateRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateWorkstationTemplateRequest` as a dict, keyed by its JSON names: methods take either."""

    baseImage: str | None

    description: str | None

    displayName: str | None

    icon: str | None

    language: str | None

    script: str | None
    """Send an empty string `""` to clear the explicit script and fall back to
    the tooling-generated one. Absent = do not change the script."""

    tooling: t.Sequence[WorkstationToolDto | WorkstationToolDtoParam] | None
    """Replaces the tooling list. When provided (with no `script`), triggers
    script regeneration from the new tooling."""

    version: str | None
