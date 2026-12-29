# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchAppInstanceRequestBody(BaseModel):
    """PATCH body for updating an app instance's display metadata. Use `PATCH .../crd` to change its
    parameters."""

    description: str | None | Unset = UNSET
    """Optional free-text description. Pass `null` to clear an existing description."""

    tags: list[str] | None | Unset = UNSET
    """Replacement tag list, under the platform tag rule: at most 20, none
    blank, each at most 64 bytes, none reserved for the platform. A tag
    already stored on the instance is accepted as it is. Pass an empty
    array to clear all tags."""


class PatchAppInstanceRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchAppInstanceRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional free-text description. Pass `null` to clear an existing description."""

    tags: list[str] | None
    """Replacement tag list, under the platform tag rule: at most 20, none
    blank, each at most 64 bytes, none reserved for the platform. A tag
    already stored on the instance is accepted as it is. Pass an empty
    array to clear all tags."""
