# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AbortIncompleteMultipartUploadInput(BaseModel):
    """ "Clean up unfinished uploads"."""

    days_after_initiation: int | None = None


class AbortIncompleteMultipartUploadInputParam(t.TypedDict, total=False):
    """The JSON of :class:`AbortIncompleteMultipartUploadInput` as a dict, keyed by its JSON names: methods take either."""

    days_after_initiation: int | None
