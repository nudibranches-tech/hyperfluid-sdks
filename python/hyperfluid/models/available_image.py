# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resolved_image import ResolvedImage


@dataclasses.dataclass(kw_only=True)
class AvailableImage(BaseModel):
    """A changed entry a check found and did not roll out, because the source
    syncs manually or the organization turned automatic sync off."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "commit_author": "commitAuthor",
        "commit_message": "commitMessage",
        "entry_hash": "entryHash",
        "found_at": "foundAt",
        "resolved_ref": "resolvedRef",
    }

    entry_hash: str
    """sha256 of the entry, as in `entryHash`."""

    found_at: str
    """First check that found this entry (RFC 3339)."""

    image: ResolvedImage

    resolved_ref: str
    """Branch name, or the tag the pattern selected."""

    revision: str
    """Commit the entry was read at."""

    commit_author: str | None = None

    commit_message: str | None = None
