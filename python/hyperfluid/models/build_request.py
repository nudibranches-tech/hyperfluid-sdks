# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class BuildRequest(BaseModel):
    """Runs the AI Tasks of the Change's Plan."""

    note: str | None | Unset = UNSET
    """A note for the Builder, the last paragraph of its prompt."""

    task_keys: list[str] | None | Unset = UNSET
    """Only these Tasks; all the AI Tasks still to do when absent (in dependency order, one run)."""


class BuildRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`BuildRequest` as a dict, keyed by its JSON names: methods take either."""

    note: str | None
    """A note for the Builder, the last paragraph of its prompt."""

    task_keys: list[str] | None
    """Only these Tasks; all the AI Tasks still to do when absent (in dependency order, one run)."""
