# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .manifest_outcome import ManifestOutcome


@dataclasses.dataclass(kw_only=True)
class ManifestResult(BaseModel):
    """The `ManifestResult` object."""

    index: int
    """The document's position among the non-empty documents, from 0."""

    outcome: ManifestOutcome

    code: str | None = None
    """Why a document is refused: a lint rule (`HC001` to `HC011`), the code the resource's own
    create route answers, or an access refusal (`forbidden`, `feature_disabled`)."""

    kind: str | None = None
    """The document's kind, when it is one of the five."""

    name: str | None = None
    """`metadata.name`, when it is a plain name."""

    pointer: str | None = None
    """Where in the document, as a JSON pointer."""
