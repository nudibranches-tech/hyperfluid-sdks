# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AuthorizePreviewResponse(BaseModel):
    """What the caller must do next to hold a usable preview capability."""

    handoff_url: str | None = None
    """`null` when previews live one label under the console host: the response
    already carries the capability cookie, scoped to the console host, and
    the browser sends it to the preview subdomain on its own."""
