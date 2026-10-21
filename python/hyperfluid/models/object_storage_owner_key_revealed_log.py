# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ObjectStorageOwnerKeyRevealedLog(BaseModel):
    """Audit payload for a console-mediated reveal of a Ceph RGW tenant-owner
    key. The actor is the enclosing request's `oauth_id`: the caller for an
    externally-authenticated read, or a fixed system actor for the internal
    router (see `handlers::secrets::read_secret_value`'s `SYSTEM_REVEAL_ACTOR`).

    Never carries the secret's value, key id or any other secret material —
    only what identifies which entry was revealed and, when resolvable, which
    harbor it belongs to."""

    secret_id: UUID
    """Secret-Manager id of the revealed entry."""

    harbor_id: UUID | None = None
    """Parsed from the secret's `harbor-id=<uuid>` tag
    (`harbor_binding_reconciler.rs`'s `owner_secret_id_tag`). `None` when
    the tag is absent or unparsable — the reveal is still recorded, just
    without a harbor attribution, rather than silently skipped."""
