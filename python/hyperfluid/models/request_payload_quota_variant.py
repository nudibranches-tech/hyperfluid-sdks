# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .quota_request import QuotaRequest, QuotaRequestParam


@dataclasses.dataclass(kw_only=True)
class RequestPayloadQuotaVariant(BaseModel):
    """The `RequestPayloadQuotaVariant` object."""

    kind: t.Literal["quota"] = "quota"

    payload: QuotaRequest


class RequestPayloadQuotaVariantParam(t.TypedDict):
    """The JSON of :class:`RequestPayloadQuotaVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["quota"]

    payload: QuotaRequest | QuotaRequestParam
