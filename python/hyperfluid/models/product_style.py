# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .style_apply_ref import StyleApplyRef


@dataclasses.dataclass(kw_only=True)
class ProductStyle(BaseModel):
    """Where a product stands against the catalog Style, read from its `main`."""

    theme_modified: bool
    """`theme.css` is on `main` and is no published version (edited, or its header forged)."""

    applied: int | None = None
    """The version whose `theme.css` is on `main`, byte for byte (D5)."""

    latest: int | None = None
    """The newest published version."""

    open_change: StyleApplyRef | None = None

    ui_version: str | None = None
    """The design system of the product, as `yggdrasil.yaml` names it (`yggdrasil-ui@1.1`)."""
