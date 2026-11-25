# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DigestSignaturesRequest(BaseModel):
    """The `DigestSignaturesRequest` object."""

    digests: list[str]
    """Image manifest digests (`sha256:…`), at most 200."""


class DigestSignaturesRequestParam(t.TypedDict):
    """The JSON of :class:`DigestSignaturesRequest` as a dict, keyed by its JSON names: methods take either."""

    digests: list[str]
    """Image manifest digests (`sha256:…`), at most 200."""
