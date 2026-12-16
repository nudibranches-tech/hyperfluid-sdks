# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .contrast_report import ContrastReport
    from .style_logo_view import StyleLogoView
    from .style_values import StyleValues


@dataclasses.dataclass(kw_only=True)
class StyleVersion(BaseModel):
    """The `StyleVersion` object."""

    published_at: datetime

    published_by: UUID

    published_by_name: str

    theme_sha256: str

    version: int

    contrast: ContrastReport

    ui_version: str

    values: StyleValues

    note: str | None = None

    logo: StyleLogoView | None = None
