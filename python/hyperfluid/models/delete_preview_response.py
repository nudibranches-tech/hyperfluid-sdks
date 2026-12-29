# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .crd_owner import CrdOwner
    from .delete_preview_downstream import DeletePreviewDownstream
    from .delete_warning import DeleteWarning


@dataclasses.dataclass(kw_only=True)
class DeletePreviewResponse(BaseModel):
    """The `DeletePreviewResponse` object."""

    crd_present: bool
    """`true` when the table or schema is declared on the platform. If `false`, the delete goes
    straight to Trino and nothing else is removed with it."""

    downstream: list[DeletePreviewDownstream]
    """Resources that will also be affected. Empty for table deletes
    today; populated for schema deletes with child-table count."""

    fqn: str
    """Fully-qualified name of the target (`catalog.schema` or
    `catalog.schema.table`)."""

    short_name: str
    """Canonical unqualified name the user types in the confirm box.
    Emitted by the server (instead of letting the client `split(".")`
    the `fqn`) so identifiers with embedded dots — Trino allows
    `"schema.with.dots"` when quoted — don't round-trip to a garbled
    token the user can't physically type."""

    warnings: list[DeleteWarning]
    """Pre-rendered, user-facing warnings. The UI can render them
    directly; severity controls the color."""

    owner: CrdOwner | None = None
