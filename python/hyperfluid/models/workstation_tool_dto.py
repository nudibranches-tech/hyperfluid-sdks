# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkstationToolDto(BaseModel):
    """The `WorkstationToolDto` object."""

    manager: str
    """Package manager: `apt`, `pip`, `pipx`, `npm`, `cargo`."""

    name: str
    """Package name as recognised by the package manager."""


class WorkstationToolDtoParam(t.TypedDict):
    """The JSON of :class:`WorkstationToolDto` as a dict, keyed by its JSON names: methods take either."""

    manager: str
    """Package manager: `apt`, `pip`, `pipx`, `npm`, `cargo`."""

    name: str
    """Package name as recognised by the package manager."""
