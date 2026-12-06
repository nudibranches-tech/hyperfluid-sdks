# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .masked_count import MaskedCount


@dataclasses.dataclass(kw_only=True)
class LogInvestigationEventMaskedTotalVariant(BaseModel):
    """The `LogInvestigationEventMaskedTotalVariant` object."""

    kind: t.Literal["masked_total"] = "masked_total"

    masked: MaskedCount
