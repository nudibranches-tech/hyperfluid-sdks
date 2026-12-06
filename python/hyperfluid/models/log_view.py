# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LogView(BaseModel):
    """The window the user was looking at."""

    end: datetime

    start: datetime


class LogViewParam(t.TypedDict):
    """The JSON of :class:`LogView` as a dict, keyed by its JSON names: methods take either."""

    end: datetime

    start: datetime
