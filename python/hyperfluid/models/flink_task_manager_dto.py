# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkTaskManagerDto(BaseModel):
    """The `FlinkTaskManagerDto` object."""

    cpu: str

    memory: str

    replicas: int | None = None

    task_slots: int | None = None


class _FlinkTaskManagerDtoParamRequired(t.TypedDict):
    cpu: str

    memory: str


class FlinkTaskManagerDtoParam(_FlinkTaskManagerDtoParamRequired, total=False):
    """The JSON of :class:`FlinkTaskManagerDto` as a dict, keyed by its JSON names: methods take either."""

    replicas: int | None

    task_slots: int | None
