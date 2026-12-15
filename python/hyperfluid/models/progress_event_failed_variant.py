# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ProgressEventFailedVariant(BaseModel):
    """The step under way failed: the status and the body the same request would have been
    refused with, so that the page says it in the same words."""

    problem: dict[str, t.Any]

    status: int

    type: t.Literal["failed"] = "failed"
