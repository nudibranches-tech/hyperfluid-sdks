# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkJarDto(BaseModel):
    """A jar of the harbor's artifact store."""

    artifact_id: UUID

    args: list[str] | None = None

    entry_class: str | None = None


class _FlinkJarDtoParamRequired(t.TypedDict):
    artifact_id: UUID


class FlinkJarDtoParam(_FlinkJarDtoParamRequired, total=False):
    """The JSON of :class:`FlinkJarDto` as a dict, keyed by its JSON names: methods take either."""

    args: list[str]

    entry_class: str | None
