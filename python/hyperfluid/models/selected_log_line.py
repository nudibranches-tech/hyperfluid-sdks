# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SelectedLogLine(BaseModel):
    """One log line the user selected."""

    message: str

    ts: datetime

    container: str | None = None

    pod: str | None = None

    stream: str | None = None


class _SelectedLogLineParamRequired(t.TypedDict):
    message: str

    ts: datetime


class SelectedLogLineParam(_SelectedLogLineParamRequired, total=False):
    """The JSON of :class:`SelectedLogLine` as a dict, keyed by its JSON names: methods take either."""

    container: str | None

    pod: str | None

    stream: str | None
