# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DraftEventTaskVariant(BaseModel):
    """A Task of the Plan being written."""

    depends_on: list[str]

    executor: str
    """`ai` for a Task the Builder runs."""

    key: str

    node: str

    title: str

    type: t.Literal["task"] = "task"
