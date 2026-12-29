# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .attachment_ref import AttachmentRef, AttachmentRefParam


@dataclasses.dataclass(kw_only=True)
class CodeSendMessageRequest(BaseModel):
    """The `CodeSendMessageRequest` object."""

    agent: str | None | Unset = UNSET

    attachments: t.Sequence[AttachmentRef | AttachmentRefParam] | None = None
    """Files of any type already uploaded to the session's sandbox (see
    `code_upload_attachment`), at most 8, 25 MiB each and 50 MiB together.
    A file the turn's model reads natively (an image to an image model) is
    read back and sent to it; any other stays where it is, and the prompt
    names its path."""

    command: str | None | Unset = UNSET
    """A `command`-kind slash command to run with `content` as arguments."""

    content: str | None = None
    """The prompt, or the arguments of `command`. May be empty when
    attachments are present."""

    effort: str | None | Unset = UNSET

    handed_back: bool | None = None
    """The composer sends again a message Stop handed back to it. Sent to an
    idle agent, it goes before the messages still waiting in the queue."""

    model: str | None | Unset = UNSET


class CodeSendMessageRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`CodeSendMessageRequest` as a dict, keyed by its JSON names: methods take either."""

    agent: str | None

    attachments: t.Sequence[AttachmentRef | AttachmentRefParam]
    """Files of any type already uploaded to the session's sandbox (see
    `code_upload_attachment`), at most 8, 25 MiB each and 50 MiB together.
    A file the turn's model reads natively (an image to an image model) is
    read back and sent to it; any other stays where it is, and the prompt
    names its path."""

    command: str | None
    """A `command`-kind slash command to run with `content` as arguments."""

    content: str
    """The prompt, or the arguments of `command`. May be empty when
    attachments are present."""

    effort: str | None

    handed_back: bool
    """The composer sends again a message Stop handed back to it. Sent to an
    idle agent, it goes before the messages still waiting in the queue."""

    model: str | None
