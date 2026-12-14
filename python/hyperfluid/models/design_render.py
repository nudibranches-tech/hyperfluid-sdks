# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .render_status import RenderStatus


@dataclasses.dataclass(kw_only=True)
class DesignRender(BaseModel):
    """One render of a screen-state at one width. `status` absent: the capture holds no row for it
    (shown "—", "not recorded")."""

    width: int

    dom_hash: str | None = None

    reason: str | None = None
    """Why it was not rendered (`no_sign_in`, `no_fixture`, `not_found`, `no_path`)."""

    status: RenderStatus | None = None

    url: str | None = None
    """Where the console streams it from, once captured."""
