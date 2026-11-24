# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NoncurrentVersionExpirationInput(BaseModel):
    """ "Delete previous versions", optionally keeping the newest ones."""

    newer_noncurrent_versions: int | None = None

    noncurrent_days: int | None = None


class NoncurrentVersionExpirationInputParam(t.TypedDict, total=False):
    """The JSON of :class:`NoncurrentVersionExpirationInput` as a dict, keyed by its JSON names: methods take either."""

    newer_noncurrent_versions: int | None

    noncurrent_days: int | None
