# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class IssueS3KeyRequest(BaseModel):
    """The `IssueS3KeyRequest` object."""

    service_account_id: UUID

    label: str | None | Unset = UNSET

    rotate: bool | None = None
    """Without this a re-issue returns the same credential: a derived key is a
    pure function of `(ring, tenant, subject, epoch)`."""

    zone_id: str | None | Unset = UNSET


class _IssueS3KeyRequestParamRequired(t.TypedDict):
    service_account_id: UUID


class IssueS3KeyRequestParam(_IssueS3KeyRequestParamRequired, total=False):
    """The JSON of :class:`IssueS3KeyRequest` as a dict, keyed by its JSON names: methods take either."""

    label: str | None

    rotate: bool
    """Without this a re-issue returns the same credential: a derived key is a
    pure function of `(ring, tenant, subject, epoch)`."""

    zone_id: str | None
