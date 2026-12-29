# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AttachmentRef(BaseModel):
    """A file already in the sandbox, as a prompt refers to it, as the upload
    answers with it and as a message's metadata records it. Never its bytes."""

    mime: str
    """MIME type, normalized (lower case, no parameters)."""

    name: str
    """File name in the upload's directory."""

    path: str
    """Absolute path in the sandbox: `/workspace/.attachments/<upload id>/<name>`."""

    size: int
    """Size in bytes."""


class AttachmentRefParam(t.TypedDict):
    """The JSON of :class:`AttachmentRef` as a dict, keyed by its JSON names: methods take either."""

    mime: str
    """MIME type, normalized (lower case, no parameters)."""

    name: str
    """File name in the upload's directory."""

    path: str
    """Absolute path in the sandbox: `/workspace/.attachments/<upload id>/<name>`."""

    size: int
    """Size in bytes."""
