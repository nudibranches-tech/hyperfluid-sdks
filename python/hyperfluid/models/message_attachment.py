# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class MessageAttachment(BaseModel):
    """One image attached to a user turn. The BFF re-encodes it as the `data:`
    URL `file` part opencode expects — verified on opencode 1.18.18: a
    `{ type: "file", mime, filename, url: "data:<mime>;base64,…" }` part is
    accepted on `/session/{id}/message`, stored verbatim in the message list,
    and handed to the model as an image."""

    data: str
    """Raw bytes, standard base64 (NO `data:` prefix). Decoded size ≤ 5 MiB."""

    mime: str
    """Image MIME type; one of `image/png`, `image/jpeg`, `image/gif`,
    `image/webp`."""

    filename: str | None | Unset = UNSET
    """Original file name, shown in the transcript. Sanitized before forwarding."""


class _MessageAttachmentParamRequired(t.TypedDict):
    data: str
    """Raw bytes, standard base64 (NO `data:` prefix). Decoded size ≤ 5 MiB."""

    mime: str
    """Image MIME type; one of `image/png`, `image/jpeg`, `image/gif`,
    `image/webp`."""


class MessageAttachmentParam(_MessageAttachmentParamRequired, total=False):
    """The JSON of :class:`MessageAttachment` as a dict, keyed by its JSON names: methods take either."""

    filename: str | None
    """Original file name, shown in the transcript. Sanitized before forwarding."""
