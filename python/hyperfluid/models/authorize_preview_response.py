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
    the browser sends it to the preview subdomain on its own.

    Non-null when the platform pins previews to a parent of their own. The
    console origin cannot then set a cookie the preview host would receive,
    so the capability is handed over instead: load this URL once (a
    `fetch` is enough — nothing needs to be read from the response) and the
    preview host answers with a **host-only** cookie. It is
    protocol-relative (`//host/path`), because the console cannot see the
    browser-facing scheme through the proxy chain; resolve it against the
    document.

    Short-lived by design — spend it immediately."""
