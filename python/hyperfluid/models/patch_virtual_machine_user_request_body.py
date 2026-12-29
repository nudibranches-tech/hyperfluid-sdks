# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchVirtualMachineUserRequestBody(BaseModel):
    """PATCH body of a guest user: its console metadata only."""

    tags: list[str] | None | Unset = UNSET
    """Replacement tag list, under the platform tag rule. A tag already stored
    on the user is accepted as it is. Absent leaves the tags unchanged; an
    empty array clears them."""


class PatchVirtualMachineUserRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchVirtualMachineUserRequestBody` as a dict, keyed by its JSON names: methods take either."""

    tags: list[str] | None
    """Replacement tag list, under the platform tag rule. A tag already stored
    on the user is accepted as it is. Absent leaves the tags unchanged; an
    empty array clears them."""
