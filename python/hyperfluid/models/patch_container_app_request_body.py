# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchContainerAppRequestBody(BaseModel):
    """PATCH body for updating a container app's display metadata.

    All fields are optional; omitting a field leaves the stored value unchanged.
    To explicitly clear `description`, pass `"description": null`."""

    description: str | None | Unset = UNSET
    """Optional free-text description, at most 1000 characters. Pass `null` (or a
    blank value) to clear an existing description."""

    name: str | None | Unset = UNSET
    """Human-readable display name. Must not be empty when provided; at most 255 characters."""

    tags: list[str] | None | Unset = UNSET
    """Replacement tag list: at most 20, none blank, each at most 64 characters.
    Pass an empty array to clear all tags."""


class PatchContainerAppRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchContainerAppRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional free-text description, at most 1000 characters. Pass `null` (or a
    blank value) to clear an existing description."""

    name: str | None
    """Human-readable display name. Must not be empty when provided; at most 255 characters."""

    tags: list[str] | None
    """Replacement tag list: at most 20, none blank, each at most 64 characters.
    Pass an empty array to clear all tags."""
