# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_account_access_request import (
        ServiceAccountAccessRequest,
        ServiceAccountAccessRequestParam,
    )


@dataclasses.dataclass(kw_only=True)
class RequestPayloadServiceAccountAccessVariant(BaseModel):
    """The `RequestPayloadServiceAccountAccessVariant` object."""

    kind: t.Literal["service_account_access"] = "service_account_access"

    payload: ServiceAccountAccessRequest


class RequestPayloadServiceAccountAccessVariantParam(t.TypedDict):
    """The JSON of :class:`RequestPayloadServiceAccountAccessVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["service_account_access"]

    payload: ServiceAccountAccessRequest | ServiceAccountAccessRequestParam
