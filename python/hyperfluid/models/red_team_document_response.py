# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .document_kind import DocumentKind


@dataclasses.dataclass(kw_only=True)
class RedTeamDocumentResponse(BaseModel):
    """The `RedTeamDocumentResponse` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "bytes_": "bytes",
    }

    body: str
    """The scrubbed document. Markdown for the rendered kinds, JSON text for
    the raw kinds; render as untrusted text."""

    bytes_: int

    kind: DocumentKind

    run_id: UUID

    sha256: str
