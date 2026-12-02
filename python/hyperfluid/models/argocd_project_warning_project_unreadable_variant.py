# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdProjectWarningProjectUnreadableVariant(BaseModel):
    """The `ArgocdProjectWarningProjectUnreadableVariant` object."""

    kind: t.Literal["project_unreadable"] = "project_unreadable"
