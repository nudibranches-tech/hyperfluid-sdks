# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdNoticeRevisionRevertedVariant(BaseModel):
    """The `ArgocdNoticeRevisionRevertedVariant` object."""

    kind: t.Literal["revision_reverted"] = "revision_reverted"
