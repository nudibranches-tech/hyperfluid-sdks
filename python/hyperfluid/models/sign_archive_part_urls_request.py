# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SignArchivePartUrlsRequest(BaseModel):
    """Parts of the caller's open multipart transit upload to sign again."""

    part_numbers: list[int]
    """At most 100, each one a part prepare named."""

    upload_id: str
    """The multipart upload prepare started."""

    upload_operation_id: UUID
    """The reservation prepare returned."""


class SignArchivePartUrlsRequestParam(t.TypedDict):
    """The JSON of :class:`SignArchivePartUrlsRequest` as a dict, keyed by its JSON names: methods take either."""

    part_numbers: list[int]
    """At most 100, each one a part prepare named."""

    upload_id: str
    """The multipart upload prepare started."""

    upload_operation_id: UUID
    """The reservation prepare returned."""
