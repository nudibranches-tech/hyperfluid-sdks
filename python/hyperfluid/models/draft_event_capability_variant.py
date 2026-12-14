# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DraftEventCapabilityVariant(BaseModel):
    """A capability begins: its section appears."""

    purpose: str

    slug: str

    title: str

    type: t.Literal["capability"] = "capability"
