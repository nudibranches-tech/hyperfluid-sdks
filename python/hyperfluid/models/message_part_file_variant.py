# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MessagePartFileVariant(BaseModel):
    """A file attached to the turn — today the images a user pastes or drops
    in the composer. The BYTES stay out of the message list: opencode stores
    them as a `data:` URL on the part, and a thread with a few screenshots
    would re-download megabytes on every refetch during a turn. When
    `embedded` is true they are served by
    `GET …/messages/{mid}/parts/{pid}/content` instead."""

    embedded: bool
    """True when opencode holds the bytes with the message (`data:` URL) —
    i.e. the part-content endpoint can serve them. False for parts that
    only reference a path (`file://` @-mentions from other clients)."""

    kind: t.Literal["file"] = "file"

    mime: str
    """MIME type as opencode recorded it (e.g. `image/png`)."""

    filename: str | None = None

    id: str | None = None
    """opencode part id (`prt_...`); also the `{pid}` of the content endpoint."""

    path: str | None = None
    """Where the console wrote the file in the sandbox, for a file the
    turn's model could not read natively. Its content is then served
    from the sandbox while it runs."""

    size: int | None = None
    """Decoded size in bytes, when the content is embedded."""
