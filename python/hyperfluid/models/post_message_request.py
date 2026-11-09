# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .message_attachment import MessageAttachment, MessageAttachmentParam


@dataclasses.dataclass(kw_only=True)
class PostMessageRequest(BaseModel):
    """The `PostMessageRequest` object."""

    content: str
    """Raw user content; the BFF wraps it in the opencode message envelope."""

    agent: str | None | Unset = UNSET
    """opencode agent/mode to run this turn under (e.g. "build" or "plan").
    Omitted → opencode uses the session default."""

    attachments: t.Sequence[MessageAttachment | MessageAttachmentParam] | None = None
    """Images attached to the turn (pasted / dropped / picked in the composer).
    Each becomes a `data:` URL `file` part next to the text part. `content`
    may be empty when at least one attachment is present."""

    model: str | None | Unset = UNSET
    """Model to run this turn on, as "providerID/modelID" (e.g.
    "openrouter/<provider>/<model>"). Split on the FIRST slash.
    Omitted → opencode uses the workstation default model."""


class _PostMessageRequestParamRequired(t.TypedDict):
    content: str
    """Raw user content; the BFF wraps it in the opencode message envelope."""


class PostMessageRequestParam(_PostMessageRequestParamRequired, total=False):
    """The JSON of :class:`PostMessageRequest` as a dict, keyed by its JSON names: methods take either."""

    agent: str | None
    """opencode agent/mode to run this turn under (e.g. "build" or "plan").
    Omitted → opencode uses the session default."""

    attachments: t.Sequence[MessageAttachment | MessageAttachmentParam]
    """Images attached to the turn (pasted / dropped / picked in the composer).
    Each becomes a `data:` URL `file` part next to the text part. `content`
    may be empty when at least one attachment is present."""

    model: str | None
    """Model to run this turn on, as "providerID/modelID" (e.g.
    "openrouter/<provider>/<model>"). Split on the FIRST slash.
    Omitted → opencode uses the workstation default model."""
