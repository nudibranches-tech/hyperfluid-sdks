# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .style_logo_view import StyleLogoView
    from .style_values import StyleValues


@dataclasses.dataclass(kw_only=True)
class StyleDraft(BaseModel):
    """The draft: what the editors are working on."""

    revision: int

    updated_at: datetime

    updated_by: UUID

    values: StyleValues

    logo: StyleLogoView | None = None
